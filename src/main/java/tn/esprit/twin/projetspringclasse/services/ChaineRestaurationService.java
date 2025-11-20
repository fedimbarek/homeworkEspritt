package tn.esprit.twin.projetspringclasse.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.twin.projetspringclasse.models.ChaineRestauration;
import tn.esprit.twin.projetspringclasse.repositores.ChaineRestaurationRepository;

import java.util.List;

@Service
public class ChaineRestaurationService implements IChaineRestaurationService {

    @Autowired
    private ChaineRestaurationRepository chaineRepo;

    @Override
    public List<ChaineRestauration> findAll() {
        return chaineRepo.findAll();
    }

    @Override
    public ChaineRestauration addChaine(ChaineRestauration chaine) {
        return chaineRepo.save(chaine);
    }

    @Override
    public ChaineRestauration updateChaine(ChaineRestauration chaine) {
        return chaineRepo.save(chaine);
    }

    @Override
    public void deleteChaine(Long id) {
        chaineRepo.deleteById(id);
    }

    @Override
    public ChaineRestauration findById(Long id) {
        return chaineRepo.findById(id).orElse(null);
    }
}
