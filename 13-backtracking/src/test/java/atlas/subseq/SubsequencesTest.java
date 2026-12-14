package atlas.subseq;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SubsequencesTest {
    @Test
    void allOfThreeCharactersGivesEightAnswers() {
        Subsequences.Result result = Subsequences.all("aba");
        assertEquals(8, result.subsequences().size());
        assertEquals(15, result.calls());
        assertEquals(3, result.depth());
        assertEquals(6, Subsequences.distinct("aba").size());
        assertEquals(6, Subsequences.distinctCount("aba"));
    }

    @Test
    void callsAndDepthFollowTheFormulaForEveryLength() {
        for (int length = 0; length <= Subsequences.LIMIT; length++) {
            String text = "a".repeat(length);
            Subsequences.Result result = Subsequences.all(text);
            assertEquals(1 << length, result.subsequences().size());
            assertEquals(Subsequences.callsFormula(length), result.calls());
            assertEquals(length, result.depth());
        }
    }

    @Test
    void distinctCountAgreesWithTheMaskOracle() {
        Random random = new Random(1061);
        for (int round = 0; round < 300; round++) {
            int length = random.nextInt(13);
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) {
                text.append((char) ('a' + random.nextInt(3)));
            }
            assertEquals(SubseqOracle.distinctCount(text.toString()), Subsequences.distinctCount(text.toString()), text.toString());
            assertEquals(SubseqOracle.allByMask(text.toString()).size(), Subsequences.distinct(text.toString()).size() + 1, text.toString());
        }
    }

    @Test
    void rejectsMissingAndTooLongTexts() {
        assertThrows(IllegalArgumentException.class, () -> Subsequences.all(null));
        assertThrows(IllegalArgumentException.class, () -> Subsequences.all("a".repeat(Subsequences.LIMIT + 1)));
        assertThrows(IllegalArgumentException.class, () -> Subsequences.trace("a".repeat(Subsequences.LIMIT + 1)));
        assertThrows(IllegalArgumentException.class, () -> Subsequences.callsFormula(-1));
        Subsequences.Result empty = Subsequences.all("");
        assertEquals(1, empty.subsequences().size());
        assertEquals(1, empty.calls());
        assertEquals(0, empty.depth());
        assertEquals(1, Subsequences.callsFormula(0));
    }

    @Test
    void traceShowsTheDecisions() {
        List<String> lines = Subsequences.trace("ab");
        assertEquals(7, lines.size());
        assertTrue(lines.contains("answer "));
        assertTrue(lines.contains("skip a at position 0"));
        assertTrue(lines.contains("skip b at position 1"));
        assertTrue(lines.contains("answer ab"));
    }
}
