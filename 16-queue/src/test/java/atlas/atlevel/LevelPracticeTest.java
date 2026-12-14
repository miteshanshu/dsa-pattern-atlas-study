package atlas.atlevel;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class LevelPracticeTest {

    @Test
    void q107OfficialExamples() {
        assertEquals(List.of(List.of(15, 7), List.of(9, 20), List.of(3)),
                Q107.levelOrderBottom(TreeNode.of(3, 9, 20, null, null, 15, 7)));
        assertEquals(List.of(List.of(1)), Q107.levelOrderBottom(TreeNode.of(1)));
        assertEquals(List.of(), Q107.levelOrderBottom(null));
    }

    @Test
    void q107IsTheWalkReadBackwards() {
        TreeNode tree = TreeNode.of(1, 2, 3, 4, null, null, 5);
        List<List<Integer>> walk = LevelWalk.levels(tree);
        List<List<Integer>> flipped = new ArrayList<>();
        for (int row = walk.size() - 1; row >= 0; row--) {
            flipped.add(walk.get(row));
        }
        assertEquals(flipped, Q107.levelOrderBottom(tree));
        assertEquals(List.of(List.of(4, 5), List.of(2, 3), List.of(1)), flipped);
    }

    @Test
    void q515OfficialExamples() {
        assertArrayEquals(new int[] {1, 3, 9}, Q515.largestValues(TreeNode.of(1, 3, 2, 5, 3, null, 9)));
        assertArrayEquals(new int[] {1, 3}, Q515.largestValues(TreeNode.of(1, 2, 3)));
    }

    @Test
    void q515KeepsNegativeValues() {
        assertArrayEquals(new int[] {0, -1}, Q515.largestValues(TreeNode.of(0, -1, -2)));
        assertArrayEquals(new int[] {-5}, Q515.largestValues(TreeNode.of(-5)));
    }

    @Test
    void q515OnASingleNodeAndOnAChain() {
        assertArrayEquals(new int[] {7}, Q515.largestValues(TreeNode.of(7)));
        assertArrayEquals(new int[] {1, 2, 3}, Q515.largestValues(TreeNode.of(1, 2, null, 3)));
    }

    @Test
    void q515OnAnEmptyTree() {
        assertArrayEquals(new int[0], Q515.largestValues(null));
        assertEquals(List.of(), Q107.levelOrderBottom(null));
    }
}
