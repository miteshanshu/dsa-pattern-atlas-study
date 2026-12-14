package atlas.atflat;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class FlatTest {

    static FlatNode lesson() {
        return new FlatNode(1,
                new FlatNode(2, new FlatNode(3), new FlatNode(4)),
                new FlatNode(5, null, new FlatNode(6)));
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

    @Test
    void theReverseWalkFlattensToThePreorder() {
        Flatten flatten = new Flatten();
        FlatNode chain = flatten.reversePreorder(lesson());
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6}, Flatten.chain(chain));
        assertTrue(Flatten.isChain(chain));
        assertEquals(6, flatten.visits());
        assertEquals(6, flatten.links());
    }

    @Test
    void rewiringGivesTheSameChain() {
        Flatten flatten = new Flatten();
        FlatNode chain = flatten.rewire(lesson());
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6}, Flatten.chain(chain));
        assertTrue(Flatten.isChain(chain));
        assertEquals(6, flatten.steps());
        assertEquals(6, flatten.links());
    }

    @Test
    void bothFormsAgreeOnTheLesson() {
        Flatten flatten = new Flatten();
        assertArrayEquals(Flatten.chain(flatten.reversePreorder(lesson())),
                Flatten.chain(flatten.rewire(lesson())));
    }

    @Test
    void anEmptyTreeStaysEmpty() {
        Flatten flatten = new Flatten();
        assertNull(flatten.reversePreorder(null));
        assertEquals(0, flatten.visits());
        assertNull(flatten.rewire(null));
        assertEquals(0, flatten.steps());
    }

    @Test
    void aSingleNodeStaysOneNode() {
        Flatten flatten = new Flatten();
        FlatNode chain = flatten.reversePreorder(new FlatNode(7));
        assertArrayEquals(new int[] {7}, Flatten.chain(chain));
        assertEquals(1, flatten.visits());
        assertTrue(Flatten.isChain(flatten.rewire(new FlatNode(7))));
    }

    @Test
    void aLeftChainIsRewiredIntoARightChain() {
        Flatten flatten = new Flatten();
        FlatNode chain = flatten.rewire(Flatten.fromSlots(new Integer[] {1, 2, null, 3, null}));
        assertArrayEquals(new int[] {1, 2, 3}, Flatten.chain(chain));
        assertEquals(3, flatten.steps());
        assertEquals(6, flatten.links());
    }

    @Test
    void aTreeWithoutLeftChildrenIsUnchanged() {
        Flatten flatten = new Flatten();
        FlatNode chain = Flatten.fromQueue(new Integer[] {1, null, 2, null, 3});
        assertTrue(Flatten.isChain(chain));
        assertEquals(0, flatten.rewire(chain).left == null ? 0 : 1);
        assertArrayEquals(new int[] {1, 2, 3}, Flatten.chain(chain));
    }

    @Test
    void theCountersResetBetweenWalks() {
        Flatten flatten = new Flatten();
        flatten.reversePreorder(lesson());
        flatten.reversePreorder(new FlatNode(1));
        assertEquals(1, flatten.visits());
        flatten.rewire(lesson());
        flatten.rewire(null);
        assertEquals(0, flatten.steps());
    }

    @Test
    void bothFormsKeepThePreorderOnRandomTrees() {
        Random random = new Random(1824);
        for (int round = 0; round < 150; round++) {
            Integer[] slots = randomSlots(random, 1 + random.nextInt(14));
            FlatNode one = Flatten.fromSlots(slots);
            FlatNode other = Flatten.fromSlots(slots);
            int[] preorder = Flatten.preorderOf(one);
            Flatten flatten = new Flatten();
            FlatNode byWalk = flatten.reversePreorder(one);
            FlatNode byRewire = flatten.rewire(other);
            assertArrayEquals(preorder, Flatten.chain(byWalk));
            assertArrayEquals(preorder, Flatten.chain(byRewire));
            assertTrue(Flatten.isChain(byWalk));
            assertTrue(Flatten.isChain(byRewire));
            assertFalse(preorder.length == 0 && Flatten.chain(byWalk).length != 0);
        }
    }
}
