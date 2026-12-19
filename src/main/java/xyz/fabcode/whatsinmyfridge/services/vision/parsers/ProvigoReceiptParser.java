package xyz.fabcode.whatsinmyfridge.services.vision.parsers;

import org.springframework.stereotype.Component;
import xyz.fabcode.whatsinmyfridge.services.vision.ReceiptDTO;

import java.util.regex.Pattern;

@Component
public class ProvigoReceiptParser extends SimpleReceiptParser {

    @Override
    public boolean isGoodCandidate(String markdown) {
        String[] lines = markdown.split("\n");
        return (lines[1].startsWith("Provi"));
    }

    @Override
    protected String parseAddress(String markdown) {
        String[] lines = markdown.split("\n");
        // should be at last line
        return lines[lines.length - 1];
    }
}
