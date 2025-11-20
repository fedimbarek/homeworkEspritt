package tn.esprit.twin.projetspringclasse.services;

import tn.esprit.twin.projetspringclasse.models.ChaineRestauration;
import java.util.List;

public interface IChaineRestaurationService {

    List<ChaineRestauration> findAll();
    ChaineRestauration addChaine(ChaineRestauration chaine);
    ChaineRestauration updateChaine(ChaineRestauration chaine);
    void deleteChaine(Long id);
    ChaineRestauration findById(Long id);
}
