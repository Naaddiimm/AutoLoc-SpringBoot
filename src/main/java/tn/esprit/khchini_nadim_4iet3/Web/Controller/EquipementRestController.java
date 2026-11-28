package tn.esprit.khchini_nadim_4iet3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.khchini_nadim_4iet3.Domain.Equipement;
import tn.esprit.khchini_nadim_4iet3.Services.IEquipementService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("equipements")
@Tag(name = "Equipement Management", description = "Endpoints for managing equipements")
public class EquipementRestController {

    private final IEquipementService equipementService;

    @Operation(summary = "Create a new equipement" )
    @PostMapping
    public void createEquipement(@RequestBody Equipement equipement) {
       equipementService.createEquipement(equipement);
    }

    @Operation(summary = "Get an equipement by its ID" )
    @GetMapping("/{id}")
    public Equipement getEquipementById(@PathVariable Long id) {
        return equipementService.getEquipementById(id);
    }

    @Operation(summary = "Get all equipements" )
    @GetMapping
    public List<Equipement> getEquipements() {
        return equipementService.getEquipements();
    }

    @Operation(summary = "Update an existing equipement" )
    @PutMapping
    public Equipement updateEquipement(@RequestBody Equipement equipement) {
        return equipementService.updateEquipement(equipement);
    }

    @Operation(summary = "Delete an equipement by its ID" )
    @DeleteMapping("/{id}")
    public void deleteEquipementById(@PathVariable Long id) {
        equipementService.deleteEquipement(id);
    }

}
