package tn.esprit.twin.projetspringclasse.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.twin.projetspringclasse.models.DetailComposant;
import tn.esprit.twin.projetspringclasse.repositores.DetailComposantRepository;

import java.util.List;

@Service
public class DetailComposantService implements IDetailComposantService {

    @Autowired
    private DetailComposantRepository detailRepo;

    @Override
    public List<DetailComposant> findAll() {
        return detailRepo.findAll();
    }

    @Override
    public DetailComposant addDetail(DetailComposant detail) {
        return detailRepo.save(detail);
    }

    @Override
    public DetailComposant updateDetail(DetailComposant detail) {
        return detailRepo.save(detail);
    }

    @Override
    public void deleteDetail(Long id) {
        detailRepo.deleteById(id);
    }

    @Override
    public DetailComposant findById(Long id) {
        return detailRepo.findById(id).orElse(null);
    }
}
