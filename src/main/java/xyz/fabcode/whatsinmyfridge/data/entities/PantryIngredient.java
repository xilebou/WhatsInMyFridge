package xyz.fabcode.whatsinmyfridge.data.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class PantryIngredient {
    @Id
    private Long id;
    @ManyToOne
    @JoinColumn(name = "ingredient_id")
    private Ingredient ingredient;

    @ManyToOne
    @JoinColumn
    private Pantry pantry;

    @OneToOne
    @JoinColumn(name = "generic_id")
    private Ingredient generic;
}
