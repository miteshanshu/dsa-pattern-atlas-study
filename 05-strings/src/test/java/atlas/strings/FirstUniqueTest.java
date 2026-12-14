package atlas.strings;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FirstUniqueTest {
    private static int unitOracle(String text) {
        for (int i = 0; i < text.length(); i++) {
            boolean unique = true;
            for (int j = 0; j < text.length(); j++) {
                if (i != j && text.charAt(i) == text.charAt(j)) unique = false;
            }
            if (unique) return i;
        }
        return -1;
    }

    // Manual decoding keeps the test independent of codePointAt and charCount.
    private static int decodedOracle(String text) {
        List<Integer> values = new ArrayList<>();
        List<Integer> offsets = new ArrayList<>();
        for (int i = 0; i < text.length(); i++) {
            offsets.add(i);
            int high = text.charAt(i);
            if (high >= 0xD800 && high <= 0xDBFF && i + 1 < text.length()) {
                int low = text.charAt(i + 1);
                if (low >= 0xDC00 && low <= 0xDFFF) {
                    values.add(0x10000 + (high - 0xD800) * 1024 + low - 0xDC00);
                    i++;
                    continue;
                }
            }
            values.add(high);
        }
        for (int i = 0; i < values.size(); i++) {
            boolean unique = true;
            for (int j = 0; j < values.size(); j++) {
                if (i != j && values.get(i).equals(values.get(j))) unique = false;
            }
            if (unique) return offsets.get(i);
        }
        return -1;
    }

    private static void checkUnits(String text) {
        assertEquals(unitOracle(text), FirstUnique.unitIndex(text));
        assertEquals(unitOracle(text), FirstUnique.unitIndexByRescanning(text));
        assertEquals(decodedOracle(text), FirstUnique.codePointOffset(text));
    }

    @Test void officialExamples() {
        FirstUniqueJudge judge = new FirstUniqueJudge();
        assertEquals(0, judge.firstUniqChar("leetcode"));
        assertEquals(2, judge.firstUniqChar("loveleetcode"));
        assertEquals(-1, judge.firstUniqChar("aabb"));
    }

    @Test void allTernaryInputsThroughEight() {
        int states = 1;
        for (int n = 0; n <= 8; n++, states *= 3) {
            for (int encoding = 0; encoding < states; encoding++) {
                StringBuilder text = new StringBuilder();
                int value = encoding;
                for (int i = 0; i < n; i++) { text.append((char) ('a' + value % 3)); value /= 3; }
                String s = text.toString();
                assertEquals(unitOracle(s), FirstUnique.lowercaseIndex(s));
                checkUnits(s);
            }
        }
    }

    @Test void arbitraryUnitsAgainstIndependentDecoding() {
        Random random = new Random(508);
        for (int trial = 0; trial < 2000; trial++) {
            char[] text = new char[random.nextInt(30)];
            for (int i = 0; i < text.length; i++) text[i] = (char) random.nextInt(65536);
            checkUnits(new String(text));
        }
    }

    @Test void surrogateHeavyInputs() {
        char[] alphabet = {'a', '\uD800', '\uD801', '\uDC00', '\uDC01'};
        Random random = new Random(387);
        for (int trial = 0; trial < 2000; trial++) {
            char[] text = new char[random.nextInt(24)];
            for (int i = 0; i < text.length; i++) text[i] = alphabet[random.nextInt(alphabet.length)];
            checkUnits(new String(text));
        }
    }

    @Test void codePointAndUnitAnswersAreNotInterchangeable() {
        String s = "\uD83D\uDE00\uD83D\uDE01\uD83D\uDE00";
        assertEquals(3, FirstUnique.unitIndex(s));
        assertEquals(2, FirstUnique.codePointOffset(s));
        assertEquals(4, FirstUnique.codePointOffset("\uD83D\uDE00\uD83D\uDE00a"));
        checkUnits(s);
    }

    @Test void fullValidationPrecedesEarlyUniqueAnswer() {
        for (String s : new String[] {"aB", "ab!", "a\uD800", "a\u00E9"}) {
            assertThrows(IllegalArgumentException.class, () -> FirstUnique.lowercaseIndex(s));
            checkUnits(s);
        }
    }

    @Test void nullRejectsEveryContract() {
        assertThrows(NullPointerException.class, () -> FirstUnique.lowercaseIndex(null));
        assertThrows(NullPointerException.class, () -> FirstUnique.unitIndex(null));
        assertThrows(NullPointerException.class, () -> FirstUnique.codePointOffset(null));
        assertThrows(NullPointerException.class, () -> FirstUnique.unitIndexByRescanning(null));
    }

    @Test void emptySingleAndRepeatedResults() {
        for (String s : new String[] {"", "a", "aa", "aabb", "bbaaac", "zxy"}) {
            checkUnits(s);
            assertEquals(unitOracle(s), FirstUnique.lowercaseIndex(s));
        }
        assertEquals(0, FirstUnique.lowercaseIndex("zaabb"));
        assertEquals(4, FirstUnique.lowercaseIndex("aabbz"));
    }

    @Test void completeUnitDomainAndNul() {
        char[] all = new char[65536];
        for (int i = 0; i < all.length; i++) all[i] = (char) i;
        String s = new String(all);
        assertEquals(0, FirstUnique.unitIndex(s));
        assertEquals(-1, FirstUnique.unitIndex(s + s));
        checkUnits("\0a\0bba");
    }

    @Test void largeCountsLateAnswerAndNoCrossCallState() {
        String repeated = "a".repeat(100000);
        assertEquals(-1, FirstUnique.lowercaseIndex(repeated));
        assertEquals(100000, FirstUnique.lowercaseIndex(repeated + "z"));
        assertEquals(-1, FirstUnique.unitIndex(repeated));
        assertEquals(0, FirstUnique.lowercaseIndex("a"));
        assertEquals(-1, FirstUnique.lowercaseIndex("aa"));
        assertEquals(0, FirstUnique.lowercaseIndex("a"));
    }
}
