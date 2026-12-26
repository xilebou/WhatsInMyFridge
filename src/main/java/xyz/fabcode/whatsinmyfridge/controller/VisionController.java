package xyz.fabcode.whatsinmyfridge.controller;

import org.springframework.web.bind.annotation.*;
import xyz.fabcode.whatsinmyfridge.services.vision.ReceiptDTO;
import xyz.fabcode.whatsinmyfridge.services.vision.ReceiptScannerService;
import xyz.fabcode.whatsinmyfridge.services.vision.parsers.ReceiptParser;

import java.util.Map;

@RestController
@RequestMapping("/api/vision")
public class VisionController {

    private final ReceiptScannerService receiptScannerService;

    public VisionController(ReceiptScannerService receiptScannerService) {
        this.receiptScannerService = receiptScannerService;
    }

    @PostMapping()
    public ReceiptDTO post(@RequestBody String base64String) {
        ReceiptDTO dto = new ReceiptDTO();
        dto.setParserUsed("Test");
        dto.setAddress("Unknown");
        dto.setBarcodeAndAmount(Map.of("010101", 1, "11111168", 10));
        dto.setBarcodeAndName(Map.of("010101", "eggs", "11111168", "milk"));
        return dto;
//        return receiptScannerService.getReceipt(base64String);
    }
}
