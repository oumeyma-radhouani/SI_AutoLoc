package tn.esprit.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.spring.dto.ReservationDTO;
import tn.esprit.spring.entity.Reservation;
import tn.esprit.spring.entity.StatutReservation;
import tn.esprit.spring.entity.Vehicule;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByDateFinBefore(LocalDate date);
    boolean existsByVehiculeAndStatut(Vehicule vehicule, StatutReservation statut);

    // Méthode 3 : DTO construit directement en JPQL (avec jointures)
    // Seules les colonnes utiles sont lues ; l'entité complète n'est jamais chargée.
    String SELECT_RESERVATION_DTO = "SELECT new tn.esprit.spring.dto.ReservationDTO(" +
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