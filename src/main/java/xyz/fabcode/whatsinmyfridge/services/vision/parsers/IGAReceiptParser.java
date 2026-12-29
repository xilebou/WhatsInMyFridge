package xyz.fabcode.whatsinmyfridge.services.vision.parsers;

import xyz.fabcode.whatsinmyfridge.services.vision.ReceiptDTO;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class IGAReceiptParser implements ReceiptParser {
    private static final Pattern lineWithItemRegex = Pattern.compile("a");

//    @Override
//    public ReceiptDTO parse(String markdown) {
//        Map<String, Integer> items = new HashMap<>();
//
//        for (String line : markdown.split("\n")) {
//            Matcher matcher = lineWithItemRegex.matcher(line);
//            String newItemBarcode = null;
//            int newItemAmount = 1;
//            if (matcher.find()) {
//                if (matcher.group(0).charAt(0) != '(') {
//                    newItemBarcode = matcher.group();
//                } else {
//                    newItemBarcode = matcher.group(2);
//                    String amountString = matcher.group(1)
//                            .replaceAll("\\(", "")
//                            .replaceAll("\\)", "");
//                    newItemAmount = Integer.parseInt(amountString);
//                }
//
//                if (newItemBarcode != null) {
//                    if (items.get(newItemBarcode) != null)
//                        items.put(newItemBarcode, items.get(newItemBarcode) + newItemAmount);
//                    else
//                        items.put(newItemBarcode, newItemAmount);
//                }
//            }
//        }
//        return items;    }

    @Override
    public ReceiptDTO parse(String markdown) {
        return null;
    }

    @Override
    public boolean isGoodCandidate(String markdown) {
        String[] lines = markdown.split("\n");
        return Arrays.stream(lines).anyMatch(l -> l.contains("IGA"));
    }
}
