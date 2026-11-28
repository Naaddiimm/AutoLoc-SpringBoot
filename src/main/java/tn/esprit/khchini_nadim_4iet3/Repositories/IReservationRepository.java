package tn.esprit.khchini_nadim_4iet3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.khchini_nadim_4iet3.Domain.Reservation;


public interface IReservationRepository extends JpaRepository<Reservation,Long> {
}
