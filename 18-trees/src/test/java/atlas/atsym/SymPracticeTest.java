package atlas.atsym;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SymPracticeTest {

    static SymNode lesson() {
        return new SymNode(1,
                new SymNode(2, new SymNode(4), new SymNode(5)),
                new SymNode(3, null, new SymNode(6)));
    }

    static SymNode mirrorTree() {
        return new SymNode(1,
                new SymNode(2, new SymNode(3), new SymNode(4)),
                new SymNode(2, new SymNode(4), new SymNode(3)));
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

    static SymNode mirrored(SymNode node) {
        if (node == null) {
            return null;
        }
        return new SymNode(node.value, mirrored(node.right), mirrored(node.left));
    }

    @Test
    void q951AcceptsTheFlippedExample() {
        assertTrue(Q951.flipEquiv(
                SymOracle.fromQueue(new Integer[] {1, 2, 3, 4, 5, 6, null, null, null, 7, 8}),
                SymOracle.fromQueue(new Integer[] {1, 3, 2, null, 6, 4, 5, null, null, null, null, 8, 7})));
    }

    @Test
    void q951HandlesEmptyTrees() {
        assertTrue(Q951.flipEquiv(null, null));
        assertFalse(Q951.flipEquiv(null, new SymNode(1)));
        assertFalse(Q951.flipEquiv(new SymNode(1), null));
    }

    @Test
    void q951AgreesWithTheCanonicalFormOnRandomTrees() {
        Random random = new Random(951);
        for (int round = 0; round < 200; round++) {
            Integer[] one = randomSlots(random, 1 + random.nextInt(12));
            Integer[] other = randomSlots(random, 1 + random.nextInt(12));
            assertEquals(SymOracle.flipEquiv(one, other),
                    Q951.flipEquiv(SymOracle.fromSlots(one), SymOracle.fromSlots(other)));
            SymNode tree = SymOracle.fromSlots(one);
            assertTrue(Q951.flipEquiv(tree, mirrored(tree)));
        }
    }

    @Test
    void q1372FindsTheFirstExample() {
        assertEquals(3, Q1372.longestZigZag(SymOracle.fromQueue(
                new Integer[] {1, null, 1, 1, 1, null, null, 1, 1, null, 1, null, null, null, 1})));
    }

    @Test
    void q1372FindsTheSecondExample() {
        assertEquals(4, Q1372.longestZigZag(SymOracle.fromQueue(
                new Integer[] {1, 1, 1, null, 1, null, null, 1, 1, null, 1})));
    }

    @Test
    void q1372AnswersZeroForOneNode() {
        assertEquals(0, Q1372.longestZigZag(new SymNode(1)));
        assertEquals(1, Q1372.longestZigZag(new SymNode(1, new SymNode(2), null)));
    }

    @Test
    void q1372AgreesWithTheBruteForceReadingOnRandomTrees() {
        Random random = new Random(1372);
        for (int round = 0; round < 200; round++) {
            Integer[] slots = randomSlots(random, 1 + random.nextInt(12));
            assertEquals(SymOracle.zigzag(slots), Q1372.longestZigZag(SymOracle.fromSlots(slots)));
        }
    }
}
