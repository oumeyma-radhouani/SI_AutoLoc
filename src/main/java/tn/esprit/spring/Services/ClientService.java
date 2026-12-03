package tn.esprit.spring.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.entity.CategorieVehicule;
import tn.esprit.spring.entity.Client;
import tn.esprit.spring.entity.Reservation;
import tn.esprit.spring.repository.ClientRepository;
import tn.esprit.spring.repository.ReservationRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ClientService implements  IClientService {
    private final ReservationRepository reservationRepository;
    ClientRepository clientRepository;

    @Override
    public Client creer(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client obtenirParId(Long id) {
        return clientRepository.findById(id).orElse(null);
    }

    @Override
    public List<Client> listerTous() {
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
    public Client ajouterReservation(Client c) {
        Client saved = clientRepository.save(c);
        if (c.getReservations() != null) {
            for (Reservation r : c.getReservations()) {
                r.setClient(saved);
                reservationRepository.save(r);
            }
        }
        return saved;
    }

    @Override
    public List<Client> afficherParNomPrenomEtCategorieVehicule(String n, String p, CategorieVehicule cv) {
        return clientRepository.findByNomAndPrenomAndReservationsVehiculeCategorie(n, p, cv);
    }
}



