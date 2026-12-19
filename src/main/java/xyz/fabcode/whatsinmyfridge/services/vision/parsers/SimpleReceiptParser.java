package xyz.fabcode.whatsinmyfridge.services.vision.parsers;

import org.springframework.stereotype.Component;
import xyz.fabcode.whatsinmyfridge.services.vision.ReceiptDTO;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component("fallbackReceiptParser")
public class SimpleReceiptParser implements ReceiptParser {
    private static final Pattern lineWithItemRegex = Pattern.compile("^(\\(\\d\\))?(\\d+(?= [A-Z]))");

    @Override
    public ReceiptDTO parse(String markdown) {
        ReceiptDTO dto = new ReceiptDTO();

        dto.setParserUsed(this.getClass().getSimpleName());
        dto.setBarcodeAndAmount(parseItems(markdown));
        dto.setAddress(parseAddress(markdown));
        return dto;
    }

    @Override
    public boolean isGoodCandidate(String markdown) {
        return false; // by default the simple receipt parser shouldn't be a good candidate. This might change in the future
    }

    protected Map<String, Integer> parseItems(String markdown) {
        Map<String, Integer> items = new HashMap<>();

        for (String line : markdown.split("\n")) {
            Matcher matcher = lineWithItemRegex.matcher(line);
            String newItemBarcode = null;
            int newItemAmount = 1;
            if (matcher.find()) {
                if (matcher.group(0).charAt(0) != '(') {
                    newItemBarcode = matcher.group();
                } else {
                    newItemBarcode = matcher.group(2);
                    String amountString = matcher.group(1)
                            .replaceAll("\\(", "")
                            .replaceAll("\\)", "");
                    newItemAmount = Integer.parseInt(amountString);
                }

                if (newItemBarcode != null) {
                    if (items.get(newItemBarcode) != null)
                        items.put(newItemBarcode, items.get(newItemBarcode) + newItemAmount);
                    else
                        items.put(newItemBarcode, newItemAmount);
                }
            }
        }
        return items;
    }

    protected String parseAddress(String markdown) {
        return "Unknown";
    }
}
