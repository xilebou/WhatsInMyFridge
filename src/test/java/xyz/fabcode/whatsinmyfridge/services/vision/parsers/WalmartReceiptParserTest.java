package xyz.fabcode.whatsinmyfridge.services.vision.parsers;

import static org.junit.jupiter.api.Assertions.*;

class WalmartReceiptParserTest {
    final static String goodReceipt = """
            text[[450, 0, 699, 31]]
            Veuillez remplir ce court sondage sur
            
            text[[474, 23, 679, 48]]
            la satisfaction de la clientèle à
            
            text[[437, 40, 711, 70]]
            **SURVEY.WALMART.CA**
            
            image[[412, 70, 499, 192]]
            
            text[[530, 75, 702, 119]]
            Courir la chance
            
            text[[528, 111, 702, 147]]
            de GAGNER 1 de
            
            text[[528, 145, 702, 181]]
            3 cartes-cadeaux
            
            text[[528, 177, 634, 212]]
            de 1000 $
            
            text[[444, 213, 711, 242]]
            Des engagements s'appliquent. Veuillez consulter
            
            text[[444, 235, 711, 262]]
            les règlements du contenu pour plus de précisions.
            
            text[[449, 273, 666, 298]]
            418-623-7339, gér. STEPHANE
            
            text[[469, 296, 626, 321]]
            1700 BOU. LEBOURCHEUF
            
            text[[424, 319, 666, 346]]
            VILLE DE QUEBEC, QC G2K 2M4
            
            text[[405, 342, 714, 371]]
            ST# 03074 OP# 009087 T# 87 TR# 00125
            
            text[[474, 394, 626, 413]]
            ARTICLES VENDUS 2
            
            text[[449, 417, 666, 440]]
            ECI 3661-2204 0671 5696 9056
            
            image[[407, 437, 714, 465]]
            
            text[[404, 465, 714, 490]]
            NISSIN BEEF 48978781404 5,77 80
            
            text[[404, 490, 714, 515]]
            DIN DES 605388930C90 0,23 8H
            
            text[[525, 543, 666, 564]]
            SOUS-TOTAL 6,00 $
            
            text[[567, 568, 666, 589]]
            TOTAL 6,00 $
            
            text[[537, 591, 666, 612]]
            VISA FINT 6,00 $
            
            text[[557, 616, 666, 637]]
            MONNAIE 0,00 $
            
            text[[401, 663, 696, 688]]
            VISA DESJARDINS ****** 4012 RF
            
            text[[401, 690, 416, 706]]
            1
            
            text[[415, 721, 559, 744]]
            6,00 $ ACHAT TOTAL
            
            text[[400, 748, 526, 769]]
            8 APPROB. 005197
            
            text[[400, 773, 529, 794]]
            NO RRN 001001634
            
            text[[400, 798, 606, 821]]
            10 TRANS- 346339619782097
            
            text[[400, 825, 546, 846]]
            VALIDATION-NEXU
            
            text[[400, 850, 546, 871]]
            PAIEMENT SERVICE-0
            
            text[[400, 901, 546, 922]]
            AID A0000000031010
            
            text[[400, 926, 546, 947]]
            TC 4D0179824398DE1
            
            text[[400, 951, 581, 972]]
            10 TERMINAL UHTU-01166C
            """;

}