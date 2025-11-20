package tn.esprit.twin.projetspringclasse.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Import tes modèles
import tn.esprit.twin.projetspringclasse.models.*;

// Import tes services
import tn.esprit.twin.projetspringclasse.services.*;

@RestController
@RequestMapping("/detail-composant")
public class DetailComposantController {

    @Autowired
    private IDetailComposantService service;

    @GetMapping("/all")
    public List<DetailComposant> all() {
        return service.findAll();
    }

    @PostMapping("/add")
    public DetailComposant add(@RequestBody DetailComposant d) {
        return service.addDetail(d);
    }

    @PutMapping("/update")
    public DetailComposant update(@RequestBody DetailComposant d) {
        return service.updateDetail(d);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteDetail(id);
    }

    @GetMapping("/{id}")
    public DetailComposant getId(@PathVariable Long id) {
        return service.findById(id);
    }
}