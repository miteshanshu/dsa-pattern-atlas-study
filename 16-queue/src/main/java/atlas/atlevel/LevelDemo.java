package atlas.atlevel;

import java.util.Arrays;
import java.util.List;

/** The lesson's walk, the oracle beside it and both practice problems. */
public final class LevelDemo {

    private LevelDemo() {
    }

    public static void main(String[] args) {
        TreeNode lesson = TreeNode.of(3, 9, 20, null, null, 15, 7);
        LevelStats stats = new LevelStats();
        List<List<Integer>> rows = LevelWalk.levels(lesson, stats);
        System.out.println("lesson: seven nodes, three rows");
        System.out.println("rows " + rows);
        System.out.println("counters " + stats);
        System.out.println("oracle agrees " + rows.equals(LevelWalkOracle.levels(lesson)));
        LevelStats single = new LevelStats();
        System.out.println("single node " + LevelWalk.levels(TreeNode.of(1), single));
        System.out.println("counters " + single);
        LevelStats skewed = new LevelStats();
        System.out.println("skewed left " + LevelWalk.levels(TreeNode.of(1, 2, null, 3), skewed));
        System.out.println("counters " + skewed);
        System.out.println("empty " + LevelWalk.levels(null));
        System.out.println("107 seven nodes -> " + Q107.levelOrderBottom(lesson));
        System.out.println("107 single node -> " + Q107.levelOrderBottom(TreeNode.of(1)));
        System.out.println("107 empty -> " + Q107.levelOrderBottom(null));
        System.out.println("515 seven nodes -> " + Arrays.toString(Q515.largestValues(TreeNode.of(1, 3, 2, 5, 3, null, 9))));
        System.out.println("515 three nodes -> " + Arrays.toString(Q515.largestValues(TreeNode.of(1, 2, 3))));
        System.out.println("515 empty -> " + Arrays.toString(Q515.largestValues(null)));
    }
}
