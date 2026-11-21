package tn.esprit.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.entity.Reservation;
import tn.esprit.spring.entity.StatutReservation;
import tn.esprit.spring.entity.StatutVehicule;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository  extends JpaRepository<Reservation,Long> {

    // Réservations d'un statut donné dont la date de fin est dépassée
    List<Reservation> findByStatutAndDateFinBefore(StatutReservation statut, LocalDate date);

    // Réservations expirées (statut dans la liste) dont le véhicule a encore un statut donné (ex: LOUE)
    List<Reservation> findByDateFinBeforeAndStatutInAndVehiculeStatut(LocalDate date,
                                                                      List<StatutReservation> statuts,
                                                                      StatutVehicule statutVehicule);

    // Le véhicule a-t-il une réservation d'un statut donné encore en cours (date de fin >= date) ?
    boolean existsByVehiculeIdVehiculeAndStatutAndDateFinGreaterThanEqual(Long idVehicule,
                                                                         StatutReservation statut,
                                                                         LocalDate date);
}
