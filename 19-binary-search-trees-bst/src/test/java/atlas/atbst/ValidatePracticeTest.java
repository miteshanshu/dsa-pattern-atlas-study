package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The sixth row's practice: the sum inside a range and the two values that were exchanged. */
class ValidatePracticeTest {

    private static BstNode firstRange() {
        return BstNode.fromQueue(new Integer[] {10, 5, 15, 3, 7, null, 18});
    }

    private static BstNode secondRange() {
        return BstNode.fromQueue(new Integer[] {10, 5, 15, 3, 7, 13, 18, 1, null, 6});
    }

    @Test
    void theOfficialExamplesOfRangeSum() {
        assertEquals(32, Q938.rangeSumBST(firstRange(), 7, 15));
        assertEquals(23, Q938.rangeSumBST(secondRange(), 6, 10));
    }

    @Test
    void theBoundsSkipTheSidesTheyRuleOut() {
        int[] reads = new int[1];
        assertEquals(32, Q938.rangeSumBST(firstRange(), 7, 15, reads));
        assertEquals(5, reads[0]);
        reads = new int[1];
        assertEquals(23, Q938.rangeSumBST(secondRange(), 6, 10, reads));
        assertEquals(6, reads[0]);
        assertEquals(32, Q938.rangeSumEverywhere(firstRange(), 7, 15));
        assertEquals(23, Q938.rangeSumEverywhere(secondRange(), 6, 10));
    }

    @Test
    void aRangeOutsideEveryValueSumsToNothing() {
        int[] reads = new int[1];
        assertEquals(0, Q938.rangeSumBST(firstRange(), 100, 200, reads));
        assertEquals(3, reads[0]);
        assertEquals(0, Q938.rangeSumBST(null, 1, 2));
    }

    @Test
    void theRangeSumAgreesWithABruteForce() {
        Random random = new Random(938);
        for (int round = 0; round < 200; round++) {
            List<Integer> values = new ArrayList<>();
            int size = 1 + random.nextInt(12);
            for (int i = 0; i < size; i++) {
                int value = 1 + random.nextInt(40);
                if (!values.contains(value)) {
                    values.add(value);
                }
            }
            int[] stream = values.stream().mapToInt(Integer::intValue).toArray();
            BstNode root = new BstInsert().build(stream);
            int low = 1 + random.nextInt(40);
            int high = low + random.nextInt(40 - low + 1);
            int expected = 0;
            for (int value : values) {
                if (value >= low && value <= high) {
                    expected += value;
                }
            }
            assertEquals(expected, Q938.rangeSumBST(root, low, high), Arrays.toString(stream));
            assertEquals(expected, Q938.rangeSumEverywhere(root, low, high), Arrays.toString(stream));
        }
    }

    @Test
    void theOfficialExamplesOfRecover() {
        assertArrayEquals(new Integer[] {3, 1, null, null, 2},
                BstNode.toQueue(Q99.recoverTree(BstNode.fromQueue(new Integer[] {1, 3, null, null, 2}))));
        assertArrayEquals(new Integer[] {2, 1, 4, null, null, 3},
                BstNode.toQueue(Q99.recoverTree(BstNode.fromQueue(new Integer[] {3, 1, 4, null, null, 2}))));
    }

    @Test
    void recoveringKeepsTheShapeAndRestoresTheOrder() {
        Random random = new Random(99);
        for (int round = 0; round < 200; round++) {
            List<Integer> values = new ArrayList<>();
            int size = 2 + random.nextInt(10);
            while (values.size() < size) {
                int value = 1 + random.nextInt(60);
                if (!values.contains(value)) {
                    values.add(value);
                }
            }
            int[] stream = values.stream().mapToInt(Integer::intValue).toArray();
            BstNode root = new BstInsert().build(stream);
            int[] sorted = values.stream().mapToInt(Integer::intValue).sorted().toArray();
            int first = random.nextInt(sorted.length);
            int second = random.nextInt(sorted.length);
            while (second == first) {
                second = random.nextInt(sorted.length);
            }
            int[] misplaced = sorted.clone();
            int held = misplaced[first];
            misplaced[first] = misplaced[second];
            misplaced[second] = held;
            BstNode broken = assign(root, misplaced, new int[1]);
            BstNode fixed = Q99.recoverTree(broken);
            assertTrue(new BstValidate().bounded(fixed), Arrays.toString(misplaced));
            assertArrayEquals(sorted, BstEngine.wrapping(fixed).inorderOf(fixed), Arrays.toString(misplaced));
            assertArrayEquals(shapeOf(root), shapeOf(fixed), Arrays.toString(misplaced));
        }
    }

    @Test
    void anOrderedShapeIsReturnedUnchanged() {
        BstNode lesson = new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
        assertArrayEquals(BstNode.toQueue(lesson), BstNode.toQueue(Q99.recoverTree(lesson)));
        BstNode pair = BstNode.fromQueue(new Integer[] {2, 1});
        assertArrayEquals(new Integer[] {2, 1}, BstNode.toQueue(Q99.recoverTree(pair)));
    }

    private static BstNode assign(BstNode node, int[] inorder, int[] cursor) {
        if (node == null) {
            return null;
        }
        BstNode left = assign(node.left, inorder, cursor);
        int value = inorder[cursor[0]++];
        BstNode right = assign(node.right, inorder, cursor);
        return new BstNode(value, left, right);
    }

    private static Integer[] shapeOf(BstNode root) {
        Integer[] queue = BstNode.toQueue(root);
        for (int i = 0; i < queue.length; i++) {
            queue[i] = queue[i] == null ? null : 1;
        }
        return queue;
    }
}
