package be.nel.naji.correctionbibliotheque;

import be.nel.naji.correctionbibliotheque.bll.service.AuteurService;
import be.nel.naji.correctionbibliotheque.bll.service.BibliothequeService;
import be.nel.naji.correctionbibliotheque.bll.service.LivreService;
import be.nel.naji.correctionbibliotheque.bll.service.MembreService;
import be.nel.naji.correctionbibliotheque.dl.entity.Auteur;
import be.nel.naji.correctionbibliotheque.dl.entity.Bibliotheque;
import be.nel.naji.correctionbibliotheque.dl.entity.Livre;
import be.nel.naji.correctionbibliotheque.dl.entity.Membre;
import be.nel.naji.correctionbibliotheque.dl.enums.StatutMembre;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class CorrectionBibliothequeApplication {

    public static void main(String[] args) {
        SpringApplication.run(CorrectionBibliothequeApplication.class, args);

    }

    @Bean
    public CommandLineRunner testAuteurService(AuteurService auteurService) {
        return args -> {
            System.out.println("\n=== TEST AUTEURS ===");

            // Créer des auteurs
            Auteur hugo = new Auteur("Hugo", "Victor", LocalDate.of(1802, 2, 26), "Française");
            Auteur tolkien = new Auteur("Tolkien", "J.R.R.", LocalDate.of(1892, 1, 3), "Britannique");

            // Sauvegarder - l'ID est automatiquement assigné à l'objet // ceci fonctionne grace a JPA
            auteurService.creerAuteur(hugo);
            auteurService.creerAuteur(tolkien);

            System.out.println("Hugo ID: " + hugo.getId()); // L'ID est là !

            // Recherche par ID
            Optional<Auteur> auteurOpt = auteurService.trouverParId(hugo.getId());
            auteurOpt.ifPresent(a -> System.out.println("Trouvé: " + a.getPrenom() + " " + a.getNom()));

            // Recherche insensible à la casse
            List<Auteur> recherche = auteurService.trouverParNom("HUGO");
            System.out.println("Recherche 'HUGO': " + recherche.size() + " résultat(s)");

            // Par nationalité
            List<Auteur> britanniques = auteurService.trouverParNationalite("Britannique");
            System.out.println("Auteurs britanniques: " + britanniques.size());

            // Tous les auteurs
            System.out.println("Total: " + auteurService.trouverTous().size());
        };

    }


    @Bean
    public CommandLineRunner testLivres(LivreService livreService, AuteurService auteurService,
                                        BibliothequeService bibliothequeService) {
        return args -> {
            System.out.println("\n=== TEST LIVRES ===");

            // Créer les dépendances
            Auteur tolkien = new Auteur("Tolkien", "J.R.R.", LocalDate.of(1892, 1, 3), "Britannique");
            auteurService.creerAuteur(tolkien);

            Bibliotheque molenbeek = new Bibliotheque("Bibliothèque de Molenbeek",
                    "Rue du Comte de Flandre", "Molenbeek", 150);
            bibliothequeService.creerBibliotheque(molenbeek);

            // Créer des livres
            Livre hobbit = new Livre("The Hobbit", 9780261102217L,
                    LocalDate.of(1937, 9, 21), 310, "Anglais", tolkien, molenbeek);
            Livre lotr = new Livre("The Lord of the Rings", 9780261102354L,
                    LocalDate.of(1954, 7, 29), 1178, "Anglais", tolkien, molenbeek);

            livreService.creerLivre(hobbit);
            livreService.creerLivre(lotr);

            // Recherche par titre
            List<Livre> recherche = livreService.rechercherParTitre("hobbit");
            System.out.println("Recherche 'hobbit': " + recherche.size() + " livre(s)");

            // Par ISBN
            Optional<Livre> livre = livreService.trouverParIsbn(9780261102217L);
            livre.ifPresent(l -> System.out.println("Par ISBN: " + l.getTitre()));

            // Livres volumineux
            List<Livre> volumineux = livreService.trouverLivresVolumineux(500);
            System.out.println("Livres > 500 pages: " + volumineux.size());

            // Livres d'un auteur
            List<Livre> livresAuteur = livreService.trouverLivresParAuteur(tolkien.getId());
            System.out.println("Livres de Tolkien: " + livresAuteur.size());
        };
    }

    @Bean
    public CommandLineRunner testMembres(MembreService membreService, BibliothequeService bibliothequeService) {
        return args -> {
            System.out.println("\n=== TEST MEMBRES ===");

            // Créer une bibliothèque
            Bibliotheque koekelberg = new Bibliotheque("Bibliothèque de Koekelberg",
                    "Avenue de l'Exposition", "Koekelberg", 100);
            bibliothequeService.creerBibliotheque(koekelberg);

            // Créer des membres
            Membre jean = new Membre("Dupont", "Jean", "jean@email.com",
                    LocalDate.now(), StatutMembre.ACTIF, koekelberg);
            Membre sophie = new Membre("Martin", "Sophie", "sophie@email.com",
                    LocalDate.now(), StatutMembre.SUSPENDU, koekelberg);

            membreService.creerMembre(jean);
            membreService.creerMembre(sophie);

            // Recherche par email
            Optional<Membre> membre = membreService.trouverParEmail("jean@email.com");
            membre.ifPresent(m -> System.out.println("Par email: " + m.getPrenom()));

            // Membres suspendus ou expirés
            List<Membre> problematiques = membreService.trouverSuspendusOuExpires();
            System.out.println("Suspendus/Expirés: " + problematiques.size());

            // Membres d'une bibliothèque
            List<Membre> membres = membreService.trouverMembresParBibliotheque(koekelberg.getId());
            System.out.println("Membres à Koekelberg: " + membres.size());
        };
    }

    @Bean
    public CommandLineRunner testBibliotheque(BibliothequeService bibliothequeService,
                                              LivreService livreService,
                                              MembreService membreService) {
        return args -> {
            System.out.println("\n=== TEST BIBLIOTHEQUES ===");

            // Créer des bibliothèques
            Bibliotheque molenbeek = new Bibliotheque("Bibliothèque de Molenbeek",
                    "Rue du Comte de Flandre", "Molenbeek", 150);
            Bibliotheque koekelberg = new Bibliotheque("Bibliothèque de Koekelberg",
                    "Avenue de l'Exposition", "Koekelberg", 100);

            bibliothequeService.creerBibliotheque(molenbeek);
            bibliothequeService.creerBibliotheque(koekelberg);

            // Recherche par ville
            List<Bibliotheque> bibMolenbeek = bibliothequeService.trouverParVille("Molenbeek");
            System.out.println("Bibliothèques à Molenbeek: " + bibMolenbeek.size());

            // Navigation: livres par ville
            List<Livre> livres = livreService.trouverLivresParVille("Molenbeek");
            System.out.println("Livres à Molenbeek: " + livres.size());

            // Navigation: membres par ville
            List<Membre> membres = membreService.trouverMembresParVille("Koekelberg");
            System.out.println("Membres à Koekelberg: " + membres.size());

            System.out.println("Total bibliothèques: " + bibliothequeService.trouverToutes().size());
        };
    }

}
