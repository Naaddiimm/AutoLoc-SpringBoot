package tn.esprit.khchini_nadim_4iet3.Services;

import tn.esprit.khchini_nadim_4iet3.Domain.Paiement;

import java.util.List;

public interface IPaiementService {

    Paiement createPaiement(Paiement paiement);

    Paiement updatePaiement(Paiement paiement);

    Paiement getPaiementById(Long id);

    void deletePaiement(Long id);

    List<Paiement> getPaiements();

}
