package tn.esprit.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.spring.DTOs.EquipementDTO;
import tn.esprit.spring.entity.Equipement;

import java.util.List;

public interface EquipementRepository  extends JpaRepository<Equipement,Long> {

    // Méthode 3 : DTO construit directement en JPQL (sans jointure)
    @Query("SELECT new tn.esprit.spring.DTOs.EquipementDTO(e.idEquipement, e.libelle) FROM Equipement e")
    List<EquipementDTO> findAllDto();
}
