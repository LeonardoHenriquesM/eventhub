package groupe13.esgi.gestionnaireEvenement.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "evenement")
@Getter
@Setter
@NoArgsConstructor
public class Evenement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    private String description;

    @Column(nullable = false)
    private LocalDate dateEvenement;

    private double prix;

    @Enumerated(EnumType.STRING)
    private EvenementStatut status;

    // Pour supprimer en cascade et supprimer les commentaires sans parents (evenement)
    @OneToMany(mappedBy = "evenement", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EvenementCommentaire> comments = new ArrayList<>();

    public void ajouter_Un_Commentaire(EvenementCommentaire comment) {
        comments.add(comment);
        comment.setEvenement(this);
    }

    public void supprimer_Un_Commentaire(EvenementCommentaire comment) {
        comments.remove(comment);
        comment.setEvenement(null);
    }

    @ManyToMany(mappedBy = "evenements")
    private Set<Utilisateur> participants = new HashSet<>();

}