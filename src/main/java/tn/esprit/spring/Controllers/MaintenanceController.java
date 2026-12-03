package tn.esprit.spring.Controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IMaintenanceService;
import tn.esprit.spring.DTOs.MaintenanceDTO;
import tn.esprit.spring.entity.Maintenance;
import tn.esprit.spring.dtomapper.MaintenanceMapper;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/maintenance")
public class MaintenanceController {
    IMaintenanceService maintenanceService;
    MaintenanceMapper maintenanceMapper;

    @PostMapping("/addmaintenance")
    public MaintenanceDTO creer(@RequestBody Maintenance maintenance) {
        return maintenanceMapper.toDto(maintenanceService.creer(maintenance));
    }

    @GetMapping("/getmaintenance/{id}")
    public MaintenanceDTO obtenirParId(@PathVariable  Long id) {
        return maintenanceMapper.toDto(maintenanceService.obtenirParId(id));
    }

    @GetMapping("/maintenances")
    public List<MaintenanceDTO> listerTous() {
        return maintenanceMapper.toDtoList(maintenanceService.listerTous());
    }

    @PutMapping("/updatemaintenance")
    public MaintenanceDTO mettreAjour( @RequestBody Maintenance maintenance) {
        return maintenanceMapper.toDto(maintenanceService.mettreAjour(maintenance));
    }

    @DeleteMapping("/deletemaintenance/{id}")
    public void supprimer(@PathVariable  Long id) {
        maintenanceService.supprimer(id);
    }
}
