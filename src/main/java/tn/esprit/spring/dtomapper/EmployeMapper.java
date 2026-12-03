package tn.esprit.spring.dtomapper;

import org.springframework.stereotype.Component;
import tn.esprit.spring.DTOs.EmployeDTO;
import tn.esprit.spring.entity.Employe;

import java.util.List;

// Méthode 1 : conversion manuelle
@Component
public class EmployeMapper {

    public EmployeDTO toDto(Employe e) {
        if (e == null) return null;
        String nomAgence = e.getAgence() != null ? e.getAgence().getNom() : null;
        return new EmployeDTO(e.getIdEmploye(), e.getNom(), e.getPrenom(), e.getRole(), nomAgence);
    }

    public List<EmployeDTO> toDtoList(List<Employe> employes) {
        return employes.stream().map(this::toDto).toList();
    }
}
