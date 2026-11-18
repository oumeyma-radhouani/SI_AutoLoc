package tn.esprit.spring.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.entity.Equipement;
import tn.esprit.spring.entity.Maintenance;
import tn.esprit.spring.entity.Vehicule;
import tn.esprit.spring.repository.EquipementRepository;
import tn.esprit.spring.repository.MaintenanceRepository;
import tn.esprit.spring.repository.VehiculeRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class VehiculeService implements IVehiculeService {
    VehiculeRepository vehiculeRepository;
    private EquipementRepository equipementRepository;
    private MaintenanceRepository maintenanceRepository;


    @Override
    public Vehicule creer(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule obtenirParId(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Vehicule> listerTous() {
        return  vehiculeRepository.findAll();
    }

    @Override
    public Vehicule mettreAjour(Vehicule vehicule) {
        return  vehiculeRepository.save(vehicule);
    }

    @Override
    public void supprimer(Long id) {
        vehiculeRepository.deleteById(id);

    }
    @Override
    public Vehicule affecterVehiculeEquipement(long idv, long ide) {
        //donnees
        Vehicule v = vehiculeRepository.findById(idv).orElse(null);

        Equipement e= equipementRepository.findById(ide).orElse(null);

        //affectation
        assert v != null;
        v.getEquipements().add(e);

        //sauvegarder
        return vehiculeRepository.save(v);

    }

    @Override
    public Vehicule affecterVehiculeMaintenance(long idv, long idm) {
        Vehicule v = vehiculeRepository.findById(idv).orElse(null);
        Maintenance maintenance = maintenanceRepository.findById(idm).orElse(null);
        assert v != null;
        v.getMaintenances().add(maintenance);

        return  vehiculeRepository.save(v) ;
    }


}
