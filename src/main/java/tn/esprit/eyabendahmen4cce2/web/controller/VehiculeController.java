package tn.esprit.eyabendahmen4cce2.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.eyabendahmen4cce2.Domain.CategorieVehicule;
import tn.esprit.eyabendahmen4cce2.Domain.Vehicule;
import tn.esprit.eyabendahmen4cce2.Services.IVehiculeServices;
import tn.esprit.eyabendahmen4cce2.web.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.List;
@Tag(name =  "VehiculeEya", description="Gestion : vehicule")
@RestController
@RequiredArgsConstructor
@RequestMapping("vehicules")
public class VehiculeController {
    private final IVehiculeServices iVehiculeServices;
    @Operation(summary = "Liste : Vehicule")
    @PostMapping("add")
    Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return iVehiculeServices.addVehicule(vehicule);
    }

    @GetMapping("{id}")
    Vehicule getVehicule(@PathVariable Long id) {
        return iVehiculeServices.getVehicule(id);
    }

    @PutMapping("{id}")
    Vehicule modifierVehiculr(@PathVariable long id, @RequestBody Vehicule vehicule) {
        return iVehiculeServices.updateVehicule(id, vehicule);
    }

    @DeleteMapping("{id}")
    void supprimerVehicule(@PathVariable long id) {
        iVehiculeServices.deleteVehicule(id);
    }

    @GetMapping
    List<Vehicule> getAllVehicules() {
        return iVehiculeServices.getAll();
    }

    @PutMapping("assignToAgence/{idVehicule}/{idAgence}")
    Vehicule assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence){
        return iVehiculeServices.assignToAgence(idVehicule,idAgence);
    }
    @PutMapping("unassignToAgence/{idVehicule}/{idAgence}")
    Vehicule unassignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence){
        return iVehiculeServices.unassignToAgence(idVehicule,idAgence);
    }

    @PutMapping("assignToEquipments/{idVehicule}/{idEquipement}")
            Vehicule assignToEquipments(@PathVariable long idVehicule, @PathVariable long idEquipement)
    {

        return iVehiculeServices.assignToEquipments(idVehicule, idEquipement);
    }
    @PutMapping("unassignToEquipments/{idVehicule}/{idEquipement}")
    Vehicule unassignToEquipments(@PathVariable long idVehicule, @PathVariable long idEquipement)
    {

        return iVehiculeServices.unassignToEquipments(idVehicule, idEquipement);
    }
@PostMapping("/addVehiculeandAssigneToAgence/{idAgence}")
Vehicule addVehiculeandAssigneToAgence(@RequestBody Vehicule vehicule , @PathVariable Long idAgence)
{
    return iVehiculeServices.addVehiculeandAssigneToAgence(vehicule,idAgence);
}

@GetMapping("/getDto/{idVhicule}")
    VehiculeDTO getVehiculeDTO(@PathVariable Long idVhicule)
{
    return iVehiculeServices.getVehiculeDTO(idVhicule);
}
@GetMapping("/listervehiculesCategorie/{categorie}")
    List<Vehicule>listervehicule(@PathVariable CategorieVehicule categorie){
         return iVehiculeServices.affricherVehiculeByCategorie(categorie);
    }
    @GetMapping("/listervehiculesCategorieandtarif/{categorie}/{min}/{max}")
    List<Vehicule>listervehicule(@PathVariable CategorieVehicule categorie , BigDecimal min , BigDecimal max){
        return iVehiculeServices.afficherCategorieAndTarifJournalierBetween(categorie, min ,max);
    }

    @GetMapping("/vehicule/tarif/{email}")
    List<Vehicule> VehiculesReservationemail(@PathVariable String email) {
        return  iVehiculeServices.afficherlisteVehiculesReservation(email);
    }

}
