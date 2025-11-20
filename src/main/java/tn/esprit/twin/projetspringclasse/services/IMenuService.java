package tn.esprit.twin.projetspringclasse.services;

import tn.esprit.twin.projetspringclasse.models.Menu;
import java.util.List;

public interface IMenuService {
    List<Menu> findAll();
    Menu addMenu(Menu menu);
    Menu updateMenu(Menu menu);
    void deleteMenu(Long id);
    Menu findById(Long id);
}
