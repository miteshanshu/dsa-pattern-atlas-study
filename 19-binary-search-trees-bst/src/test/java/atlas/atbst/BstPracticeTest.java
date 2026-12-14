package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The two practice problems of the row, their edges, and a cross-check on random trees. */
class BstPracticeTest {

    private static BstEngine lesson() {
        return BstEngine.of(50, 30, 70, 20, 40, 60, 80);
    }

    @Test
    void minimumDifferenceOnTheOfficialExamples() {
        assertEquals(1, Q530.getMinimumDifference(BstNode.fromQueue(new Integer[] {4, 2, 6, 1, 3})));
        assertEquals(1, Q530.getMinimumDifference(BstNode.fromQueue(new Integer[] {1, 0, 48, null, null, 12, 49})));
    }

    @Test
    void minimumDifferenceOnTheLesson() {
        assertEquals(10, Q530.getMinimumDifference(lesson().root()));
    }

    @Test
    void minimumDifferenceOnTwoNodes() {
        assertEquals(2, Q530.getMinimumDifference(BstNode.fromQueue(new Integer[] {1, null, 3})));
        assertEquals(0, Q530.getMinimumDifference(BstNode.fromQueue(new Integer[] {5, 5})));
    }

    @Test
    void trimOnTheOfficialExamples() {
        assertArrayEquals(new Integer[] {1, null, 2},
                BstNode.toQueue(Q669.trimBST(BstNode.fromQueue(new Integer[] {1, 0, 2}), 1, 2)));
        assertArrayEquals(new Integer[] {3, 2, null, 1},
                BstNode.toQueue(Q669.trimBST(BstNode.fromQueue(new Integer[] {3, 0, 4, null, 2, null, null, 1}), 1, 3)));
    }

    @Test
    void trimOnTheLessonWindow() {
        assertArrayEquals(new Integer[] {50, 30, 60, null, 40},
                BstNode.toQueue(Q669.trimBST(lesson().root(), 30, 60)));
        assertArrayEquals(new Integer[] {40},
                BstNode.toQueue(Q669.trimBST(lesson().root(), 40, 40)));
    }

    @Test
    void trimEdges() {
        assertArrayEquals(new Integer[] {5}, BstNode.toQueue(Q669.trimBST(BstNode.fromQueue(new Integer[] {5}), 1, 9)));
        assertArrayEquals(new Integer[] {}, BstNode.toQueue(Q669.trimBST(BstNode.fromQueue(new Integer[] {5}), 6, 9)));
        assertArrayEquals(new Integer[] {}, BstNode.toQueue(Q669.trimBST(null, 1, 9)));
    }

    @Test
    void trimKeepsTheOrderOfEveryValueLeft() {
        Random random = new Random(1901);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(30);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(100);
            }
            BstEngine engine = BstEngine.of(values);
            int low = random.nextInt(100);
            int high = low + random.nextInt(100 - low);
            List<Integer> kept = new ArrayList<>();
            for (int value : engine.inorder()) {
                if (value >= low && value <= high) {
                    kept.add(value);
                }
            }
            BstNode trimmed = Q669.trimBST(engine.root(), low, high);
            int[] order = BstEngine.wrapping(trimmed).inorder();
            assertEquals(kept.size(), order.length);
            for (int i = 0; i < order.length; i++) {
                assertEquals(kept.get(i).intValue(), order[i]);
                assertTrue(order[i] >= low && order[i] <= high);
            }
            assertTrue(BstEngine.wrapping(trimmed).isValidBounded());
        }
    }
}
