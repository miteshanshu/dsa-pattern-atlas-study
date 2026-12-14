package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The lesson's counts, the chain that separates the two builds, and the round trip. */
class PreorderTest {

    private static final int[] LESSON = {50, 30, 20, 40, 70, 60, 80};

    private static void inorder(BstNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        inorder(node.left, out);
        out.add(node.value);
        inorder(node.right, out);
    }

    private static int[] inorderOf(BstNode node) {
        List<Integer> out = new ArrayList<>();
        inorder(node, out);
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = out.get(i);
        }
        return values;
    }

    private static void preorder(BstNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        out.add(node.value);
        preorder(node.left, out);
        preorder(node.right, out);
    }

    private static int[] preorderOf(BstNode node) {
        List<Integer> out = new ArrayList<>();
        preorder(node, out);
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = out.get(i);
        }
        return values;
    }

    @Test
    void theLessonBuildGivesTheOrderInOrder() {
        BstNode root = BstPreorder.of(LESSON).build();
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, inorderOf(root));
        assertArrayEquals(LESSON, preorderOf(root));
    }

    @Test
    void theLessonBuildCountsItsCalls() {
        BstPreorder builder = BstPreorder.of(LESSON);
        builder.build();
        assertEquals(15, builder.calls());
        assertEquals(13, builder.boundChecks());
        assertEquals(7, builder.size());
    }

    @Test
    void theNaiveBuildComparesFewerTimesOnTheLessonSequence() {
        BstPreorder.Naive naive = new BstPreorder.Naive(LESSON);
        assertEquals(10, naive.comparisons());
        assertEquals(2, naive.height());
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, inorderOf(naive.root()));
    }

    @Test
    void theChainIsWhereTheNaiveBuildLoses() {
        int[] chain = {1, 2, 3, 4, 5, 6, 7};
        BstPreorder builder = BstPreorder.of(chain);
        builder.build();
        assertEquals(13, builder.boundChecks());
        BstPreorder.Naive naive = new BstPreorder.Naive(chain);
        assertEquals(21, naive.comparisons());
        assertEquals(6, naive.height());
    }

    @Test
    void anEmptySequenceBuildsNothing() {
        BstPreorder builder = BstPreorder.of();
        assertNull(builder.build());
        assertEquals(1, builder.calls());
        assertEquals(0, builder.boundChecks());
    }

    @Test
    void oneValueBuildsOneNode() {
        BstPreorder builder = BstPreorder.of(42);
        BstNode root = builder.build();
        assertEquals(42, root.value);
        assertNull(root.left);
        assertNull(root.right);
        assertEquals(3, builder.calls());
        assertEquals(1, builder.boundChecks());
    }

    @Test
    void everyRandomTreeRoundTripsThroughItsPreorder() {
        Random random = new Random(1916L);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(20);
            int[] stream = new int[size];
            for (int i = 0; i < size; i++) {
                stream[i] = 1 + random.nextInt(50);
            }
            BstNode original = BstEngine.of(stream).root();
            int[] pre = preorderOf(original);
            BstNode rebuilt = BstPreorder.of(pre).build();
            assertArrayEquals(inorderOf(original), inorderOf(rebuilt), "round " + round);
            assertArrayEquals(pre, preorderOf(rebuilt), "round " + round);
        }
    }

    @Test
    void aRepeatedValueGoesLeft() {
        BstNode root = BstPreorder.of(5, 5, 3, 7).build();
        assertEquals(5, root.value);
        assertEquals(5, root.left.value);
        assertEquals(3, root.left.left.value);
        assertEquals(7, root.right.value);
    }

    @Test
    void theBuildReadsTheSequenceOnce() {
        BstPreorder builder = BstPreorder.of(LESSON);
        builder.build();
        int firstCalls = builder.calls();
        builder.build();
        assertEquals(firstCalls, builder.calls(), "a second build starts from the same counts");
        assertEquals(15, builder.calls());
    }
}
