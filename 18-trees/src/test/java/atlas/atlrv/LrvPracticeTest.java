package atlas.atlrv;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class LrvPracticeTest {

    static LrvNode lesson() {
        return new LrvNode(1,
                new LrvNode(2, new LrvNode(4), new LrvNode(5)),
                new LrvNode(3, null, new LrvNode(6)));
    }

    static Integer[] randomSlots(Random random, int size) {
        Integer[] slots = new Integer[size];
        int next = 1;
        slots[0] = next++;
        for (int i = 1; i < size; i++) {
            int parent = (i - 1) / 2;
            if (slots[parent] == null || random.nextInt(3) == 0) {
                slots[i] = null;
            } else {
                slots[i] = next++;
            }
        }
        return slots;
    }

    static Integer[] randomSmall(Random random, int size) {
        Integer[] slots = new Integer[size];
        slots[0] = random.nextInt(12) + 1;
        for (int i = 1; i < size; i++) {
            int parent = (i - 1) / 2;
            if (slots[parent] == null || random.nextInt(3) == 0) {
                slots[i] = null;
            } else {
                slots[i] = random.nextInt(12) + 1;
            }
        }
        return slots;
    }

    @Test
    void q1609AcceptsTheFirstExample() {
        assertTrue(Q1609.isEvenOddTree(LrvOracle.fromQueue(
                new Integer[] {1, 10, 4, 3, null, 7, 9, 12, 8, 6, null, null, 2})));
    }

    @Test
    void q1609RejectsAnUnorderedLevel() {
        assertFalse(Q1609.isEvenOddTree(LrvOracle.fromQueue(new Integer[] {5, 4, 2, 3, 3, 7})));
    }

    @Test
    void q1609RejectsTheWrongParity() {
        assertFalse(Q1609.isEvenOddTree(LrvOracle.fromQueue(new Integer[] {5, 9, 1, 3, 5, 7})));
    }

    @Test
    void q1609AgreesWithTheArrayFormOnRandomTrees() {
        Random random = new Random(1609);
        for (int round = 0; round < 200; round++) {
            Integer[] slots = randomSmall(random, 1 + random.nextInt(12));
            assertEquals(LrvOracle.evenOdd(slots), Q1609.isEvenOddTree(LrvOracle.fromSlots(slots)));
        }
        assertTrue(Q1609.isEvenOddTree(null));
    }

    @Test
    void q1448CountsTheFirstExample() {
        assertEquals(4, Q1448.goodNodes(LrvOracle.fromQueue(new Integer[] {3, 1, 4, 3, null, 1, 5})));
    }

    @Test
    void q1448CountsARepeatedRootAndASingleNode() {
        assertEquals(3, Q1448.goodNodes(LrvOracle.fromQueue(new Integer[] {3, 3, null, 4, 2})));
        assertEquals(1, Q1448.goodNodes(new LrvNode(1)));
        assertEquals(0, Q1448.goodNodes(null));
    }

    @Test
    void q1448AgreesWithTheArrayFormOnRandomTrees() {
        Random random = new Random(1448);
        for (int round = 0; round < 200; round++) {
            Integer[] slots = randomSmall(random, 1 + random.nextInt(12));
            assertEquals(LrvOracle.goodNodes(slots), Q1448.goodNodes(LrvOracle.fromSlots(slots)));
        }
    }
}
