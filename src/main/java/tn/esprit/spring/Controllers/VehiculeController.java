package tn.esprit.spring.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IVehiculeService;
import tn.esprit.spring.entity.StatutVehicule;
import tn.esprit.spring.entity.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
@Tag(name = "Gestion Vehicule")
public class VehiculeController {
    IVehiculeService vehiculeService;

    // ---------- CRUD ----------

    @PostMapping("/addvehicule")
    public Vehicule creer(@RequestBody Vehicule vehicule) {
        return vehiculeService.creer(vehicule);
    }

    @GetMapping("/getvehicule/{id}")
    public Vehicule obtenirParId(@PathVariable("id") Long id) {
        return vehiculeService.obtenirParId(id);
    }

    @GetMapping("/vehicules")
    public List<Vehicule> listerTous() {
        return vehiculeService.listerTous();
    }

    @PutMapping("/updatevehicules")
    public Vehicule mettreAjour(@RequestBody Vehicule vehicule) {
        return vehiculeService.mettreAjour(vehicule);
    }

    @DeleteMapping("/deletevehicule/{id}")
    public void supprimer(@PathVariable("id") Long id) {
        vehiculeService.supprimer(id);
    }

    @PutMapping("/affecterVehiculeEq/{idv}/{ide}")
    public Vehicule affecterVehiculeEquipement(@PathVariable("idv") Long idv, @PathVariable("ide") Long ide) {
        return vehiculeService.affecterVehiculeEquipement(idv, ide);
    }

    @PutMapping("/affecterVehiculeAgence/{idv}/{idAgence}")
    public Vehicule affecterVehiculeAgence(@PathVariable("idv") Long idv, @PathVariable("idAgence") Long idAgence) {
        return vehiculeService.affecterVehiculeAgence(idv, idAgence);
    }

    // ---------- Devoir : 29 requêtes ----------

    @Operation(summary = "1. Rechercher les véhicules d'une marque")
    @GetMapping("/afficherParMarque/{marque}")
    public List<Vehicule> afficherParMarque(@PathVariable("marque") String marque) {
        return vehiculeService.afficherParMarque(marque);
    }

    @Operation(summary = "2. Véhicules dont la marque contient un mot")
    @GetMapping("/afficherParMarqueContenant/{mot}")
    public List<Vehicule> afficherParMarqueContenant(@PathVariable("mot") String mot) {
        return vehiculeService.afficherParMarqueContenant(mot);
    }

    @Operation(summary = "3. Véhicules dont la marque commence par une valeur")
    @GetMapping("/afficherParMarqueCommencantPar/{valeur}")
    public List<Vehicule> afficherParMarqueCommencantPar(@PathVariable("valeur") String valeur) {
        return vehiculeService.afficherParMarqueCommencantPar(valeur);
    }

    @Operation(summary = "4. Véhicules dont la marque se termine par une valeur")
    @GetMapping("/afficherParMarqueTerminantPar/{valeur}")
    public List<Vehicule> afficherParMarqueTerminantPar(@PathVariable("valeur") String valeur) {
        return vehiculeService.afficherParMarqueTerminantPar(valeur);
    }

    @Operation(summary = "5. Véhicules par marque sans tenir compte de la casse")
    @GetMapping("/afficherParMarqueIgnoreCase/{marque}")
    public List<Vehicule> afficherParMarqueIgnoreCase(@PathVariable("marque") String marque) {
        return vehiculeService.afficherParMarqueIgnoreCase(marque);
    }

    @Operation(summary = "6. Rechercher les véhicules par modèle")
    @GetMapping("/afficherParModele/{modele}")
    public List<Vehicule> afficherParModele(@PathVariable("modele") String modele) {
        return vehiculeService.afficherParModele(modele);
    }

    @Operation(summary = "7. Vérifier si un véhicule existe avec une immatriculation donnée")
    @GetMapping("/verifierExistence/{immatriculation}")
    public boolean verifierExistenceParImmatriculation(@PathVariable("immatriculation") String immatriculation) {
        return vehiculeService.verifierExistenceParImmatriculation(immatriculation);
    }

    @Operation(summary = "8. Compter les véhicules d'une marque")
    @GetMapping("/compterParMarque/{marque}")
    public long compterParMarque(@PathVariable("marque") String marque) {
        return vehiculeService.compterParMarque(marque);
    }

    @Operation(summary = "9. Véhicules dont le tarif est supérieur à une valeur")
    @GetMapping("/afficherParTarifSuperieur/{tarif}")
    public List<Vehicule> afficherParTarifSuperieur(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.afficherParTarifSuperieur(tarif);
    }

    @Operation(summary = "10. Véhicules dont le tarif est inférieur à une valeur")
    @GetMapping("/afficherParTarifInferieur/{tarif}")
    public List<Vehicule> afficherParTarifInferieur(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.afficherParTarifInferieur(tarif);
    }

    @Operation(summary = "11. Véhicules dont le tarif est supérieur ou égal à une valeur")
    @GetMapping("/afficherParTarifSuperieurOuEgal/{tarif}")
    public List<Vehicule> afficherParTarifSuperieurOuEgal(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.afficherParTarifSuperieurOuEgal(tarif);
    }

    @Operation(summary = "12. Véhicules dont le tarif est compris entre deux valeurs")
    @GetMapping("/afficherParTarifEntre/{min}/{max}")
    public List<Vehicule> afficherParTarifEntre(@PathVariable("min") BigDecimal min, @PathVariable("max") BigDecimal max) {
        return vehiculeService.afficherParTarifEntre(min, max);
    }

