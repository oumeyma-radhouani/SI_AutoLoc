package tn.esprit.spring.Services;

import tn.esprit.spring.DTOs.ClientDTO;
import tn.esprit.spring.entity.CategorieVehicule;
import tn.esprit.spring.entity.Client;

import java.util.List;

public interface IClientService {
    Client creer (Client client);
    Client obtenirParId(Long id);
    List<Client> listerTous();

    List<Client> ListerTous();

    Client mettreAjour(Client client);
    void supprimer(Long id);

    Client ajouterReservation(Client C);
    List<Client>afficherParNomPrenomEtCategorieVehicule(String n, String p, CategorieVehicule cv);

    // DTO
    ClientDTO getClientDTO(Long id);
    List<ClientDTO> getClientsDTO();
}
