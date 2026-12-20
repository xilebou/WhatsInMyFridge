package xyz.fabcode.whatsinmyfridge.services.vision;

import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.services.BarcodeResolverService;
import xyz.fabcode.whatsinmyfridge.services.vision.parsers.ProvigoReceiptParser;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ReceiptParserServiceTest {
    final static String goodReceipt = """
            text[[212, 27, 367, 52]]
            Proviço Angus
            
            text[[231, 47, 370, 70]]
            514-522-4442
            
            title[[65, 91, 254, 119]]
            # 21-EPICERIE
            
            text[[108, 123, 722, 152]]
            05635862019 DAVID BISC ERABL R 2.49
            
            text[[115, 152, 593, 180]]
            (1)06038366437 SN HARICOTROMAIN R
            
            text[[115, 181, 575, 208]]
            (1)06038366435 SN POIS CHICHES R
            
            text[[130, 209, 390, 232]]
            &#36;1.19 ch ou 4/$4.00 KB
            
            text[[134, 233, 715, 259]]
            2 @ &#36;1.19 ch 2.38
            
            text[[117, 260, 613, 287]]
            (1)06041002709 DORITOS CROUSTIL FPR
            
            text[[117, 287, 613, 314]]
            (1)06041002689 DORI CROUSTILLES FPR
            
            text[[140, 314, 390, 336]]
            &#36;3.29 ch ou 2/$6.00 KB
            
            text[[140, 335, 695, 362]]
            2 @ 2/$6.00 6.00
            
            text[[124, 362, 695, 388]]
            06731100402 FRDP EAU RSN ACI FPR 1.00
            
            text[[124, 387, 695, 413]]
            06731100409 FRDP EAU FRA FRB FPR 1.00
            
            text[[124, 411, 701, 437]]
            62038301128 EPICES CAJUN R 2.99
            
            title[[95, 432, 399, 456]]
            # 22-PRODUITS LAITIERS
            
            text[[121, 457, 595, 483]]
            (2)06609612330 LACTANTIA BEURRE R
            
            text[[140, 483, 710, 509]]
            2 @ &#36;2.99 5.98
            
            title[[95, 508, 399, 532]]
            # 27-FRUITS ET LEGUMES
            
            text[[120, 533, 713, 559]]
            06148303301 OIGNONS JAUNES R 1.25
            
            text[[120, 559, 575, 584]]
            4011 BANANES R
            
            text[[140, 584, 715, 610]]
            1.405 kg @ &#36;1.74/kg 2.44
            
            text[[120, 610, 575, 636]]
            (6)4060 BROCOLI R
            
            text[[140, 636, 715, 662]]
            6 @ &#36;1.25 7.50
            
            text[[120, 662, 719, 688]]
            4640 LAITUE ROMAINE R 2.99
            
            title[[92, 695, 238, 718]]
            # 31-VIANDE
            
            text[[120, 720, 719, 746]]
            06310013785 PRIME BURGER R 4.99
            
            text[[120, 746, 721, 772]]
            2172070 BF HACHE MAIGRE R 8.05
            
            title[[89, 782, 236, 806]]
            # 41-MAISON
            
            text[[120, 808, 721, 834]]
            (3)14775 SACS PLASTIQUE FPR0
            
            text[[135, 833, 721, 859]]
            3 @ &#36;0.10 49.36
            
            text[[95, 856, 715, 882]]
            **SOUS-TOTAL** 0.42
            
            text[[144, 872, 715, 898]]
            F=T.P.S 5% 8.30 @ 5.000% 0.83
            
            text[[146, 892, 709, 918]]
            P=TUQ 9.975% 8.30 @ 9.975% **50.61**
            
            text[[95, 914, 202, 933]]
            **TOTAL**
            
            text[[135, 936, 499, 956]]
            ---RELEVE DE TRANSACTION---
            
            text[[115, 949, 494, 969]]
            GLOBAL PAYMENTS MERCHANT # 7571331
            
            text[[117, 966, 257, 985]]
            Proviço 08449
            
            text[[117, 980, 303, 997]]
            2925 Rue Rachel E
            """;

    ProvigoReceiptParser provigoParser;
    BarcodeResolverService barcodeResolverService;
    ReceiptParserService service;

    @SneakyThrows
    @BeforeEach
    void setUp() {
        provigoParser = new ProvigoReceiptParser();
        barcodeResolverService = mock(BarcodeResolverService.class);
        when(barcodeResolverService.resolveBarcode(any())).thenReturn(IngredientDTO.builder().build());
        service = new ReceiptParserService(List.of(
                provigoParser
        ), null, barcodeResolverService);
    }

    @Test
    void givenProvigoReceiptAndProvigoParserRegistered_whenCheckIfCanParse_thenReturnTrue() {
        boolean canParse = service.isGoodCandidate(goodReceipt);

        assertTrue(canParse);
    }
}