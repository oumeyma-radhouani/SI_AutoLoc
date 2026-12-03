package tn.esprit.spring.dtomapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.spring.DTOs.MaintenanceDTO;
import tn.esprit.spring.entity.Maintenance;

import java.util.List;

// Méthode 2 : MapStruct — l'implémentation est générée à la compilation
@Mapper(componentModel = "spring")
public interface MaintenanceMapper {

    @Mapping(target = "immatriculationVehicule", source = "vehicule.immatriculation")
    MaintenanceDTO toDto(Maintenance maintenance);

    List<MaintenanceDTO> toDtoList(List<Maintenance> list);
}
