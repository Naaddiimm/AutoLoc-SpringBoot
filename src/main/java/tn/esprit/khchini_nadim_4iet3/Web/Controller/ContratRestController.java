package tn.esprit.khchini_nadim_4iet3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.khchini_nadim_4iet3.Domain.Contrat;
import tn.esprit.khchini_nadim_4iet3.Services.IContratService;

import java.util.List;



@RestController
@RequiredArgsConstructor
@RequestMapping("contrats")
@Tag(name = "Contrat Management", description = "Endpoints for managing contrats")
public class ContratRestController {

    private final IContratService contratService;

    @Operation(summary = "Create a new contrat" )
    @PostMapping
    public void createContrat(@RequestBody Contrat contrat) {
       contratService.createContrat(contrat);
    }

    @Operation(summary = "Get a contrat by its ID" )
    @GetMapping("/{id}")
    public Contrat getContratById(@PathVariable Long id) {
        return contratService.getContratById(id);
    }

    @Operation(summary = "Get all contrats" )
    @GetMapping
    public List<Contrat> getContrats() {
        return contratService.getContrats();
    }

    @Operation(summary = "Update an existing contrat" )
    @PutMapping
    public Contrat updateContrat(@RequestBody Contrat contrat) {
        return contratService.updateContrat(contrat);
    }

    @Operation(summary = "Delete a contrat by its ID" )
    @DeleteMapping("/{id}")
    public void deleteContratById(@PathVariable Long id) {
        contratService.deleteContrat(id);
    }



}
