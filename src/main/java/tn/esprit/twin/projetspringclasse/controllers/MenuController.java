package tn.esprit.twin.projetspringclasse.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.twin.projetspringclasse.models.Menu;
import tn.esprit.twin.projetspringclasse.services.IMenuService;

import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private IMenuService service;

    @GetMapping("/all")
    public List<Menu> all() {
        return service.findAll();
    }

    @PostMapping("/add")
    public Menu add(@RequestBody Menu m) {
        return service.addMenu(m);
    }

    @PutMapping("/update")
    public Menu update(@RequestBody Menu m) {
        return service.updateMenu(m);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteMenu(id);
    }

    @GetMapping("/{id}")
    public Menu getId(@PathVariable Long id) {
        return service.findById(id);
    }
}
