package tn.esprit.khchini_nadim_4iet3.Services;

import tn.esprit.khchini_nadim_4iet3.Domain.Maintenance;

import java.util.List;

public interface IMaintenanceService {

    Maintenance createMaintenance(Maintenance maintenance);

    Maintenance updateMaintenance(Maintenance maintenance);

    Maintenance getMaintenanceById(Long id);

    void deleteMaintenance(Long id);

    List<Maintenance> getMaintenances();

}
