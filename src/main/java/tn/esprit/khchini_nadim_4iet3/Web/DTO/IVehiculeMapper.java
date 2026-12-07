package tn.esprit.khchini_nadim_4iet3.Web.DTO;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.khchini_nadim_4iet3.Domain.Vehicule;

@Mapper(componentModel = "spring")
public interface IVehiculeMapper {

    @Mapping(source = "idVehicule", target = "id")
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    @Mapping(source = "categorie", target = "categorie")
    @Mapping(source = "tarifJournalier", target = "tarifJournalier")
    @Mapping(source = "agence.nom", target = "nomAgence")
    VehiculeDTO toDto(Vehicule vehicule);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    @Mapping(source = "categorie", target = "categorie")
    @Mapping(source = "tarifJournalier", target = "tarifJournalier")
    @Mapping(target = "statut", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO dto);
}
