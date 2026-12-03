package tn.esprit.spring.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IClientService;
import tn.esprit.spring.dto.ClientDTO;
import tn.esprit.spring.entity.Client;
import tn.esprit.spring.mapper.ClientMapper;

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
        return clientMapper.toDtoList(clientService.listerTous());
    }

    @PutMapping("/mettreajourclient")
    public ClientDTO mettreAjour( @RequestBody Client client) {
        return clientMapper.toDto(clientService.mettreAjour(client));
    }

    @DeleteMapping("/deleteClient/{id}")
    public void supprimer(@PathVariable Long id) {
        clientService.supprimer(id);
    }


    @PostMapping("/AjouterClientReservation")
    public ClientDTO ajouterReservation(@RequestBody Client c) {
        return clientMapper.toDto(clientService.ajouterReservation(c));
    }

}
