package atlas.atpath;

/** The 18.10 lesson: one tree measured by height tracking, and the two practice problems. */
public final class PathDemo {

    private PathDemo() {
    }

    private static PathNode lesson() {
        return new PathNode(1,
                new PathNode(2, new PathNode(4), new PathNode(5)),
                new PathNode(3, null, new PathNode(6)));
    }

    public static void main(String[] args) {
        Height walk = new Height();
        int diameter = walk.diameter(lesson());
        System.out.println("lesson: diameter " + diameter + " visits " + walk.visits() + " best " + walk.best());
        int sum = walk.maxPathSum(lesson());
        System.out.println("lesson: max sum " + sum + " visits " + walk.visits() + " best sum " + walk.bestSum());
        System.out.println("124 first -> " + new Q124().maxPathSum(PathOracle.fromSlots(new Integer[] {1, 2, 3})));
        System.out.println("124 second -> " + new Q124().maxPathSum(PathOracle.fromSlots(new Integer[] {-10, 9, 20, null, null, 15, 7})));
        System.out.println("124 single -> " + new Q124().maxPathSum(new PathNode(-3)));
        System.out.println("687 first -> " + new Q687().longestUnivaluePath(PathOracle.fromSlots(new Integer[] {5, 4, 5, 1, 1, null, 5})));
        System.out.println("687 second -> " + new Q687().longestUnivaluePath(PathOracle.fromSlots(new Integer[] {1, 4, 5, 4, 4, null, 5})));
        System.out.println("oracle -> diameter " + PathOracle.diameter(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " sum " + PathOracle.maxPathSum(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " univalue " + PathOracle.univalue(new Integer[] {5, 4, 5, 1, 1, null, 5}));
    }
}
