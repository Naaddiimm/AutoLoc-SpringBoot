package tn.esprit.khchini_nadim_4iet3.Services;

import tn.esprit.khchini_nadim_4iet3.Domain.Employe;

import java.util.List;

public interface IEmployeService {

    Employe createEmploye(Employe employe);

    Employe updateEmploye(Employe employe);

    Employe getEmployeById(Long id);

    void deleteEmploye(Long id);

    List<Employe> getEmployes();

}
