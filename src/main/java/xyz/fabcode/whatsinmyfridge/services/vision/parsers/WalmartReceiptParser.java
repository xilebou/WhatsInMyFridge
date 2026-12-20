package xyz.fabcode.whatsinmyfridge.services.vision.parsers;

import org.springframework.stereotype.Component;
import xyz.fabcode.whatsinmyfridge.services.vision.ReceiptDTO;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class WalmartReceiptParser extends SimpleReceiptParser {
    private static Pattern lineWithItemRegex = Pattern.compile("(?<=[A-Z ])\\d+(?= \\d+,)");

    public WalmartReceiptParser() {
        super.lineWithItemRegex = lineWithItemRegex;
    }

    @Override
    public boolean isGoodCandidate(String markdown) {
        String[] lines = markdown.split("\n");
        return Arrays.stream(lines)
                .anyMatch(l -> l.toLowerCase().contains("walmart"));
    }
}
