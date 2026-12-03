package tn.esprit.spring.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IReservationService;
import tn.esprit.spring.DTOs.ReservationDTO;
import tn.esprit.spring.entity.Reservation;
import tn.esprit.spring.dtomapper.ReservationMapper;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {
    IReservationService reservationService;
    ReservationMapper reservationMapper;

    @PostMapping("/addreservation")
    public ReservationDTO creer(@RequestBody Reservation reservation) {
        return reservationMapper.toDto(reservationService.creer(reservation));
    }

    @GetMapping("/getreservation/{id}")
    public ReservationDTO obtenirParId(@PathVariable("id") Long id) {
        return reservationService.obtenirDtoParId(id); // Méthode 3 : projection JPQL
    }

    @GetMapping("/reservations")
    public List<ReservationDTO> listerTous() {
        return reservationService.listerTousDto(); // Méthode 3 : projection JPQL
    }

    @PutMapping("/updatereservation")
    public ReservationDTO mettreAjour(@RequestBody Reservation reservation) {
        return reservationMapper.toDto(reservationService.mettreAjour(reservation));
    }

    @DeleteMapping("/deletereservation/{id}")
    public void supprimer(@PathVariable("id") Long id)  {
        reservationService.supprimer(id);
    }

    @PutMapping("/affecterReservationVehicule/{idr}/{idv}")
    public ReservationDTO affecterReservationVehicule(@PathVariable("idr") Long idr, @PathVariable("idv") Long idv) {
        return reservationMapper.toDto(reservationService.affecterReservationVehicule(idr, idv));
    }

    // Déclenchement manuel des méthodes Scheduler (pour les tester sans attendre minuit)

    @Operation(summary = "Scheduler 1 : passer les réservations expirées de CONFIRMEE à TERMINEE")
    @PutMapping("/scheduler/terminerReservationsExpirees")
    public void terminerReservationsExpirees() {
        reservationService.terminerReservationsExpirees();
    }

    @Operation(summary = "Scheduler 2 : terminer les réservations expirées et libérer les véhicules")
    @PutMapping("/scheduler/terminerReservationsEtLibererVehicules")
    public void terminerReservationsEtLibererVehicules() {
        reservationService.terminerReservationsEtLibererVehicules();
    }
}