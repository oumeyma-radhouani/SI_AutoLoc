package tn.esprit.spring.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IReservationService;
import tn.esprit.spring.entity.Reservation;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {
    IReservationService reservationService;

    @PostMapping("/addreservation")
    public Reservation creer(@RequestBody Reservation reservation) {
        return reservationService.creer(reservation);
    }

    @GetMapping("/getreservation/{id}")
    public Reservation obtenirParId(@PathVariable("id") Long id) {
        return reservationService.obtenirParId(id);
    }

    @GetMapping("/reservations")
    public List<Reservation> listerTous() {
        return reservationService.listerTous();
    }

    @PutMapping("/updatereservation")
    public Reservation mettreAjour(@RequestBody Reservation reservation) {
        return reservationService.mettreAjour(reservation);
    }

    @DeleteMapping("/deletereservation/{id}")
    public void supprimer(@PathVariable("id") Long id)  {
        reservationService.supprimer(id);
    }

    @PutMapping("/affecterReservationVehicule/{idr}/{idv}")
    public Reservation affecterReservationVehicule(@PathVariable("idr") Long idr, @PathVariable("idv") Long idv) {
        return reservationService.affecterReservationVehicule(idr, idv);
    }

    // Déclenchement manuel des méthodes Scheduler (pour les tester sans attendre minuit)
    @PutMapping("/scheduler/terminerReservationsExpirees")
    public void terminerReservationsExpirees() {
        reservationService.terminerReservationsExpirees();
    }

    @PutMapping("/scheduler/terminerReservationsEtLibererVehicules")
    public void terminerReservationsEtLibererVehicules() {
        reservationService.terminerReservationsEtLibererVehicules();
    }
}