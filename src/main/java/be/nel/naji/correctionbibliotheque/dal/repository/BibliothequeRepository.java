package be.nel.naji.correctionbibliotheque.dal.repository;


import be.nel.naji.correctionbibliotheque.dl.entity.Bibliotheque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BibliothequeRepository extends JpaRepository<Bibliotheque, UUID> {

    // Recherche par ville (insensible à la casse)
    List<Bibliotheque> findByVilleIgnoreCase(String ville);

    // Recherche par nom exact
    Optional<Bibliotheque> findByNom(String nom);

    // Recherche par nom contenant (insensible à la casse)
    List<Bibliotheque> findByNomContainingIgnoreCase(String nom);

    // Recherche par ville contenant (insensible à la casse)
    List<Bibliotheque> findByVilleContainingIgnoreCase(String ville);
}