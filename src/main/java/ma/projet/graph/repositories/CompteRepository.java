package ma.projet.graph.repositories;

import ma.projet.graph.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompteRepository extends JpaRepository<Compte, Long> {


    default double sumSoldes(){
        return findAll().stream().mapToDouble(Compte::getSolde).sum();
    };
}
