package atlas.strings;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class RunLengthCompressionTest {
    // Independent oracle: accumulate explicit groups, then format each group's size.
    private static List<List<Character>> groups(char[] input) {
        List<List<Character>> groups = new ArrayList<>();
        for (char value : input) {
            if (groups.isEmpty() || groups.get(groups.size() - 1).get(0) != value)
                groups.add(new ArrayList<>());
            groups.get(groups.size() - 1).add(value);
        }
        return groups;
    }

    private static void check(char[] input) {
        char[] original = input.clone();
        StringBuilder expected = new StringBuilder();
        List<RunLengthCompression.Run> expectedRuns = new ArrayList<>();
        int power = 0;
        for (List<Character> group : groups(input)) {
            expected.append(group.get(0));
            if (group.size() > 1) expected.append(group.size());
            expectedRuns.add(new RunLengthCompression.Run(group.get(0), group.size()));
            power = Math.max(power, group.size());
        }
        char[] allocated = RunLengthCompression.allocated(input);
        assertEquals(expected.toString(), new String(allocated));
        assertArrayEquals(original, input);
        assertNotSame(input, allocated);
        var runs = RunLengthCompression.runs(input);
        assertEquals(expectedRuns, runs);
        assertArrayEquals(original, input);
        assertArrayEquals(input, RunLengthCompression.expand(runs));
        assertEquals(power, RunLengthCompression.longestRun(new String(input)));
        char[] copy = input.clone();
        int length = RunLengthCompression.inPlace(copy);
        assertTrue(length >= 0 && length <= input.length);
        assertEquals(expected.toString(), new String(copy, 0, length));
        assertArrayEquals(original, input);
    }

    @Test void official443Examples() {
        check("aabbccc".toCharArray());
        check("a".toCharArray());
        check("abbbbbbbbbbbb".toCharArray());
        char[] a = "aabbccc".toCharArray();
        assertEquals(6, CompressionJudge.compress(a));
        assertEquals("a2b2c3", new String(a, 0, 6));
        char[] b = "abbbbbbbbbbbb".toCharArray();
        assertEquals(4, CompressionJudge.compress(b));
        assertEquals("ab12", new String(b, 0, 4));
    }

    @Test void official1446Examples() {
        assertEquals(2, CompressionJudge.maxPower("leetcode"));
        assertEquals(5, CompressionJudge.maxPower("abbcccddddeeeeedcba"));
    }

    @Test void allSmallInputsIncludingDigits() {
        char[] alphabet = {'a', '1', '#'};
        for (int length = 0, combinations = 1; length <= 8; length++, combinations *= 3) {
            for (int mask = 0; mask < combinations; mask++) {
                char[] input = new char[length];
                int value = mask;
                for (int i = 0; i < length; i++) {
                    input[i] = alphabet[value % 3];
                    value /= 3;
                }
                check(input);
            }
        }
    }

    @Test void seededFullCodeUnitInputs() {
        Random random = new Random(516443L);
        for (int trial = 0; trial < 700; trial++) {
            char[] input = new char[random.nextInt(260)];
            for (int i = 0; i < input.length; i++)
                input[i] = i > 0 && random.nextBoolean() ? input[i - 1] : (char) random.nextInt(65536);
            check(input);
        }
    }

    @Test void digitBoundariesAndLongRuns() {
        for (int length : new int[]{1, 2, 9, 10, 11, 99, 100, 101, 999, 1000, 1999, 2000, 10000}) {
            char[] input = new char[length];
            Arrays.fill(input, '7');
            check(input);
        }
        check(("x".repeat(100) + "y".repeat(10) + "z".repeat(999) + "w").toCharArray());
    }

    @Test void emptySingletonAlternatingAndTailContract() {
        check(new char[0]);
        check(new char[]{'\0'});
        check("ababababab".toCharArray());
        char[] input = "aaaa".toCharArray();
        int length = RunLengthCompression.inPlace(input);
        assertEquals(2, length);
        assertEquals("a4", new String(input, 0, length));
        // The tail is deliberately not cleared or interpreted as encoded output.
        assertEquals('a', input[3]);
    }

    @Test void judgeNotationIsNotAUniversalCodec() {
        char[] first = RunLengthCompression.allocated("a12".toCharArray());
        char[] second = RunLengthCompression.allocated("aaaaaaaaaaaa".toCharArray());
        assertArrayEquals(first, second);
        assertNotEquals(RunLengthCompression.runs("a12".toCharArray()),
                RunLengthCompression.runs("aaaaaaaaaaaa".toCharArray()));
    }

    @Test void codeUnitsAreNotCodePoints() {
        check("\uD83D\uDE00\uD83D\uDE00".toCharArray());
        assertEquals(4, RunLengthCompression.runs("\uD83D\uDE00\uD83D\uDE00".toCharArray()).size());
        assertEquals(1, RunLengthCompression.longestRun("\uD83D\uDE00\uD83D\uDE00"));
        check(new char[]{'\uD83D', '\uD83D', '\uDE00', '\uDE00'});
    }

    @Test void structuredOwnershipAndAdjacentRuns() {
        char[] input = "aab".toCharArray();
        var runs = RunLengthCompression.runs(input);
        input[0] = 'z';
        assertEquals(List.of(new RunLengthCompression.Run('a', 2), new RunLengthCompression.Run('b', 1)), runs);
        assertThrows(UnsupportedOperationException.class, () -> runs.add(new RunLengthCompression.Run('x', 1)));
        char[] expanded = RunLengthCompression.expand(runs);
        expanded[0] = 'x';
        assertEquals('a', RunLengthCompression.expand(runs)[0]);
        assertArrayEquals("aaa".toCharArray(), RunLengthCompression.expand(List.of(
                new RunLengthCompression.Run('a', 1), new RunLengthCompression.Run('a', 2))));
    }

    @Test void invalidStructuredRunsAndOverflow() {
        assertThrows(IllegalArgumentException.class, () -> new RunLengthCompression.Run('a', 0));
        assertThrows(IllegalArgumentException.class, () -> new RunLengthCompression.Run('a', -1));
        assertThrows(NullPointerException.class, () -> RunLengthCompression.expand(Arrays.asList((RunLengthCompression.Run) null)));
        assertThrows(ArithmeticException.class, () -> RunLengthCompression.expand(List.of(
                new RunLengthCompression.Run('a', Integer.MAX_VALUE), new RunLengthCompression.Run('b', 1))));
    }

    @Test void nullContracts() {
        assertThrows(NullPointerException.class, () -> RunLengthCompression.allocated(null));
        assertThrows(NullPointerException.class, () -> RunLengthCompression.inPlace(null));
        assertThrows(NullPointerException.class, () -> RunLengthCompression.runs(null));
        assertThrows(NullPointerException.class, () -> RunLengthCompression.expand(null));
        assertThrows(NullPointerException.class, () -> RunLengthCompression.longestRun(null));
        assertThrows(NullPointerException.class, () -> CompressionJudge.compress(null));
        assertThrows(NullPointerException.class, () -> CompressionJudge.maxPower(null));
    }

    @Test void officialBoundsAndValidationBeforeMutation() {
        char[] large = new char[2001];
        Arrays.fill(large, 'a');
        char[] original = large.clone();
        assertThrows(IllegalArgumentException.class, () -> CompressionJudge.compress(large));
        assertArrayEquals(original, large);
        assertThrows(IllegalArgumentException.class, () -> CompressionJudge.compress(new char[0]));
        char[] maximum = "z".repeat(2000).toCharArray();
        assertEquals(5, CompressionJudge.compress(maximum));
        assertEquals("z2000", new String(maximum, 0, 5));
        assertEquals(500, CompressionJudge.maxPower("x".repeat(500)));
        assertThrows(IllegalArgumentException.class, () -> CompressionJudge.maxPower(""));
        assertThrows(IllegalArgumentException.class, () -> CompressionJudge.maxPower("a".repeat(501)));
        assertThrows(IllegalArgumentException.class, () -> CompressionJudge.maxPower("aA"));
    }
}
