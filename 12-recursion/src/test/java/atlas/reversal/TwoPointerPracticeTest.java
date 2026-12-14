package atlas.reversal;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class TwoPointerPracticeTest {
    @Test
    void flippingImageExamplesAndTheCellOracle() {
        int[][] one = {{1, 1, 0}, {1, 0, 1}, {0, 0, 0}};
        assertArrayEquals(new int[][] {{1, 0, 0}, {0, 1, 0}, {1, 1, 1}}, new FlippingImage().flipAndInvertImage(one));
        int[][] two = {{1, 1, 0, 0}, {1, 0, 0, 1}, {0, 1, 1, 1}, {1, 0, 1, 0}};
        assertArrayEquals(new int[][] {{1, 1, 0, 0}, {0, 1, 1, 0}, {0, 0, 0, 1}, {1, 0, 1, 0}}, new FlippingImage().flipAndInvertImage(two));
        int[][] single = {{0}};
        assertArrayEquals(new int[][] {{1}}, new FlippingImage().flipAndInvertImage(single));
        Random r = new Random(832);
        for (int n = 1; n <= 20; n++) {
            for (int rep = 0; rep < 50; rep++) {
                int[][] image = new int[n][n];
                for (int[] row : image) for (int j = 0; j < n; j++) row[j] = r.nextInt(2);
                int[][] copy = new int[n][];
                for (int i = 0; i < n; i++) copy[i] = image[i].clone();
                assertArrayEquals(TwoPointerOracle.flipByCells(image), new FlippingImage().flipAndInvertImage(copy), "n=" + n);
            }
        }
    }

    @Test
    void parenthesesExamplesAndTheStackOracle() {
        assertEquals("dcba", new ReverseParentheses().reverseParentheses("(abcd)"));
        assertEquals("iloveu", new ReverseParentheses().reverseParentheses("(u(love)i)"));
        assertEquals("leetcode", new ReverseParentheses().reverseParentheses("(ed(et(oc))el)"));
        assertEquals("abc", new ReverseParentheses().reverseParentheses("abc"));
        assertEquals("", new ReverseParentheses().reverseParentheses("()"));
        Random r = new Random(1190);
        for (int rep = 0; rep < 3000; rep++) {
            String s = randomBalanced(r, 1 + r.nextInt(40));
            assertEquals(TwoPointerOracle.parenthesesByStack(s), new ReverseParentheses().reverseParentheses(s), s);
        }
        String deep = "(".repeat(1000) + "ab" + ")".repeat(1000);
        assertEquals(TwoPointerOracle.parenthesesByStack(deep), new ReverseParentheses().reverseParentheses(deep));
    }

    private static String randomBalanced(Random r, int pairsAndLetters) {
        StringBuilder sb = new StringBuilder();
        int open = 0;
        for (int i = 0; i < pairsAndLetters; i++) {
            int pick = r.nextInt(3);
            if (pick == 0) { sb.append('('); open++; }
            else if (pick == 1 && open > 0) { sb.append(')'); open--; }
            else sb.append((char) ('a' + r.nextInt(4)));
        }
        while (open-- > 0) sb.append(')');
        return sb.toString();
    }

    @Test
    void removeBoxesExamplesAndTheExhaustiveSearch() {
        assertEquals(23, new RemoveBoxes().removeBoxes(new int[] {1, 3, 2, 2, 2, 3, 4, 3, 1}));
        assertEquals(9, new RemoveBoxes().removeBoxes(new int[] {1, 1, 1}));
        assertEquals(1, new RemoveBoxes().removeBoxes(new int[] {1}));
        Random r = new Random(546);
        for (int rep = 0; rep < 600; rep++) {
            int n = 1 + r.nextInt(8);
            int[] boxes = new int[n];
            for (int i = 0; i < n; i++) boxes[i] = 1 + r.nextInt(3);
            assertEquals(TwoPointerOracle.removeBoxesBySearch(boxes), new RemoveBoxes().removeBoxes(boxes), java.util.Arrays.toString(boxes));
        }
    }

    @Test
    void removeBoxesLargeCasesWithKnownAnswers() {
        int[] same = new int[100];
        java.util.Arrays.fill(same, 7);
        assertEquals(10000, new RemoveBoxes().removeBoxes(same));
        int[] distinct = new int[100];
        for (int i = 0; i < 100; i++) distinct[i] = i + 1;
        assertEquals(100, new RemoveBoxes().removeBoxes(distinct));
        int[] alternating = new int[100];
        for (int i = 0; i < 100; i++) alternating[i] = 1 + i % 2;
        assertEquals(50 + 2500, new RemoveBoxes().removeBoxes(alternating));
    }
}
