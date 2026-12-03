package tn.esprit.spring.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IEquipementService;
import tn.esprit.spring.entity.Employe;
import tn.esprit.spring.DTOs.EquipementDTO;
import tn.esprit.spring.entity.Equipement;
import tn.esprit.spring.dtomapper.EquipementMapper;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/equipment")


public class EquipmentController {
    IEquipementService equipementService;
    EquipementMapper equipementMapper;

    @PostMapping("/addequipment")
    public EquipementDTO creer(@RequestBody Equipement equipement) {
        return equipementMapper.toDto(equipementService.creer(equipement));
    }

    @GetMapping("/getequipment/{id}")
    public EquipementDTO obtenirParId(@PathVariable Long id) {
        return equipementMapper.toDto(equipementService.obtenirParId(id));
    }

    @GetMapping("/equipments")
    public List<EquipementDTO> listerTous() {
        return equipementService.listerTousDto(); // Méthode 3 : projection JPQL
    }

    @PutMapping("/mettreajourequipement")
    public EquipementDTO mettreAjour( @RequestBody Equipement equipement) {
        return equipementMapper.toDto(equipementService.mettreAjour(equipement));
    }

    @DeleteMapping("/deleteEquipement/{id}")
    public void supprimer( @PathVariable Long id) {
        equipementService.supprimer(id);
    }
}
