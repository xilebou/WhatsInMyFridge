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
        if (candidate == null) throw new NoValidParserException();
        return candidate.parse(markdown);
    }

    private ReceiptParser findGoodCandidate(String markdown) {
       List<ReceiptParser> candidates = parsers.stream()
               .filter(f -> f.isGoodCandidate(markdown))
               .toList();
       if (candidates.isEmpty()) throw new NoValidParserException();
       return candidates.getFirst();
    }

    @Override
    public boolean isGoodCandidate(String markdown) {
        return findGoodCandidate(markdown) != null;
    }
}
