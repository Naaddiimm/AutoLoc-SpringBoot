package tn.esprit.khchini_nadim_4iet3.Services.Implements;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.khchini_nadim_4iet3.Domain.Paiement;
import tn.esprit.khchini_nadim_4iet3.Repositories.IPaiementRepository;
import tn.esprit.khchini_nadim_4iet3.Services.IPaiementService;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PaiementService implements IPaiementService {

    private final IPaiementRepository paiementRepository;

    @Override
    public Paiement createPaiement(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public Paiement updatePaiement(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public Paiement getPaiementById(Long id) {
        return paiementRepository.findById(id).orElse(null);
    }

    @Override
    public void deletePaiement(Long id) {
        paiementRepository.deleteById(id);
    }

    @Override
    public List<Paiement> getPaiements() {
        return paiementRepository.findAll();
    }
}
