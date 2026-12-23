package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;

import java.time.LocalDate;
import java.util.UUID;

public interface PantryIngredientRepository extends JpaRepository<PantryIngredient, Long> {
    void deleteAllByUuid(UUID uuid);

    PantryIngredient findAllByUuid(UUID uuid);

    int countAllByBarcodeOrUuid(String barcode, String uuid);

    int countAllByExpirationDate(LocalDate expiryDate);

    double countAllByExpirationDateAndBarcode(LocalDate expirationDate, String barcode);

    PantryIngredient findFirstByBarcodeAndExpirationDate(String barcode, LocalDate expirationDate);

    PantryIngredient findAllByGeneric_Uuid(UUID genericUuid);
}
