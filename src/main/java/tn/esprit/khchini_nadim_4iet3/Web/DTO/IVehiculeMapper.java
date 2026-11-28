package tn.esprit.khchini_nadim_4iet3.Web.DTO;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.khchini_nadim_4iet3.Domain.Vehicule;

@Mapper(componentModel = "spring")
public interface IVehiculeMapper {
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    @Mapping(source = "categorie", target = "categorie")
    @Mapping(source = "tarifJournalier", target = "tarifJournalier")
    @Mapping(source = "agence.nom", target = "nomAgence")
    VehiculeDTO convertToDTO(Vehicule vehicule);
}
