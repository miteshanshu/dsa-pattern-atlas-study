package atlas.reclist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class RecursivePracticeTest {

    private static int[] sum(int[] a, int[] b) {
        return RecNodeArray.toArray(AddTwoNumbers2.addTwoNumbers(RecNodeArray.of(a), RecNodeArray.of(b)));
    }

    @Test
    void addTwoNumbersOnTheOfficialCases() {
        assertArrayEquals(new int[] {7, 0, 8}, sum(new int[] {2, 4, 3}, new int[] {5, 6, 4}));
        assertArrayEquals(new int[] {0}, sum(new int[] {0}, new int[] {0}));
    }

    @Test
    void addTwoNumbersWhenOneChainIsLonger() {
        assertArrayEquals(new int[] {8, 9, 9, 9, 0, 0, 0, 1}, sum(new int[] {9, 9, 9, 9, 9, 9, 9}, new int[] {9, 9, 9, 9}));
    }

    @Test
    void addTwoNumbersKeepsATrailingCarry() {
        assertArrayEquals(new int[] {0, 1}, sum(new int[] {9}, new int[] {1}));
    }

    @Test
    void addTwoNumbersAgreesWithAnArrayOnRandomDigits() {
        Random random = new Random(2);
        for (int round = 0; round < 300; round++) {
            int[] a = digits(random, 1 + random.nextInt(5));
            int[] b = digits(random, 1 + random.nextInt(5));
            assertArrayEquals(RecursiveOracle.added(a, b), sum(a, b));
        }
    }

    private static int[] digits(Random random, int length) {
        int[] out = new int[length];
        out[0] = 1 + random.nextInt(9);
        for (int i = 1; i < length; i++) out[i] = random.nextInt(10);
        return out;
    }

    @Test
    void reorderListOnTheOfficialCases() {
        RecNode five = RecNodeArray.of(1, 2, 3, 4, 5);
        ReorderList143.reorderList(five);
        assertArrayEquals(new int[] {1, 5, 2, 4, 3}, RecNodeArray.toArray(five));
        RecNode four = RecNodeArray.of(1, 2, 3, 4);
        ReorderList143.reorderList(four);
        assertArrayEquals(new int[] {1, 4, 2, 3}, RecNodeArray.toArray(four));
        RecNode one = RecNodeArray.of(9);
        ReorderList143.reorderList(one);
        assertArrayEquals(new int[] {9}, RecNodeArray.toArray(one));
    }

    @Test
    void reorderListOfAnEmptyChain() {
        ReorderList143.reorderList(null);
    }

    @Test
    void reorderListOfTwoNodes() {
        RecNode two = RecNodeArray.of(1, 2);
        ReorderList143.reorderList(two);
        assertArrayEquals(new int[] {1, 2}, RecNodeArray.toArray(two));
    }

    @Test
    void reorderListAgreesWithAnArrayOnRandomChains() {
        Random random = new Random(143);
        for (int round = 0; round < 300; round++) {
            int length = random.nextInt(10);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) values[i] = 1 + random.nextInt(1000);
            RecNode head = RecNodeArray.of(values);
            ReorderList143.reorderList(head);
            int[] want = new int[length];
            int left = 0;
            int right = length - 1;
            int i = 0;
            while (left <= right) {
                want[i++] = values[left++];
                if (left <= right) want[i++] = values[right--];
            }
            assertArrayEquals(want, RecNodeArray.toArray(head));
        }
    }

    @Test
    void flattenOnTheOfficialCase() {
        FlattenTree114.TreeNode root = new FlattenTree114.TreeNode(1);
        root.left = new FlattenTree114.TreeNode(2);
        root.right = new FlattenTree114.TreeNode(5);
        root.left.left = new FlattenTree114.TreeNode(3);
        root.left.right = new FlattenTree114.TreeNode(4);
        root.right.right = new FlattenTree114.TreeNode(6);
        FlattenTree114.flatten(root);
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6}, chain(root));
    }

    @Test
    void flattenOfAnEmptyTree() {
        FlattenTree114.flatten(null);
    }

    @Test
    void flattenOfASingleNode() {
        FlattenTree114.TreeNode root = new FlattenTree114.TreeNode(7);
        FlattenTree114.flatten(root);
        assertArrayEquals(new int[] {7}, chain(root));
    }

    @Test
    void flattenLeavesNoLeftChild() {
        FlattenTree114.TreeNode root = new FlattenTree114.TreeNode(1);
        root.left = new FlattenTree114.TreeNode(2);
        root.left.left = new FlattenTree114.TreeNode(3);
        FlattenTree114.flatten(root);
        for (FlattenTree114.TreeNode node = root; node != null; node = node.right) {
            assertEquals(null, node.left);
        }
        assertArrayEquals(new int[] {1, 2, 3}, chain(root));
    }

    private static int[] chain(FlattenTree114.TreeNode root) {
        int count = 0;
        for (FlattenTree114.TreeNode node = root; node != null; node = node.right) count++;
        int[] out = new int[count];
        int i = 0;
        for (FlattenTree114.TreeNode node = root; node != null; node = node.right) out[i++] = node.value;
        return out;
    }
}
