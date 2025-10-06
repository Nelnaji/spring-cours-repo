package be.nel.naji.correctionbibliotheque.dal.repository;


import be.nel.naji.correctionbibliotheque.dl.entity.Membre;
import be.nel.naji.correctionbibliotheque.dl.enums.StatutMembre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MembreRepository extends JpaRepository<Membre, UUID> {


    Optional<Membre> findById(UUID id);

    // Recherche par email
    Optional<Membre> findByEmail(String email);

    // Recherche par email (insensible à la casse)
    Optional<Membre> findByEmailIgnoreCase(String email);

    // Recherche par statut
    List<Membre> findByStatut(StatutMembre statut);

    // Recherche par plusieurs statuts (IN)
    List<Membre> findByStatutIn(List<StatutMembre> statuts);

    // Recherche par bibliothèque (via relation)
    List<Membre> findByBibliotheque_Id(UUID bibliothequeId);

    // Recherche par ville de bibliothèque (via relation)
    List<Membre> findByBibliotheque_Ville(String ville);

    // Recherche par ville de bibliothèque (insensible à la casse)
    List<Membre> findByBibliotheque_VilleIgnoreCase(String ville);

    // Recherche par nom contenant (insensible à la casse)
    List<Membre> findByNomContainingIgnoreCase(String nom);

    // Recherche par email contenant (insensible à la casse)
    List<Membre> findByEmailContainingIgnoreCase(String email);

    boolean existsByEmail(String email);

    boolean existsByEmailIgnoreCase(String email);

}


