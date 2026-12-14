package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/** The two practice problems of the row, their edges, and a cross-check on random trees. */
class SearchPracticeTest {

    private static final Integer[] SMALL = new Integer[] {4, 2, 7, 1, 3};

    @Test
    void searchReturnsTheSubtreeOfTheValue() {
        assertArrayEquals(new Integer[] {2, 1, 3},
                BstNode.toQueue(Q700.searchBST(BstNode.fromQueue(SMALL), 2)));
        assertArrayEquals(new Integer[] {7},
                BstNode.toQueue(Q700.searchBST(BstNode.fromQueue(SMALL), 7)));
    }

    @Test
    void searchReturnsNothingForAMissingValue() {
        assertNull(Q700.searchBST(BstNode.fromQueue(SMALL), 5));
        assertNull(Q700.searchBST(null, 5));
    }

    @Test
    void searchFindsTheRootAndTheDeepestLeaf() {
        BstNode root = BstNode.fromQueue(SMALL);
        assertArrayEquals(SMALL, BstNode.toQueue(Q700.searchBST(root, 4)));
        assertArrayEquals(new Integer[] {1}, BstNode.toQueue(Q700.searchBST(root, 1)));
        assertNull(Q700.searchBST(root, 0));
        assertNull(Q700.searchBST(root, 9));
    }

    @Test
    void mergedOrdersOfTheOfficialExamples() {
        assertEquals(List.of(0, 1, 1, 2, 3, 4),
                Q1305.getAllElements(BstNode.fromQueue(new Integer[] {2, 1, 4}), BstNode.fromQueue(new Integer[] {1, 0, 3})));
        assertEquals(List.of(1, 1, 8, 8),
                Q1305.getAllElements(BstNode.fromQueue(new Integer[] {1, null, 8}), BstNode.fromQueue(new Integer[] {8, 1})));
    }

    @Test
    void mergedOrdersWithOneSideEmpty() {
        assertEquals(List.of(), Q1305.getAllElements(null, null));
        assertEquals(List.of(2), Q1305.getAllElements(BstNode.fromQueue(new Integer[] {2}), null));
        assertEquals(List.of(1, 2), Q1305.getAllElements(null, BstNode.fromQueue(new Integer[] {2, 1})));
    }

    @Test
    void mergedOrdersKeepEveryDuplicate() {
        assertEquals(List.of(5, 5, 5),
                Q1305.getAllElements(BstNode.fromQueue(new Integer[] {5}), BstNode.fromQueue(new Integer[] {5, 5})));
        assertEquals(List.of(1, 2, 3, 4, 5, 6),
                Q1305.getAllElements(BstEngine.of(1, 3, 5).root(), BstEngine.of(2, 4, 6).root()));
        assertArrayEquals(new Integer[] {1, 3, 5},
                BstNode.toQueue(BstNode.fromQueue(new Integer[] {1, 3, 5})));
    }

    @Test
    void mergeMatchesTheSortedUnionOnRandomTrees() {
        Random random = new Random(1902);
        for (int round = 0; round < 200; round++) {
            BstEngine first = randomTree(random);
            BstEngine second = randomTree(random);
            List<Integer> expected = new ArrayList<>();
            for (int value : first.inorder()) {
                expected.add(value);
            }
            for (int value : second.inorder()) {
                expected.add(value);
            }
            expected.sort(Integer::compareTo);
            assertEquals(expected, Q1305.getAllElements(first.root(), second.root()));
            for (int value : first.inorder()) {
                assertEquals(value, Q700.searchBST(first.root(), value).value);
            }
        }
    }

    private static BstEngine randomTree(Random random) {
        int size = random.nextInt(20);
        int[] values = new int[size];
        for (int i = 0; i < size; i++) {
            values[i] = random.nextInt(40) - 20;
        }
        return BstEngine.of(values);
    }
}
