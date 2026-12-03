package tn.esprit.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.spring.DTOs.ReservationDTO;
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

    // Méthode 3 : DTO construit directement en JPQL (avec jointures)
    // Seules les colonnes utiles sont lues ; l'entité complète n'est jamais chargée.
    String SELECT_RESERVATION_DTO = "SELECT new tn.esprit.spring.DTOs.ReservationDTO(" +
            "r.idReservation, r.dateDebut, r.dateFin, r.statut, " +
            "c.nom, c.prenom, v.immatriculation, ct.idContrat) " +
            "FROM Reservation r " +
            "LEFT JOIN r.client c " +
            "LEFT JOIN r.vehicule v " +
            "LEFT JOIN r.contrat ct ";

    @Query(SELECT_RESERVATION_DTO)
    List<ReservationDTO> findAllDto();

    @Query(SELECT_RESERVATION_DTO + "WHERE r.idReservation = :id")
    ReservationDTO findDtoById(@Param("id") Long id);
}
