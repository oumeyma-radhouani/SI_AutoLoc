package tn.esprit.spring.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.DTOs.ClientDTO;
import tn.esprit.spring.Services.IClientService;
import tn.esprit.spring.entity.CategorieVehicule;
import tn.esprit.spring.entity.Client;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/client")
public class ClientController {
    IClientService clientService;

    @PostMapping("/addclient")
    public Client creer(@RequestBody Client client) {
        return clientService.creer(client);
    }

    @GetMapping("/getclient/{id}")
    public Client obtenirParId(@PathVariable("id") Long id) {
        return clientService.obtenirParId(id);
    }

    @GetMapping("/clients")
    public List<Client> listerTous() {
        return clientService.listerTous();
    }

    @PutMapping("/mettreajourclient")
    public Client mettreAjour( @RequestBody Client client) {
        return clientService.mettreAjour(client);
    }

    @DeleteMapping("/deleteClient/{id}")
    public void supprimer(@PathVariable("id") Long id) {
        clientService.supprimer(id);
    }


    @PostMapping("/AjouterClientReservation")
    public Client ajouterReservation(@RequestBody Client c) {
        return clientService.ajouterReservation(c);
    }

    @Operation(summary = "30. Clients par nom, prénom et catégorie de véhicule réservé")
    @GetMapping("/afficherParNomPrenomEtCategorieVehicule/{n}/{p}/{cv}")
    public List<Client> afficherParNomPrenomEtCategorieVehicule(@PathVariable("n") String n,
                                                                @PathVariable("p") String p,
                                                                @PathVariable("cv") CategorieVehicule cv) {
        return clientService.afficherParNomPrenomEtCategorieVehicule(n, p, cv);
    }


    @GetMapping("/dto/{id}")
    public ClientDTO getClientDTO(@PathVariable("id") Long id) {
        return clientService.getClientDTO(id);
    }

    @GetMapping("/dto")
    public List<ClientDTO> getClientsDTO() {
        return clientService.getClientsDTO();
    }

}