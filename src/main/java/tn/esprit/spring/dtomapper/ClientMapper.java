package tn.esprit.spring.dtomapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.spring.DTOs.ClientDTO;
import tn.esprit.spring.entity.Client;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(target = "dateInscription", source = "dateInscription",
            dateFormat = "dd/MM/yyyy") // Formatage automatique !
    ClientDTO toDto(Client client);

    List<ClientDTO> toDtos(List<Client> clients);
}
