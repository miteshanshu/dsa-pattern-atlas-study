package atlas.flatten;

/** Prints the flatten lesson's numbers and the official examples of its two problems. */
public final class FlattenDemo {
    private FlattenDemo() {
    }

    /** The lesson chain: three levels, twelve nodes, the official shape of the multilevel list. */
    public static FlatNode lesson() {
        FlatNode head = FlatList.of(1, 2, 3, 4, 5, 6);
        FlatNode level2 = FlatList.of(7, 8, 9, 10);
        FlatNode level3 = FlatList.of(11, 12);
        FlatList.withChild(level2, 1, level3);
        FlatList.withChild(head, 1, level2);
        return head;
    }

    public static void main(String[] args) {
        FlatNode head = lesson();
        System.out.println("three levels, twelve nodes");
        System.out.println("depth first order   " + join(FlattenOracle.array(head)));
        System.out.println("breadth first order " + FlatList.toText(new FlattenRoutes().breadth(copyForBreadth(head))));

        FlatNode first = lesson();
        FlattenRoutes routes = new FlattenRoutes();
        routes.recursive(first);
        System.out.println("recursive           writes " + routes.writes() + " visits " + routes.visits());

        FlatNode second = lesson();
        routes.stack(second);
        System.out.println("stack               writes " + routes.writes() + " visits " + routes.visits());

        FlatNode third = lesson();
        routes.collectThenRelink(third);
        System.out.println("collect then relink writes " + routes.writes() + " visits " + routes.visits());

        System.out.println("flattened chain     " + FlatList.toText(first));
        System.out.println("prev links hold " + FlatList.prevLinksHold(first) + " no children left " + FlatList.noChildren(first));
        System.out.println("node count kept " + FlatList.countAll(lesson()) + " to " + FlatList.length(first));

        Branch leaf = new Branch(1);
        Branch root = new Branch(1, new Branch(0, new Branch(0), new Branch(1)), new Branch(1, new Branch(0), new Branch(1)));
        System.out.println("Sum of root to leaf 1022");
        System.out.println("  one zero one zero one zero one   " + new RootToLeaf1022().sumRootToLeaf(root));
        System.out.println("  single zero                      " + new RootToLeaf1022().sumRootToLeaf(new Branch(0)));

        Branch deep = new Branch(5, new Branch(4, new Branch(11, new Branch(7), new Branch(2)), null),
                new Branch(8, new Branch(13), new Branch(4, null, new Branch(1))));
        System.out.println("Path sum 112");
        System.out.println("  target twenty two   " + new PathSum112().hasPathSum(deep, 22));
        System.out.println("  target five on one two three   " + new PathSum112().hasPathSum(
                new Branch(1, new Branch(2), new Branch(3)), 5));
        System.out.println("  empty tree target zero   " + new PathSum112().hasPathSum(null, 0));
    }

    private static String join(int[] values) {
        StringBuilder out = new StringBuilder();
        for (int value : values) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(value);
        }
        return out.toString();
    }

    private static FlatNode copyForBreadth(FlatNode head) {
        FlatNode built = FlatList.of(1, 2, 3, 4, 5, 6);
        FlatNode level2 = FlatList.of(7, 8, 9, 10);
        FlatNode level3 = FlatList.of(11, 12);
        FlatList.withChild(level2, 1, level3);
        FlatList.withChild(built, 1, level2);
        return built;
    }
}
