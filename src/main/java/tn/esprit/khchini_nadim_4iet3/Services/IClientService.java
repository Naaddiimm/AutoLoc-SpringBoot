package tn.esprit.khchini_nadim_4iet3.Services;

import tn.esprit.khchini_nadim_4iet3.Domain.Client;

import java.util.List;

public interface IClientService {

    Client createClient(Client client);

    Client updateClient(Client client);

    Client getClientById(Long id);

    void deleteClient(Long id);

    List<Client> getClients();

}
