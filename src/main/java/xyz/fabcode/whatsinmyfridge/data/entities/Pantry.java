package xyz.fabcode.whatsinmyfridge.data.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Collection;

@Data
@Entity
public class Pantry {
    @Id
    private Long id;

    @OneToMany
    private Collection<PantryIngredient> pantryIngredients;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
