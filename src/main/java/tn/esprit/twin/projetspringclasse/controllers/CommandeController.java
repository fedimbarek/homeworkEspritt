package tn.esprit.twin.projetspringclasse.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.twin.projetspringclasse.models.Commande;
import tn.esprit.twin.projetspringclasse.services.ICommandeService;

import java.util.List;

@RestController
@RequestMapping("/commande")
public class CommandeController {

    @Autowired
    private ICommandeService service;

    @GetMapping("/all")
    public List<Commande> all() {
        return service.findAll();
    }

    @PostMapping("/add")
    public Commande add(@RequestBody Commande c) {
        return service.addCommande(c);
    }

    @PutMapping("/update")
    public Commande update(@RequestBody Commande c) {
        return service.updateCommande(c);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteCommande(id);
    }

    @GetMapping("/{id}")
    public Commande getId(@PathVariable Long id) {
        return service.findById(id);
    }
}
