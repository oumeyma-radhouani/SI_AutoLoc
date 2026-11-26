package tn.esprit.spring.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.DTOs.ClientDTO;
import tn.esprit.spring.dtomapper.ClientMapper;
import tn.esprit.spring.entity.CategorieVehicule;
import tn.esprit.spring.entity.Client;
import tn.esprit.spring.entity.Reservation;
import tn.esprit.spring.repository.ClientRepository;
import tn.esprit.spring.repository.ReservationRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ClientService implements IClientService {
    private final ReservationRepository reservationRepository;
    ClientRepository clientRepository;
    ClientMapper clientMapper;

    @Override
    public Client creer(Client client) {
        return clientRepository.save(client) ;

    }

    @Override
    public Client obtenirParId(Long id) {
        return clientRepository.findById(id).orElse(null);

    }

    @Override
    public List<Client> listerTous() {
        return List.of();
    }

    @Override
    public List<Client> ListerTous() {
        return clientRepository.findAll();
    }

    @Override
    public Client mettreAjour(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public void supprimer(Long id) {
        clientRepository.deleteById(id);

    }

    @Override
    public Client ajouterReservation(Client client) {

        clientRepository.save(client);
        for (Reservation resa : client.getReservations()) {

            resa.setClient(client);
            reservationRepository.save(resa);
        }
        return client;

    }

    @Override
    public List<Client> afficherParNomPrenomEtCategorieVehicule(String n, String p, CategorieVehicule cv) {
        return clientRepository.findByNomAndPrenomAndReservationsVehiculeCategorie(n, p, cv);
    }

    // MapStruct

    @Override
    public ClientDTO getClientDTO(Long id) {
        Client client = clientRepository.findById(id).orElse(null);
        return clientMapper.toDto(client);
    }

    @Override
    public List<ClientDTO> getClientsDTO() {
        return clientMapper.toDtos(clientRepository.findAll());
    }
}



