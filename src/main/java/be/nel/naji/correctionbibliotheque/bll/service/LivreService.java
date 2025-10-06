package be.nel.naji.correctionbibliotheque.bll.service;

import be.nel.naji.correctionbibliotheque.dal.repository.LivreRepository;
import be.nel.naji.correctionbibliotheque.dl.entity.Livre;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor // Génère un constructeur avec tous les champs final pour l'injection de dépendances
@Transactional
public class LivreService {

    private final LivreRepository livreRepository;

    public Livre creerLivre(Livre livre) {
        return livreRepository.save(livre);
    }

    public Optional<Livre> trouverParId(UUID id) {
        return livreRepository.findById(id);
    }

    public List<Livre> trouverTous() {
        return livreRepository.findAll();
    }

    public List<Livre> rechercherParTitre(String titre) {
        return livreRepository.findByTitreContainingIgnoreCase(titre);
    }

    public Optional<Livre> trouverParIsbn(Long isbn) {
        return livreRepository.findByIsbn(isbn);
    }

    public List<Livre> trouverParLangue(String langue) {
        return livreRepository.findByLangue(langue);
    }

    public List<Livre> trouverLivresVolumineux(Integer nbPagesMin) {
        return livreRepository.findByNbPagesGreaterThan(nbPagesMin);
    }


    public List<Livre> trouverLivresParAuteur(UUID auteurId) {
        return livreRepository.findByAuteur_Id(auteurId);
    }



    public List<Livre> trouverLivresParVille(String ville) {
        return livreRepository.findByBibliotheque_VilleIgnoreCase(ville);
    }
}
