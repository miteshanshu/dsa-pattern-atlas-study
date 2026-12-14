package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The seventh row's practice: a pair that adds up to a target, and a chain in order. */
class KthPracticeTest {

    private static BstNode official() {
        return BstNode.fromQueue(new Integer[] {5, 3, 6, 2, 4, null, 7});
    }

    @Test
    void theOfficialExamplesOfTwoSum() {
        assertTrue(Q653.findTarget(official(), 9));
        assertFalse(Q653.findTarget(official(), 28));
    }

    @Test
    void aTargetOutsideEveryPairIsFalse() {
        assertFalse(Q653.findTarget(official(), -100));
        assertFalse(Q653.findTarget(official(), 1000));
        assertTrue(Q653.findTarget(new BstNode(5), 10) == false);
        assertFalse(Q653.findTarget(new BstNode(5), 10));
    }

    @Test
    void theTwoSumAgreesWithABruteForce() {
        Random random = new Random(653);
        for (int round = 0; round < 200; round++) {
            List<Integer> values = new ArrayList<>();
            int size = 1 + random.nextInt(12);
            while (values.size() < size) {
                int value = random.nextInt(60) - 30;
                if (!values.contains(value)) {
                    values.add(value);
                }
            }
            int[] stream = values.stream().mapToInt(Integer::intValue).toArray();
            BstNode root = new BstInsert().build(stream);
            int target = random.nextInt(80) - 40;
            boolean expected = false;
            for (int i = 0; i < values.size(); i++) {
                for (int j = i + 1; j < values.size(); j++) {
                    if (values.get(i) + values.get(j) == target) {
                        expected = true;
                    }
                }
            }
            assertEquals(expected, Q653.findTarget(root, target), Arrays.toString(stream) + " " + target);
        }
    }

    @Test
    void theOfficialExamplesOfIncreasingOrder() {
        assertArrayEquals(new Integer[] {1, null, 2, null, 3, null, 4, null, 5, null, 6, null, 7, null, 8, null, 9},
                BstNode.toQueue(Q897.increasingBST(
                        BstNode.fromQueue(new Integer[] {5, 3, 6, 2, 4, null, 8, 1, null, null, null, 7, 9}))));
        assertArrayEquals(new Integer[] {1, null, 5, null, 7},
                BstNode.toQueue(Q897.increasingBST(BstNode.fromQueue(new Integer[] {5, 1, 7}))));
    }

    @Test
    void theChainKeepsTheOrderAndDropsEveryLeftChild() {
        Random random = new Random(897);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(14);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(100);
            }
            BstEngine engine = BstEngine.of(values);
            int[] order = engine.inorder();
            BstNode chain = Q897.increasingBST(engine.root());
            assertArrayEquals(order, BstEngine.wrapping(chain).inorderOf(chain), Arrays.toString(values));
            BstNode node = chain;
            int walked = 0;
            while (node != null) {
                assertNull(node.left, Arrays.toString(values));
                walked++;
                node = node.right;
            }
            assertEquals(order.length, walked, Arrays.toString(values));
        }
    }

    @Test
    void aSingleNodeStaysItself() {
        assertArrayEquals(new Integer[] {7}, BstNode.toQueue(Q897.increasingBST(new BstNode(7))));
        assertArrayEquals(new Integer[] {1, null, 2},
                BstNode.toQueue(Q897.increasingBST(BstNode.fromQueue(new Integer[] {2, 1}))));
    }

    @Test
    void aTreeWithOneValueHasNoPair() {
        assertFalse(Q653.findTarget(new BstNode(1), 2));
        assertFalse(Q653.findTarget(new BstNode(1), 0));
    }
}
