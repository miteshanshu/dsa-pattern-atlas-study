package atlas.palindrome;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PalindromePracticeTest {
    @Test
    @DisplayName("345 example one answers AceCreIm")
    void vowelsExampleOne() {
        ReverseVowels345 solver = new ReverseVowels345();
        assertEquals("AceCreIm", solver.reverseVowels("IceCreAm"));
        assertEquals(2, solver.swaps());
    }

    @Test
    @DisplayName("345 example two answers leotcede")
    void vowelsExampleTwo() {
        assertEquals("leotcede", new ReverseVowels345().reverseVowels("leetcode"));
    }

    @Test
    @DisplayName("345 with no vowels answers the same string and swaps nothing")
    void vowelsNone() {
        ReverseVowels345 solver = new ReverseVowels345();
        assertEquals("xyz", solver.reverseVowels("xyz"));
        assertEquals(0, solver.swaps());
    }

    @Test
    @DisplayName("345 reverses a string that is all vowels")
    void vowelsAll() {
        assertEquals("uoiea", new ReverseVowels345().reverseVowels("aeiou"));
    }

    @Test
    @DisplayName("345 agrees with collecting the vowels and putting them back on two hundred random strings")
    void vowelsAgreement() {
        Random random = new Random(345);
        for (int round = 0; round < 200; round++) {
            String text = randomText(random, 1 + random.nextInt(12));
            assertEquals(reference(text), new ReverseVowels345().reverseVowels(text));
        }
    }

    @Test
    @DisplayName("131 example one answers the two partitions of aab")
    void partitionExampleOne() {
        List<List<String>> answer = new PalindromePartition131().partition("aab");
        Set<List<String>> got = new HashSet<>(answer);
        Set<List<String>> want = new HashSet<>(Arrays.asList(Arrays.asList("a", "a", "b"), Arrays.asList("aa", "b")));
        assertEquals(want, got);
    }

    @Test
    @DisplayName("131 example two answers the single partition of a")
    void partitionExampleTwo() {
        List<List<String>> answer = new PalindromePartition131().partition("a");
        assertEquals(1, answer.size());
        assertEquals(Arrays.asList("a"), answer.get(0));
    }

    @Test
    @DisplayName("131 on aaa answers all four partitions")
    void partitionAllSame() {
        List<List<String>> answer = new PalindromePartition131().partition("aaa");
        assertEquals(4, answer.size());
        for (List<String> parts : answer) {
            assertEquals("aaa", String.join("", parts));
        }
    }

    @Test
    @DisplayName("131 only ever returns pieces that are palindromes and that rebuild the string")
    void partitionShape() {
        Random random = new Random(131);
        for (int round = 0; round < 100; round++) {
            String text = randomLetters(random, 1 + random.nextInt(8));
            List<List<String>> answer = new PalindromePartition131().partition(text);
            for (List<String> parts : answer) {
                assertEquals(text, String.join("", parts));
                for (String piece : parts) {
                    assertTrue(isPalindrome(piece), piece);
                }
            }
        }
    }

    @Test
    @DisplayName("131 agrees with trying every cut mask on one hundred random strings")
    void partitionAgreement() {
        Random random = new Random(1310);
        for (int round = 0; round < 100; round++) {
            String text = randomLetters(random, 1 + random.nextInt(8));
            Set<List<String>> got = new HashSet<>(new PalindromePartition131().partition(text));
            assertEquals(referencePartitions(text), got);
        }
    }

    private static String randomText(Random random, int length) {
        String letters = "abcdeiouxyzIOUA";
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < length; i++) {
            out.append(letters.charAt(random.nextInt(letters.length())));
        }
        return out.toString();
    }

    private static String randomLetters(Random random, int length) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < length; i++) {
            out.append((char) ('a' + random.nextInt(3)));
        }
        return out.toString();
    }

    private static String reference(String text) {
        StringBuilder vowels = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            if ("aeiouAEIOU".indexOf(text.charAt(i)) >= 0) {
                vowels.append(text.charAt(i));
            }
        }
        vowels.reverse();
        StringBuilder out = new StringBuilder();
        int at = 0;
        for (int i = 0; i < text.length(); i++) {
            if ("aeiouAEIOU".indexOf(text.charAt(i)) >= 0) {
                out.append(vowels.charAt(at++));
            } else {
                out.append(text.charAt(i));
            }
        }
        return out.toString();
    }

    private static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private static Set<List<String>> referencePartitions(String text) {
        Set<List<String>> out = new HashSet<>();
        int cuts = text.length() - 1;
        for (int mask = 0; mask < (1 << cuts); mask++) {
            List<String> parts = new ArrayList<>();
            int start = 0;
            boolean ok = true;
            for (int i = 0; i < cuts; i++) {
                if ((mask & (1 << i)) != 0) {
                    String piece = text.substring(start, i + 1);
                    if (!isPalindrome(piece)) {
                        ok = false;
                        break;
                    }
                    parts.add(piece);
                    start = i + 1;
                }
            }
            if (ok) {
                String piece = text.substring(start);
                if (isPalindrome(piece)) {
                    parts.add(piece);
                    out.add(parts);
                }
            }
        }
        return out;
    }
}
