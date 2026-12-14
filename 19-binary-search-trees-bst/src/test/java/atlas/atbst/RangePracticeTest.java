package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings: a count that prunes one side, and an order that needs no pruning. */
class RangePracticeTest {

    private static void fill(BstNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        fill(node.left, out);
        out.add(node.value);
        fill(node.right, out);
    }

    private static List<Integer> order(BstNode node) {
        List<Integer> out = new ArrayList<>();
        fill(node, out);
        return out;
    }

    @Test
    void q230AnswersTheOfficialExamples() {
        assertEquals(1, Q230.kthSmallest(BstNode.fromQueue(new Integer[] {3, 1, 4, null, 2}), 1));
        assertEquals(3, Q230.kthSmallest(
                BstNode.fromQueue(new Integer[] {5, 3, 6, 2, 4, null, null, 1}), 3));
    }

    @Test
    void q230AnswersOneNode() {
        assertEquals(7, Q230.kthSmallest(new BstNode(7), 1));
    }

    @Test
    void q230AgreesWithTheSortedOrder() {
        Random random = new Random(230230L);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(20);
            int[] stream = new int[size];
            for (int i = 0; i < size; i++) {
                stream[i] = 1 + random.nextInt(50);
            }
            BstNode root = BstEngine.of(stream).root();
            List<Integer> values = order(root);
            int k = 1 + random.nextInt(values.size());
            assertEquals(values.get(k - 1), Q230.kthSmallest(root, k), "round " + round);
        }
    }

    @Test
    void q96AnswersTheOfficialExamples() {
        assertEquals(1, Q96.numTrees(1));
        assertEquals(5, Q96.numTrees(3));
    }

    @Test
    void q96CountsTheSmallSizesByHand() {
        assertEquals(1, Q96.numTrees(0));
        assertEquals(2, Q96.numTrees(2));
        assertEquals(14, Q96.numTrees(4));
        assertEquals(42, Q96.numTrees(5));
    }

    @Test
    void q96AgreesWithACountedRecursion() {
        for (int n = 1; n <= 12; n++) {
            assertEquals(countByHand(n), Q96.numTrees(n), "n " + n);
        }
    }

    @Test
    void q96AnswersTheLargestInput() {
        assertEquals(1767263190, Q96.numTrees(19));
    }

    private static long countByHand(int n) {
        if (n <= 1) {
            return 1;
        }
        long total = 0;
        for (int left = 0; left < n; left++) {
            total += countByHand(left) * countByHand(n - 1 - left);
        }
        return total;
    }
}
