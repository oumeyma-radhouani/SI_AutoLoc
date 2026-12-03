package tn.esprit.spring.Services;

import tn.esprit.spring.DTOs.ReservationDTO;
import tn.esprit.spring.entity.Reservation;

import java.util.List;

public interface IReservationService {
    Reservation creer (Reservation reservation);
    Reservation obtenirParId(Long id);
    List<Reservation> listerTous();
    Reservation mettreAjour(Reservation reservation);
    void supprimer(Long id);
    Reservation affecterReservationVehicule(long idr, long idv);

    // Méthodes Scheduler
    void terminerReservationsExpirees();
    void terminerReservationsEtLibererVehicules();

    // Lecture via projection JPQL -> DTO
    ReservationDTO obtenirDtoParId(Long id);

    List<ReservationDTO> listerTousDto();
}