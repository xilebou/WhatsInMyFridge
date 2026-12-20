package xyz.fabcode.whatsinmyfridge.services.vision;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.services.BarcodeResolverService;
import xyz.fabcode.whatsinmyfridge.services.exceptions.ApiLimitException;
import xyz.fabcode.whatsinmyfridge.services.vision.parsers.ReceiptParser;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Primary
public class ReceiptParserService implements ReceiptParser {
    private final List<ReceiptParser> parsers;
    @Qualifier("fallbackReceiptParser")
    private final ReceiptParser fallbackParser;
    private final BarcodeResolverService barcodeResolverService;

    public ReceiptParserService(List<ReceiptParser> parsers, @Qualifier("fallbackReceiptParser") ReceiptParser fallbackParser, BarcodeResolverService barcodeResolverService) {
        this.parsers = parsers;
        this.fallbackParser = fallbackParser;
        this.barcodeResolverService = barcodeResolverService;
    }

    @Override
    public ReceiptDTO parse(String markdown) {
        ReceiptParser candidate = findGoodCandidate(markdown);
        if (candidate == null) {
            if (fallbackParser == null) throw new NoValidParserException();
            return fallbackParser.parse(markdown);
        }
        ReceiptDTO dto = candidate.parse(markdown);
        addItemNamesToDto(dto);
        return dto;
    }

    private ReceiptDTO addItemNamesToDto(ReceiptDTO dto) {
        Map<String, Integer> barcodeToAmount = dto.getBarcodeAndAmount();
        Map<String, String> barcodeToName = new HashMap<>();

        for (String barcode: barcodeToAmount.keySet()) {
            try {
                IngredientDTO item = barcodeResolverService.resolveBarcode(barcode);
                barcodeToName.put(barcode,item.getName());
            } catch (ApiLimitException e) {
                throw new RuntimeException(e);
            }
        }
        dto.setBarcodeAndName(barcodeToName);
        return dto;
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
