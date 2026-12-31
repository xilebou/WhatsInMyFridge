package xyz.fabcode.whatsinmyfridge.data.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
public class IngredientDTO {
    private String uuid;
    private String barcode;
    private String description;
    private double quantity;
    private String unit;
    private LocalDate expiryDate;
    private String name;
    private UUID genericUuid;
    private UUID pantryUuid;
    private String imageURL;
    private double defaultServing;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        IngredientDTO that = (IngredientDTO) o;
        return Objects.equals(barcode, that.barcode) && Objects.equals(genericUuid, that.genericUuid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(barcode, genericUuid);
    }
}
