package tn.esprit.khchini_nadim_4iet3.Web.DTO;

import lombok.Getter;
import lombok.Setter;
import tn.esprit.khchini_nadim_4iet3.Domain.CategorieVehicule;
import java.math.BigDecimal;

@Getter
@Setter
public class VehiculeDTO {

     Long id;
     String immatriculation;
     String marque;
     String modele;
     CategorieVehicule categorie;
     BigDecimal tarifJournalier;
     String nomAgence;
}
