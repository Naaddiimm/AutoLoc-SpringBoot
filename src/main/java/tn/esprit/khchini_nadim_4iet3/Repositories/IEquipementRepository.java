package tn.esprit.khchini_nadim_4iet3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.khchini_nadim_4iet3.Domain.Equipement;

public interface IEquipementRepository extends JpaRepository<Equipement,Long> {
}
