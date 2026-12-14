package atlas.atbtrie;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class BitTrieWalkTest {

    @Test
    void theLessonWalksThirtyFiveNodesInNinetyThreeSteps() {
        BitTrieWalk trie = new BitTrieWalk();
        for (int value : new int[] {1, 2, 3}) {
            trie.insert(value);
        }
        assertEquals(35, trie.nodes());
        assertEquals(93, trie.steps());
        assertEquals(2, trie.countBelow(3, 2));
    }

    @Test
    void aLimitOfZeroCountsNothing() {
        BitTrieWalk trie = new BitTrieWalk();
        trie.insert(5);
        assertEquals(0, trie.countBelow(5, 0));
        assertEquals(0, trie.countBelow(5, -3));
    }

    @Test
    void aLimitOfOneCountsOnlyTheSameValue() {
        BitTrieWalk trie = new BitTrieWalk();
        trie.insert(5);
        trie.insert(5);
        trie.insert(6);
        assertEquals(2, trie.countBelow(5, 1));
        assertEquals(1, trie.countBelow(6, 1));
    }

    @Test
    void theWholeRangeCountsEverythingInserted() {
        BitTrieWalk trie = new BitTrieWalk();
        for (int value = 0; value < 20; value++) {
            trie.insert(value);
        }
        assertEquals(20, trie.countBelow(0, 1L << 31));
        assertEquals(20, trie.countBelow(12345, 1L << 31));
    }

    @Test
    void anEmptyTrieCountsNothing() {
        BitTrieWalk trie = new BitTrieWalk();
        assertEquals(0, trie.countBelow(7, 1L << 20));
    }

    @Test
    void theWalkAgreesWithComparingEveryPairOnThreeHundredRandomArrays() {
        Random random = new Random(1720);
        for (int i = 0; i < 300; i++) {
            int size = random.nextInt(30) + 1;
            int[] values = new int[size];
            for (int item = 0; item < size; item++) {
                values[item] = random.nextInt(1024);
            }
            int low = random.nextInt(512);
            int high = low + random.nextInt(512);
            assertEquals(TrieOracle.countPairs(values, low, high), Q1803.countPairs(values, low, high),
                    "size " + size + " low " + low + " high " + high);
        }
    }

    @Test
    void theTrieGrowsPastItsFirstCapacity() {
        BitTrieWalk trie = new BitTrieWalk(2);
        for (int value = 0; value < 2000; value++) {
            trie.insert(value * 3 + 1);
        }
        assertEquals(2000, trie.countBelow(0, 1L << 31));
    }

    @Test
    void theStepsAreTheBitsWalked() {
        BitTrieWalk trie = new BitTrieWalk();
        trie.insert(9);
        trie.insert(10);
        assertEquals(62, trie.steps());
    }

    @Test
    void negativeValuesAndBadCapacitiesAreRefused() {
        BitTrieWalk trie = new BitTrieWalk();
        assertThrows(IllegalArgumentException.class, () -> trie.insert(-1));
        assertThrows(IllegalArgumentException.class, () -> trie.countBelow(-1, 10));
        assertThrows(IllegalArgumentException.class, () -> new BitTrieWalk(1));
    }
}
