package tn.esprit.khchini_nadim_4iet3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.khchini_nadim_4iet3.Domain.CategorieVehicule;
import tn.esprit.khchini_nadim_4iet3.Domain.Vehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    List<Vehicule> findByCategorieAndAgence_Nom(CategorieVehicule categorie, String nomAgence);

    @Query("""
            SELECT v FROM Vehicule v
            WHERE v.statut = tn.esprit.khchini_nadim_4iet3.Domain.StatutVehicule.DISPONIBLE
            AND NOT EXISTS (
                SELECT r FROM Reservation r
                WHERE r.vehicule = v
                AND r.statut IN (
                    tn.esprit.khchini_nadim_4iet3.Domain.StatutReservation.EN_ATTENTE,
                    tn.esprit.khchini_nadim_4iet3.Domain.StatutReservation.CONFIRMEE
                )
                AND r.dateDebut <= :dateFin
                AND r.dateFin >= :dateDebut
            )
            """)
    List<Vehicule> findAvailableVehiculesBetweenDates(@Param("dateDebut") LocalDate dateDebut,
                                                      @Param("dateFin") LocalDate dateFin);

    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.equipements e WHERE LOWER(e.libelle) = LOWER(:libelle)")
    List<Vehicule> findByEquipementLibelle(@Param("libelle") String libelle);
}
