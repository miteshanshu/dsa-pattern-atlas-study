package atlas.sudoku;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import org.junit.jupiter.api.Test;

class SudokuPracticeTest {
    @Test
    void latinSquareOfficialCases() {
        assertTrue(LatinSquare.checkValid(new int[][] {{1, 2, 3}, {3, 1, 2}, {2, 3, 1}}));
        assertFalse(LatinSquare.checkValid(new int[][] {{1, 1, 1}, {1, 2, 3}, {1, 2, 3}}));
        assertTrue(LatinSquare.checkValid(new int[][] {{1}}));
        assertFalse(LatinSquare.checkValid(new int[][] {{2}}));
        assertThrows(IllegalArgumentException.class, () -> LatinSquare.checkValid(null));
        assertThrows(IllegalArgumentException.class, () -> LatinSquare.checkValid(new int[][] {{1, 2}, {1}}));
    }

    @Test
    void latinSquareAgreesWithASetCount() {
        Random random = new Random(4070);
        for (int round = 0; round < 200; round++) {
            int n = 1 + random.nextInt(5);
            int[][] matrix = new int[n][n];
            for (int row = 0; row < n; row++) {
                for (int column = 0; column < n; column++) {
                    matrix[row][column] = 1 + random.nextInt(n);
                }
            }
            assertEquals(setsCoverOneToN(matrix), LatinSquare.checkValid(matrix), Arrays.deepToString(matrix));
        }
    }

    private static boolean setsCoverOneToN(int[][] matrix) {
        int n = matrix.length;
        Set<Integer> wanted = new TreeSet<>();
        for (int value = 1; value <= n; value++) {
            wanted.add(value);
        }
        for (int row = 0; row < n; row++) {
            Set<Integer> seen = new TreeSet<>();
            for (int column = 0; column < n; column++) {
                seen.add(matrix[row][column]);
            }
            if (!seen.equals(wanted)) {
                return false;
            }
        }
        for (int column = 0; column < n; column++) {
            Set<Integer> seen = new TreeSet<>();
            for (int row = 0; row < n; row++) {
                seen.add(matrix[row][column]);
            }
            if (!seen.equals(wanted)) {
                return false;
            }
        }
        return true;
    }

    @Test
    void consecutiveDigitsOfficialCases() {
        assertArrayEquals(new int[] {181, 292, 707, 818, 929}, ConsecutiveDigits.numsSameConsecDiff(3, 7));
        int[] n2k1 = ConsecutiveDigits.numsSameConsecDiff(2, 1);
        assertEquals(17, n2k1.length);
        assertEquals(10, n2k1[0]);
        assertEquals(98, n2k1[n2k1.length - 1]);
        assertArrayEquals(new int[] {11, 22, 33, 44, 55, 66, 77, 88, 99}, ConsecutiveDigits.numsSameConsecDiff(2, 0));
        assertEquals(9, ConsecutiveDigits.numsSameConsecDiff(1, 5).length);
        assertThrows(IllegalArgumentException.class, () -> ConsecutiveDigits.numsSameConsecDiff(0, 3));
        assertThrows(IllegalArgumentException.class, () -> ConsecutiveDigits.numsSameConsecDiff(3, 10));
    }

    @Test
    void consecutiveDigitsAgreesWithABruteForce() {
        for (int n = 2; n <= 4; n++) {
            for (int k = 0; k <= 9; k++) {
                List<Integer> wanted = new ArrayList<>();
                int from = (int) Math.pow(10, n - 1);
                int to = (int) Math.pow(10, n);
                for (int value = from; value < to; value++) {
                    String digits = Integer.toString(value);
                    boolean fits = true;
                    for (int index = 1; index < digits.length(); index++) {
                        if (Math.abs(digits.charAt(index) - digits.charAt(index - 1)) != k) {
                            fits = false;
                            break;
                        }
                    }
                    if (fits) {
                        wanted.add(value);
                    }
                }
                int[] out = ConsecutiveDigits.numsSameConsecDiff(n, k);
                assertEquals(wanted.size(), out.length, "n " + n + " k " + k);
                for (int index = 0; index < out.length; index++) {
                    assertEquals((int) wanted.get(index), out[index], "n " + n + " k " + k);
                }
            }
        }
    }

