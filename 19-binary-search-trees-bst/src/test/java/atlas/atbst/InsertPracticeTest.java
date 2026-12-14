package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** The two practice problems of the row, their edges, and a cross-check on small streams. */
class InsertPracticeTest {

    @Test
    void insertReturnsTheRootWithTheValueAdded() {
        assertArrayEquals(new Integer[] {4, 2, 7, 1, 3, 5},
                BstNode.toQueue(Q701.insertIntoBST(BstNode.fromQueue(new Integer[] {4, 2, 7, 1, 3}), 5)));
        assertArrayEquals(new Integer[] {40, 20, 60, 10, 30, 50, 70, null, null, 25},
                BstNode.toQueue(Q701.insertIntoBST(BstNode.fromQueue(new Integer[] {40, 20, 60, 10, 30, 50, 70}), 25)));
    }

    @Test
    void insertOnAnEmptyTreeMakesARoot() {
        assertArrayEquals(new Integer[] {5}, BstNode.toQueue(Q701.insertIntoBST(null, 5)));
    }

    @Test
    void insertKeepsTheOrderOfEveryValue() {
        BstEngine tree = BstEngine.of(50, 30, 70, 20, 40, 60, 80);
        BstNode root = Q701.insertIntoBST(tree.root(), 65);
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 65, 70, 80}, BstEngine.wrapping(root).inorder());
        assertEquals(8, BstEngine.wrapping(root).size());
    }

    @Test
    void reorderingsOnTheOfficialExamples() {
        assertEquals(1, Q1569.numOfWays(new int[] {2, 1, 3}));
        assertEquals(5, Q1569.numOfWays(new int[] {3, 4, 5, 1, 2}));
        assertEquals(0, Q1569.numOfWays(new int[] {1, 2, 3}));
    }

    @Test
    void reorderingsOnSmallStreams() {
        assertEquals(0, Q1569.numOfWays(new int[] {7}));
        assertEquals(0, Q1569.numOfWays(new int[] {2, 1}));
        assertEquals(0, Q1569.numOfWays(new int[] {1, 2}));
        assertEquals(1, Q1569.numOfWays(new int[] {2, 1, 3}));
        assertEquals(2, Q1569.numOfWays(new int[] {3, 1, 2, 4}));
    }

    @Test
    void reorderingsOnASymmetricTree() {
        assertEquals(1, Q1569.numOfWays(new int[] {2, 1, 3}));
        assertEquals(79, Q1569.numOfWays(new int[] {4, 2, 1, 3, 6, 5, 7}));
    }

    @Test
    void reorderingsMatchABruteForceOnSmallStreams() {
        Random random = new Random(1903);
        for (int round = 0; round < 40; round++) {
            int size = 1 + random.nextInt(6);
            List<Integer> values = new ArrayList<>();
            for (int i = 1; i <= size; i++) {
                values.add(i);
            }
            java.util.Collections.shuffle(values, random);
            int[] nums = values.stream().mapToInt(Integer::intValue).toArray();
            int[] shape = shapeOf(nums);
            int matches = 0;
            for (int[] candidate : permutations(nums)) {
                if (Arrays.equals(shape, shapeOf(candidate))) {
                    matches++;
                }
            }
            assertEquals(matches - 1, Q1569.numOfWays(nums), Arrays.toString(nums));
        }
    }

    private static int[] shapeOf(int[] values) {
        BstNode root = new BstInsert().build(values);
        return BstNode.toQueue(root).length == 0 ? new int[0] : levelOrder(root);
    }

    private static int[] levelOrder(BstNode root) {
        Integer[] slots = BstNode.toQueue(root);
        int[] out = new int[slots.length];
        for (int i = 0; i < slots.length; i++) {
            out[i] = slots[i] == null ? -1 : slots[i];
        }
        return out;
    }

    private static List<int[]> permutations(int[] values) {
        List<int[]> out = new ArrayList<>();
        permute(values.clone(), 0, out);
        return out;
    }

    private static void permute(int[] values, int index, List<int[]> out) {
        if (index == values.length) {
            out.add(values.clone());
            return;
        }
        for (int i = index; i < values.length; i++) {
            int swap = values[index];
            values[index] = values[i];
            values[i] = swap;
            permute(values, index + 1, out);
            swap = values[index];
            values[index] = values[i];
            values[i] = swap;
        }
    }
}
