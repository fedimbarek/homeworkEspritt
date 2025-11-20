package tn.esprit.twin.projetspringclasse.controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Import tes modèles
import tn.esprit.twin.projetspringclasse.models.*;

// Import tes services
import tn.esprit.twin.projetspringclasse.services.*;
@RestController
@RequestMapping("/chef")
public class ChefCuisinierController {

    @Autowired
    private IChefCuisinierService service;

    @GetMapping("/all")
    public List<ChefCuisinier> all() {
        return service.findAll();
    }

    @PostMapping("/add")
    public ChefCuisinier add(@RequestBody ChefCuisinier c) {
        return service.addChef(c);
    }

    @PutMapping("/update")
    public ChefCuisinier update(@RequestBody ChefCuisinier c) {
        return service.updateChef(c);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteChef(id);
    }

    @GetMapping("/{id}")
    public ChefCuisinier getId(@PathVariable Long id) {
        return service.findById(id);
    }
}
