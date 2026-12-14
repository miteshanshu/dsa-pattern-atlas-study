package atlas.cycremove;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.IdentityHashMap;
import java.util.Set;

import org.junit.jupiter.api.Test;

class RemovePracticeTest {
    private static CopyRandom138.Node sample() {
        int[] vals = {7, 13, 11, 10, 1};
        int[] randoms = {-1, 0, 4, 2, 0};
        CopyRandom138.Node[] nodes = new CopyRandom138.Node[vals.length];
        for (int i = 0; i < vals.length; i++) nodes[i] = new CopyRandom138.Node(vals[i]);
        for (int i = 0; i < vals.length; i++) {
            if (i + 1 < vals.length) nodes[i].next = nodes[i + 1];
            nodes[i].random = randoms[i] < 0 ? null : nodes[randoms[i]];
        }
        return nodes[0];
    }

    @Test
    void copyHasTheSameValuesAndRandoms() {
        CopyRandom138.Node copy = CopyRandom138.copyRandomList(sample());
        int[] values = new int[5];
        int at = 0;
        for (CopyRandom138.Node node = copy; node != null; node = node.next) values[at++] = node.value;
        assertArrayEquals(new int[] {7, 13, 11, 10, 1}, values);
        assertSame(copy.next.next.next.next.random, copy);
    }

    @Test
    void copySharesNoNodeWithTheOriginal() {
        CopyRandom138.Node original = sample();
        CopyRandom138.Node copy = CopyRandom138.copyRandomList(original);
        Set<CopyRandom138.Node> originals = java.util.Collections.newSetFromMap(new IdentityHashMap<>());
        for (CopyRandom138.Node node = original; node != null; node = node.next) originals.add(node);
        for (CopyRandom138.Node node = copy; node != null; node = node.next) {
            assertTrue(!originals.contains(node));
            if (node.random != null) assertTrue(!originals.contains(node.random));
        }
    }

    @Test
    void copyOfAnEmptyListIsEmpty() {
        assertNull(CopyRandom138.copyRandomList(null));
    }

    @Test
    void copyOfASingleNodeKeepsItsRandom() {
        CopyRandom138.Node node = new CopyRandom138.Node(3);
        node.random = node;
        CopyRandom138.Node copy = CopyRandom138.copyRandomList(node);
        assertNotSame(node, copy);
        assertSame(copy, copy.random);
        assertEquals(3, copy.value);
    }

    @Test
    void gcdInsertionMatchesTheOfficialExample() {
        RmNode chain = RmNodeArray.of(18, 6, 10, 3);
        assertArrayEquals(new int[] {18, 6, 6, 2, 10, 1, 3}, RmNodeArray.toArray(InsertGcd2807.insertGreatestCommonDivisors(chain), 20));
    }

    @Test
    void gcdInsertionOfOneNodeChangesNothing() {
        RmNode chain = RmNodeArray.of(7);
        assertArrayEquals(new int[] {7}, RmNodeArray.toArray(InsertGcd2807.insertGreatestCommonDivisors(chain), 20));
    }

    @Test
    void gcdIsComputedCorrectly() {
        assertEquals(6, InsertGcd2807.gcd(18, 6));
        assertEquals(2, InsertGcd2807.gcd(6, 10));
        assertEquals(1, InsertGcd2807.gcd(10, 3));
        assertEquals(4, InsertGcd2807.gcd(4, 0));
    }

    @Test
    void gcdInsertionDoublesTheLength() {
        RmNode chain = RmNodeArray.of(2, 4, 6, 8, 10);
        int[] after = RmNodeArray.toArray(InsertGcd2807.insertGreatestCommonDivisors(chain), 20);
        assertEquals(9, after.length);
        assertEquals(2, after[1]);
    }

    @Test
    void gcdInsertionKeepsTheEnds() {
        RmNode chain = RmNodeArray.of(9, 3);
        int[] after = RmNodeArray.toArray(InsertGcd2807.insertGreatestCommonDivisors(chain), 20);
        assertEquals(9, after[0]);
        assertEquals(3, after[after.length - 1]);
        assertEquals(3, after[1]);
    }

    @Test
    void gcdInsertionOfAnEmptyListIsEmpty() {
        assertNull(InsertGcd2807.insertGreatestCommonDivisors(null));
    }
}
