package tn.esprit.khchini_nadim_4iet3.Services;

import tn.esprit.khchini_nadim_4iet3.Domain.Vehicule;
import tn.esprit.khchini_nadim_4iet3.Web.DTO.VehiculeDTO;

import java.util.List;

public interface IVehiculeService {

    Vehicule createVehicule(Vehicule vehicule);
    Vehicule updateVehicule(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    void deleteVehicule(Long id);
    List<Vehicule> getVehicules();
    Vehicule assignVehiculeToAgence(Long vehiculeId, Long agenceId);
    Vehicule unassignVehiculeFromAgence(Long vehiculeId, Long agenceId);
    Vehicule assignVehiculeToEquipement(Long vehiculeId, Long equipementId);
    Vehicule unassignVehiculeFromEquipement(Long vehiculeId, Long equipementId);
    Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long agenceId);
    Vehicule addVehiculeWithEquipementAndAssignToAgence(Vehicule vehicule, Long equipementId);

    VehiculeDTO getVehiculeDTOById(Long id);
    //VehiculeDTO convertToDTO(Vehicule vehicule);

}
