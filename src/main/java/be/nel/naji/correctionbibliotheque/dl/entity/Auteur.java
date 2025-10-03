package be.nel.naji.correctionbibliotheque.dl.entity;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "auteurs")
@Data
@NoArgsConstructor
public class Auteur {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Setter(AccessLevel.NONE)
    private UUID id;


    @Column(nullable = false, length = 255)
    private String nom;

    @Column(nullable = false, length = 255)
    private String prenom;

    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    @Column(length = 60)
    private String nationalite;

    // Constructeur sans l'ID
    public Auteur(String nom, String prenom, LocalDate dateNaissance, String nationalite) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.nationalite = nationalite;
    }

    // Pas de relation bidirectionnelle pour simplifier
    // Les livres d'un auteur sont récupérés via LivreRepository.findByAuteurId()
}
