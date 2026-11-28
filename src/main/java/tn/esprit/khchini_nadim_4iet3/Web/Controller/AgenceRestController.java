package tn.esprit.khchini_nadim_4iet3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.khchini_nadim_4iet3.Domain.Agence;
import tn.esprit.khchini_nadim_4iet3.Services.IAgenceService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("agences")

@Tag(name = "Agence Management", description = "Endpoints for managing agences")
public class AgenceRestController {

    private final IAgenceService agenceService;

    @Operation(summary = "Create a new agence" )
    @PostMapping
    public void createAgence(@RequestBody Agence agence) {
       agenceService.createAgence(agence);
    }

    @Operation(summary = "Get an agence by its ID" )
    @GetMapping("/{id}")
    public Agence getAgenceById(@PathVariable Long id) {
        return agenceService.getAgenceById(id);
    }

    @Operation(summary = "Get all agences" )
    @GetMapping
    public List<Agence> getAgences() {
        return agenceService.getAgences();
    }

    @Operation(summary = "Update an existing agence" )
    @PutMapping
    public Agence updateAgence(@RequestBody Agence agence) {
        return agenceService.updateAgence(agence);
    }

    @Operation(summary = "Delete an agence by its ID" )
    @DeleteMapping("/{id}")
    public void deleteAgenceById(@PathVariable Long id) {
        agenceService.deleteAgence(id);
    }

}
