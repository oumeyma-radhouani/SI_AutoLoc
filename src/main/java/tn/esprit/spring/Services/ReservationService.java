package tn.esprit.spring.Services;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.spring.dto.ReservationDTO;
import tn.esprit.spring.entity.Reservation;
import tn.esprit.spring.entity.StatutReservation;
import tn.esprit.spring.entity.StatutVehicule;
import tn.esprit.spring.entity.Vehicule;
import tn.esprit.spring.repository.ReservationRepository;
import tn.esprit.spring.repository.VehiculeRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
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

    @Override
    public Reservation affecterReservationVehicule(long idr, long idv) {
        Reservation r = reservationRepository.findById(idr).orElse(null);
        Vehicule v = vehiculeRepository.findById(idv).orElse(null);
        r.setVehicule(v);
        return reservationRepository.save(r);
    }

    // 1. Chaque jour à minuit : réservations expirées CONFIRMEE -> TERMINEE
    @Override
    @Scheduled(cron = "0 * * * * *")
    public void terminerReservationsExpirees() {
        List<Reservation> reservations = reservationRepository.findByDateFinBefore(LocalDate.now());
        for (Reservation r : reservations) {
            if (r.getStatut() == StatutReservation.CONFIRMEE) {
                r.setStatut(StatutReservation.TERMINEE);
                reservationRepository.save(r);
            }
        }
        System.out.println("Scheduler 1 exécuté");
    }

    // 2. Scheduler 2
    @Override
    @Scheduled(cron = "0 * * * * *")
    public void terminerReservationsEtLibererVehicules() {
        List<Reservation> reservations = reservationRepository.findByDateFinBefore(LocalDate.now());
        for (Reservation r : reservations) {
            if (r.getStatut() == StatutReservation.CONFIRMEE) {
                r.setStatut(StatutReservation.TERMINEE);
                reservationRepository.save(r);
            }
            Vehicule v = r.getVehicule();
            if (v != null && v.getStatut() == StatutVehicule.LOUE
                    && !reservationRepository.existsByVehiculeAndStatut(v, StatutReservation.CONFIRMEE)) {
                v.setStatut(StatutVehicule.DISPONIBLE);
                vehiculeRepository.save(v);
            }
        }
        System.out.println("Scheduler 2 exécuté");
    }
}