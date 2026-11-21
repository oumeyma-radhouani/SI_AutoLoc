package tn.esprit.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.entity.StatutVehicule;
import tn.esprit.spring.entity.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // 1. Véhicules d'une marque
    List<Vehicule> findByMarque(String marque);

    // 2. Marque contient un mot
    List<Vehicule> findByMarqueContaining(String mot);

    // 3. Marque commence par une valeur
    List<Vehicule> findByMarqueStartingWith(String valeur);

    // 4. Marque se termine par une valeur
    List<Vehicule> findByMarqueEndingWith(String valeur);

    // 5. Marque sans tenir compte de la casse
    List<Vehicule> findByMarqueIgnoreCase(String marque);

    // 6. Par modèle
    List<Vehicule> findByModele(String modele);

    // 7. Existe avec une immatriculation donnée
    boolean existsByImmatriculation(String immatriculation);

    // 8. Compter les véhicules d'une marque
    long countByMarque(String marque);

    // 9. Tarif supérieur à une valeur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 10. Tarif inférieur à une valeur
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // 11. Tarif supérieur ou égal à une valeur
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // 12. Tarif compris entre deux valeurs
    List<Vehicule> findByTarifJournalierBetween(BigDecimal min, BigDecimal max);

    // 13. Triés par tarif croissant
    List<Vehicule> findAllByOrderByTarifJournalierAsc();

    // 14. Triés par tarif décroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // 15. D'une marque triés par tarif croissant
    List<Vehicule> findByMarqueOrderByTarifJournalierAsc(String marque);

    // 16. D'une marque dont le tarif dépasse une valeur
    List<Vehicule> findByMarqueAndTarifJournalierGreaterThan(String marque, BigDecimal tarif);

    // 17. D'une marque OU d'un modèle
    List<Vehicule> findByMarqueOrModele(String marque, String modele);

    // 18. Marque figure dans une liste
    List<Vehicule> findByMarqueIn(List<String> marques);

    // 19. Marque ne figure pas dans une liste
    List<Vehicule> findByMarqueNotIn(List<String> marques);

    // 20. Par statut
    List<Vehicule> findByStatut(StatutVehicule statut);

    // 21. DISPONIBLES triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // 22. Appartenant à une agence
    List<Vehicule> findByAgenceIdAgence(Long idAgence);

    // 23. Appartenant à une agence d'une ville donnée
    List<Vehicule> findByAgenceVille(String ville);

    // 24. D'une agence dont le nom contient une valeur
    List<Vehicule> findByAgenceNomContaining(String nom);

    // 25. D'une agence et d'une marque données
    List<Vehicule> findByAgenceIdAgenceAndMarque(Long idAgence, String marque);

    // 26. Sans agence
    List<Vehicule> findByAgenceIsNull();

    // 27. Affectés à une agence
    List<Vehicule> findByAgenceIsNotNull();

    // 28. Compter les véhicules d'une agence
    long countByAgenceIdAgence(Long idAgence);

    // 29. Vérifier si une agence possède des véhicules
    boolean existsByAgenceIdAgence(Long idAgence);
}