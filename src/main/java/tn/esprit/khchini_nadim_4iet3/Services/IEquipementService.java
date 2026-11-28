package tn.esprit.khchini_nadim_4iet3.Services;

import tn.esprit.khchini_nadim_4iet3.Domain.Equipement;

import java.util.List;

public interface IEquipementService {

    Equipement createEquipement(Equipement equipement);

    Equipement updateEquipement(Equipement equipement);

    Equipement getEquipementById(Long id);

    void deleteEquipement(Long id);

    List<Equipement> getEquipements();

}
