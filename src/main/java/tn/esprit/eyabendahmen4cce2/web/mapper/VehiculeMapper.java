package tn.esprit.eyabendahmen4cce2.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.eyabendahmen4cce2.Domain.Vehicule;
import tn.esprit.eyabendahmen4cce2.web.dto.VehiculeDTO;
@Mapper(componentModel = "spring")
public interface VehiculeMapper {
   @Mapping(source ="immatriculation",target ="immatriculation")
   @Mapping(source ="marque",target ="marque")
   @Mapping(source ="modele",target ="modele")
   @Mapping(source ="tarifJournalier",target ="tarifJournalier")
   @Mapping(source ="agence.nom",target ="nomAgence")
        VehiculeDTO toDto(Vehicule vehicule);

   @Mapping(target = "immatriculation", ignore = true)
   @Mapping(target = "marque",ignore = true)
   @Mapping(target = "modele", ignore = true)
   @Mapping(target = "tarifJournalier",source ="tarifJournalier")
   @Mapping(target ="agence.nom",ignore = true)
   Vehicule toEntity(VehiculeDTO dto);

}
