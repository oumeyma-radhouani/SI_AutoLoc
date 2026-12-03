package tn.esprit.spring.dtomapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.spring.DTOs.VehiculeDTO;
import tn.esprit.spring.entity.Vehicule;

import java.util.List;

// Méthode 2 : MapStruct — l'implémentation est générée à la compilation
@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "nomAgence", source = "agence.nom")
    VehiculeDTO toDto(Vehicule vehicule);

    List<VehiculeDTO> toDtoList(List<Vehicule> list);
}
