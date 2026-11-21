package tn.esprit.spring.Services;

import tn.esprit.spring.entity.StatutVehicule;
import tn.esprit.spring.entity.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule creer(Vehicule vehicule);
    Vehicule obtenirParId(Long id);
    List<Vehicule> listerTous();
    Vehicule mettreAjour(Vehicule vehicule);
    void supprimer(Long id);

    Vehicule affecterVehiculeEquipement(long idv, long ide);
    Vehicule affecterVehiculeMaintenance(long idv, long idm);
    Vehicule affecterVehiculeAgence(long idv, long idAgence);

    List<Vehicule> afficherParMarque(String marque);                                   // 1
    List<Vehicule> afficherParMarqueContenant(String mot);                             // 2
    List<Vehicule> afficherParMarqueCommencantPar(String valeur);                      // 3
    List<Vehicule> afficherParMarqueTerminantPar(String valeur);                       // 4
    List<Vehicule> afficherParMarqueIgnoreCase(String marque);                         // 5
    List<Vehicule> afficherParModele(String modele);                                   // 6
    boolean verifierExistenceParImmatriculation(String immatriculation);               // 7
    long compterParMarque(String marque);                                              // 8
    List<Vehicule> afficherParTarifSuperieur(BigDecimal tarif);                        // 9
    List<Vehicule> afficherParTarifInferieur(BigDecimal tarif);                        // 10
    List<Vehicule> afficherParTarifSuperieurOuEgal(BigDecimal tarif);                  // 11
    List<Vehicule> afficherParTarifEntre(BigDecimal min, BigDecimal max);              // 12
    List<Vehicule> afficherTousTriesParTarifAsc();                                     // 13
    List<Vehicule> afficherTousTriesParTarifDesc();                                    // 14
    List<Vehicule> afficherParMarqueTriesParTarifAsc(String marque);                   // 15
    List<Vehicule> afficherParMarqueEtTarifSuperieur(String marque, BigDecimal tarif); // 16
    List<Vehicule> afficherParMarqueOuModele(String marque, String modele);            // 17
    List<Vehicule> afficherParMarqueDans(List<String> marques);                        // 18
    List<Vehicule> afficherParMarquePasDans(List<String> marques);                     // 19
    List<Vehicule> afficherParStatut(StatutVehicule statut);                           // 20
    List<Vehicule> afficherDisponiblesTriesParTarifAsc();                              // 21
    List<Vehicule> afficherParAgence(Long idAgence);                                   // 22
    List<Vehicule> afficherParAgenceVille(String ville);                               // 23
    List<Vehicule> afficherParAgenceNomContenant(String nom);                          // 24
    List<Vehicule> afficherParAgenceEtMarque(Long idAgence, String marque);            // 25
    List<Vehicule> afficherVehiculesSansAgence();                                      // 26
    List<Vehicule> afficherVehiculesAffectesAgence();                                  // 27
    long compterParAgence(Long idAgence);                                              // 28
    boolean verifierSiAgencePossedeVehicules(Long idAgence);                           // 29
}