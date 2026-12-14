package atlas.atcount;

/** The 18.26 lesson: counting a complete tree by its heights, and the two problems. */
public final class CountDemo {

    private CountDemo() {
    }

    public static void main(String[] args) {
        CountTree counter = new CountTree();
        CountNode six = CountTree.fromSlots(new Integer[] {1, 2, 3, 4, 5, 6});
        System.out.println("lesson: six nodes " + counter.countComplete(six)
                + " visits " + counter.visits() + " perfects " + counter.perfects()
                + " all " + counter.countAll(six));
        CountNode seven = CountTree.complete(7);
        System.out.println("lesson: seven nodes " + counter.countComplete(seven)
                + " visits " + counter.visits() + " perfects " + counter.perfects());
        System.out.println("lesson: single node " + counter.countComplete(new CountNode(1))
                + " visits " + counter.visits() + " perfects " + counter.perfects());
        System.out.println("lesson: empty tree " + counter.countComplete(null)
                + " visits " + counter.visits());
        CountNode twelve = CountTree.complete(12);
        System.out.println("lesson: twelve nodes " + counter.countComplete(twelve)
                + " visits " + counter.visits() + " perfects " + counter.perfects()
                + " all " + counter.countAll(twelve));
        System.out.println("lesson: complete verdict " + counter.isComplete(six) + " " + counter.isComplete(
                CountTree.fromSlots(new Integer[] {1, 2, 3, null, null, 4})));
        Q919 inserter = new Q919(CountTree.fromSlots(new Integer[] {1, 2}));
        System.out.println("919 insert 3 -> " + inserter.insert(3) + " insert 4 -> " + inserter.insert(4)
                + " root " + inserter.get_root().value);
        System.out.println("1104 14 -> " + Q1104.pathInZigZagTree(14));
        System.out.println("1104 26 -> " + Q1104.pathInZigZagTree(26));
        System.out.println("1104 1 -> " + Q1104.pathInZigZagTree(1));
    }
}
