package tn.esprit.khchini_nadim_4iet3.Services.Implements;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.khchini_nadim_4iet3.Domain.Client;
import tn.esprit.khchini_nadim_4iet3.Repositories.IClientRepository;
import tn.esprit.khchini_nadim_4iet3.Services.IClientService;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ClientService implements IClientService {

    private final IClientRepository clientRepository;

    @Override
    public Client createClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client updateClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client getClientById(Long id) {
        return clientRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public List<Client> getClients() {
        return clientRepository.findAll();
    }
}
