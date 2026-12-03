package tn.esprit.spring.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.spring.dto.AgenceDTO;
import tn.esprit.spring.entity.Agence;

import java.util.List;

// Méthode 1 : conversion manuelle (sans librairie externe)
@Component
public class AgenceMapper {

    public AgenceDTO toDto(Agence a) {
        if (a == null) return null;
        return new AgenceDTO(a.getIdAgence(), a.getNom(), a.getVille(), a.getAdresse(), a.getTelephone());
    }

    public List<AgenceDTO> toDtoList(List<Agence> agences) {
        return agences.stream().map(this::toDto).toList();
    }
}
