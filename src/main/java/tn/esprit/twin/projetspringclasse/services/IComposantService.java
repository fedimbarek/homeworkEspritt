package tn.esprit.twin.projetspringclasse.services;

import tn.esprit.twin.projetspringclasse.models.Composant;
import java.util.List;

public interface IComposantService {
    List<Composant> findAll();
    Composant addComposant(Composant composant);
    Composant updateComposant(Composant composant);
    void deleteComposant(Long id);
    Composant findById(Long id);
}
