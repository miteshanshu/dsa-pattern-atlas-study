package atlas.atpost;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PostorderTest {

    private static PostNode lesson() {
        return new PostNode(1,
                new PostNode(2, new PostNode(4), new PostNode(5)),
                new PostNode(3, null, new PostNode(6)));
    }

    @Test
    void theLessonWalksLeftRightNode() {
        Postorder walk = new Postorder();
        assertEquals(List.of(4, 5, 2, 6, 3, 1), walk.recursive(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(3, walk.maxDepth());
    }

    @Test
    void theOneStackWalkAgreesWithTheRecursion() {
        Postorder walk = new Postorder();
        assertEquals(List.of(4, 5, 2, 6, 3, 1), walk.oneStack(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(12, walk.pushes());
        assertEquals(5, walk.maxStack());
    }

    @Test
    void theTwoStackWalkAgreesWithTheRecursion() {
        Postorder walk = new Postorder();
        assertEquals(List.of(4, 5, 2, 6, 3, 1), walk.twoStacks(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(6, walk.pushes());
        assertEquals(6, walk.pushesSecond());
        assertEquals(2, walk.maxStack());
    }

    @Test
    void anEmptyTreeWalksNothing() {
        Postorder walk = new Postorder();
        assertTrue(walk.recursive(null).isEmpty());
        assertTrue(walk.oneStack(null).isEmpty());
        assertTrue(walk.twoStacks(null).isEmpty());
        assertEquals(0, walk.visits());
    }

    @Test
    void aSingleNodeWalksItself() {
        Postorder walk = new Postorder();
        assertEquals(List.of(7), walk.recursive(new PostNode(7)));
        assertEquals(List.of(7), walk.oneStack(new PostNode(7)));
        assertEquals(List.of(7), walk.twoStacks(new PostNode(7)));
    }

    @Test
    void aLeftChainWalksFromTheBottomUp() {
        PostNode chain = new PostNode(1, new PostNode(2, new PostNode(3), null), null);
        Postorder walk = new Postorder();
        assertEquals(List.of(3, 2, 1), walk.recursive(chain));
        assertEquals(List.of(3, 2, 1), walk.oneStack(chain));
        assertEquals(List.of(3, 2, 1), walk.twoStacks(chain));
    }

    @Test
    void theCountersResetBetweenWalks() {
        Postorder walk = new Postorder();
        walk.oneStack(lesson());
        assertEquals(12, walk.pushes());
        walk.twoStacks(new PostNode(9));
        assertEquals(1, walk.pushes());
        assertEquals(1, walk.visits());
    }

    @Test
    void theTwoStackWalkReversesANodeRightLeftWalk() {
        PostNode root = lesson();
        List<Integer> nodeRightLeft = new ArrayList<>();
        nodeRightLeft(root, nodeRightLeft);
        List<Integer> reversed = new ArrayList<>(nodeRightLeft);
        java.util.Collections.reverse(reversed);
        Postorder walk = new Postorder();
        assertEquals(reversed, walk.twoStacks(root));
    }

    private static void nodeRightLeft(PostNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        out.add(node.value);
        nodeRightLeft(node.right, out);
        nodeRightLeft(node.left, out);
    }

    @Test
    void theOracleAgreesOnThreeHundredRandomTrees() {
        Random random = new Random(1805);
        Postorder walk = new Postorder();
        for (int round = 0; round < 300; round++) {
            int size = random.nextInt(12) + 1;
            List<PostNode> nodes = new ArrayList<>();
            for (int value = 1; value <= size; value++) {
                nodes.add(new PostNode(random.nextInt(50)));
            }
            for (int value = 2; value <= size; value++) {
                int placed = 0;
                while (placed == 0) {
                    int above = random.nextInt(value - 1);
                    if (nodes.get(above).left == null && random.nextBoolean()) {
                        nodes.get(above).left = nodes.get(value - 1);
                        placed = 1;
                    } else if (nodes.get(above).right == null) {
                        nodes.get(above).right = nodes.get(value - 1);
                        placed = 1;
                    }
                }
            }
            PostNode root = nodes.get(0);
            List<Integer> expected = PostOracle.postorder(PostOracle.slots(root));
            assertEquals(expected, walk.recursive(root), "recursive size " + size);
            assertEquals(expected, walk.oneStack(root), "one stack size " + size);
            assertEquals(expected, walk.twoStacks(root), "two stacks size " + size);
        }
    }
}
