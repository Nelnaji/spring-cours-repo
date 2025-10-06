package be.nel.naji.correctionbibliotheque.dal.repository;

import be.nel.naji.correctionbibliotheque.dl.entity.Auteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface AuteurRepository extends JpaRepository<Auteur, UUID> {

    // Recherche par nationalité
    List<Auteur> findByNationalite(String nationalite);

    // Recherche par nom (insensible à la casse)
    List<Auteur> findByNomIgnoreCase(String nom);

    // Recherche par nom contenant (insensible à la casse)
    List<Auteur> findByNomContainingIgnoreCase(String nom);

    // Recherche par prénom contenant (insensible à la casse)
    List<Auteur> findByPrenomContainingIgnoreCase(String prenom);

    // Recherche par nom OU prénom contenant (insensible à la casse)
    List<Auteur> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String partieNom, String partiePrenom);
}