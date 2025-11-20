package tn.esprit.twin.projetspringclasse.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.twin.projetspringclasse.models.Composant;
import tn.esprit.twin.projetspringclasse.models.Menu;
import tn.esprit.twin.projetspringclasse.repositores.ComposontRepository;
import tn.esprit.twin.projetspringclasse.repositores.MenuRepository;

import java.util.List;

@Service
public class ComposantService implements IComposantService {

    @Autowired
    private ComposontRepository composantRepo;
    @Autowired
    private MenuRepository menuRepo;


    @Override
    public List<Composant> findAll() {
        return composantRepo.findAll();
    }

    @Override
    public Composant addComposant(Composant composant) {
        return composantRepo.save(composant);
    }

    @Override
    public Composant updateComposant(Composant composant) {
        return composantRepo.save(composant);
    }

    @Override
    public void deleteComposant(Long id) {
        composantRepo.deleteById(id);
    }

    @Override
    public Composant findById(Long id) {
        return composantRepo.findById(id).orElse(null);
    }

    public Menu ajoutComposantsEtMiseAjourPrixMenu(List<Composant> composants, Long idMenu) {
        Menu menu = menuRepo.findById(idMenu).orElseThrow();

        composants.forEach(c -> c.setMenu(menu)); // set FK
        composantRepo.saveAll(composants);

        menu.getComposants().addAll(composants);

        float total = menu.getComposants()
                .stream().map(Composant::getPrix).reduce(0F, Float::sum);

        if (total > 20F) throw new RuntimeException("⚠️ Prix du menu dépasse 20DT !");

        menu.setPrixTotal(total);
        return menuRepo.save(menu);
    }
}
