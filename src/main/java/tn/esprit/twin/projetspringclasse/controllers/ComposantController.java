package tn.esprit.twin.projetspringclasse.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Import tes modèles
import tn.esprit.twin.projetspringclasse.models.*;

// Import tes services
import tn.esprit.twin.projetspringclasse.services.*;

@RestController
@RequestMapping("/composant")
public class ComposantController {

    @Autowired
    private IComposantService service;
    @Autowired
    private  ComposantService composantService;


    @GetMapping("/all")
    public List<Composant> all() {
        return service.findAll();
    }

    @PostMapping("/add")
    public Composant add(@RequestBody Composant c) {
        return service.addComposant(c);
    }

    @PutMapping("/update")
    public Composant update(@RequestBody Composant c) {
        return service.updateComposant(c);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteComposant(id);
    }

    @GetMapping("/{id}")
    public Composant getId(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping("/add-to-menu/{idMenu}")
    public Menu addComposantsToMenu(@PathVariable Long idMenu, @RequestBody List<Composant> composants){
        return composantService.ajoutComposantsEtMiseAjourPrixMenu(composants, idMenu);
    }
}
