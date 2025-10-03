package be.nel.naji.correctionbibliotheque.bll.service;

import be.nel.naji.correctionbibliotheque.dal.repository.MembreRepository;
import be.nel.naji.correctionbibliotheque.dl.entity.Membre;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor // Génère un constructeur avec tous les champs final pour l'injection de dépendances
@Transactional
public class MembreService {

    private final MembreRepository membreRepository;

    public Membre creerMembre(Membre membre) {
        return membreRepository.save(membre);
    }

    public Optional<Membre> trouverParId(UUID id) {
        return membreRepository.findById(id);
    }

    public List<Membre> trouverTous() {
        return membreRepository.findAll();
    }

    public Optional<Membre> trouverParEmail(String email) {
        return membreRepository.findByEmailIgnoreCase(email);
    }

    public List<Membre> trouverParStatut(String statut) {
        return membreRepository.findByStatut(statut);
    }

    public List<Membre> trouverSuspendusOuExpires() {
        return membreRepository.findByStatutIn(List.of("SUSPENDU", "EXPIRE"));
    }

    public List<Membre> trouverMembresParBibliotheque(UUID bibliothequeId) {
        return membreRepository.findByBibliotheque_Id(bibliothequeId);
    }

    public List<Membre> trouverMembresParVille(String ville) {
        return membreRepository.findByBibliotheque_VilleIgnoreCase(ville);
    }
}