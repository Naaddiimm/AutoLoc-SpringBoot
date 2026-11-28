package tn.esprit.khchini_nadim_4iet3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.khchini_nadim_4iet3.Domain.Paiement;
import tn.esprit.khchini_nadim_4iet3.Services.IPaiementService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("paiements")
@Tag(name = "Paiement Management", description = "Endpoints for managing paiements")
public class PaiementRestController {

    private final IPaiementService paiementService;

    @Operation(summary = "Create a new paiement" )
    @PostMapping
    public void createPaiement(@RequestBody Paiement paiement) {
       paiementService.createPaiement(paiement);
    }

    @Operation(summary = "Get a paiement by its ID" )
    @GetMapping("/{id}")
    public Paiement getPaiementById(@PathVariable Long id) {
        return paiementService.getPaiementById(id);
    }

    @Operation(summary = "Get all paiements" )
    @GetMapping
    public List<Paiement> getPaiements() {
        return paiementService.getPaiements();
    }

    @Operation(summary = "Update an existing paiement" )
    @PutMapping
    public Paiement updatePaiement(@RequestBody Paiement paiement) {
        return paiementService.updatePaiement(paiement);
    }

    @Operation(summary = "Delete a paiement by its ID" )
    @DeleteMapping("/{id}")
    public void deletePaiementById(@PathVariable Long id) {
        paiementService.deletePaiement(id);
    }

}
