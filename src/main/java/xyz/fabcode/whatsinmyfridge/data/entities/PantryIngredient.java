package xyz.fabcode.whatsinmyfridge.data.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class PantryIngredient {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "ingredient_id")
    private Ingredient generic;

    @ManyToOne
    @JoinColumn
    private Pantry pantry;

    private Double quantity;
    private String name;
    private LocalDate expirationDate;
    @Column(unique = true)
    private UUID uuid;

    @Column(unique = true)
    private String barcode;
    @Column(length = 8192)
    private String imageURL;
}
