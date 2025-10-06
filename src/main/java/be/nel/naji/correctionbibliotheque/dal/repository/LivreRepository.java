package be.nel.naji.correctionbibliotheque.dal.repository;


import be.nel.naji.correctionbibliotheque.dl.entity.Auteur;
import be.nel.naji.correctionbibliotheque.dl.entity.Livre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface LivreRepository extends JpaRepository<Livre, UUID> {

    // Recherche par titre contenant (insensible à la casse)
    @Transactional
    List<Livre> findByTitreContainingIgnoreCase(String partieTitre);


    // Recherche par ISBN exact
    Optional<Livre> findByIsbn(Long isbn);

    // Recherche par langue
    List<Livre> findByLangue(String langue);

    // Recherche par nombre de pages supérieur à
    List<Livre> findByNbPagesGreaterThan(Integer nbPages);

    // Ajouter Recherche par langue et nombre de pages minimum


    // Recherche tous les livres d'un auteur (via relation)
    List<Livre> findByAuteur_Id(UUID auteurId);


    // Ajoutez Recherche tous les livres d'une bibliothèque (via relation)


    // Recherche par ville de la bibliothèque (insensible à la casse)
    List<Livre> findByBibliotheque_VilleIgnoreCase(String ville);


}