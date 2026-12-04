package tn.esprit.eyabendahmen4cce2.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.eyabendahmen4cce2.Domain.Agence;
import tn.esprit.eyabendahmen4cce2.Domain.CategorieVehicule;
import tn.esprit.eyabendahmen4cce2.Domain.Equipement;
import tn.esprit.eyabendahmen4cce2.Domain.Vehicule;
import tn.esprit.eyabendahmen4cce2.Repository.IAgenceRepository;
import tn.esprit.eyabendahmen4cce2.Repository.IEquipementRepository;
import tn.esprit.eyabendahmen4cce2.Repository.IVehiculeRepository;
import tn.esprit.eyabendahmen4cce2.Services.IVehiculeServices;
import tn.esprit.eyabendahmen4cce2.web.dto.VehiculeDTO;
import tn.esprit.eyabendahmen4cce2.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServices implements IVehiculeServices {

    private final IVehiculeRepository iVehiculeRepository;
    private final IAgenceRepository iAgenceRepository;
    private final IEquipementRepository iEquipementRepository;
    private final VehiculeMapper vehiculeMapper;


    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehicule(Long id) {
        return iVehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("vehicle not found"));
    }

    @Override
    public Vehicule updateVehicule(Long id, Vehicule vehicule) {
        vehicule.setIdVehicule(id);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        iVehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAll() {
        return iVehiculeRepository.findAll();
    }

    @Override
    public Vehicule assignToAgence(long idVehicule, long idAgence) {
        Vehicule vehicule = getVehicule(idVehicule);
        Agence agence = iAgenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("agency not found"));
        // affectation
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }


    @Override
    public Vehicule unassignToAgence(long idVehicule, long idAgence) {
        Vehicule vehicule = getVehicule(idVehicule);
        Agence agence = iAgenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("agency not found"));
        // affectation
        vehicule.setAgence(null);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule addVehiculeandAssigneToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = iAgenceRepository.findById(idAgence).orElseThrow(()->new  EntityNotFoundException("ag not found"));
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public VehiculeDTO getVehiculeDTO(Long id) {
        Vehicule vehicule=iVehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("vehicleDto not found"));
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    public List<Vehicule> affricherVehiculeByCategorie(CategorieVehicule categorie) {
        return iVehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> afficherCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return iVehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, min, max);
    }

    @Override
    public List<Vehicule> afficherlisteVehiculesReservation(String email) {
        return iVehiculeRepository.listeVehiculesReservation(email);
    }





   /* @Override
    public VehiculeDTO toDto(Vehicule vehicule) {
        VehiculeDTO vehiculeDTO = new VehiculeDTO();
        vehiculeDTO.setImmatriculation(vehicule.getImmatriculation());
        vehiculeDTO.setMarque(vehicule.getMarque());
        vehiculeDTO.setModele(vehicule.getModele());
        vehiculeDTO.setTarif(vehicule.getTarifJournalier());
        if (vehicule.getAgence()!= null){
        vehiculeDTO.setNomAgence(vehicule.getAgence().getNom());}
        return vehiculeDTO;
    }*/


    @Override

    public Vehicule assignToEquipments(long idVehicule, long idEquipement) {
        Vehicule vehicule = getVehicule(idVehicule);
        Equipement equipement = iEquipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("equipment not found"));
        vehicule.getEquipements().add(equipement);
        return iVehiculeRepository.save(vehicule);
    }
    @Override
    public Vehicule unassignToEquipments(long idVehicule, long idEquipement) {
        Vehicule vehicule = getVehicule(idVehicule);
        Equipement equipement = iEquipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("equipment not found"));
        vehicule.getEquipements().remove(equipement);
        return iVehiculeRepository.save(vehicule);
    }
}