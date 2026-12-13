package xyz.fabcode.whatsinmyfridge.data.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.Collection;
import java.util.UUID;

@Data
@Entity
public class Recipe {
    @Id
    private Long id;

    @OneToMany
    private Collection<Ingredient> ingredients;

    private String name;
    private String instructions;
    private String imageURL;
    private UUID uuid;
}
