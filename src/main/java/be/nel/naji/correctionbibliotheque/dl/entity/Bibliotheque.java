package be.nel.naji.correctionbibliotheque.dl.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "bibliotheques")
@NoArgsConstructor
@Data
public class Bibliotheque {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID )
    @Setter(AccessLevel.NONE)
    private UUID id;

    @Column(nullable = false, length = 255)
    private String nom;

    @Column(length = 255)
    private String adresse;

    @Column(length = 255)
    private String ville;

    @Column(name = "places_assises")
    private Integer placesAssises;

    // Constructeur sans l'ID
    public Bibliotheque(String nom, String adresse, String ville, Integer placesAssises) {
        this.nom = nom;
        this.adresse = adresse;
        this.ville = ville;
        this.placesAssises = placesAssises;
    }

    // Pas de relation bidirectionnelle pour simplifier
    // Les livres et membres d'une bibliothèque sont récupérés via les repositories

}
