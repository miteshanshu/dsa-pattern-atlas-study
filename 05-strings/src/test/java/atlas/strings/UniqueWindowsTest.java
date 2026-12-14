package atlas.strings;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class UniqueWindowsTest {
    private static void check(String value) {
        UniqueWindows.Range expected = UniqueWindows.byPairChecks(value);
        assertEquals(expected, UniqueWindows.bySet(value), value);
        assertEquals(expected, UniqueWindows.byLastSeen(value), value);
        assertEquals(value.substring(expected.start(), expected.end()).length(), expected.length());
    }
    @Test void officialExamples() {
        assertEquals(3, UniqueWindows.byLastSeen("abcabcbb").length());
        assertEquals(1, UniqueWindows.byLastSeen("bbbbb").length());
        assertEquals(3, UniqueWindows.byLastSeen("pwwkew").length());
    }
    @Test void earliestTiesAndStaleRepeats() {
        assertEquals(new UniqueWindows.Range(0, 2), UniqueWindows.byLastSeen("abba"));
        assertEquals(new UniqueWindows.Range(0, 3), UniqueWindows.bySet("abcabc"));
        for (String value : new String[]{"", "a", "aaaa", "abba", "tmmzuxt", "dvdf", " ", "a b!a", "\0a\0"}) check(value);
    }
    @Test void exhaustiveTernaryThroughEight() {
        for (int n = 0, count = 1; n <= 8; n++, count *= 3) {
            for (int encoded = 0; encoded < count; encoded++) {
                char[] chars = new char[n]; int x = encoded;
                for (int i = 0; i < n; i++) { chars[i] = (char)('a' + x % 3); x /= 3; }
                check(new String(chars));
            }
        }
    }
    @Test void randomFullUtf16() {
        Random random = new Random(510);
        for (int sample = 0; sample < 1200; sample++) {
            char[] chars = new char[random.nextInt(16)];
            for (int i = 0; i < chars.length; i++) chars[i] = (char)random.nextInt(65536);
            check(new String(chars));
        }
    }
    @Test void explicitUnicodeDifference() {
        String twoFaces = "\uD83D\uDE00\uD83D\uDE01";
        assertEquals(3, UniqueWindows.byLastSeen(twoFaces).length());
        assertEquals(2, UniqueWindows.codePointLength(twoFaces));
        assertEquals(1, UniqueWindows.codePointLength("\uD83D\uDE00\uD83D\uDE00"));
        assertEquals(2, UniqueWindows.codePointLength("e\u0301"));
        assertEquals(2, UniqueWindows.codePointLength("\uD800a\uD800"));
        assertEquals(0, UniqueWindows.codePointLength(""));
    }
    @Test void nulls() {
        assertThrows(NullPointerException.class, () -> UniqueWindows.bySet(null));
        assertThrows(NullPointerException.class, () -> UniqueWindows.byLastSeen(null));
        assertThrows(NullPointerException.class, () -> UniqueWindows.byPairChecks(null));
        assertThrows(NullPointerException.class, () -> UniqueWindows.codePointLength(null));
    }
    @Test void longRepeatedAndUniqueUnits() {
        String repeated = "a".repeat(100000);
        assertEquals(1, UniqueWindows.bySet(repeated).length());
        assertEquals(1, UniqueWindows.byLastSeen(repeated).length());
        char[] chars = new char[65536];
        for (int i = 0; i < chars.length; i++) chars[i] = (char)i;
        assertEquals(65536, UniqueWindows.bySet(new String(chars)).length());
        assertEquals(65536, UniqueWindows.byLastSeen(new String(chars)).length());
    }
    @Test void decodedAgainstIndependentRanges() {
        Random random = new Random(51017);
        int[] alphabet = {0, 97, 98, 0x301, 0x1f600, 0x1f601, 0xd800, 0xdc00};
        for (int sample = 0; sample < 1500; sample++) {
            StringBuilder builder = new StringBuilder();
            for (int i = random.nextInt(16); i > 0; i--) builder.appendCodePoint(alphabet[random.nextInt(alphabet.length)]);
            String value = builder.toString();
            int[] points = value.codePoints().toArray();
            int best = 0;
            for (int start = 0; start < points.length; start++) {
                java.util.Set<Integer> seen = new java.util.HashSet<>();
                for (int end = start; end < points.length && seen.add(points[end]); end++) {
                    best = Math.max(best, end - start + 1);
                }
            }
            assertEquals(best, UniqueWindows.codePointLength(value));
        }
    }
    @Test void adapterAndDeterminism() {
        UniqueWindowJudge judge = new UniqueWindowJudge();
        assertEquals(3, judge.lengthOfLongestSubstring("abcabcbb"));
        assertEquals(1, judge.lengthOfLongestSubstring("bbbbb"));
        assertEquals(3, judge.lengthOfLongestSubstring("pwwkew"));
        assertEquals(0, judge.lengthOfLongestSubstring(""));
        assertThrows(NullPointerException.class, () -> judge.lengthOfLongestSubstring(null));
        for (int i = 0; i < 10; i++) check("tmmzuxt");
    }
}
