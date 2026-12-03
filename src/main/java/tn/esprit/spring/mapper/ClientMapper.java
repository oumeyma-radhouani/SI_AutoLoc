package tn.esprit.spring.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.spring.dto.ClientDTO;
import tn.esprit.spring.entity.Client;

import java.util.List;

// Méthode 1 : conversion manuelle — numPermis (sensible) n'est pas copié
@Component
public class ClientMapper {

    public ClientDTO toDto(Client c) {
        if (c == null) return null;
        return new ClientDTO(c.getIdClient(), c.getNom(), c.getPrenom(), c.getEmail(),
                c.getTelephone(), c.getDateInscription());
    }

    public List<ClientDTO> toDtoList(List<Client> clients) {
        return clients.stream().map(this::toDto).toList();
    }
}
