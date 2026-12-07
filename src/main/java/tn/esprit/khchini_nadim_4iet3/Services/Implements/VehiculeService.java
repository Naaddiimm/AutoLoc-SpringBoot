package tn.esprit.khchini_nadim_4iet3.Services.Implements;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.khchini_nadim_4iet3.Domain.Agence;
import tn.esprit.khchini_nadim_4iet3.Domain.CategorieVehicule;
import tn.esprit.khchini_nadim_4iet3.Domain.Equipement;
import tn.esprit.khchini_nadim_4iet3.Domain.Vehicule;
import tn.esprit.khchini_nadim_4iet3.Repositories.IAgenceRepository;
import tn.esprit.khchini_nadim_4iet3.Repositories.IEquipementRepository;
import tn.esprit.khchini_nadim_4iet3.Repositories.IVehiculeRepository;
import tn.esprit.khchini_nadim_4iet3.Services.IVehiculeService;
import tn.esprit.khchini_nadim_4iet3.Web.DTO.IVehiculeMapper;
import tn.esprit.khchini_nadim_4iet3.Web.DTO.VehiculeDTO;
import tn.esprit.khchini_nadim_4iet3.Web.DTO.VehiculeRequestDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@Service
public class VehiculeService implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final IVehiculeMapper vehiculeMapper;

    @Override
    public Vehicule createVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public VehiculeDTO create(VehiculeRequestDTO vehiculeRequestDTO) {
        Vehicule vehicule = vehiculeMapper.toEntity(vehiculeRequestDTO);
        Vehicule savedVehicule = vehiculeRepository.save(vehicule);
        return vehiculeMapper.toDto(savedVehicule);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    @Transactional
    public Vehicule assignVehiculeToAgence(Long vehiculeId, Long agenceId) {
        Vehicule vehicule = getVehiculeById(vehiculeId);
        Agence agence = agenceRepository.findById(agenceId).orElse(null);

        if (vehicule != null && agence != null) {
            vehicule.setAgence(agence);
            return vehiculeRepository.save(vehicule);
        }
        return null;
    }

    @Override
    @Transactional
    public Vehicule unassignVehiculeFromAgence(Long vehiculeId, Long agenceId) {
        Vehicule vehicule = getVehiculeById(vehiculeId);
        Agence agence = agenceRepository.findById(agenceId).orElse(null);

        if (vehicule != null && agence != null
                && vehicule.getAgence() != null
                && vehicule.getAgence().getIdAgence().equals(agenceId)) {
            vehicule.setAgence(null);
            return vehiculeRepository.save(vehicule);
        }
        return null;
    }

    @Override
    @Transactional
    public Vehicule assignVehiculeToEquipement(Long vehiculeId, Long equipementId) {
        Vehicule vehicule = getVehiculeById(vehiculeId);
        Equipement equipement = equipementRepository.findById(equipementId).orElse(null);

        if (vehicule != null && equipement != null) {
            vehicule.getEquipements().add(equipement);
            return vehiculeRepository.save(vehicule);
        }
        return null;
    }

    @Override
    @Transactional
    public Vehicule unassignVehiculeFromEquipement(Long vehiculeId, Long equipementId) {
        Vehicule vehicule = getVehiculeById(vehiculeId);
        Equipement equipement = equipementRepository.findById(equipementId).orElse(null);

        if (vehicule != null && equipement != null) {
            vehicule.getEquipements().remove(equipement);
            return vehiculeRepository.save(vehicule);
        }
        return null;
    }

    @Override
    @Transactional
    public Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long agenceId) {
        Agence agence = agenceRepository.findById(agenceId).orElseThrow(() -> new RuntimeException("Agence not found"));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule addVehiculeWithEquipementAndAssignToAgence(Vehicule vehicule, Long agenceId) {
        Agence agence = agenceRepository.findById(agenceId).orElseThrow(() -> new RuntimeException("Agence not found"));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeDTO getVehiculeDTOById(Long id) {
        Vehicule vehicule = vehiculeRepository.findById(id).orElseThrow(() -> new RuntimeException("Vehicule not found"));
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    public List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return vehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, min, max);
    }

    @Override
    public List<Vehicule> findByCategorieAndAgence_Nom(CategorieVehicule categorie, String nomAgence) {
        return vehiculeRepository.findByCategorieAndAgence_Nom(categorie, nomAgence);
    }

    @Override
    public List<Vehicule> findAvailableVehiculesBetweenDates(LocalDate dateDebut, LocalDate dateFin) {
        return vehiculeRepository.findAvailableVehiculesBetweenDates(dateDebut, dateFin);
    }

    @Override
    public List<Vehicule> findByEquipementLibelle(String libelle) {
        return vehiculeRepository.findByEquipementLibelle(libelle);
    }
}
