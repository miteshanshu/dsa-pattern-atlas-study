package atlas.atzig;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ZigPracticeTest {

    private static ZigNode tree(Integer[] slots) {
        return ZigOracle.fromSlots(slots);
    }

    @Test
    void official103Examples() {
        assertEquals(List.of(List.of(3), List.of(20, 9), List.of(15, 7)),
                Q103.zigzagLevelOrder(tree(new Integer[] {3, 9, 20, null, null, 15, 7})));
        assertEquals(List.of(List.of(1)), Q103.zigzagLevelOrder(tree(new Integer[] {1})));
        assertTrue(Q103.zigzagLevelOrder(tree(new Integer[] {})).isEmpty());
    }

    @Test
    void official103Edges() {
        assertTrue(Q103.zigzagLevelOrder(null).isEmpty());
        assertEquals(List.of(List.of(2), List.of(3)), Q103.zigzagLevelOrder(tree(new Integer[] {2, null, 3})));
        assertEquals(List.of(List.of(1), List.of(3, 2)), Q103.zigzagLevelOrder(tree(new Integer[] {1, 2, 3})));
        assertEquals(List.of(List.of(1), List.of(3, 2), List.of(4, 5, 6, 7)),
                Q103.zigzagLevelOrder(tree(new Integer[] {1, 2, 3, 4, 5, 6, 7})));
    }

    @Test
    void official107Examples() {
        assertEquals(List.of(List.of(15, 7), List.of(9, 20), List.of(3)),
                Q107.levelOrderBottom(tree(new Integer[] {3, 9, 20, null, null, 15, 7})));
        assertEquals(List.of(List.of(1)), Q107.levelOrderBottom(tree(new Integer[] {1})));
        assertTrue(Q107.levelOrderBottom(tree(new Integer[] {})).isEmpty());
    }

    @Test
    void official107Edges() {
        assertTrue(Q107.levelOrderBottom(null).isEmpty());
        assertEquals(List.of(List.of(3), List.of(2)), Q107.levelOrderBottom(tree(new Integer[] {2, null, 3})));
        assertEquals(List.of(List.of(4, 5, 6), List.of(2, 3), List.of(1)),
                Q107.levelOrderBottom(tree(new Integer[] {1, 2, 3, 4, 5, 6})));
    }

    @Test
    void q103AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1818);
        for (int round = 0; round < 200; round++) {
            ZigNode root = ZigzagTest.randomTree(random, random.nextInt(12) + 1);
            assertEquals(ZigOracle.zigzag(ZigzagTest.slotsOf(root)), Q103.zigzagLevelOrder(root), "round " + round);
        }
    }

    @Test
    void q107IsThePlainLevelsReversedOnTwoHundredRandomTrees() {
        Random random = new Random(1819);
        for (int round = 0; round < 200; round++) {
            ZigNode root = ZigzagTest.randomTree(random, random.nextInt(12) + 1);
            List<List<Integer>> expected = new ArrayList<>(ZigOracle.levels(ZigzagTest.slotsOf(root)));
            Collections.reverse(expected);
            assertEquals(expected, Q107.levelOrderBottom(root), "round " + round);
        }
    }

    @Test
    void theTwoProblemsAnswerDifferentOrders() {
        ZigNode lesson = new ZigNode(1,
                new ZigNode(2, new ZigNode(4), new ZigNode(5)),
                new ZigNode(3, null, new ZigNode(6)));
        assertEquals(List.of(List.of(1), List.of(3, 2), List.of(4, 5, 6)), Q103.zigzagLevelOrder(lesson));
        assertEquals(List.of(List.of(4, 5, 6), List.of(2, 3), List.of(1)), Q107.levelOrderBottom(lesson));
        assertNotEquals(Q103.zigzagLevelOrder(lesson), Q107.levelOrderBottom(lesson));
    }
}
