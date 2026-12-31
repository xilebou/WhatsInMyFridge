package xyz.fabcode.whatsinmyfridge.data.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Entity
public class Ingredient {
    public enum QuantityUnit {
        L, ML, G, KG, MG, TEASPOON, TABLESPOON, UNIT, PINCH, OTHER
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private UUID uuid;

    private String name;
    @Enumerated(EnumType.STRING)
    private QuantityUnit unit;
    private String description;
    private double defaultServing = 1;
}
