package tn.esprit.spring.dtomapper;

import org.mapstruct.Mapper;
import tn.esprit.spring.DTOs.EquipementDTO;
import tn.esprit.spring.entity.Equipement;

import java.util.List;

// Méthode 2 : MapStruct — l'implémentation est générée à la compilation
@Mapper(componentModel = "spring")
public interface EquipementMapper {

    EquipementDTO toDto(Equipement equipement);

    List<EquipementDTO> toDtoList(List<Equipement> list);
}
