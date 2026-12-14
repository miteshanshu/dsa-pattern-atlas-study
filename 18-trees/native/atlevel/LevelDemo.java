package atlas.atlevel;

import java.util.List;

/** The 18.06 lesson: one tree read level by level, and the two practice problems. */
public final class LevelDemo {

    private LevelDemo() {
    }

    private static LevelNode lesson() {
        return new LevelNode(1,
                new LevelNode(2, new LevelNode(4), new LevelNode(5)),
                new LevelNode(3, null, new LevelNode(6)));
    }

    public static void main(String[] args) {
        LevelOrder walk = new LevelOrder();
        List<List<Integer>> bySize = walk.bySize(lesson());
        System.out.println("lesson: by size " + bySize + " visits " + walk.visits()
                + " queue max " + walk.queueMax() + " levels " + walk.levels());
        List<List<Integer>> byMarker = walk.byMarker(lesson());
        System.out.println("lesson: by marker " + byMarker + " markers " + walk.markers()
                + " queue max " + walk.queueMax());
        System.out.println("agree " + bySize.equals(byMarker));
        System.out.println("102 first -> " + Q102.levelOrder(LevelOracle.fromLevelOrder(new Integer[] {3, 9, 20, null, null, 15, 7})));
        System.out.println("102 second -> " + Q102.levelOrder(LevelOracle.fromLevelOrder(new Integer[] {1})));
        System.out.println("102 empty -> " + Q102.levelOrder(null));
        System.out.println("637 first -> " + Q637.averageOfLevels(LevelOracle.fromLevelOrder(new Integer[] {3, 9, 20, null, null, 15, 7})));
        System.out.println("637 second -> " + Q637.averageOfLevels(LevelOracle.fromLevelOrder(new Integer[] {3, 9, 20, 15, 7})));
        System.out.println("oracle -> " + LevelOracle.levels(new Integer[] {1, 2, 3, 4, 5, null, 6}));
    }
}
