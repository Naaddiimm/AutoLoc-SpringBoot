package tn.esprit.khchini_nadim_4iet3.Services.Implements;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.khchini_nadim_4iet3.Domain.Agence;
import tn.esprit.khchini_nadim_4iet3.Repositories.IAgenceRepository;
import tn.esprit.khchini_nadim_4iet3.Services.IAgenceService;

import java.util.List;

@RequiredArgsConstructor
@Service
public class AgenceService implements IAgenceService {

    private final IAgenceRepository agenceRepository;

    @Override
    public Agence createAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence updateAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence getAgenceById(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    public List<Agence> getAgences() {
        return agenceRepository.findAll();
    }
}
