package atlas.atpaths;

import java.util.List;

/** The 18.14 lesson: every root to leaf path, and the two problems. */
public final class PathsDemo {

    private PathsDemo() {
    }

    private static PathsNode lesson() {
        return new PathsNode(1,
                new PathsNode(2, new PathsNode(4), new PathsNode(5)),
                new PathsNode(3, null, new PathsNode(6)));
    }

    public static void main(String[] args) {
        PathWalk walk = new PathWalk();
        List<List<Integer>> paths = walk.allPaths(lesson());
        System.out.println("lesson: paths " + paths.size() + " visits " + walk.visits() + " leaves " + walk.leaves()
                + " copies " + walk.copies() + " deepest " + walk.deepest());
        System.out.println("lesson: first " + paths.get(0) + " last " + paths.get(paths.size() - 1));
        System.out.println("lesson: path to 6 " + walk.pathTo(lesson(), 6) + " path to 5 " + walk.pathTo(lesson(), 5));
        System.out.println("988 first -> " + Q988.smallestFromLeaf(PathsOracle.fromSlots(new Integer[] {0, 1, 2, 3, 4, 3, 4})));
        System.out.println("988 second -> " + Q988.smallestFromLeaf(PathsOracle.fromSlots(new Integer[] {25, 1, 3, 1, 3, 0, 2})));
        System.out.println("988 third -> " + Q988.smallestFromLeaf(PathsOracle.fromSlots(new Integer[] {2, 2, 1, null, 1, 0, null, 0})));
        System.out.println("2096 first -> " + Q2096.getDirections(PathsOracle.fromSlots(new Integer[] {5, 1, 2, 3, null, 6, 4}), 3, 6));
        System.out.println("2096 second -> " + Q2096.getDirections(PathsOracle.fromSlots(new Integer[] {2, 1}), 2, 1));
        System.out.println("oracle -> paths " + PathsOracle.allPaths(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " path to 6 " + PathsOracle.pathTo(new Integer[] {1, 2, 3, 4, 5, null, 6}, 6));
    }
}
