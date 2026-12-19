package xyz.fabcode.whatsinmyfridge.services.vision.parsers;

import xyz.fabcode.whatsinmyfridge.services.vision.ReceiptDTO;

public interface ReceiptParser {
    ReceiptDTO parse(String markdown);

    boolean isGoodCandidate(String markdown);
}