    @Test
    void verbalArithmeticOfficialCases() {
        assertTrue(VerbalArithmetic.isSolvable(new String[] {"SEND", "MORE"}, "MONEY"));
        assertTrue(VerbalArithmetic.isSolvable(new String[] {"SIX", "SEVEN", "SEVEN"}, "TWENTY"));
        assertFalse(VerbalArithmetic.isSolvable(new String[] {"LEET", "CODE"}, "POINT"));
        assertTrue(VerbalArithmetic.isSolvable(new String[] {"A", "B"}, "C"));
        assertFalse(VerbalArithmetic.isSolvable(new String[] {"AB"}, "A"));
        assertThrows(IllegalArgumentException.class, () -> VerbalArithmetic.isSolvable(new String[] {}, "A"));
        assertThrows(IllegalArgumentException.class, () -> VerbalArithmetic.isSolvable(new String[] {"A"}, ""));
    }

    @Test
    void verbalArithmeticAgreesWithPermutationSearch() {
        Random random = new Random(4071);
        int checked = 0;
        while (checked < 40) {
            int letters = 2 + random.nextInt(4);
            StringBuilder pool = new StringBuilder();
            for (int index = 0; index < letters; index++) {
                pool.append((char) ('A' + index));
            }
            String result = word(pool.toString(), random, 1);
            String[] words = new String[1 + random.nextInt(2)];
            boolean possible = true;
            for (int index = 0; index < words.length; index++) {
                words[index] = word(pool.toString(), random, 1);
                if (words[index].length() > result.length()) {
                    possible = false;
                }
            }
            boolean wanted = possible && permutationSearch(words, result);
            assertEquals(wanted, VerbalArithmetic.isSolvable(words, result),
                Arrays.toString(words) + " = " + result);
            checked++;
        }
    }

    private static String word(String pool, Random random, int least) {
        int length = least + random.nextInt(3);
        StringBuilder out = new StringBuilder();
        for (int index = 0; index < length; index++) {
            out.append(pool.charAt(random.nextInt(pool.length())));
        }
        return out.toString();
    }

    private static boolean permutationSearch(String[] words, String result) {
        TreeSet<Character> letters = new TreeSet<>();
        for (String word : words) {
            for (char letter : word.toCharArray()) {
                letters.add(letter);
            }
        }
        for (char letter : result.toCharArray()) {
            letters.add(letter);
        }
        List<Character> order = new ArrayList<>(letters);
        int[] digit = new int[26];
        java.util.Arrays.fill(digit, -1);
        return assign(order, 0, digit, new boolean[10], words, result);
    }

    private static boolean assign(List<Character> order, int at, int[] digit, boolean[] used, String[] words, String result) {
        if (at == order.size()) {
            return true;
        }
        char letter = order.get(at);
        for (int value = 0; value <= 9; value++) {
            if (used[value]) {
                continue;
            }
            digit[letter - 'A'] = value;
            used[value] = true;
            if (fitsSoFar(words, result, digit) && assign(order, at + 1, digit, used, words, result)) {
                return true;
            }
            used[value] = false;
            digit[letter - 'A'] = -1;
        }
        return false;
    }

    private static boolean fitsSoFar(String[] words, String result, int[] digit) {
        for (String word : words) {
            if (digit[word.charAt(0) - 'A'] == 0) {
                return false;
            }
        }
        if (digit[result.charAt(0) - 'A'] == 0) {
            return false;
        }
        long sum = 0;
        boolean complete = true;
        for (String word : words) {
            long value = 0;
            for (char letter : word.toCharArray()) {
                int held = digit[letter - 'A'];
                if (held < 0) {
                    complete = false;
                    break;
                }
                value = value * 10 + held;
            }
            sum += value;
        }
        long target = 0;
        for (char letter : result.toCharArray()) {
            int held = digit[letter - 'A'];
            if (held < 0) {
                complete = false;
                break;
            }
            target = target * 10 + held;
        }
        return !complete || sum == target;
    }
}
