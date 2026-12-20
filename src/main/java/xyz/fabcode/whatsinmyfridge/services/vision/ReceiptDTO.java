package xyz.fabcode.whatsinmyfridge.services.vision;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
public class ReceiptDTO {
    private Map<String, Integer> barcodeAndAmount;
    private String address;
    private String parserUsed;
    private Map<String, String> barcodeAndName;
}
