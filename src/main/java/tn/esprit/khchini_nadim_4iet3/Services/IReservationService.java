package tn.esprit.khchini_nadim_4iet3.Services;

import tn.esprit.khchini_nadim_4iet3.Domain.Reservation;

import java.util.List;

public interface IReservationService {

    Reservation createReservation(Reservation reservation);

    Reservation updateReservation(Reservation reservation);

    Reservation getReservationById(Long id);

    void deleteReservation(Long id);

    List<Reservation> getReservations();

}
