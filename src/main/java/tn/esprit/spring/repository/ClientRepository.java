package tn.esprit.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.entity.CategorieVehicule;
import tn.esprit.spring.entity.Client;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {
    List<Client> findByNomAndPrenomAndReservationsVehiculeCategorie(String nom, String prenom, CategorieVehicule categorie);
}