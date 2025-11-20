package tn.esprit.twin.projetspringclasse.services;

import tn.esprit.twin.projetspringclasse.models.ChefCuisinier;
import java.util.List;

public interface IChefCuisinierService {
    List<ChefCuisinier> findAll();
    ChefCuisinier addChef(ChefCuisinier chef);
    ChefCuisinier updateChef(ChefCuisinier chef);
    void deleteChef(Long id);
    ChefCuisinier findById(Long id);
}
