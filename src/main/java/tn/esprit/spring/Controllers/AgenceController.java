package tn.esprit.spring.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IAgenceService;
import tn.esprit.spring.DTOs.AgenceDTO;
import tn.esprit.spring.entity.Agence;
import tn.esprit.spring.dtomapper.AgenceMapper;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/agence")

public class AgenceController {
    IAgenceService agenceService;
    AgenceMapper agenceMapper;

    @PostMapping("/addagence")
    public AgenceDTO creer(@RequestBody Agence agence) {
        return agenceMapper.toDto(agenceService.creer(agence));
    }
    @GetMapping("/getagence/{id}")
    public AgenceDTO obtenirParId(@PathVariable("id") Long id) {
        return agenceMapper.toDto(agenceService.obtenirParId(id));
    }
    @GetMapping("/agences")

    public List<AgenceDTO> listerTous() {
        return agenceMapper.toDtoList(agenceService.listerTous());
    }

    @PutMapping("/mettreajours")
    public AgenceDTO mettreAjour( @RequestBody Agence agence) {
        return agenceMapper.toDto(agenceService.mettreAjour(agence));
    }
    @DeleteMapping("/deleteAgence/{id}")
    public void supprimer(@PathVariable("id") Long id) {
        agenceService.supprimer(id);
    }
}