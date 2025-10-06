package be.nel.naji.correctionbibliotheque.bll.service;

import be.nel.naji.correctionbibliotheque.dal.repository.MembreRepository;
import be.nel.naji.correctionbibliotheque.dl.entity.Membre;
import be.nel.naji.correctionbibliotheque.dl.enums.StatutMembre;
import be.nel.naji.correctionbibliotheque.dl.exception.EmailExisteDejaException;
import be.nel.naji.correctionbibliotheque.dl.exception.MembreIntrouvableException;
import be.nel.naji.correctionbibliotheque.dl.exception.StatutExistDejaException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor // Génère un constructeur avec tous les champs final pour l'injection de dépendances
@Transactional
public class MembreService {

    private final MembreRepository membreRepository;

    public void creerMembre(Membre membre) {

        if(membreRepository.existsByEmailIgnoreCase(membre.getEmail())){
            throw new EmailExisteDejaException("Attention l'email existe déjà !");
        }
        membreRepository.save(membre);
    }

    public Membre suspendre(UUID membreID  ){

    //        Optional<Membre> membreOptional = trouverParId(membreID);
    //        if(membreOptional.isEmpty()){
    //            throw  new MembreIntrouvableException("Le membre n'existe pas");
    //        }
    //        Membre membre = membreOptional.get();
    //        membre.setStatut(StatutMembre.SUSPENDU);
    //        membreRepository.save(membre);
    //        return membre;



        Membre membre1 = membreRepository.findById(membreID).orElseThrow( () ->  new MembreIntrouvableException("Le membre n'existe pas"));

        if(membre1.getStatut().equals(StatutMembre.SUSPENDU)){
            throw new StatutExistDejaException("Attention statu déjà suspendus");
        }
        membre1.setStatut(StatutMembre.SUSPENDU);
        membreRepository.save(membre1); // ceci n'est pas obligatoire grace a l'annotation @Transactionnal
        return membre1;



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

    public List<Membre> trouverParStatut(StatutMembre statut) {
        return membreRepository.findByStatut(statut);
    }
    // Recherche tous les membres qui ont un statut soit suspendus soit expiré
    public List<Membre> trouverSuspendusOuExpires() {
        return membreRepository.findByStatutIn(List.of(StatutMembre.EXPIRE, StatutMembre.SUSPENDU));
    }

    public List<Membre> trouverMembresParBibliotheque(UUID bibliothequeId) {
        return membreRepository.findByBibliotheque_Id(bibliothequeId);
    }

    public List<Membre> trouverMembresParVille(String ville) {
        return membreRepository.findByBibliotheque_VilleIgnoreCase(ville);
    }


}