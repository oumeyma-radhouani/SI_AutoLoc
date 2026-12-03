package tn.esprit.spring.Controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IVehiculeService;
import tn.esprit.spring.dto.VehiculeDTO;
import tn.esprit.spring.entity.Vehicule;
import tn.esprit.spring.mapper.VehiculeMapper;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {
    IVehiculeService vehiculeService;
    VehiculeMapper vehiculeMapper;

    @PostMapping("/addvehicule")
    public VehiculeDTO creer(@RequestBody Vehicule vehicule) {
        return vehiculeMapper.toDto(vehiculeService.creer(vehicule));
    }

    @GetMapping("/getvehicule/{id}")
    public VehiculeDTO obtenirParId(@PathVariable Long id) {
        return vehiculeMapper.toDto(vehiculeService.obtenirParId(id));
    }

    @GetMapping("/vehicules")
    public List<VehiculeDTO> listerTous() {
        return vehiculeMapper.toDtoList(vehiculeService.listerTous());
    }

    @PutMapping("/updatevehicules")
    public VehiculeDTO mettreAjour( @RequestBody Vehicule vehicule) {
        return vehiculeMapper.toDto(vehiculeService.mettreAjour(vehicule));
    }

    @DeleteMapping("/deletevehicule/{id}")
    public void supprimer(@PathVariable Long id) {
        vehiculeService.supprimer(id);
    }
    @PutMapping("/affecterVehiculeEq/{idv}/{ide}")
    public VehiculeDTO affecterVehiculeEquipement(@PathVariable Long idv, @PathVariable Long ide) {
        return vehiculeMapper.toDto(vehiculeService.affecterVehiculeEquipement(idv, ide));
    }


}
