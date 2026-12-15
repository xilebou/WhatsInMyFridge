package xyz.fabcode.whatsinmyfridge.data.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Collection;
import java.util.UUID;

@Data
@Entity
public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToMany(cascade = CascadeType.ALL)
    private Collection<RecipeIngredient> ingredients;

    private String name;
    @Lob
    private String instructions;
    @Column(length = 1000)
    private String imageURL;
    @Column(unique = true)
    private UUID uuid;
}
