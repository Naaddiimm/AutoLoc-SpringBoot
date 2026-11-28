package tn.esprit.khchini_nadim_4iet3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.khchini_nadim_4iet3.Domain.Employe;
import tn.esprit.khchini_nadim_4iet3.Services.IEmployeService;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("employes")
@Tag(name = "Employe Management", description = "Endpoints for managing employes")
public class EmployeRestController {

    private final IEmployeService employeService;

    @Operation(summary = "Create a new employe" )
    @PostMapping
    public void createEmploye(@RequestBody Employe employe) {
       employeService.createEmploye(employe);
    }

    @Operation(summary = "Get an employe by its ID" )
    @GetMapping("/{id}")
    public Employe getEmployeById(@PathVariable Long id) {
        return employeService.getEmployeById(id);
    }

    @Operation(summary = "Get all employes" )
    @GetMapping
    public List<Employe> getEmployes() {
        return employeService.getEmployes();
    }

    @Operation(summary = "Update an existing employe" )
    @PutMapping
    public Employe updateEmploye(@RequestBody Employe employe) {
        return employeService.updateEmploye(employe);
    }

    @Operation(summary = "Delete an employe by its ID" )
    @DeleteMapping("/{id}")
    public void deleteEmployeById(@PathVariable Long id) {
        employeService.deleteEmploye(id);
    }

}
