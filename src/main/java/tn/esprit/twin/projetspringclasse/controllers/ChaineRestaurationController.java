package tn.esprit.twin.projetspringclasse.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.twin.projetspringclasse.models.ChaineRestauration;
import tn.esprit.twin.projetspringclasse.services.IChaineRestaurationService;

import java.util.List;

@RestController
@RequestMapping("/chaine")
public class ChaineRestaurationController {

    @Autowired
    private IChaineRestaurationService service;

    @GetMapping("/all")
    public List<ChaineRestauration> all() {
        return service.findAll();
    }

    @PostMapping("/add")
    public ChaineRestauration add(@RequestBody ChaineRestauration c) {
        return service.addChaine(c);
    }

    @PutMapping("/update")
    public ChaineRestauration update(@RequestBody ChaineRestauration c) {
        return service.updateChaine(c);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteChaine(id);
    }

    @GetMapping("/{id}")
    public ChaineRestauration getId(@PathVariable Long id) {
        return service.findById(id);
    }
}
