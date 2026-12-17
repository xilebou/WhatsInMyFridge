package xyz.fabcode.whatsinmyfridge.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.services.BarcodeResolverService;
import xyz.fabcode.whatsinmyfridge.services.exceptions.ApiLimitException;

@RestController
@RequestMapping("/api/off")
public class OpenFoodFactController {

    private final BarcodeResolverService barcodeResolverService;

    public OpenFoodFactController(BarcodeResolverService barcodeResolverService) {
        this.barcodeResolverService = barcodeResolverService;
    }

    @GetMapping("/{barcode}")
    public ResponseEntity<IngredientDTO> getIngredientInfoFromBarcode(@PathVariable String barcode) {
        try {
            return ResponseEntity.status(200).body(barcodeResolverService.resolveBarcode(barcode));
        } catch (ApiLimitException e) {
            return ResponseEntity.status(500).body(null);
        }
    }
}
