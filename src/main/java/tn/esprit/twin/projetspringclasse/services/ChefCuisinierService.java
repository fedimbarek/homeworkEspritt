package tn.esprit.twin.projetspringclasse.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.twin.projetspringclasse.models.ChefCuisinier;
import tn.esprit.twin.projetspringclasse.models.Menu;
import tn.esprit.twin.projetspringclasse.repositores.ChefCuisinierRepository;
import tn.esprit.twin.projetspringclasse.repositores.MenuRepository;

import java.util.List;

@Service
public class ChefCuisinierService implements IChefCuisinierService {

    @Autowired
    private ChefCuisinierRepository chefRepo;

    @Autowired
    private MenuRepository menuRepo;


    @Override
    public List<ChefCuisinier> findAll() {
        return chefRepo.findAll();
    }

    @Override
    public ChefCuisinier addChef(ChefCuisinier chef) {
        return chefRepo.save(chef);
    }

    @Override
    public ChefCuisinier updateChef(ChefCuisinier chef) {
        return chefRepo.save(chef);
    }

    @Override
    public void deleteChef(Long id) {
        chefRepo.deleteById(id);
    }

    @Override
    public ChefCuisinier findById(Long id) {
        return chefRepo.findById(id).orElse(null);
    }

    public ChefCuisinier affecterChefCuisinierAMenu(Long idChef, Long idMenu) {
        ChefCuisinier chef = chefRepo.findById(idChef).orElseThrow();
        Menu menu = menuRepo.findById(idMenu).orElseThrow();

        chef.getMenus().add(menu);
        menu.getChefCuisiniers().add(chef);

        chefRepo.save(chef);
        return chef;
    }

    public ChefCuisinier desaffecterChefCuisinierDuMenu(Long idMenu, Long idChef) {
        ChefCuisinier chef = chefRepo.findById(idChef).orElseThrow();
        Menu menu = menuRepo.findById(idMenu).orElseThrow();

        chef.getMenus().remove(menu);
        menu.getChefCuisiniers().remove(chef);

        return chefRepo.save(chef);
    }

}
