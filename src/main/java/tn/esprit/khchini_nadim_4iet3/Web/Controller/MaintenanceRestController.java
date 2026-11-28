package tn.esprit.khchini_nadim_4iet3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.khchini_nadim_4iet3.Domain.Maintenance;
import tn.esprit.khchini_nadim_4iet3.Services.IMaintenanceService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("maintenances")
@Tag(name = "Maintenance Management", description = "Endpoints for managing maintenances")
public class MaintenanceRestController {

    private final IMaintenanceService maintenanceService;

    @Operation(summary = "Create a new maintenance" )
    @PostMapping
    public void createMaintenance(@RequestBody Maintenance maintenance) {
       maintenanceService.createMaintenance(maintenance);
    }

    @Operation(summary = "Get a maintenance by its ID" )
    @GetMapping("/{id}")
    public Maintenance getMaintenanceById(@PathVariable Long id) {
        return maintenanceService.getMaintenanceById(id);
    }

    @Operation(summary = "Get all maintenances" )
    @GetMapping
    public List<Maintenance> getMaintenances() {
        return maintenanceService.getMaintenances();
    }

    @Operation(summary = "Update an existing maintenance" )
    @PutMapping
    public Maintenance updateMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.updateMaintenance(maintenance);
    }

    @Operation(summary = "Delete a maintenance by its ID" )
    @DeleteMapping("/{id}")
    public void deleteMaintenanceById(@PathVariable Long id) {
        maintenanceService.deleteMaintenance(id);
    }

}
