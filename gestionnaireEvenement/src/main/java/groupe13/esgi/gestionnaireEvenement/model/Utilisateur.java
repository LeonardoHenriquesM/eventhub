package groupe13.esgi.gestionnaireEvenement.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "utilisateur")
@Getter
@Setter
@NoArgsConstructor
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;


    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "participation",
            joinColumns = @JoinColumn(name = "utilisateur_id"),
            inverseJoinColumns = @JoinColumn(name = "evenement_id")
    )
    private Set<Evenement> evenements = new HashSet<>();

    public void inscrire(Evenement evenement) {
        evenements.add(evenement);
        evenement.getParticipants().add(this);
    }

    public void desinscrire(Evenement evenement) {
        evenements.remove(evenement);
        evenement.getParticipants().remove(this);
    }
}