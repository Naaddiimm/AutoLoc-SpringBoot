package tn.esprit.khchini_nadim_4iet3.Services;

import tn.esprit.khchini_nadim_4iet3.Domain.Agence;

import java.util.List;

public interface IAgenceService {

    Agence createAgence(Agence agence);

    Agence updateAgence(Agence agence);

    Agence getAgenceById(Long id);

    void deleteAgence(Long id);

    List<Agence> getAgences();

}
