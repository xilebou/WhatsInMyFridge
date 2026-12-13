package xyz.fabcode.whatsinmyfridge.data.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class Ingredient {
    public enum QuantityUnit {
        L, ML, G, KG, MG, TEASPOON, TABLESPOON, UNIT, PINCH, OTHER
    }

    @Id
    private Long id;

    private String name;

    @Column(unique = true)
    private String barcode;

    @Enumerated(EnumType.STRING)
    private QuantityUnit unitType;
    private String description;
    private Double quantity;
    private LocalDate expirationDate;
}
