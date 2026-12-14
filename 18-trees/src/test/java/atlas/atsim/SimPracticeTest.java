package atlas.atsim;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SimPracticeTest {

    static SimNode queue(Integer... values) {
        return SimOracle.fromQueue(values);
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
    void problem100FirstExample() {
        assertTrue(Q100.isSameTree(queue(1, 2, 3), queue(1, 2, 3)));
    }

    @Test
    void problem100SecondExample() {
        assertFalse(Q100.isSameTree(queue(1, 2), queue(1, null, 2)));
    }

    @Test
    void problem100ThirdExample() {
        assertFalse(Q100.isSameTree(queue(1, 2, 1), queue(1, 1, 2)));
    }

    @Test
    void problem100OnEmptyAndSingleTrees() {
        assertTrue(Q100.isSameTree(null, null));
        assertFalse(Q100.isSameTree(null, new SimNode(1)));
        assertTrue(Q100.isSameTree(new SimNode(4), new SimNode(4)));
        assertFalse(Q100.isSameTree(new SimNode(4), new SimNode(5)));
    }

    @Test
    void problem572FirstExample() {
        assertTrue(Q572.isSubtree(queue(3, 4, 5, 1, 2), queue(4, 1, 2)));
    }

    @Test
    void problem572SecondExample() {
        assertFalse(Q572.isSubtree(queue(3, 4, 5, 1, 2, null, null, null, null, 0), queue(4, 1, 2)));
    }

    @Test
    void problem572AgreesWithTheArrayFormOnRandomTrees() {
        Random random = new Random(1822);
        for (int round = 0; round < 200; round++) {
            Integer[] root = randomSlots(random, 1 + random.nextInt(16));
            Integer[] part;
            if (round % 2 == 0) {
                part = randomSlots(random, 1 + random.nextInt(4));
            } else {
                part = new Integer[] {root[0]};
            }
            assertTrue(Q572.isSubtree(SimOracle.fromSlots(root), SimOracle.fromSlots(part))
                    == SimOracle.subtree(root, part));
        }
    }
}
