package tn.esprit.spring.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.spring.entity.StatutReservation;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    // L'ordre des champs = ordre du constructeur utilisé dans la requête JPQL
    // (ReservationRepository : SELECT new tn.esprit.spring.dto.ReservationDTO(...))
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
    private String nomClient;
    private String prenomClient;
    private String immatriculationVehicule;
    private Long idContrat;
}
