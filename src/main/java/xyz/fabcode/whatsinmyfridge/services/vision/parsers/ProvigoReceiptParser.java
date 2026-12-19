package xyz.fabcode.whatsinmyfridge.services.vision.parsers;

import org.springframework.stereotype.Component;
import xyz.fabcode.whatsinmyfridge.services.vision.ReceiptDTO;

import java.util.regex.Pattern;

@Component
public class ProvigoReceiptParser extends SimpleReceiptParser {

    @Override
    public boolean isGoodCandidate(String markdown) {
        String[] lines = markdown.split("\n");
        if (lines.length < 2) return false;
        return (lines[1].startsWith("Provi"));
    }

    @Override
    protected String parseAddress(String markdown) {
        String[] lines = markdown.split("\n");
        // should be at last line
        return lines[lines.length - 1];
    }
}
