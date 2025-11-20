package tn.esprit.twin.projetspringclasse.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.twin.projetspringclasse.models.Menu;
import tn.esprit.twin.projetspringclasse.repositores.MenuRepository;

import java.util.List;

@Service
public class MenuService implements IMenuService {

    @Autowired
    private MenuRepository menuRepo;

    @Override
    public List<Menu> findAll() {
        return menuRepo.findAll();
    }

    @Override
    public Menu addMenu(Menu menu) {
        return menuRepo.save(menu);
    }

    @Override
    public Menu updateMenu(Menu menu) {
        return menuRepo.save(menu);
    }

    @Override
    public void deleteMenu(Long id) {
        menuRepo.deleteById(id);
    }

    @Override
    public Menu findById(Long id) {
        return menuRepo.findById(id).orElse(null);
    }
}
