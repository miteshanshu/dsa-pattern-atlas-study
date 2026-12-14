package atlas.atcount;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class CountPracticeTest {

    static List<Integer> byRows(int label) {
        List<Integer> path = new ArrayList<>();
        int at = label;
        while (at >= 1) {
            path.add(0, at);
            int row = 31 - Integer.numberOfLeadingZeros(at);
            int position = at - (1 << row);
            if (row % 2 == 1) {
                position = ((1 << (row + 1)) - 1 - at);
            }
            int parentRow = row - 1;
            int parentPosition = position / 2;
            int parent;
            if (parentRow % 2 == 0) {
                parent = (1 << parentRow) + parentPosition;
            } else {
                parent = ((1 << (parentRow + 1)) - 1) - parentPosition;
            }
            at = parent;
        }
        return path;
    }

    @Test
    void problem919FirstExample() {
        Q919 inserter = new Q919(CountTree.fromSlots(new Integer[] {1, 2}));
        assertEquals(1, inserter.insert(3));
        assertEquals(2, inserter.insert(4));
        assertEquals(1, inserter.get_root().value);
    }

    @Test
    void problem919KeepsTheTreeComplete() {
        Q919 inserter = new Q919(CountTree.fromSlots(new Integer[] {1, 2}));
        inserter.insert(3);
        inserter.insert(4);
        inserter.insert(5);
        inserter.insert(6);
        CountTree counter = new CountTree();
        assertEquals(6, counter.countComplete(inserter.get_root()));
        assertTrue(counter.isComplete(inserter.get_root()));
    }

    @Test
    void problem919FillsTheLeftBeforeTheRight() {
        Q919 inserter = new Q919(CountTree.fromSlots(new Integer[] {1, 2, 3}));
        assertEquals(2, inserter.insert(4));
        assertEquals(2, inserter.insert(5));
        assertEquals(3, inserter.insert(6));
    }

    @Test
    void problem1104FirstExample() {
        assertEquals(List.of(1, 3, 4, 14), Q1104.pathInZigZagTree(14));
    }

    @Test
    void problem1104SecondExample() {
        assertEquals(List.of(1, 2, 6, 10, 26), Q1104.pathInZigZagTree(26));
    }

    @Test
    void problem1104SingleNode() {
        assertEquals(List.of(1), Q1104.pathInZigZagTree(1));
    }

    @Test
    void bothProblemsAgreeWithAPlainReading() {
        Random random = new Random(1826);
        for (int round = 0; round < 200; round++) {
            int label = 1 + random.nextInt(1000);
            assertEquals(byRows(label), Q1104.pathInZigZagTree(label));

            int size = 1 + random.nextInt(40);
            CountNode tree = CountTree.complete(size);
            Q919 inserter = new Q919(tree);
            int added = random.nextInt(6);
            for (int step = 0; step < added; step++) {
                inserter.insert(100 + step);
            }
            CountTree counter = new CountTree();
            assertEquals(size + added, counter.countComplete(inserter.get_root()));
            assertTrue(counter.isComplete(inserter.get_root()));
        }
    }
}
