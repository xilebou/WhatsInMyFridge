package xyz.fabcode.whatsinmyfridge.services.vision;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.services.vision.parsers.ReceiptParser;

import java.util.List;

@Service
@Primary
public class ReceiptParserService implements ReceiptParser {
    private final List<ReceiptParser> parsers;
    @Qualifier("fallbackReceiptParser")
    private final ReceiptParser fallbackParser;

    public ReceiptParserService(List<ReceiptParser> parsers, @Qualifier("fallbackReceiptParser") ReceiptParser fallbackParser) {
        this.parsers = parsers;
        this.fallbackParser = fallbackParser;
    }

    @Override
    public ReceiptDTO parse(String markdown) {
        ReceiptParser candidate = findGoodCandidate(markdown);
        if (candidate == null) {
            if (fallbackParser == null) throw new NoValidParserException();
            return fallbackParser.parse(markdown);
        }
        return candidate.parse(markdown);
    }

    private ReceiptParser findGoodCandidate(String markdown) {
        List<ReceiptParser> candidates = parsers.stream()
                .filter(f -> f.isGoodCandidate(markdown))
                .toList();
        if (candidates.isEmpty()) return fallbackParser;
        return candidates.getFirst();
    }

    @Override
    public boolean isGoodCandidate(String markdown) {
        return findGoodCandidate(markdown) != null;
    }
}
