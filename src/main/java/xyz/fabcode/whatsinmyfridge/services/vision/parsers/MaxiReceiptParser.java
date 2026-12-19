package xyz.fabcode.whatsinmyfridge.services.vision.parsers;

import org.springframework.stereotype.Component;

@Component
public class MaxiReceiptParser extends SimpleReceiptParser {

    @Override
    public boolean isGoodCandidate(String markdown) {
        String[] lines = markdown.split("\n");
        if (lines.length < 3) return false;
        return (lines[3].contains("MAXI")) || lines[1].contains("MAXI");
    }

    @Override
    protected String parseAddress(String markdown) {
        return "Unknown";
    }
}
