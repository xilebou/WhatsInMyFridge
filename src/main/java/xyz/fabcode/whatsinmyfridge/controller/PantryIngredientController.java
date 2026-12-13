package xyz.fabcode.whatsinmyfridge.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.services.PantryIngredientService;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("/api/pantry-ingredients")
public class PantryIngredientController {

    private final PantryIngredientService pantryIngredientService;

    public PantryIngredientController(PantryIngredientService pantryIngredientService) {
        this.pantryIngredientService = pantryIngredientService;
    }

    @GetMapping
    public ResponseEntity<Collection<IngredientDTO>> getAllPantryIngredients() {
        return ResponseEntity.ok(pantryIngredientService.getAllIngredients());
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<IngredientDTO> getPantryIngredientByUuid(@PathVariable UUID uuid) {
        IngredientDTO dto = pantryIngredientService.getIngredientWithUuid(uuid);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<Void> createPantryIngredient(@RequestBody IngredientDTO ingredientDTO) {
        pantryIngredientService.addPantryIngredient(ingredientDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{uuid}")
    public ResponseEntity<Void> updatePantryIngredient(@PathVariable UUID uuid, @RequestBody IngredientDTO ingredientDTO) {
        // Assuming pantryUuid can be optional or extracted from DTO, let's pass uuid and pantryUuid or handle update appropriately
        // Let's check PantryIngredientService updatePantryIngredient signature: public void updatePantryIngredient(IngredientDTO ingredientDTO, UUID pantryUuid)
        UUID pantryUuid = ingredientDTO.getPantryUuid();
        pantryIngredientService.updatePantryIngredient(ingredientDTO, pantryUuid);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> deletePantryIngredient(@PathVariable UUID uuid) {
        pantryIngredientService.removePantryIngredientWithUuid(uuid);
        return ResponseEntity.noContent().build();
    }
}
