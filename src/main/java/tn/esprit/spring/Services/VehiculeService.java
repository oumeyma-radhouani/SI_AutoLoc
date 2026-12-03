package tn.esprit.spring.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.entity.Agence;
import tn.esprit.spring.entity.Equipement;
import tn.esprit.spring.entity.Maintenance;
import tn.esprit.spring.entity.StatutVehicule;
import tn.esprit.spring.entity.Vehicule;
import tn.esprit.spring.repository.AgenceRepository;
import tn.esprit.spring.repository.EquipementRepository;
import tn.esprit.spring.repository.MaintenanceRepository;
import tn.esprit.spring.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@AllArgsConstructor
public class VehiculeService implements IVehiculeService {
    VehiculeRepository vehiculeRepository;
    private EquipementRepository equipementRepository;
    private MaintenanceRepository maintenanceRepository;
    private AgenceRepository agenceRepository;

    @Override
    public Vehicule creer(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule obtenirParId(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Vehicule> listerTous() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule mettreAjour(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void supprimer(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule affecterVehiculeEquipement(long idv, long ide) {
        Vehicule v = vehiculeRepository.findById(idv).orElse(null);
        Equipement e = equipementRepository.findById(ide).orElse(null);
        assert v != null;
        v.getEquipements().add(e);
        return vehiculeRepository.save(v);
    }

    @Override
    public Vehicule affecterVehiculeMaintenance(long idv, long idm) {
        Vehicule v = vehiculeRepository.findById(idv).orElse(null);
        Maintenance maintenance = maintenanceRepository.findById(idm).orElse(null);
        assert v != null;
        v.getMaintenances().add(maintenance);
        return vehiculeRepository.save(v);
    }

    // Needed for queries 22-29: "agence" is @JsonIgnore on Vehicule,
    // so a vehicle can only be linked to an agence through this method.
    @Override
    public Vehicule affecterVehiculeAgence(long idv, long idAgence) {
        Vehicule v = vehiculeRepository.findById(idv).orElse(null);
        Agence a = agenceRepository.findById(idAgence).orElse(null);
        assert v != null;
        v.setAgence(a);
        return vehiculeRepository.save(v);
    }

    @Override
    public List<Vehicule> afficherParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    @Override
    public List<Vehicule> afficherParMarqueContenant(String mot) {
        return vehiculeRepository.findByMarqueContaining(mot);
    }

    @Override
    public List<Vehicule> afficherParMarqueCommencantPar(String valeur) {
        return vehiculeRepository.findByMarqueStartingWith(valeur);
    }

    @Override
    public List<Vehicule> afficherParMarqueTerminantPar(String valeur) {
        return vehiculeRepository.findByMarqueEndingWith(valeur);
    }

    @Override
    public List<Vehicule> afficherParMarqueIgnoreCase(String marque) {
        return vehiculeRepository.findByMarqueIgnoreCase(marque);
    }

    @Override
    public List<Vehicule> afficherParModele(String modele) {
        return vehiculeRepository.findByModele(modele);
    }

    @Override
    public boolean verifierExistenceParImmatriculation(String immatriculation) {
        return vehiculeRepository.existsByImmatriculation(immatriculation);
    }

    @Override
    public long compterParMarque(String marque) {
        return vehiculeRepository.countByMarque(marque);
    }

    @Override
    public List<Vehicule> afficherParTarifSuperieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<Vehicule> afficherParTarifInferieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    @Override
    public List<Vehicule> afficherParTarifSuperieurOuEgal(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    @Override
    public List<Vehicule> afficherParTarifEntre(BigDecimal min, BigDecimal max) {
        return vehiculeRepository.findByTarifJournalierBetween(min, max);
    }

    @Override
    public List<Vehicule> afficherTousTriesParTarifAsc() {
        return vehiculeRepository.findAllByOrderByTarifJournalierAsc();
    }

    @Override
    public List<Vehicule> afficherTousTriesParTarifDesc() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    @Override
    public List<Vehicule> afficherParMarqueTriesParTarifAsc(String marque) {
        return vehiculeRepository.findByMarqueOrderByTarifJournalierAsc(marque);
    }

    @Override
    public List<Vehicule> afficherParMarqueEtTarifSuperieur(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierGreaterThan(marque, tarif);
    }

    @Override
    public List<Vehicule> afficherParMarqueOuModele(String marque, String modele) {
        return vehiculeRepository.findByMarqueOrModele(marque, modele);
    }

    @Override
    public List<Vehicule> afficherParMarqueDans(List<String> marques) {
        return vehiculeRepository.findByMarqueIn(marques);
    }

    @Override
    public List<Vehicule> afficherParMarquePasDans(List<String> marques) {
        return vehiculeRepository.findByMarqueNotIn(marques);
    }

    @Override
    public List<Vehicule> afficherParStatut(StatutVehicule statut) {
        return vehiculeRepository.findByStatut(statut);
    }

    @Override
    public List<Vehicule> afficherDisponiblesTriesParTarifAsc() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> afficherParAgence(Long idAgence) {
        return vehiculeRepository.findByAgenceIdAgence(idAgence);
    }

    @Override
    public List<Vehicule> afficherParAgenceVille(String ville) {
        return vehiculeRepository.findByAgenceVille(ville);
    }

    @Override
    public List<Vehicule> afficherParAgenceNomContenant(String nom) {
        return vehiculeRepository.findByAgenceNomContaining(nom);
    }

    @Override
    public List<Vehicule> afficherParAgenceEtMarque(Long idAgence, String marque) {
        return vehiculeRepository.findByAgenceIdAgenceAndMarque(idAgence, marque);
    }

    @Override
    public List<Vehicule> afficherVehiculesSansAgence() {
        return vehiculeRepository.findByAgenceIsNull();
    }

    @Override
    public List<Vehicule> afficherVehiculesAffectesAgence() {
        return vehiculeRepository.findByAgenceIsNotNull();
    }

    @Override
    public long compterParAgence(Long idAgence) {
        return vehiculeRepository.countByAgenceIdAgence(idAgence);
    }

    @Override
    public boolean verifierSiAgencePossedeVehicules(Long idAgence) {
        return vehiculeRepository.existsByAgenceIdAgence(idAgence);
    }
}