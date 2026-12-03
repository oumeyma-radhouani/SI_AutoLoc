package tn.esprit.spring.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.Services.IVehiculeService;
import tn.esprit.spring.DTOs.VehiculeDTO;
import tn.esprit.spring.entity.StatutVehicule;
import tn.esprit.spring.entity.Vehicule;
import tn.esprit.spring.dtomapper.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
@Tag(name = "Gestion Vehicule")
public class VehiculeController {
    IVehiculeService vehiculeService;
    VehiculeMapper vehiculeMapper;

    // ---------- CRUD ----------

    @PostMapping("/addvehicule")
    public VehiculeDTO creer(@RequestBody Vehicule vehicule) {
        return vehiculeMapper.toDto(vehiculeService.creer(vehicule));
    }

    @GetMapping("/getvehicule/{id}")
    public VehiculeDTO obtenirParId(@PathVariable("id") Long id) {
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
    public void supprimer(@PathVariable("id") Long id) {
        vehiculeService.supprimer(id);
    }

    @PutMapping("/affecterVehiculeEq/{idv}/{ide}")
    public VehiculeDTO affecterVehiculeEquipement(@PathVariable("idv") Long idv, @PathVariable("ide") Long ide) {
        return vehiculeMapper.toDto(vehiculeService.affecterVehiculeEquipement(idv, ide));
    }

    @PutMapping("/affecterVehiculeAgence/{idv}/{idAgence}")
    public VehiculeDTO affecterVehiculeAgence(@PathVariable("idv") Long idv, @PathVariable("idAgence") Long idAgence) {
        return vehiculeMapper.toDto(vehiculeService.affecterVehiculeAgence(idv, idAgence));
    }

    // ---------- Devoir : 29 requêtes ----------

    @Operation(summary = "1. Rechercher les véhicules d'une marque")
    @GetMapping("/afficherParMarque/{marque}")
    public List<VehiculeDTO> afficherParMarque(@PathVariable("marque") String marque) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParMarque(marque));
    }

    @Operation(summary = "2. Véhicules dont la marque contient un mot")
    @GetMapping("/afficherParMarqueContenant/{mot}")
    public List<VehiculeDTO> afficherParMarqueContenant(@PathVariable("mot") String mot) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParMarqueContenant(mot));
    }

    @Operation(summary = "3. Véhicules dont la marque commence par une valeur")
    @GetMapping("/afficherParMarqueCommencantPar/{valeur}")
    public List<VehiculeDTO> afficherParMarqueCommencantPar(@PathVariable("valeur") String valeur) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParMarqueCommencantPar(valeur));
    }

    @Operation(summary = "4. Véhicules dont la marque se termine par une valeur")
    @GetMapping("/afficherParMarqueTerminantPar/{valeur}")
    public List<VehiculeDTO> afficherParMarqueTerminantPar(@PathVariable("valeur") String valeur) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParMarqueTerminantPar(valeur));
    }

    @Operation(summary = "5. Véhicules par marque sans tenir compte de la casse")
    @GetMapping("/afficherParMarqueIgnoreCase/{marque}")
    public List<VehiculeDTO> afficherParMarqueIgnoreCase(@PathVariable("marque") String marque) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParMarqueIgnoreCase(marque));
    }

    @Operation(summary = "6. Rechercher les véhicules par modèle")
    @GetMapping("/afficherParModele/{modele}")
    public List<VehiculeDTO> afficherParModele(@PathVariable("modele") String modele) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParModele(modele));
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
    public List<VehiculeDTO> afficherParTarifSuperieur(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParTarifSuperieur(tarif));
    }

    @Operation(summary = "10. Véhicules dont le tarif est inférieur à une valeur")
    @GetMapping("/afficherParTarifInferieur/{tarif}")
    public List<VehiculeDTO> afficherParTarifInferieur(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParTarifInferieur(tarif));
    }

    @Operation(summary = "11. Véhicules dont le tarif est supérieur ou égal à une valeur")
    @GetMapping("/afficherParTarifSuperieurOuEgal/{tarif}")
    public List<VehiculeDTO> afficherParTarifSuperieurOuEgal(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParTarifSuperieurOuEgal(tarif));
    }

    @Operation(summary = "12. Véhicules dont le tarif est compris entre deux valeurs")
    @GetMapping("/afficherParTarifEntre/{min}/{max}")
    public List<VehiculeDTO> afficherParTarifEntre(@PathVariable("min") BigDecimal min, @PathVariable("max") BigDecimal max) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParTarifEntre(min, max));
    }

    @Operation(summary = "13. Véhicules triés par tarif croissant")
    @GetMapping("/afficherTousTriesParTarifAsc")
    public List<VehiculeDTO> afficherTousTriesParTarifAsc() {
        return vehiculeMapper.toDtoList(vehiculeService.afficherTousTriesParTarifAsc());
    }

    @Operation(summary = "14. Véhicules triés par tarif décroissant")
    @GetMapping("/afficherTousTriesParTarifDesc")
    public List<VehiculeDTO> afficherTousTriesParTarifDesc() {
        return vehiculeMapper.toDtoList(vehiculeService.afficherTousTriesParTarifDesc());
    }

    @Operation(summary = "15. Véhicules d'une marque triés par tarif croissant")
    @GetMapping("/afficherParMarqueTriesParTarifAsc/{marque}")
    public List<VehiculeDTO> afficherParMarqueTriesParTarifAsc(@PathVariable("marque") String marque) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParMarqueTriesParTarifAsc(marque));
    }

    @Operation(summary = "16. Véhicules d'une marque dont le tarif dépasse une valeur")
    @GetMapping("/afficherParMarqueEtTarifSuperieur/{marque}/{tarif}")
    public List<VehiculeDTO> afficherParMarqueEtTarifSuperieur(@PathVariable("marque") String marque, @PathVariable("tarif") BigDecimal tarif) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParMarqueEtTarifSuperieur(marque, tarif));
    }

    @Operation(summary = "17. Véhicules d'une marque OU d'un modèle")
    @GetMapping("/afficherParMarqueOuModele/{marque}/{modele}")
    public List<VehiculeDTO> afficherParMarqueOuModele(@PathVariable("marque") String marque, @PathVariable("modele") String modele) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParMarqueOuModele(marque, modele));
    }

    @Operation(summary = "18. Véhicules dont la marque figure dans une liste")
    @GetMapping("/afficherParMarqueDans")
    public List<VehiculeDTO> afficherParMarqueDans(@RequestParam("marques") List<String> marques) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParMarqueDans(marques));
    }

    @Operation(summary = "19. Véhicules dont la marque ne figure pas dans une liste")
    @GetMapping("/afficherParMarquePasDans")
    public List<VehiculeDTO> afficherParMarquePasDans(@RequestParam("marques") List<String> marques) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParMarquePasDans(marques));
    }

    @Operation(summary = "20. Véhicules par le statut")
    @GetMapping("/afficherParStatut/{statut}")
    public List<VehiculeDTO> afficherParStatut(@PathVariable("statut") StatutVehicule statut) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParStatut(statut));
    }

    @Operation(summary = "21. Véhicules DISPONIBLES triés par tarif croissant")
    @GetMapping("/afficherDisponiblesTriesParTarifAsc")
    public List<VehiculeDTO> afficherDisponiblesTriesParTarifAsc() {
        return vehiculeMapper.toDtoList(vehiculeService.afficherDisponiblesTriesParTarifAsc());
    }

    @Operation(summary = "22. Véhicules appartenant à une agence")
    @GetMapping("/afficherParAgence/{idAgence}")
    public List<VehiculeDTO> afficherParAgence(@PathVariable("idAgence") Long idAgence) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParAgence(idAgence));
    }

    @Operation(summary = "23. Véhicules appartenant à une agence d'une ville donnée")
    @GetMapping("/afficherParAgenceVille/{ville}")
    public List<VehiculeDTO> afficherParAgenceVille(@PathVariable("ville") String ville) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParAgenceVille(ville));
    }

    @Operation(summary = "24. Véhicules d'une agence dont le nom contient une valeur")
    @GetMapping("/afficherParAgenceNomContenant/{nom}")
    public List<VehiculeDTO> afficherParAgenceNomContenant(@PathVariable("nom") String nom) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParAgenceNomContenant(nom));
    }

    @Operation(summary = "25. Véhicules d'une agence et d'une marque données")
    @GetMapping("/afficherParAgenceEtMarque/{idAgence}/{marque}")
    public List<VehiculeDTO> afficherParAgenceEtMarque(@PathVariable("idAgence") Long idAgence, @PathVariable("marque") String marque) {
        return vehiculeMapper.toDtoList(vehiculeService.afficherParAgenceEtMarque(idAgence, marque));
    }

    @Operation(summary = "26. Véhicules sans agence")
    @GetMapping("/afficherVehiculesSansAgence")
    public List<VehiculeDTO> afficherVehiculesSansAgence() {
        return vehiculeMapper.toDtoList(vehiculeService.afficherVehiculesSansAgence());
    }

    @Operation(summary = "27. Véhicules affectés à une agence")
    @GetMapping("/afficherVehiculesAffectesAgence")
    public List<VehiculeDTO> afficherVehiculesAffectesAgence() {
        return vehiculeMapper.toDtoList(vehiculeService.afficherVehiculesAffectesAgence());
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