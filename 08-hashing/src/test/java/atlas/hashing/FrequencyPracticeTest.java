package atlas.hashing;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;
import java.util.TreeMap;
import java.util.TreeSet;
import org.junit.jupiter.api.Test;
import atlas.hashing.adapters.countanagram.CountAnagram242;
import atlas.hashing.adapters.counttopk.CountTopK347;
import atlas.hashing.adapters.countwindow.CountWindow76;

class FrequencyPracticeTest {
    @Test void officialExamples() {
        var anagram = new CountAnagram242();
        assertTrue(anagram.isAnagram("anagram", "nagaram"));
        assertFalse(anagram.isAnagram("rat", "car"));
        var top = new CountTopK347();
        int[] result = top.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2);
        Arrays.sort(result);
        assertArrayEquals(new int[]{1, 2}, result);
        assertArrayEquals(new int[]{1}, top.topKFrequent(new int[]{1}, 1));
        result = top.topKFrequent(new int[]{1, 2, 1, 2, 1, 2, 3, 1, 3, 2}, 2);
        Arrays.sort(result);
        assertArrayEquals(new int[]{1, 2}, result);
        var window = new CountWindow76();
        assertEquals("BANC", window.minWindow("ADOBECODEBANC", "ABC"));
        assertEquals("a", window.minWindow("a", "a"));
        assertEquals("", window.minWindow("a", "aa"));
    }
    @Test void anagramMatchesIndependentSorting() {
        Random r = new Random(242083);
        var solver = new CountAnagram242();
        for (int trial = 0; trial < 50_000; trial++) {
            String s = word(r, r.nextInt(40), "abcdz");
            String t = trial % 3 == 0 ? new StringBuilder(s).reverse().toString()
                    : word(r, r.nextInt(40), "abcdz");
            char[] a = s.toCharArray(), b = t.toCharArray();
            Arrays.sort(a);
            Arrays.sort(b);
            assertEquals(Arrays.equals(a, b), solver.isAnagram(s, t));
        }
        assertTrue(solver.isAnagram("z".repeat(50_000), "z".repeat(50_000)));
    }
    @Test void topKMatchesRecountedRankWithTiesCheckedSemantically() {
        Random r = new Random(347083);
        var solver = new CountTopK347();
        for (int trial = 0; trial < 30_000; trial++) {
            int[] input = new int[r.nextInt(60) + 1];
            TreeSet<Integer> keys = new TreeSet<>();
            for (int i = 0; i < input.length; i++) {
                input[i] = r.nextInt(21) - 10;
                keys.add(input[i]);
            }
            int k = r.nextInt(keys.size()) + 1;
            int[] before = input.clone();
            int[] result = solver.topKFrequent(input, k);
            assertArrayEquals(before, input);
            TreeSet<Integer> selected = new TreeSet<>();
            for (int key : result) { assertTrue(keys.contains(key)); assertTrue(selected.add(key)); }
            assertEquals(k, selected.size());
            for (int chosen : selected) for (int other : keys) if (!selected.contains(other)) {
                assertTrue(recount(input, chosen) >= recount(input, other));
            }
        }
        int[] extremes = {-10_000, 10_000, -10_000};
        assertArrayEquals(new int[]{-10_000}, solver.topKFrequent(extremes, 1));
    }
    @Test void windowMatchesEverySubstringAndFreshMultisetOracle() {
        Random r = new Random(76083);
        var solver = new CountWindow76();
        for (int trial = 0; trial < 40_000; trial++) {
            String s = word(r, r.nextInt(15), "abAB");
            String t = word(r, r.nextInt(7), "abAB");
            assertEquals(bruteWindow(s, t), solver.minWindow(s, t));
        }
        assertEquals("AB", solver.minWindow("A".repeat(99_999) + "B", "AB"));
        assertEquals("BAA", solver.minWindow("BAAACBAAB", "AAB"));
    }
    private static String word(Random r, int length, String alphabet) {
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < length; i++) s.append(alphabet.charAt(r.nextInt(alphabet.length())));
        return s.toString();
    }
    private static int recount(int[] a, int key) {
        int count = 0;
        for (int x : a) if (x == key) count++;
        return count;
    }
    private static String bruteWindow(String s, String t) {
        if (t.isEmpty()) return "";
        String best = "";
        for (int left = 0; left < s.length(); left++) {
            for (int end = left + 1; end <= s.length(); end++) {
                TreeMap<Character, Integer> need = new TreeMap<>();
                for (char c : t.toCharArray()) need.put(c, need.getOrDefault(c, 0) + 1);
                for (int i = left; i < end; i++) {
                    char c = s.charAt(i);
                    if (need.containsKey(c)) {
                        if (need.get(c) == 1) need.remove(c);
                        else need.put(c, need.get(c) - 1);
                    }
                }
                if (need.isEmpty() && (best.isEmpty() || end - left < best.length())) {
                    best = s.substring(left, end);
                }
            }
        }
        return best;
    }
}
