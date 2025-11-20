package tn.esprit.twin.projetspringclasse.services;

import tn.esprit.twin.projetspringclasse.models.Commande;

import java.util.List;

public interface ICommandeService {
    List<Commande> findAll();
    Commande addCommande(Commande commande);
    Commande updateCommande(Commande commande);
    void deleteCommande(Long id);
    Commande findById(Long id);
}
