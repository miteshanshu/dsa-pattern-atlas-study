package atlas.kgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class KGroupPracticeTest {
    @Test
    @DisplayName("917 example one swaps the two letters and leaves the hyphen")
    void lettersOne() {
        ReverseOnlyLetters917 solver = new ReverseOnlyLetters917();
        assertEquals("dc-ba", solver.reverseOnlyLetters("ab-cd"));
        assertEquals(2, solver.swaps());
    }

    @Test
    @DisplayName("917 example two keeps both cases and every hyphen")
    void lettersTwo() {
        assertEquals("j-Ih-gfE-dCba", new ReverseOnlyLetters917().reverseOnlyLetters("a-bC-dEf-ghIj"));
    }

    @Test
    @DisplayName("917 example three leaves the digits and punctuation in place")
    void lettersThree() {
        assertEquals("Qedo1ct-eeLg=ntse-T!", new ReverseOnlyLetters917().reverseOnlyLetters("Test1ng-Leet=code-Q!"));
    }

    @Test
    @DisplayName("917 with no letters answers the same string and swaps nothing")
    void lettersNone() {
        ReverseOnlyLetters917 solver = new ReverseOnlyLetters917();
        assertEquals("1-2=3!", solver.reverseOnlyLetters("1-2=3!"));
        assertEquals(0, solver.swaps());
    }

    @Test
    @DisplayName("917 agrees with collecting the letters and putting them back on two hundred random strings")
    void lettersAgreement() {
        Random random = new Random(917);
        String pool = "abcXYZ019-!=";
        for (int round = 0; round < 200; round++) {
            int length = 1 + random.nextInt(12);
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) {
                text.append(pool.charAt(random.nextInt(pool.length())));
            }
            assertEquals(referenceLetters(text.toString()), new ReverseOnlyLetters917().reverseOnlyLetters(text.toString()));
        }
    }

    @Test
    @DisplayName("1528 example one restores the word")
    void shuffleOne() {
        assertEquals("leetcode", new ShuffleString1528().restoreString("codeleet", new int[] {4, 5, 6, 7, 0, 2, 1, 3}));
    }

    @Test
    @DisplayName("1528 with the identity order answers the same string")
    void shuffleIdentity() {
        assertEquals("abc", new ShuffleString1528().restoreString("abc", new int[] {0, 1, 2}));
    }

    @Test
    @DisplayName("1528 with a reversed order answers the reversed string")
    void shuffleReversed() {
        assertEquals("dcba", new ShuffleString1528().restoreString("abcd", new int[] {3, 2, 1, 0}));
    }

    @Test
    @DisplayName("1528 puts every character at the position its index names")
    void shufflePositions() {
        String s = "codeleet";
        int[] indices = {4, 5, 6, 7, 0, 2, 1, 3};
        String answer = new ShuffleString1528().restoreString(s, indices);
        for (int i = 0; i < s.length(); i++) {
            assertEquals(s.charAt(i), answer.charAt(indices[i]));
        }
    }

    @Test
    @DisplayName("1528 agrees with writing by index on two hundred random permutations")
    void shuffleAgreement() {
        Random random = new Random(1528);
        for (int round = 0; round < 200; round++) {
            int n = 1 + random.nextInt(9);
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < n; i++) {
                text.append((char) ('a' + random.nextInt(6)));
            }
            int[] order = permutation(n, random);
            char[] want = new char[n];
            for (int i = 0; i < n; i++) {
                want[order[i]] = text.charAt(i);
            }
            assertEquals(new String(want), new ShuffleString1528().restoreString(text.toString(), order));
        }
    }

    private static int[] permutation(int n, Random random) {
        int[] order = new int[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        for (int i = n - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int swap = order[i];
            order[i] = order[j];
            order[j] = swap;
        }
        return order;
    }

    private static String referenceLetters(String text) {
        StringBuilder letters = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            if (Character.isLetter(text.charAt(i))) {
                letters.append(text.charAt(i));
            }
        }
        letters.reverse();
        StringBuilder out = new StringBuilder();
        int at = 0;
        for (int i = 0; i < text.length(); i++) {
            if (Character.isLetter(text.charAt(i))) {
                out.append(letters.charAt(at++));
            } else {
                out.append(text.charAt(i));
            }
        }
        return out.toString();
    }
}
