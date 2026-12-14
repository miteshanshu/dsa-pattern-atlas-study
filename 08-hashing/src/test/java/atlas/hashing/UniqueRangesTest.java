package atlas.hashing;

import java.util.Arrays;
import java.util.Random;

/** Independent pairwise oracle for staged, not yet published code. */
class UniqueRangesTest {
    private static UniqueRanges.Range oracle(int[] a) {
        int start = 0, length = 0;
        for (int left = 0; left < a.length; left++) {
            for (int right = left + 1; right <= a.length; right++) {
                boolean valid = true;
                for (int i = left; i < right; i++) {
                    for (int j = i + 1; j < right; j++) if (a[i] == a[j]) valid = false;
                }
                if (valid && right - left > length) { start = left; length = right - left; }
            }
        }
        return new UniqueRanges.Range(start, start + length);
    }
    private static void check(int[] a) {
        int[] before = a.clone();
        var expected = oracle(a);
        if (!expected.equals(UniqueRanges.byFreshSets(a)) || !expected.equals(UniqueRanges.byFrequencies(a))
                || !expected.equals(UniqueRanges.byLastSeen(a)) || !Arrays.equals(a, before))
            throw new AssertionError(Arrays.toString(a));
    }
    private static void text(String s) {
        int[] points = s.codePoints().toArray();
        var expected = oracle(points);
        int start = s.offsetByCodePoints(0, expected.start());
        int end = s.offsetByCodePoints(0, expected.end());
        var actual = UniqueRanges.byDecodedCodePoints(s);
        if (actual.startUtf16() != start || actual.endUtf16() != end || actual.codePoints() != expected.length())
            throw new AssertionError("codepoint range mismatch");
        if (s.substring(start, end).codePoints().distinct().count() != actual.codePoints())
            throw new AssertionError("slice not distinct");
    }
    @org.junit.jupiter.api.Test
    void independentOracleCases() {
        int arrays = 0;
        for (int n = 0; n <= 9; n++) {
            int count = 1;
            for (int i = 0; i < n; i++) count *= 3;
            for (int mask = 0; mask < count; mask++) {
                int[] a = new int[n]; int v = mask;
                for (int i = 0; i < n; i++) { a[i] = v % 3 - 1; v /= 3; }
                check(a); arrays++;
            }
        }
        Random random = new Random(8132026L);
        int[] alphabet = {0, 97, 98, 0x1f600, 0x1f642, 0x0301, 0xd800, 0xdc00, 0x200d};
        for (int test = 0; test < 10000; test++) {
            int[] a = new int[random.nextInt(16)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt();
            if (a.length > 2 && test % 2 == 0) a[a.length - 1] = a[0];
            check(a); arrays++;
            StringBuilder s = new StringBuilder();
            int n = random.nextInt(14);
            for (int i = 0; i < n; i++) s.appendCodePoint(alphabet[random.nextInt(alphabet.length)]);
            text(s.toString());
        }
        for (String s : new String[]{"", "abba", "tmmzuxt", "pwwkew", "a\u0301a", "\ud83d\ude00\ud83d\ude42", "\ud800a\ud800", "\u0000\u0000"}) text(s);
        check(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE});
        int[] longInput = new int[200000];
        for (int i = 0; i < longInput.length; i++) longInput[i] = i;
        if (UniqueRanges.byFrequencies(longInput).length() != longInput.length || UniqueRanges.byLastSeen(longInput).length() != longInput.length) throw new AssertionError("long");
        for (Runnable r : new Runnable[]{() -> UniqueRanges.byFreshSets(null), () -> UniqueRanges.byFrequencies(null), () -> UniqueRanges.byLastSeen(null), () -> UniqueRanges.byDecodedCodePoints(null)}) {
            try { r.run(); throw new AssertionError("null accepted"); } catch (NullPointerException expected) { }
        }
        System.out.println("PASS arrays=" + arrays + ";text=10008;long=200000;null=4;inputs unchanged");
    }
}
