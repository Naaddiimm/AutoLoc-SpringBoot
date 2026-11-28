package tn.esprit.khchini_nadim_4iet3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.khchini_nadim_4iet3.Domain.Paiement;

public interface IPaiementRepository extends JpaRepository<Paiement,Long> {
}
