package be.nel.naji.correctionbibliotheque.dl.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "livres")
@Data
@NoArgsConstructor
public class Livre {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Setter(AccessLevel.NONE)
    private UUID id;

    @Column(nullable = false, length = 255)
    private String titre;

    @Column(unique = true)
    private Long isbn;

    @Column(name = "annee_publication")
    private LocalDate anneePublication;

    @Column(name = "nb_pages")
    private Integer nbPages;

    @Column(length = 31)
    private String langue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auteurs_id")
    private Auteur auteur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bibliotheques_id")
    private Bibliotheque bibliotheque;

    // Constructeur sans l'ID - inclut auteur et bibliotheque car logique métier
    public Livre(String titre, Long isbn, LocalDate anneePublication, Integer nbPages,
                 String langue, Auteur auteur, Bibliotheque bibliotheque) {
        this.titre = titre;
        this.isbn = isbn;
        this.anneePublication = anneePublication;
        this.nbPages = nbPages;
        this.langue = langue;
        this.auteur = auteur;
        this.bibliotheque = bibliotheque;
    }
}