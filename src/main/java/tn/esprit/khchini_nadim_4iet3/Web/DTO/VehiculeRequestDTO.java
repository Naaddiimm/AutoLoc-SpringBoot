package tn.esprit.khchini_nadim_4iet3.Web.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.khchini_nadim_4iet3.Domain.CategorieVehicule;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VehiculeRequestDTO {

    @NotBlank(message = "l'immatriculation ne peut pas etre vide")
    @Size(min = 1, max = 9, message = "l'immatriculation doit contenir au plus 9 caractere")
    String immatriculation;
    String marque;
    String modele;
    CategorieVehicule categorie;
    BigDecimal tarifJournalier;
}
