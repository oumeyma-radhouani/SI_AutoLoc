package tn.esprit.spring.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IClientService;
import tn.esprit.spring.DTOs.ClientDTO;
import tn.esprit.spring.entity.CategorieVehicule;
import tn.esprit.spring.entity.Client;
import tn.esprit.spring.dtomapper.ClientMapper;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/client")
public class ClientController {
    IClientService clientService;
    ClientMapper clientMapper;

    @PostMapping("/addclient")
    public ClientDTO creer(@RequestBody Client client) {
        return clientMapper.toDto(clientService.creer(client));
    }

    @GetMapping("/getclient/{id}")
    public ClientDTO obtenirParId(@PathVariable Long id) {
        return clientMapper.toDto(clientService.obtenirParId(id));
    }

    @GetMapping("/clients")
    public List<ClientDTO> listerTous() {
        return clientMapper.toDtos(clientService.listerTous());
    }

    @PutMapping("/mettreajourclient")
    public ClientDTO mettreAjour( @RequestBody Client client) {
        return clientMapper.toDto(clientService.mettreAjour(client));
    }

    @DeleteMapping("/deleteClient/{id}")
    public void supprimer(@PathVariable("id") Long id) {
        clientService.supprimer(id);
    }


    @PostMapping("/AjouterClientReservation")
    public ClientDTO ajouterReservation(@RequestBody Client c) {
        return clientMapper.toDto(clientService.ajouterReservation(c));
    }

    @Operation(summary = "30. Clients par nom, prénom et catégorie de véhicule réservé")
    @GetMapping("/afficherParNomPrenomEtCategorieVehicule/{n}/{p}/{cv}")
    public List<ClientDTO> afficherParNomPrenomEtCategorieVehicule(@PathVariable("n") String n,
                                                                @PathVariable("p") String p,
                                                                @PathVariable("cv") CategorieVehicule cv) {
        return clientMapper.toDtos(clientService.afficherParNomPrenomEtCategorieVehicule(n, p, cv));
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