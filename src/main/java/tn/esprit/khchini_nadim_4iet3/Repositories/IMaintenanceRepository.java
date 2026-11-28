package tn.esprit.khchini_nadim_4iet3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.khchini_nadim_4iet3.Domain.Maintenance;


public interface IMaintenanceRepository extends JpaRepository<Maintenance,Long> {
}
