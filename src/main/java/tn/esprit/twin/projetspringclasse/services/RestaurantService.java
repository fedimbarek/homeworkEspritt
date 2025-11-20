package tn.esprit.twin.projetspringclasse.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.twin.projetspringclasse.models.ChaineRestauration;
import tn.esprit.twin.projetspringclasse.models.Restaurant;
import tn.esprit.twin.projetspringclasse.repositores.ChaineRestaurationRepository;
import tn.esprit.twin.projetspringclasse.repositores.RestaurantRepository;

import java.util.List;

@Service
public class RestaurantService implements IRestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepo;

    @Autowired
    private ChaineRestaurationRepository chaineRestaurationRepository;

    @Override
    public List<Restaurant> findAll() {
        return restaurantRepo.findAll();
    }

    @Override
    public Restaurant addRestaurant(Restaurant restaurant) {
        return restaurantRepo.save(restaurant);
    }

    @Override
    public Restaurant updateRestaurant(Restaurant restaurant) {
        return restaurantRepo.save(restaurant);
    }

    @Override
    public void deleteRestaurant(Long id) {
        restaurantRepo.deleteById(id);
    }

    @Override
    public Restaurant findById(Long id) {
        return restaurantRepo.findById(id).orElse(null);
    }
    public Restaurant affecterRestaurantAChaineRestauration(String nomRestaurant, String libelleChaine) {
        Restaurant restaurant = restaurantRepo.findByNom(nomRestaurant);
        ChaineRestauration chaine = chaineRestaurationRepository.findByLibelle(libelleChaine);

        restaurant.setChaineRestauration(chaine);
        return restaurantRepo.save(restaurant);
    }
    /* ✔️ Ajouter restaurant + ses menus */
    /*public Restaurant ajoutRestaurantEtMenuAssocies(Restaurant restaurant) {
        restaurant.getMenus().forEach(menu -> {
            menu.setPrixTotal(0F);
            menu.setRestaurant(restaurant);
        });
        return restaurantRepo.save(restaurant);
    }*/


}
