package tn.esprit.khchini_nadim_4iet3.Services;

import tn.esprit.khchini_nadim_4iet3.Domain.Contrat;

import java.util.List;

public interface IContratService {

    Contrat createContrat(Contrat contrat);

    Contrat updateContrat(Contrat contrat);

    Contrat getContratById(Long id);

    void deleteContrat(Long id);

    List<Contrat> getContrats();

}
