package tn.esprit.twin.projetspringclasse.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.twin.projetspringclasse.models.Client;
import tn.esprit.twin.projetspringclasse.models.Commande;
import tn.esprit.twin.projetspringclasse.models.Menu;
import tn.esprit.twin.projetspringclasse.repositores.ClientRepository;
import tn.esprit.twin.projetspringclasse.repositores.CommandeRepository;
import tn.esprit.twin.projetspringclasse.repositores.MenuRepository;

import java.util.List;

@Service
public class CommandeService implements ICommandeService {

    @Autowired
    private CommandeRepository commandeRepo;
    @Autowired
    private  ClientRepository clientRepo;
    @Autowired
    private  MenuRepository menuRepo;

    @Override
    public List<Commande> findAll() {
        return commandeRepo.findAll();
    }

    @Override
    public Commande addCommande(Commande commande) {
        return commandeRepo.save(commande);
    }

    @Override
    public Commande updateCommande(Commande commande) {
        return commandeRepo.save(commande);
    }

    @Override
    public void deleteCommande(Long id) {
        commandeRepo.deleteById(id);
    }

    @Override
    public Commande findById(Long id) {
        return commandeRepo.findById(id).orElse(null);
    }

    public void ajouterCommandeEtAffecterAClientEtMenu(Commande commande, String idantifiant, String libelleMenu) {
        Client client = clientRepo.findByIdantifiant(idantifiant);
        Menu menu = menuRepo.findByLibelleMenu(libelleMenu);

        commande.setClient(client);
        commande.setMenu(menu);

        float prix = menu.getPrixTotal();
        float remise = commande.getTotalRemise() / 100 * prix;

        commande.setTotalCommande(prix);
        commande.setTotalRemise(remise);

        commandeRepo.save(commande);
    }
}
