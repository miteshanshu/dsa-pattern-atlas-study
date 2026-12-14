package atlas.atbtm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class BtmPracticeTest {

    static BtmNode lesson() {
        return new BtmNode(1,
                new BtmNode(2, new BtmNode(4), new BtmNode(5)),
                new BtmNode(3, null, new BtmNode(6)));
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
    void q993RejectsDifferentDepths() {
        assertFalse(Q993.isCousins(BtmOracle.fromQueue(new Integer[] {1, 2, 3, 4}), 4, 3));
    }

    @Test
    void q993AcceptsOneDepthTwoParents() {
        assertTrue(Q993.isCousins(BtmOracle.fromQueue(new Integer[] {1, 2, 3, null, 4, null, 5}), 5, 4));
    }

    @Test
    void q993RejectsSiblings() {
        assertFalse(Q993.isCousins(BtmOracle.fromQueue(new Integer[] {1, 2, 3, null, 4}), 2, 3));
    }

    @Test
    void q993AgreesWithTheArrayFormOnRandomTrees() {
        Random random = new Random(993);
        int checked = 0;
        for (int round = 0; round < 260; round++) {
            Integer[] slots = randomSlots(random, 3 + random.nextInt(14));
            List<Integer> values = new ArrayList<>();
            for (Integer value : slots) {
                if (value != null) {
                    values.add(value);
                }
            }
            if (values.size() < 2) {
                continue;
            }
            int x = values.get(random.nextInt(values.size()));
            int y = x;
            while (y == x) {
                y = values.get(random.nextInt(values.size()));
            }
            assertEquals(BtmOracle.cousins(slots, x, y), Q993.isCousins(BtmOracle.fromSlots(slots), x, y));
            checked++;
        }
        assertTrue(checked >= 200, "checked " + checked);
    }

    @Test
    void q1302SumsTheDeepestLevel() {
        assertEquals(15, Q1302.deepestLeavesSum(BtmOracle.fromQueue(
                new Integer[] {1, 2, 3, 4, 5, null, 6, 7, null, null, null, null, 8})));
    }

    @Test
    void q1302SumsASparseSecondExample() {
        assertEquals(19, Q1302.deepestLeavesSum(BtmOracle.fromQueue(
                new Integer[] {6, 7, 8, 2, 7, 1, 3, 9, null, 1, 4, null, null, null, 5})));
    }

    @Test
    void q1302AgreesWithTheArrayFormOnRandomTrees() {
        Random random = new Random(1302);
        for (int round = 0; round < 200; round++) {
            Integer[] slots = randomSlots(random, 1 + random.nextInt(15));
            assertEquals(BtmOracle.deepestSum(slots), Q1302.deepestLeavesSum(BtmOracle.fromSlots(slots)));
        }
        assertEquals(0, Q1302.deepestLeavesSum(null));
    }
}
