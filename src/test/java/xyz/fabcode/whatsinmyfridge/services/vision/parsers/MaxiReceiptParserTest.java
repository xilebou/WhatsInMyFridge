package xyz.fabcode.whatsinmyfridge.services.vision.parsers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import xyz.fabcode.whatsinmyfridge.services.vision.ReceiptDTO;

import static org.junit.jupiter.api.Assertions.*;

class MaxiReceiptParserTest {
    static final String goodReceipt = """
            text[[77, 160, 348, 185]]
            **MAXI** VAL-BELAIR 8694
            
            text[[80, 185, 269, 208]]
            (418)-843-5342
            
            text[[77, 208, 228, 231]]
            Bienvenue #
            
            text[[77, 252, 227, 273]]
            **21-EPICERIE**
            
            text[[101, 275, 708, 300]]
            05874415115 UH SCE AIL COTES MRJ 3.49
            
            text[[101, 297, 708, 323]]
            05889160231 LANTIC CASSONADE MRJ 3.49
            
            text[[95, 319, 710, 345]]
            06038300303 SN MAIS ECLATE MRJ 2.49
            
            text[[94, 341, 710, 367]]
            06100075110 DATTÉ JAFFA S NO MRJ 3.50
            
            text[[95, 364, 618, 391]]
            (3)06136243430 CL THON PALE MRJ
            
            text[[117, 389, 780, 419]]
            3@$1.50 4.50
            
            text[[91, 415, 516, 441]]
            06334808094 DR PT OURS BR CH MRJ 5.99
            
            text[[71, 438, 347, 462]]
            **22-PRODUITS LAITIERS**
            
            text[[101, 464, 738, 489]]
            05680009127 DANONE YOGOURT MRJ 6.79
            
            text[[100, 486, 748, 511]]
            06038368190 SN BEURRE MRJ 6.00
            
            text[[78, 507, 340, 531]]
            **27-FRUITS ET LEGUMES**
            
            text[[100, 534, 738, 559]]
            06038307630 SNNI TOMATE MRJ 6.50
            
            text[[100, 556, 718, 582]]
            06038385175 DM POMMES EMPIRE MRJ 3.48
            
            text[[104, 579, 728, 604]]
            06148301471 POMMES TERRE MRJ 6.49
            
            text[[104, 601, 728, 626]]
            06148303300 OIGNONS DM MRJ 3.99
            
            text[[104, 623, 728, 649]]
            06148303301 OIGNONS DM MRJ 2.48
            
            text[[104, 647, 760, 678]]
            4029 ANANAS MRJ 2.99
            
            text[[104, 671, 720, 702]]
            4068 OIGNON VERT MRJ 0.99
            
            text[[104, 695, 620, 725]]
            4556 CHOU VERT MRJ
            
            text[[130, 720, 784, 757]]
            1.660 kg @ $1.65/kg 2.74
            
            text[[104, 745, 560, 775]]
            4612 PACINE GINGE MRJ
            
            text[[128, 766, 784, 805]]
            0.360 kg @ $6.59/kg 2.37
            
            text[[104, 790, 560, 821]]
            4750 COURGE POIVREE MRJ
            
            text[[128, 814, 784, 853]]
            1.210 kg @ $3.28/kg 3.97
            
            text[[104, 839, 720, 870]]
            4889 CORIANDRE MRJ 1.75
            
            text[[104, 860, 704, 895]]
            611124338907 CLEMENTINES 4LB MRJ 5.98
            
            text[[104, 882, 704, 915]]
            67117809001 COURONNE BROCOLI MRJ
            
            text[[78, 900, 720, 935]]
            31-JUINDE 1.48
            
            text[[104, 921, 704, 955]]
            061483G0144 ROY SAUC ITA FRT MRJ
            
            text[[104, 939, 704, 972]]
            06530503201 LAFLEUR BACON MRJ 10.00
            
            text[[104, 964, 704, 998]]
            2111290 CTITI SRLNG PORC MRJ 4.99
            """;

    MaxiReceiptParser parser;

    @BeforeEach
    void setUp() {
        parser = new MaxiReceiptParser();
    }

    @Test
    void givenGoodReceipt_whenParse_thenReturnDTOWithItemsAndAmount() {
        ReceiptDTO result = parser.parse(goodReceipt);

        assertNotNull(result);
        assertEquals(6, (int) result.getBarcodeAndAmount().get("4060"));
        assertEquals(1, (int) result.getBarcodeAndAmount().get("06310013785"));
    }

    @Test // this test fails for now
    void givenGoodReceipt_whenParse_thenReturnDTOWithAddress() {
        ReceiptDTO result = parser.parse(goodReceipt);

        assertNotEquals("Unknown", result.getAddress());
    }

    @Test
    void givenMaxiReceipt_whenCheckIfReceiptIsFromProvigo_thenReturnTrue() {
        boolean result = parser.isGoodCandidate(goodReceipt);

        assertTrue(result);
    }
}