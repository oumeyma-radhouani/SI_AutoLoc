package tn.esprit.spring.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IEmployeService;
import tn.esprit.spring.DTOs.EmployeDTO;
import tn.esprit.spring.entity.Employe;
import tn.esprit.spring.dtomapper.EmployeMapper;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/employer")
@Tag(name="gestion employe")

public class EmloyeController {

    private final IEmployeService employeService;

    private final EmployeMapper employeMapper;
    @Operation(description = "cette methode permet de creer un employe")
    @PostMapping("/addemployee")
    public EmployeDTO creer(@RequestBody Employe employe) {
        return employeMapper.toDto(employeService.creer(employe));
    }

    @GetMapping("/getemployer/{id}")
    public EmployeDTO obtenirParId(@PathVariable("id") Long id) {
        return employeMapper.toDto(employeService.obtenirParId(id));
    }

    @GetMapping("/employes")
    public List<EmployeDTO> listerTous() {
        return employeMapper.toDtoList(employeService.listerTous());
    }

    @PutMapping("/mettreajours")
    public EmployeDTO mettreAjour(
            @RequestBody Employe employe) {
        return employeMapper.toDto(employeService.mettreAjour(employe));
    }

    @DeleteMapping("/deleteEmployer/{id}")
    public void supprimer(@PathVariable("id") Long id) {
        employeService.supprimer(id);
    }

    @PutMapping("/UpdateAgence/{iA}/{idE}")
    public EmployeDTO affecterEmployeAgence(@PathVariable("iA") long iA, @PathVariable("idE") long idE) {
        return employeMapper.toDto(employeService.affecterEmployeAgence(iA,idE));
    }


}