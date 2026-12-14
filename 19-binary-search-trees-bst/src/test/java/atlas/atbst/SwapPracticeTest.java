package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings: does the order ever stop increasing, and where do equal runs sit. */
class SwapPracticeTest {

    private static BstNode lesson() {
        return BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
    }

    @Test
    void q98AcceptsTheLessonTreeAndItsRepair() {
        assertTrue(Q98.isValidBST(lesson()));
        BstSwaps swaps = BstSwaps.of(BstSwaps.exchange(lesson(), 20, 60)).detect();
        assertTrue(Q98.isValidBST(swaps.repaired()));
    }

    @Test
    void q98RejectsATreeWhoseLocalPairsAllLookFine() {
        BstNode trap = BstNode.fromSlots(new Integer[] {5, 1, 4, null, null, 3, 6});
        assertFalse(Q98.isValidBST(trap));
    }

    @Test
    void q98RejectsTheDeeperTrap() {
        BstNode trap = BstNode.fromSlots(new Integer[] {5, 4, 6, null, null, 3, 7});
        assertFalse(Q98.isValidBST(trap));
    }

    @Test
    void q98AcceptsTheEmptyTreeAndOneValue() {
        assertTrue(Q98.isValidBST(null));
        assertTrue(Q98.isValidBST(new BstNode(7)));
        assertTrue(Q98.isValidBST(new BstNode(7, new BstNode(3), new BstNode(9))));
    }

    @Test
    void q98AgreesWithTheBoundsReadingOnRandomShapes() {
        Random random = new Random(1515L);
        for (int round = 0; round < 200; round++) {
            Integer[] slots = new Integer[1 + random.nextInt(9)];
            for (int i = 0; i < slots.length; i++) {
                slots[i] = random.nextInt(4) == 0 ? null : random.nextInt(20);
            }
            BstNode root;
            try {
                root = BstNode.fromSlots(slots);
            } catch (IllegalArgumentException skipped) {
                continue;
            }
            boolean byBounds = BstEngine.wrapping(root).isValidBounded();
            assertTrue(byBounds == Q98.isValidBST(root), "round " + round);
        }
    }

    @Test
    void q501FindsEveryValueOfTheLessonTree() {
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, Q501.findMode(lesson()));
    }

    @Test
    void q501FindsBothModes() {
        BstNode top = new BstNode(2);
        BstNode otherTwo = new BstNode(2);
        BstNode one = new BstNode(1);
        BstNode otherOne = new BstNode(1);
        top.left = otherTwo;
        otherTwo.left = one;
        one.left = otherOne;
        assertArrayEquals(new int[] {1, 2}, Q501.findMode(top));
    }

    @Test
    void q501FindsOneModeOfARepeatedValue() {
        BstNode top = new BstNode(1);
        top.right = new BstNode(2);
        top.right.left = new BstNode(2);
        assertArrayEquals(new int[] {2}, Q501.findMode(top));
    }
}
