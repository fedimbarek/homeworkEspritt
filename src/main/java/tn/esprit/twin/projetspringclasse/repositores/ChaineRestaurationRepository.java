package tn.esprit.twin.projetspringclasse.repositores;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.twin.projetspringclasse.models.ChaineRestauration;

public interface ChaineRestaurationRepository  extends JpaRepository<ChaineRestauration, Long> {
    ChaineRestauration findByLibelle(String libelle);

}
