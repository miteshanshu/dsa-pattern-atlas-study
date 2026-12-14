package atlas.atbst;

/** Prints the twentieth row's lesson readings and both practice problems. */
public final class RangeDemo {

    private RangeDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        BstNode lesson = BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
        BstRange pruned = BstRange.of().sumInRange(lesson, 30, 60);
        System.out.println("pruned sum " + pruned.sum() + " visits " + pruned.visits()
                + " prunes " + pruned.prunes());
        BstRange full = BstRange.of().sumFull(lesson, 30, 60);
        System.out.println("full sum " + full.sum() + " visits " + full.visits()
                + " prunes " + full.prunes());

        BstRange everything = BstRange.of().sumInRange(lesson, 10, 90);
        System.out.println("everything sum " + everything.sum() + " visits " + everything.visits()
                + " prunes " + everything.prunes());
        BstRange nothing = BstRange.of().sumInRange(lesson, 100, 200);
        System.out.println("nothing sum " + nothing.sum() + " visits " + nothing.visits()
                + " prunes " + nothing.prunes());
        BstRange single = BstRange.of().sumInRange(new BstNode(7), 7, 7);
        System.out.println("single sum " + single.sum() + " visits " + single.visits()
                + " prunes " + single.prunes());
        BstRange empty = BstRange.of().sumInRange(null, 1, 10);
        System.out.println("empty sum " + empty.sum() + " visits " + empty.visits()
                + " prunes " + empty.prunes());

        System.out.println("230 k3 " + Q230.kthSmallest(lesson, 3) + " k1 " + Q230.kthSmallest(lesson, 1)
                + " k7 " + Q230.kthSmallest(lesson, 7));
        System.out.println("96 shapes n1 " + Q96.numTrees(1) + " n3 " + Q96.numTrees(3)
                + " n5 " + Q96.numTrees(5) + " n19 " + Q96.numTrees(19));
    }
}
