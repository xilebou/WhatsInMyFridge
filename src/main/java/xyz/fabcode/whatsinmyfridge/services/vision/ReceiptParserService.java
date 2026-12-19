package xyz.fabcode.whatsinmyfridge.services.vision;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.services.vision.parsers.ReceiptParser;

import java.util.List;

@Service
@Primary
public class ReceiptParserService implements ReceiptParser {
    private final List<ReceiptParser> parsers;

    public ReceiptParserService(List<ReceiptParser> parsers) {
        this.parsers = parsers;
    }

    @Override
    public ReceiptDTO parse(String markdown) {
        ReceiptParser candidate = findGoodCandidate(markdown);
        if (candidate == null) throw new RuntimeException("No parser found for this type of recipe");
        return candidate.parse(markdown);
    }

    private ReceiptParser findGoodCandidate(String markdown) {
       return parsers.stream()
               .filter(f -> f.isGoodCandidate(markdown))
               .toList()
               .getFirst();
    }

    @Override
    public boolean isGoodCandidate(String markdown) {
        return findGoodCandidate(markdown) != null;
    }
}
