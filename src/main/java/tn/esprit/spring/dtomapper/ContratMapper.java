package tn.esprit.spring.dtomapper;

import org.mapstruct.Mapper;
import tn.esprit.spring.DTOs.ContratDTO;
import tn.esprit.spring.entity.Contrat;

import java.util.List;

// Méthode 2 : MapStruct — l'implémentation est générée à la compilation
@Mapper(componentModel = "spring")
public interface ContratMapper {

    ContratDTO toDto(Contrat contrat);

    List<ContratDTO> toDtoList(List<Contrat> list);
}
