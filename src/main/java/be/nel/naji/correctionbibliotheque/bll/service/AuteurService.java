package be.nel.naji.correctionbibliotheque.bll.service;


import be.nel.naji.correctionbibliotheque.dal.repository.AuteurRepository;
import be.nel.naji.correctionbibliotheque.dl.entity.Auteur;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor // Génère un constructeur avec tous les champs final pour l'injection de dépendances
@Transactional
public class AuteurService {

    private final AuteurRepository auteurRepository;

    public Auteur creerAuteur(Auteur auteur) {
        return auteurRepository.save(auteur);
    }

    public Optional<Auteur> trouverParId(UUID id) {
        return auteurRepository.findById(id);
    }

    public List<Auteur> trouverTous() {
        return auteurRepository.findAll();
    }

    public List<Auteur> trouverParNationalite(String nationalite) {
        return auteurRepository.findByNationalite(nationalite);
    }

    public List<Auteur> trouverParNom(String nom) {
        return auteurRepository.findByNomIgnoreCase(nom);
    }

    public List<Auteur> rechercherParNomOuPrenom(String searchTerm) {
        return auteurRepository.findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(searchTerm, searchTerm);
    }
}