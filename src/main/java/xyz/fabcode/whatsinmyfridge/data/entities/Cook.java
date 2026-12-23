package xyz.fabcode.whatsinmyfridge.data.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.UUID;

@Entity
@Data
@RequiredArgsConstructor
public class Cook {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(unique = true)
    private UUID uuid;
    @OneToMany(mappedBy = "cook", fetch = FetchType.LAZY)
    private Collection<CookIngredient> ingredients;
    private LocalDateTime time;

    @ManyToOne
    @JoinColumn(name = "recipe_id")
    private Recipe recipe;

    @Override
    public String toString() {
        return "Cook{" +
                "id=" + id +
                ", uuid=" + uuid +
                ", time=" + time +
                ", recipe=" + recipe +
                '}';
    }
}
