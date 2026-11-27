package tn.esprit.eyabendahmen4cce2.Services;

import org.springframework.beans.factory.annotation.Autowired;
import tn.esprit.eyabendahmen4cce2.Domain.Vehicule;
import tn.esprit.eyabendahmen4cce2.Repository.IAgenceRepository;
import tn.esprit.eyabendahmen4cce2.web.dto.VehiculeDTO;

import java.util.List;

public interface IVehiculeServices {
    Vehicule addVehicule(Vehicule vehicule);

    Vehicule getVehicule(Long id);

    Vehicule updateVehicule(Long id, Vehicule vehicule);

    void deleteVehicule(Long id);

    List<Vehicule> getAll();

    Vehicule assignToAgence(long idVehicule, long idAgence);

   // VehiculeDTO getVehiculeDTO(long idVehicule);

    Vehicule assignToEquipments(long idVehicule, long idEquipement);

    Vehicule unassignToEquipments(long idVehicule, long idEquipement);
    Vehicule unassignToAgence(long idVehicule, long idAgence);
    Vehicule addVehiculeandAssigneToAgence(Vehicule vehicule, Long idAgence);
   //signature
    //VehiculeDTO toDto(Vehicule vehicule);
    VehiculeDTO getVehiculeDTO(Long id);
}
