package atlas.midlist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MiddlePracticeTest {
    @Test
    void sortedListToBstOfficialExample() {
        SortedListToBst109.BstNode root = SortedListToBst109.build(MidNodeArray.of(-10, -3, 0, 5, 9));
        assertArrayEquals(new int[] {0, -3, -10, 9, 5}, SortedListToBst109.preorder(root));
        assertEquals(3, SortedListToBst109.height(root));
    }

    @Test
    void sortedListToBstEmptyList() {
        assertEquals(null, SortedListToBst109.build(null));
        assertEquals(0, SortedListToBst109.height(null));
    }

    @Test
    void sortedListToBstIsBalancedForEveryLength() {
        for (int n = 0; n <= 33; n++) {
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = i;
            SortedListToBst109.BstNode root = SortedListToBst109.build(MidNodeArray.of(values));
            int height = SortedListToBst109.height(root);
            int bound = (int) Math.ceil(Math.log(Math.max(n, 1) + 1) / Math.log(2)) + 1;
            assertTrue(height <= bound, "n=" + n + " height=" + height);
        }
    }

    @Test
    void sortedListToBstIsASearchTree() {
        SortedListToBst109.BstNode root = SortedListToBst109.build(MidNodeArray.of(1, 2, 3, 4, 5, 6, 7));
        List<Integer> inorder = new ArrayList<>();
        inorder(root, inorder);
        assertEquals(List.of(1, 2, 3, 4, 5, 6, 7), inorder);
    }

    @Test
    void oddEvenOfficialExamples() {
        assertArrayEquals(new int[] {1, 3, 5, 2, 4},
                MidNodeArray.toArray(OddEvenList328.oddEven(MidNodeArray.of(1, 2, 3, 4, 5))));
        assertArrayEquals(new int[] {2, 3, 6, 7, 1, 5, 4},
                MidNodeArray.toArray(OddEvenList328.oddEven(MidNodeArray.of(2, 1, 3, 5, 6, 4, 7))));
    }

    @Test
    void oddEvenShortChains() {
        assertEquals(null, OddEvenList328.oddEven(null));
        assertArrayEquals(new int[] {1}, MidNodeArray.toArray(OddEvenList328.oddEven(MidNodeArray.of(1))));
        assertArrayEquals(new int[] {1, 2}, MidNodeArray.toArray(OddEvenList328.oddEven(MidNodeArray.of(1, 2))));
    }

    @Test
    void oddEvenAgreesWithTheArrayOnRandomChains() {
        Random random = new Random(1409L);
        for (int r = 0; r < 300; r++) {
            int n = random.nextInt(10);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = random.nextInt(20);
            int[] want = new int[n];
            int at = 0;
            for (int i = 0; i < n; i += 2) want[at++] = values[i];
            for (int i = 1; i < n; i += 2) want[at++] = values[i];
            assertArrayEquals(want, MidNodeArray.toArray(OddEvenList328.oddEven(MidNodeArray.of(values))));
        }
    }

    @Test
    void partitionOfficialExample() {
        assertArrayEquals(new int[] {1, 2, 2, 4, 3, 5},
                MidNodeArray.toArray(PartitionList86.partition(MidNodeArray.of(1, 4, 3, 2, 5, 2), 3)));
        assertArrayEquals(new int[] {1, 2}, MidNodeArray.toArray(PartitionList86.partition(MidNodeArray.of(2, 1), 2)));
    }

    @Test
    void partitionKeepsEveryNodeAndTheOrderInsideEachPart() {
        Random random = new Random(1409L);
        for (int r = 0; r < 300; r++) {
            int n = random.nextInt(10);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = random.nextInt(10);
            int x = random.nextInt(10);
            int[] got = MidNodeArray.toArray(PartitionList86.partition(MidNodeArray.of(values), x));
            assertEquals(n, got.length);
            int[] want = new int[n];
            int at = 0;
            for (int v : values) if (v < x) want[at++] = v;
            for (int v : values) if (v >= x) want[at++] = v;
            assertArrayEquals(want, got);
        }
    }

    @Test
    void partitionEmptyAndSingle() {
        assertEquals(null, PartitionList86.partition(null, 3));
        assertArrayEquals(new int[] {5}, MidNodeArray.toArray(PartitionList86.partition(MidNodeArray.of(5), 3)));
    }

    @Test
    void everyPracticeChainStillHoldsTheSameValues() {
        int[] values = {1, 4, 3, 2, 5, 2};
        int[] after = MidNodeArray.toArray(PartitionList86.partition(MidNodeArray.of(values), 3));
        int[] sorted = after.clone();
        java.util.Arrays.sort(sorted);
        int[] original = values.clone();
        java.util.Arrays.sort(original);
        assertArrayEquals(original, sorted);
    }

    private static void inorder(SortedListToBst109.BstNode node, List<Integer> out) {
        if (node == null) return;
        inorder(node.left, out);
        out.add(node.value);
        inorder(node.right, out);
    }
}
