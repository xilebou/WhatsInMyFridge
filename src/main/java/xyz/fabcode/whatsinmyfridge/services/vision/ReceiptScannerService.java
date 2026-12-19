package xyz.fabcode.whatsinmyfridge.services.vision;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class ReceiptScannerService {
    private static final String OCR_PROMPT = "<|grounding|>Convert the document to markdown.";

    @Qualifier("visionClient")
    private final RestClient restClient;

    private final ReceiptParserService parser;

    public ReceiptScannerService(@Qualifier("visionClient") RestClient restClient, ReceiptParserService parser) {
        this.restClient = restClient;
        this.parser = parser;
    }

    private boolean isInitialized() {
        return true;
    }

    public ReceiptDTO getReceipt(String imageBase64) {
        if (!isInitialized()) throw new RuntimeException("Service not initialized");
        String imageData = removeDataUrlPrefix(imageBase64);
        Request req = Request.builder()
                .model("deepseek-ocr")
                .stream(false)
                .options(Map.of("temperature", 0))
                .prompt(OCR_PROMPT)
                .images(List.of(imageData))
                .build();
        ReceiptScannerResponseDTO response = restClient.post()
                .uri("api/generate")
                .body(req)
                .retrieve()
                .body(ReceiptScannerResponseDTO.class);
        String markdown = response.getResponse();
        return parser.parse(markdown);
    }

    private String removeDataUrlPrefix(String imageBase64) {
        String dataUrlPrefix = "data:image/";
        String base64Marker = ";base64,";
        if (!imageBase64.regionMatches(true, 0, dataUrlPrefix, 0, dataUrlPrefix.length())) return imageBase64;

        int base64MarkerIndex = imageBase64.toLowerCase(Locale.ROOT).indexOf(base64Marker);
        if (base64MarkerIndex < 0) return imageBase64;
        return imageBase64.substring(base64MarkerIndex + base64Marker.length());
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Request {
        private String model;
        private String prompt;
        private List<String> images;
        private boolean stream;
        private Map<String, Object> options;
    }

}
