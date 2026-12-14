package atlas.atbst;

/** Prints the nineteenth row's lesson readings and both practice problems. */
public final class SubtreeDemo {

    private SubtreeDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        BstNode lesson = BstNode.fromQueue(new Integer[] {10, 5, 15, 1, 8, null, 7});
        BstSubtree finder = BstSubtree.of().find(lesson);
        System.out.println("lesson visits " + finder.visits() + " largest size " + finder.largestSize()
                + " best sum " + finder.bestSum());

        BstNode allSearch = BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
        BstSubtree whole = BstSubtree.of().find(allSearch);
        System.out.println("whole visits " + whole.visits() + " largest size " + whole.largestSize()
                + " best sum " + whole.bestSum());

        BstNode single = new BstNode(1);
        BstSubtree one = BstSubtree.of().find(single);
        System.out.println("single largest " + one.largestSize() + " best " + one.bestSum());
        BstSubtree empty = BstSubtree.of().find(null);
        System.out.println("empty largest " + empty.largestSize() + " best " + empty.bestSum()
                + " visits " + empty.visits());

        BstNode negative = BstNode.fromQueue(new Integer[] {-4, -2, -5});
        BstSubtree negatives = BstSubtree.of().find(negative);
        System.out.println("negative largest " + negatives.largestSize() + " best " + negatives.bestSum());

        System.out.println("1373 first " + Q1373.maxSumBST(
                BstNode.fromQueue(new Integer[] {1, 4, 3, 2, 4, 2, 5, null, null, null, null, null, null, 4, 6}))
                + " second " + Q1373.maxSumBST(BstNode.fromQueue(new Integer[] {4, 3, null, 1, 2}))
                + " third " + Q1373.maxSumBST(negative));

        System.out.println("968 first " + Q968.minCameraCover(BstNode.fromQueue(new Integer[] {0, 0, null, 0, 0}))
                + " second " + Q968.minCameraCover(
                        BstNode.fromQueue(new Integer[] {0, 0, null, 0, null, 0, null, null, 0}))
                + " single " + Q968.minCameraCover(new BstNode(0)));
    }
}
