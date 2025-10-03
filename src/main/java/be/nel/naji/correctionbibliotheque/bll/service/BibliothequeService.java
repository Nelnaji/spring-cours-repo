package be.nel.naji.correctionbibliotheque.bll.service;

import be.nel.naji.correctionbibliotheque.dal.repository.BibliothequeRepository;
import be.nel.naji.correctionbibliotheque.dl.entity.Bibliotheque;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor // Génère un constructeur avec tous les champs final pour l'injection de dépendances
@Transactional
public class BibliothequeService {

    private final BibliothequeRepository bibliothequeRepository;

    public Bibliotheque creerBibliotheque(Bibliotheque bibliotheque) {
        return bibliothequeRepository.save(bibliotheque);
    }

    public Optional<Bibliotheque> trouverParId(UUID id) {
        return bibliothequeRepository.findById(id);
    }

    public List<Bibliotheque> trouverToutes() {
        return bibliothequeRepository.findAll();
    }

    public List<Bibliotheque> trouverParVille(String ville) {
        return bibliothequeRepository.findByVilleIgnoreCase(ville);
    }

    public Optional<Bibliotheque> trouverParNom(String nom) {
        return bibliothequeRepository.findByNom(nom);
    }

    public List<Bibliotheque> rechercherParNom(String nom) {
        return bibliothequeRepository.findByNomContainingIgnoreCase(nom);
    }
}