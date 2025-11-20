package tn.esprit.twin.projetspringclasse.services;

import tn.esprit.twin.projetspringclasse.models.Restaurant;
import java.util.List;

public interface IRestaurantService {

    List<Restaurant> findAll();

    Restaurant addRestaurant(Restaurant restaurant);

    Restaurant updateRestaurant(Restaurant restaurant);

    void deleteRestaurant(Long id);

    Restaurant findById(Long id);

}
