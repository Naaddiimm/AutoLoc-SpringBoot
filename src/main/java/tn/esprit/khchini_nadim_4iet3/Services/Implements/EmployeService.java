package tn.esprit.khchini_nadim_4iet3.Services.Implements;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.khchini_nadim_4iet3.Domain.Employe;
import tn.esprit.khchini_nadim_4iet3.Repositories.IEmployeRepository;
import tn.esprit.khchini_nadim_4iet3.Services.IEmployeService;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EmployeService implements IEmployeService {

    private final IEmployeRepository employeRepository;

    @Override
    public Employe createEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public Employe updateEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public Employe getEmployeById(Long id) {
        return employeRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteEmploye(Long id) {
        employeRepository.deleteById(id);
    }

    @Override
    public List<Employe> getEmployes() {
        return employeRepository.findAll();
    }
}
