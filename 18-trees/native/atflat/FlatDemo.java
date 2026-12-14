package atlas.atflat;

/** The 18.24 lesson: flattening a tree into one right chain, and the two problems. */
public final class FlatDemo {

    private FlatDemo() {
    }

    private static FlatNode lesson() {
        return new FlatNode(1,
                new FlatNode(2, new FlatNode(3), new FlatNode(4)),
                new FlatNode(5, null, new FlatNode(6)));
    }

    public static void main(String[] args) {
        Flatten flatten = new Flatten();
        FlatNode first = flatten.reversePreorder(lesson());
        System.out.println("lesson: reverse preorder chain " + java.util.Arrays.toString(Flatten.chain(first))
                + " visits " + flatten.visits() + " links " + flatten.links());
        FlatNode second = flatten.rewire(lesson());
        System.out.println("lesson: rewired chain " + java.util.Arrays.toString(Flatten.chain(second))
                + " steps " + flatten.steps() + " links " + flatten.links());
        System.out.println("lesson: both are chains " + Flatten.isChain(first) + " " + Flatten.isChain(second));
        System.out.println("lesson: preorder kept " + java.util.Arrays.equals(Flatten.preorderOf(lesson()), Flatten.chain(second)));
        System.out.println("lesson: single node " + java.util.Arrays.toString(
                Flatten.chain(flatten.reversePreorder(new FlatNode(7)))));
        System.out.println("lesson: empty tree " + Flatten.chain(flatten.reversePreorder(null)).length);
        FlatNode leftChain = Flatten.fromSlots(new Integer[] {1, 2, null, 3, null});
        System.out.println("lesson: left chain rewired " + java.util.Arrays.toString(Flatten.chain(flatten.rewire(leftChain)))
                + " steps " + flatten.steps() + " links " + flatten.links());
        System.out.println("897 first -> " + java.util.Arrays.toString(Flatten.chain(Q897.increasingBST(Flatten.fromQueue(
                new Integer[] {5, 3, 6, 2, 4, null, 8, 1, null, null, null, 7, 9})))));
        System.out.println("897 second -> " + java.util.Arrays.toString(Flatten.chain(Q897.increasingBST(
                Flatten.fromQueue(new Integer[] {5, 1, 7})))));
        System.out.println("1038 first -> " + java.util.Arrays.toString(Flatten.slots(Q1038.bstToGst(Flatten.fromQueue(
                new Integer[] {4, 1, 6, 0, 2, 5, 7, null, null, null, 3, null, null, null, 8})))));
        System.out.println("1038 second -> " + java.util.Arrays.toString(Flatten.slots(Q1038.bstToGst(
                Flatten.fromQueue(new Integer[] {0, null, 1})))));
    }
}
