package tn.esprit.khchini_nadim_4iet3.Services.Implements;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.khchini_nadim_4iet3.Domain.Maintenance;
import tn.esprit.khchini_nadim_4iet3.Repositories.IMaintenanceRepository;
import tn.esprit.khchini_nadim_4iet3.Services.IMaintenanceService;

import java.util.List;

@RequiredArgsConstructor
@Service
public class MaintenanceService implements IMaintenanceService {

    private final IMaintenanceRepository maintenanceRepository;

    @Override
    public Maintenance createMaintenance(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public Maintenance updateMaintenance(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public Maintenance getMaintenanceById(Long id) {
        return maintenanceRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteMaintenance(Long id) {
        maintenanceRepository.deleteById(id);
    }

    @Override
    public List<Maintenance> getMaintenances() {
        return maintenanceRepository.findAll();
    }
}
