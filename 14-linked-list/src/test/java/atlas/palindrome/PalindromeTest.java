package atlas.palindrome;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PalindromeTest {
    private static PNode odd() {
        return PNodeList.of(1, 2, 3, 4, 3, 2, 1);
    }

    @Test
    @DisplayName("the array route reads the odd chain once and compares three pairs")
    void arrayRoute() {
        PalindromeChecker checker = new PalindromeChecker();
        assertTrue(checker.byArray(odd()));
        assertEquals(7, checker.moves());
        assertEquals(3, checker.comparisons());
    }

    @Test
    @DisplayName("the stack route reads the chain twice and compares the same three pairs")
    void stackRoute() {
        PalindromeChecker checker = new PalindromeChecker();
        assertTrue(checker.byStack(odd()));
        assertEquals(14, checker.moves());
        assertEquals(3, checker.comparisons());
    }

    @Test
    @DisplayName("the reversed half route answers true on the odd chain")
    void halfRoute() {
        assertTrue(new PalindromeChecker().byReversedHalf(odd()));
    }

    @Test
    @DisplayName("the reversed half route costs twenty two moves, eight writes and four comparisons")
    void halfCosts() {
        PalindromeChecker checker = new PalindromeChecker();
        checker.byReversedHalf(odd());
        assertEquals(22, checker.moves());
        assertEquals(8, checker.writes());
        assertEquals(4, checker.comparisons());
    }

    @Test
    @DisplayName("the even chain costs eighteen moves, six writes and three comparisons")
    void evenChain() {
        PalindromeChecker checker = new PalindromeChecker();
        assertTrue(checker.byReversedHalf(PNodeList.of(1, 2, 3, 3, 2, 1)));
        assertEquals(18, checker.moves());
        assertEquals(6, checker.writes());
        assertEquals(3, checker.comparisons());
    }

    @Test
    @DisplayName("skipping the restore halves the writes")
    void withoutRestore() {
        PalindromeChecker checker = new PalindromeChecker();
        assertTrue(checker.byReversedHalf(PNodeList.of(1, 2, 3, 3, 2, 1), false));
        assertEquals(3, checker.writes());
    }

    @Test
    @DisplayName("a chain that breaks near the middle answers false after three comparisons")
    void brokenChain() {
        PalindromeChecker checker = new PalindromeChecker();
        assertFalse(checker.byReversedHalf(PNodeList.of(1, 2, 3, 4, 2, 1)));
        assertEquals(3, checker.comparisons());
    }

    @Test
    @DisplayName("a single node is a palindrome and still costs one reverse and one restore")
    void singleNode() {
        PalindromeChecker checker = new PalindromeChecker();
        assertTrue(checker.byReversedHalf(PNodeList.of(5)));
        assertEquals(2, checker.writes());
    }

    @Test
    @DisplayName("all three routes agree with the array reference on two hundred random chains")
    void agreement() {
        Random random = new Random(1417);
        for (int round = 0; round < 200; round++) {
            int length = 1 + random.nextInt(12);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) {
                values[i] = random.nextInt(4);
            }
            boolean expected = PalindromeOracle.isPalindrome(values);
            assertEquals(expected, new PalindromeChecker().byArray(PNodeList.of(values)));
            assertEquals(expected, new PalindromeChecker().byStack(PNodeList.of(values)));
            assertEquals(expected, new PalindromeChecker().byReversedHalf(PNodeList.of(values)));
        }
    }

    @Test
    @DisplayName("the restore puts the chain back in its original order")
    void chainRestored() {
        int[] values = {1, 2, 3, 4, 3, 2, 1};
        PNode chain = PNodeList.of(values);
        assertTrue(new PalindromeChecker().byReversedHalf(chain));
        assertArrayEquals(values, PNodeList.values(chain));
    }
}
