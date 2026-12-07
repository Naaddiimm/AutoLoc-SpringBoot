package tn.esprit.khchini_nadim_4iet3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.khchini_nadim_4iet3.Domain.CategorieVehicule;
import tn.esprit.khchini_nadim_4iet3.Domain.Vehicule;
import tn.esprit.khchini_nadim_4iet3.Services.IVehiculeService;
import tn.esprit.khchini_nadim_4iet3.Web.DTO.VehiculeDTO;
import tn.esprit.khchini_nadim_4iet3.Web.DTO.VehiculeRequestDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;


@Tag(name = "Vehicule Management", description = "Endpoints for managing vehicules")
@RestController
@RequiredArgsConstructor
@RequestMapping("vehicules")
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Create a new vehicule")
    @PostMapping
    public void createVehicule(@RequestBody Vehicule vehicule) {
        vehiculeService.createVehicule(vehicule);
    }

    @Operation(summary = "Create a new vehicule via RequestDTO")
    @PostMapping("/dto")
    public VehiculeDTO create(@Valid @RequestBody VehiculeRequestDTO vehiculeRequestDTO) {
        return vehiculeService.create(vehiculeRequestDTO);
    }

    @Operation(summary = "Get a vehicule by its ID")
    @GetMapping("/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @Operation(summary = "Get all vehicules")
    @GetMapping
    public List<Vehicule> getVehicules() {
        return vehiculeService.getVehicules();
    }

    @Operation(summary = "Update an existing vehicule")
    @PutMapping
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @Operation(summary = "Delete a vehicule by its ID")
    @DeleteMapping("/{id}")
    public void deleteVehiculeById(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @Operation(summary = "Assign a vehicule to an agence")
    @PutMapping("/{vehiculeId}/assignAgence/{agenceId}")
    public Vehicule assignVehiculeToAgence(@PathVariable Long vehiculeId, @PathVariable Long agenceId) {
        return vehiculeService.assignVehiculeToAgence(vehiculeId, agenceId);
    }

    @Operation(summary = "Unassign a vehicule from an agence")
    @PutMapping("/{vehiculeId}/unassignAgence/{agenceId}")
    public Vehicule unassignVehiculeFromAgence(@PathVariable Long vehiculeId, @PathVariable Long agenceId) {
        return vehiculeService.unassignVehiculeFromAgence(vehiculeId, agenceId);
    }

    @Operation(summary = "Assign a vehicule to an equipement")
    @PutMapping("/{vehiculeId}/assignEquipement/{equipementId}")
    public Vehicule assignVehiculeToEquipement(@PathVariable Long vehiculeId, @PathVariable Long equipementId) {
        return vehiculeService.assignVehiculeToEquipement(vehiculeId, equipementId);
    }

    @Operation(summary = "Unassign a vehicule from an equipement")
    @PutMapping("/{vehiculeId}/unassignEquipement/{equipementId}")
    public Vehicule unassignVehiculeFromEquipement(@PathVariable Long vehiculeId, @PathVariable Long equipementId) {
        return vehiculeService.unassignVehiculeFromEquipement(vehiculeId, equipementId);
    }

    @Operation(summary = "Add a new vehicule and assign it to an agence")
    @PostMapping("/addAndAssignToAgence/{agenceId}")
    public Vehicule addVehiculeAndAssignToAgence(@RequestBody Vehicule vehicule, @PathVariable Long agenceId) {
        return vehiculeService.addVehiculeAndAssignToAgence(vehicule, agenceId);
    }

    @Operation(summary = "Add a new vehicule with an equipement and assign it to an agence")
    @PostMapping("/addWithEquipementAndAssignToAgence/{agenceId}")
    public Vehicule addVehiculeWithEquipementAndAssignToAgence(@RequestBody Vehicule vehicule, @PathVariable Long agenceId) {
        return vehiculeService.addVehiculeWithEquipementAndAssignToAgence(vehicule, agenceId);
    }

    @Operation(summary = "Get a vehicule DTO by its ID")
    @GetMapping("/dto/{id}")
    public VehiculeDTO getVehiculeDtoById(@PathVariable Long id) {
        return vehiculeService.getVehiculeDTOById(id);
    }

    @Operation(summary = "Get vehicules by categorie")
    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> getVehiculesByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.getVehiculesByCategorie(categorie);
    }

    @Operation(summary = "Get vehicules by categorie and agence name")
    @GetMapping("/categorie/{categorie}/{nomAgence}")
    public List<Vehicule> findByCategorieAndAgence_Nom(@PathVariable CategorieVehicule categorie,
                                                       @PathVariable String nomAgence) {
        return vehiculeService.findByCategorieAndAgence_Nom(categorie, nomAgence);
    }

    @Operation(summary = "Get vehicules by categorie and tarifJournalier between min and max")
    @GetMapping("/categorie/{categorie}/{min}/{max}")
    public List<Vehicule> findByCategorieAndTarifJournalierBetween(@PathVariable CategorieVehicule categorie,
                                                                   @PathVariable BigDecimal min,
                                                                   @PathVariable BigDecimal max) {
        return vehiculeService.findByCategorieAndTarifJournalierBetween(categorie, min, max);
    }

    @Operation(summary = "Get available vehicules between two dates (JPQL)")
    @GetMapping("/disponibles/{dateDebut}/{dateFin}")
    public List<Vehicule> findAvailableVehiculesBetweenDates(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return vehiculeService.findAvailableVehiculesBetweenDates(dateDebut, dateFin);
    }

    @Operation(summary = "Get vehicules by equipement libelle (JPQL)")
    @GetMapping("/equipement/{libelle}")
    public List<Vehicule> findByEquipementLibelle(@PathVariable String libelle) {
        return vehiculeService.findByEquipementLibelle(libelle);
    }
}
