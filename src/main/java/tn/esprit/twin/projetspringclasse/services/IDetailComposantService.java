package tn.esprit.twin.projetspringclasse.services;

import tn.esprit.twin.projetspringclasse.models.DetailComposant;
import java.util.List;

public interface IDetailComposantService {
    List<DetailComposant> findAll();
    DetailComposant addDetail(DetailComposant detail);
    DetailComposant updateDetail(DetailComposant detail);
    void deleteDetail(Long id);
    DetailComposant findById(Long id);
}
