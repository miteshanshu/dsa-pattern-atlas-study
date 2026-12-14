package atlas.atbtrie;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class BitTriePracticeTest {

    @Test
    void official1803Examples() {
        assertEquals(6, Q1803.countPairs(new int[] {1, 4, 2, 7}, 2, 6));
        assertEquals(8, Q1803.countPairs(new int[] {9, 8, 4, 2, 1}, 5, 14));
    }

    @Test
    void official1803Edges() {
        assertEquals(0, Q1803.countPairs(new int[] {5}, 0, 10));
        assertEquals(1, Q1803.countPairs(new int[] {5, 5}, 0, 0));
        assertEquals(3, Q1803.countPairs(new int[] {1, 1, 1}, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> Q1803.countPairs(new int[] {1, 2}, 5, 2));
        assertThrows(IllegalArgumentException.class, () -> Q1803.countPairs(new int[0], 0, 5));
    }

    @Test
    void official208Example() {
        Q208 trie = new Q208();
        trie.insert("apple");
        assertTrue(trie.search("apple"));
        assertFalse(trie.search("app"));
        assertTrue(trie.startsWith("app"));
        trie.insert("app");
        assertTrue(trie.search("app"));
    }

    @Test
    void official208Edges() {
        Q208 trie = new Q208();
        assertFalse(trie.search(""));
        assertTrue(trie.startsWith(""));
        trie.insert("");
        assertTrue(trie.search(""));
        assertFalse(trie.startsWith("a"));
        trie.insert("a");
        assertTrue(trie.startsWith("a"));
        assertFalse(trie.search("ab"));
        assertThrows(IllegalArgumentException.class, () -> trie.insert(null));
        assertThrows(IllegalArgumentException.class, () -> trie.search(null));
        assertThrows(IllegalArgumentException.class, () -> trie.startsWith(null));
    }

    @Test
    void q1803AgreesWithComparingEveryPairOnTwoHundredRandomArrays() {
        Random random = new Random(1803);
        for (int i = 0; i < 200; i++) {
            int size = random.nextInt(20) + 1;
            int[] values = new int[size];
            for (int item = 0; item < size; item++) {
                values[item] = random.nextInt(4096);
            }
            int low = random.nextInt(2048);
            int high = low + random.nextInt(2048);
            assertEquals(TrieOracle.countPairs(values, low, high), Q1803.countPairs(values, low, high),
                    "size " + size + " low " + low + " high " + high);
        }
    }

    @Test
    void q208SharesPrefixesWithoutConfusingWords() {
        Q208 trie = new Q208();
        String[] words = {"car", "cart", "carbon", "care", "dog"};
        for (String word : words) {
            trie.insert(word);
        }
        for (String word : words) {
            assertTrue(trie.search(word), word);
        }
        assertFalse(trie.search("ca"));
        assertTrue(trie.startsWith("car"));
        assertFalse(trie.startsWith("doge"));
        assertEquals(12, trie.nodes());
    }

    @Test
    void aRepeatedInsertDoesNotGrowTheTrie() {
        Q208 trie = new Q208();
        trie.insert("same");
        int before = trie.nodes();
        trie.insert("same");
        assertEquals(before, trie.nodes());
        assertTrue(trie.search("same"));
    }
}
