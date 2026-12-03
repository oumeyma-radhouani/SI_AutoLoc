package tn.esprit.spring.Controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IPaiementService;
import tn.esprit.spring.DTOs.PaiementDTO;
import tn.esprit.spring.entity.Paiement;
import tn.esprit.spring.dtomapper.PaiementMapper;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/paiement")

public class PaiementController {
    IPaiementService paiementService;
    PaiementMapper paiementMapper;

    @PostMapping("/addpaiement")

    public PaiementDTO creer(@RequestBody Paiement paiement) {
        return paiementMapper.toDto(paiementService.creer(paiement));
    }

    @GetMapping("/getpaiement/{id}")

    public PaiementDTO obtenirParId(@PathVariable Long id) {
        return paiementMapper.toDto(paiementService.obtenirParId(id));
    }

    @GetMapping("/paiements")
    public List<PaiementDTO> listerTous() {
        return paiementMapper.toDtoList(paiementService.listerTous());
    }

    @PutMapping("/updatepaiement")
    public PaiementDTO mettreAjour( @RequestBody Paiement paiement) {
        return paiementMapper.toDto(paiementService.mettreAjour(paiement));
    }

    @DeleteMapping("/deletepaiement/{id}")
    public void supprimer(@PathVariable Long id) {
        paiementService.supprimer(id);
    }
}