    @Operation(summary = "13. Véhicules triés par tarif croissant")
    @GetMapping("/afficherTousTriesParTarifAsc")
    public List<Vehicule> afficherTousTriesParTarifAsc() {
        return vehiculeService.afficherTousTriesParTarifAsc();
    }

    @Operation(summary = "14. Véhicules triés par tarif décroissant")
    @GetMapping("/afficherTousTriesParTarifDesc")
    public List<Vehicule> afficherTousTriesParTarifDesc() {
        return vehiculeService.afficherTousTriesParTarifDesc();
    }

    @Operation(summary = "15. Véhicules d'une marque triés par tarif croissant")
    @GetMapping("/afficherParMarqueTriesParTarifAsc/{marque}")
    public List<Vehicule> afficherParMarqueTriesParTarifAsc(@PathVariable("marque") String marque) {
        return vehiculeService.afficherParMarqueTriesParTarifAsc(marque);
    }

    @Operation(summary = "16. Véhicules d'une marque dont le tarif dépasse une valeur")
    @GetMapping("/afficherParMarqueEtTarifSuperieur/{marque}/{tarif}")
    public List<Vehicule> afficherParMarqueEtTarifSuperieur(@PathVariable("marque") String marque, @PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.afficherParMarqueEtTarifSuperieur(marque, tarif);
    }

    @Operation(summary = "17. Véhicules d'une marque OU d'un modèle")
    @GetMapping("/afficherParMarqueOuModele/{marque}/{modele}")
    public List<Vehicule> afficherParMarqueOuModele(@PathVariable("marque") String marque, @PathVariable("modele") String modele) {
        return vehiculeService.afficherParMarqueOuModele(marque, modele);
    }

    @Operation(summary = "18. Véhicules dont la marque figure dans une liste")
    @GetMapping("/afficherParMarqueDans")
    public List<Vehicule> afficherParMarqueDans(@RequestParam("marques") List<String> marques) {
        return vehiculeService.afficherParMarqueDans(marques);
    }

    @Operation(summary = "19. Véhicules dont la marque ne figure pas dans une liste")
    @GetMapping("/afficherParMarquePasDans")
    public List<Vehicule> afficherParMarquePasDans(@RequestParam("marques") List<String> marques) {
        return vehiculeService.afficherParMarquePasDans(marques);
    }

    @Operation(summary = "20. Véhicules par le statut")
    @GetMapping("/afficherParStatut/{statut}")
    public List<Vehicule> afficherParStatut(@PathVariable("statut") StatutVehicule statut) {
        return vehiculeService.afficherParStatut(statut);
    }

    @Operation(summary = "21. Véhicules DISPONIBLES triés par tarif croissant")
    @GetMapping("/afficherDisponiblesTriesParTarifAsc")
    public List<Vehicule> afficherDisponiblesTriesParTarifAsc() {
        return vehiculeService.afficherDisponiblesTriesParTarifAsc();
    }

    @Operation(summary = "22. Véhicules appartenant à une agence")
    @GetMapping("/afficherParAgence/{idAgence}")
    public List<Vehicule> afficherParAgence(@PathVariable("idAgence") Long idAgence) {
        return vehiculeService.afficherParAgence(idAgence);
    }

    @Operation(summary = "23. Véhicules appartenant à une agence d'une ville donnée")
    @GetMapping("/afficherParAgenceVille/{ville}")
    public List<Vehicule> afficherParAgenceVille(@PathVariable("ville") String ville) {
        return vehiculeService.afficherParAgenceVille(ville);
    }

    @Operation(summary = "24. Véhicules d'une agence dont le nom contient une valeur")
    @GetMapping("/afficherParAgenceNomContenant/{nom}")
    public List<Vehicule> afficherParAgenceNomContenant(@PathVariable("nom") String nom) {
        return vehiculeService.afficherParAgenceNomContenant(nom);
    }

    @Operation(summary = "25. Véhicules d'une agence et d'une marque données")
    @GetMapping("/afficherParAgenceEtMarque/{idAgence}/{marque}")
    public List<Vehicule> afficherParAgenceEtMarque(@PathVariable("idAgence") Long idAgence, @PathVariable("marque") String marque) {
        return vehiculeService.afficherParAgenceEtMarque(idAgence, marque);
    }

    @Operation(summary = "26. Véhicules sans agence")
    @GetMapping("/afficherVehiculesSansAgence")
    public List<Vehicule> afficherVehiculesSansAgence() {
        return vehiculeService.afficherVehiculesSansAgence();
    }

    @Operation(summary = "27. Véhicules affectés à une agence")
    @GetMapping("/afficherVehiculesAffectesAgence")
    public List<Vehicule> afficherVehiculesAffectesAgence() {
        return vehiculeService.afficherVehiculesAffectesAgence();
    }

    @Operation(summary = "28. Compter les véhicules d'une agence")
    @GetMapping("/compterParAgence/{idAgence}")
    public long compterParAgence(@PathVariable("idAgence") Long idAgence) {
        return vehiculeService.compterParAgence(idAgence);
    }

    @Operation(summary = "29. Vérifier si une agence possède des véhicules")
    @GetMapping("/verifierSiAgencePossedeVehicules/{idAgence}")
    public boolean verifierSiAgencePossedeVehicules(@PathVariable("idAgence") Long idAgence) {
        return vehiculeService.verifierSiAgencePossedeVehicules(idAgence);
    }
}