package tn.esprit.twin.projetspringclasse.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.twin.projetspringclasse.models.Restaurant;
import tn.esprit.twin.projetspringclasse.services.RestaurantService;

import java.util.List;

@RestController
@RequestMapping("/api/restaurant")
@RequiredArgsConstructor
public class RestaurantController {

    @Autowired
    private  RestaurantService restaurantService;

    @GetMapping("/all")
    public List<Restaurant> getAll(){
        return restaurantService.findAll();
    }

    @PostMapping("/add")
    public Restaurant add(@RequestBody Restaurant restaurant){
        return restaurantService.addRestaurant(restaurant);
    }

    @PutMapping("/update")
    public Restaurant update(@RequestBody Restaurant restaurant){
        return restaurantService.updateRestaurant(restaurant);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id){
        restaurantService.deleteRestaurant(id);
    }

    @GetMapping("/{id}")
    public Restaurant getById(@PathVariable Long id){
        return restaurantService.findById(id);
    }

    @PutMapping("/affecter/{nomRestaurant}/{libelleChaine}")
    public ResponseEntity<Restaurant> affecter(
            @PathVariable String nomRestaurant,
            @PathVariable String libelleChaine) {
        return ResponseEntity.ok(
                restaurantService.affecterRestaurantAChaineRestauration(nomRestaurant, libelleChaine)
        );
    }

   /* @PostMapping(value = "/add-with-menus", consumes = "application/json")
    public Restaurant ajoutRestaurantEtMenus(@RequestBody Restaurant restaurant){
        return restaurantService.ajoutRestaurantEtMenuAssocies(restaurant);
    }*/

}
