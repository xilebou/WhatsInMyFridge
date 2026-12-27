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
        return receiptScannerService.getReceipt(base64String);
    }
}
