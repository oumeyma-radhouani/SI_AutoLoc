package tn.esprit.spring.Services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.spring.DTOs.ReservationDTO;
import tn.esprit.spring.entity.Reservation;
import tn.esprit.spring.entity.StatutReservation;
import tn.esprit.spring.entity.StatutVehicule;
import tn.esprit.spring.entity.Vehicule;
import tn.esprit.spring.repository.ReservationRepository;
import tn.esprit.spring.repository.VehiculeRepository;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
@Slf4j
public class ReservationService implements IReservationService {
    private ReservationRepository reservationRepository;
    private VehiculeRepository vehiculeRepository;

    @Override
    public Reservation creer(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation obtenirParId(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public List<Reservation> listerTous() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation mettreAjour(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void supprimer(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public ReservationDTO obtenirDtoParId(Long id) {
        return reservationRepository.findDtoById(id);
    }

    @Override
    public List<ReservationDTO> listerTousDto() {
        return reservationRepository.findAllDto();
    }

    // "vehicule" is @JsonIgnore on Reservation, so link them here.
    @Override
    public Reservation affecterReservationVehicule(long idr, long idv) {
        Reservation r = reservationRepository.findById(idr).orElse(null);
        Vehicule v = vehiculeRepository.findById(idv).orElse(null);
        assert r != null;
        r.setVehicule(v);
        return reservationRepository.save(r);
    }

    // ===================== Méthodes Scheduler =====================

    // 1. Chaque jour à minuit : les réservations CONFIRMEE dont la date de fin
    //    est dépassée passent automatiquement à TERMINEE.
    @Override
    @Scheduled(cron = "0 0 0 * * *")
    @Transactional
    public void terminerReservationsExpirees() {
        List<Reservation> expirees = reservationRepository
                .findByStatutAndDateFinBefore(StatutReservation.CONFIRMEE, LocalDate.now());

        for (Reservation r : expirees) {
            r.setStatut(StatutReservation.TERMINEE);
        }
        reservationRepository.saveAll(expirees);
        log.info("Scheduler : {} réservation(s) passée(s) de CONFIRMEE à TERMINEE", expirees.size());
    }

    // 2. Chaque jour à minuit : terminer les réservations expirées et libérer
    //    les véhicules concernés s'ils n'ont aucune autre réservation active.
    //    On prend aussi les réservations déjà TERMINEE dont le véhicule est encore LOUE,
    //    pour que le résultat soit correct même si la méthode 1 s'est exécutée avant.
    @Override
    @Scheduled(cron = "0 0 0 * * *")
    @Transactional
    public void terminerReservationsEtLibererVehicules() {
        LocalDate aujourdhui = LocalDate.now();

        List<Reservation> expirees = reservationRepository.findByDateFinBeforeAndStatutInAndVehiculeStatut(
                aujourdhui,
                List.of(StatutReservation.CONFIRMEE, StatutReservation.TERMINEE),
                StatutVehicule.LOUE);

        Set<Vehicule> vehiculesConcernes = new HashSet<>();
        for (Reservation r : expirees) {
            r.setStatut(StatutReservation.TERMINEE);
            vehiculesConcernes.add(r.getVehicule());
        }
        reservationRepository.saveAll(expirees);

        int liberes = 0;
        for (Vehicule v : vehiculesConcernes) {
            // Réservation active = CONFIRMEE et pas encore terminée (dateFin >= aujourd'hui)
            boolean aUneReservationActive = reservationRepository
                    .existsByVehiculeIdVehiculeAndStatutAndDateFinGreaterThanEqual(
                            v.getIdVehicule(), StatutReservation.CONFIRMEE, aujourdhui);

            if (!aUneReservationActive) {
                v.setStatut(StatutVehicule.DISPONIBLE);
                vehiculeRepository.save(v);
                liberes++;
            }
        }
        log.info("Scheduler : {} réservation(s) terminée(s), {} véhicule(s) libéré(s)", expirees.size(), liberes);
    }
}