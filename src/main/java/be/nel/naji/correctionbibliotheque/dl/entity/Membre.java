package be.nel.naji.correctionbibliotheque.dl.entity;

import be.nel.naji.correctionbibliotheque.dl.enums.StatutMembre;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.UUID;


@Entity
@Table(name = "membres")
@Data
@NoArgsConstructor
public class Membre {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Setter(AccessLevel.NONE)
    private UUID id;

    @Column(nullable = false, length = 123)
    private String nom;

    @Column(length = 81)
    private String prenom;

    @Column(unique = true, length = 255)
    private String email;

    @Column(name = "date_inscription")
    private LocalDate dateInscription;

    @Enumerated(EnumType.STRING)
    private StatutMembre statut;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bibliotheques_id")
    private Bibliotheque bibliotheque;

    // Constructeur sans l'ID - inclut bibliotheque car logique métier
    public Membre(String nom, String prenom, String email, LocalDate dateInscription,
                  StatutMembre statut, Bibliotheque bibliotheque) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.dateInscription = dateInscription;
        this.statut = statut;
        this.bibliotheque = bibliotheque;
    }
}