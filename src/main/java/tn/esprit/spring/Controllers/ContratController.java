package tn.esprit.spring.Controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IContratService;
import tn.esprit.spring.DTOs.ContratDTO;
import tn.esprit.spring.entity.Contrat;
import tn.esprit.spring.dtomapper.ContratMapper;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/contrat")

public class ContratController {
    IContratService contratService;
    ContratMapper contratMapper;


    @PostMapping("/addcontrat")
    public ContratDTO creer(@RequestBody Contrat contrat) {
        return contratMapper.toDto(contratService.creer(contrat));
    }

    @GetMapping("/getcontrat/{id}")

    public ContratDTO obtenirParId(@PathVariable Long id) {
        return contratMapper.toDto(contratService.obtenirParId(id));
    }

    @GetMapping("/contrats")
    public List<ContratDTO> listerTous() {
        return contratMapper.toDtoList(contratService.listerTous());
    }

    @PutMapping("/mettreajourcontrat")
    public ContratDTO mettreAjour( @RequestBody Contrat contrat) {
        return contratMapper.toDto(contratService.mettreAjour(contrat));
    }

    @DeleteMapping("/deleteContrat/{id}")
    public void supprimer(@PathVariable("id") Long id) {
        contratService.supprimer(id);
    }
}
