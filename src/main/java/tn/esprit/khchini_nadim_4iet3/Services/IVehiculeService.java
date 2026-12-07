package tn.esprit.khchini_nadim_4iet3.Services;

import tn.esprit.khchini_nadim_4iet3.Domain.CategorieVehicule;
import tn.esprit.khchini_nadim_4iet3.Domain.Vehicule;
import tn.esprit.khchini_nadim_4iet3.Web.DTO.VehiculeDTO;
import tn.esprit.khchini_nadim_4iet3.Web.DTO.VehiculeRequestDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {

    Vehicule createVehicule(Vehicule vehicule);
    VehiculeDTO create(VehiculeRequestDTO vehiculeRequestDTO);
    Vehicule updateVehicule(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    void deleteVehicule(Long id);
    List<Vehicule> getVehicules();
    Vehicule assignVehiculeToAgence(Long vehiculeId, Long agenceId);
    Vehicule unassignVehiculeFromAgence(Long vehiculeId, Long agenceId);
    Vehicule assignVehiculeToEquipement(Long vehiculeId, Long equipementId);
    Vehicule unassignVehiculeFromEquipement(Long vehiculeId, Long equipementId);
    Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long agenceId);
    Vehicule addVehiculeWithEquipementAndAssignToAgence(Vehicule vehicule, Long agenceId);

    VehiculeDTO getVehiculeDTOById(Long id);

    List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    List<Vehicule> findByCategorieAndAgence_Nom(CategorieVehicule categorie, String nomAgence);

    List<Vehicule> findAvailableVehiculesBetweenDates(LocalDate dateDebut, LocalDate dateFin);
    List<Vehicule> findByEquipementLibelle(String libelle);

}
