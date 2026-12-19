package xyz.fabcode.whatsinmyfridge.services.vision;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class ReceiptScannerService {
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
        Request req = Request.builder()
                .model("deepseek-ocr")
                .stream(false)
                .messages(List.of(
                        Message.builder()
                                .role("user")
                                .content("<|grounding|>Convert the document to markdown.")
                                .images(List.of(imageBase64))
                                .build()
                ))
                .build();
        ReceiptScannerResponseDTO response = restClient.post()
                .uri("api/chat")
                .body(req)
                .retrieve()
                .body(ReceiptScannerResponseDTO.class);
        String markdown = response.getMessage().getContent();
        return parser.parse(markdown);
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Request {
        private String model;
        private List<Message> messages;
        private boolean stream;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Message {
        private String role;
        private String content;
        private List<String> images;
    }

}
