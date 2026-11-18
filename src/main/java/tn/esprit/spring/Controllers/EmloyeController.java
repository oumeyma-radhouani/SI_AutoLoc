package tn.esprit.spring.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IEmployeService;
import tn.esprit.spring.entity.Employe;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/employer")
@Tag(name="gestion employe")

public class EmloyeController {

    private final IEmployeService employeService;
    @Operation(description = "cette methode permet de creer un employe")
    @PostMapping("/addemployee")
    public Employe creer(@RequestBody Employe employe) {
        return employeService.creer(employe);
    }

    @GetMapping("/getemployer")
    public Employe obtenirParId(@PathVariable("id") Long id) {
        return employeService.obtenirParId(id);
    }

    @GetMapping("/employes")
    public List<Employe> listerTous() {
        return employeService.listerTous();
    }

    @PutMapping("/mettreajours")
    public Employe mettreAjour(
            @RequestBody Employe employe) {
        return employeService.mettreAjour(employe);
    }

    @DeleteMapping("/deleteEmployer")
    public void supprimer(@PathVariable("id") Long id) {
        employeService.supprimer(id);
    }

    @PutMapping("/UpdateAgence/{iA}/{idE}")
    public Employe affecterEmployeAgence(@PathVariable("iA") long iA, @PathVariable("idE") long idE) {
        return  employeService.affecterEmployeAgence(iA,idE);
    }


}