package tn.esprit.khchini_nadim_4iet3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.khchini_nadim_4iet3.Domain.Reservation;
import tn.esprit.khchini_nadim_4iet3.Services.IReservationService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("reservations")
@Tag(name = "Reservation Management", description = "Endpoints for managing reservations")

public class ReservationRestController {

    private final IReservationService reservationService;

    @Operation(summary = "Create a new reservation" )
    @PostMapping
    public void createReservation(@RequestBody Reservation reservation) {
       reservationService.createReservation(reservation);
    }

    @Operation(summary = "Get a reservation by its ID" )
    @GetMapping("/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    @Operation(summary = "Get all reservations" )
    @GetMapping
    public List<Reservation> getReservations() {
        return reservationService.getReservations();
    }

    @Operation(summary = "Update an existing reservation" )
    @PutMapping
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }

    @Operation(summary = "Delete a reservation by its ID" )
    @DeleteMapping("/{id}")
    public void deleteReservationById(@PathVariable Long id) {
        reservationService.deleteReservation(id);
    }

}
