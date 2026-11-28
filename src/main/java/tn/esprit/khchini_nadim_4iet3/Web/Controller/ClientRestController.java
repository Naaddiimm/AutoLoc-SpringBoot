package tn.esprit.khchini_nadim_4iet3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.khchini_nadim_4iet3.Domain.Client;
import tn.esprit.khchini_nadim_4iet3.Services.IClientService;

import java.util.List;



@RestController
@RequiredArgsConstructor
@RequestMapping("clients")
@Tag(name = "Client Management", description = "Endpoints for managing clients")
public class ClientRestController {

    private final IClientService clientService;

    @Operation(summary = "Create a new client" )
    @PostMapping
    public void createClient(@RequestBody Client client) {
       clientService.createClient(client);
    }

    @Operation(summary = "Get a client by its ID" )
    @GetMapping("/{id}")
    public Client getClientById(@PathVariable Long id) {
        return clientService.getClientById(id);
    }

    @Operation(summary = "Get all clients" )
    @GetMapping
    public List<Client> getClients() {
        return clientService.getClients();
    }

    @Operation(summary = "Update an existing client" )
    @PutMapping
    public Client updateClient(@RequestBody Client client) {
        return clientService.updateClient(client);
    }

    @Operation(summary = "Delete a client by its ID" )
    @DeleteMapping("/{id}")
    public void deleteClientById(@PathVariable Long id) {
        clientService.deleteClient(id);
    }



}
