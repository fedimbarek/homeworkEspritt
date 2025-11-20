package tn.esprit.twin.projetspringclasse.controllers;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.twin.projetspringclasse.models.Client;
import tn.esprit.twin.projetspringclasse.services.ClientService;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class ClientController {

    @Autowired
    private ClientService clientService;

    // ✅ GET : récupérer tous les clients
    @GetMapping("/all")
    public List<Client> getAllClients() {
        return clientService.findAll();
    }

    // ✅ GET : récupérer un client par ID
    @GetMapping("/{id}")
    public Client getClientById(@PathVariable("id") Long id) {
        return clientService.FindparID(id);
    }

    // ✅ POST : ajouter un nouveau client
    @PostMapping("/add")
    public Client addClient(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    // ✅ POST : ajouter plusieurs clients
    @PostMapping("/addMany")
    public List<Client> addManyClients(@RequestBody List<Client> clients) {
        return clientService.addClient(clients);
    }

    // ✅ PUT : modifier un client
    @PutMapping("/update")
    public Client updateClient(@RequestBody Client client) {
        return clientService.updateClient(client);
    }

    // ✅ DELETE : supprimer un client par ID
    @DeleteMapping("/delete/{id}")
    public void deleteClientById(@PathVariable("id") Long id) {
        clientService.deleteClient(id);
    }
}