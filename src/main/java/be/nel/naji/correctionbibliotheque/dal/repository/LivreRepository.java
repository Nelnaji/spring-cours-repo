package be.nel.naji.correctionbibliotheque.dal.repository;


import be.nel.naji.correctionbibliotheque.dl.entity.Livre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface LivreRepository extends JpaRepository<Livre, UUID> {

    // Recherche par titre contenant (insensible à la casse)
    List<Livre> findByTitreContainingIgnoreCase(String titre);

    // Recherche par ISBN exact
    Optional<Livre> findByIsbn(Long isbn);

    // Recherche par langue
    List<Livre> findByLangue(String langue);

    // Recherche par nombre de pages supérieur à
    List<Livre> findByNbPagesGreaterThan(Integer nbPages);

    // Recherche par langue et nombre de pages minimum
    List<Livre> findByLangueAndNbPagesGreaterThan(String langue, Integer nbPages);

    // Recherche tous les livres d'un auteur (via relation)
    List<Livre> findByAuteur_Id(UUID auteurId);

    // Recherche tous les livres d'une bibliothèque (via relation)
    List<Livre> findByBibliotheque_Id(UUID bibliothequeId);

    // Recherche par ville de la bibliothèque (via relation)
    List<Livre> findByBibliotheque_Ville(String ville);

    // Recherche par ville de la bibliothèque (insensible à la casse)
    List<Livre> findByBibliotheque_VilleIgnoreCase(String ville);

    // Recherche par titre et langue
    List<Livre> findByTitreContainingIgnoreCaseAndLangue(String titre, String langue);
}