package atlas.oddeven;

import java.util.List;

/** Prints the odd even lesson's numbers and the official examples of its two problems. */
public final class OddEvenDemo {
    private OddEvenDemo() {
    }

    /** The lesson chain: seven nodes, four odd positions and three even ones. */
    public static ListNode lesson() {
        return Chains.of(2, 1, 3, 5, 6, 4, 7);
    }

    public static void main(String[] args) {
        System.out.println("seven nodes, four odd positions");
        System.out.println("original            " + Chains.text(lesson()));

        OddEvenRoutes routes = new OddEvenRoutes();
        ListNode twoChains = routes.twoChains(lesson());
        System.out.println("two chains          " + Chains.text(twoChains) + " passes " + routes.passes()
                + " link writes " + routes.linkWrites() + " remembered " + routes.remembered());

        ListNode relinked = routes.collectThenRelink(lesson());
        System.out.println("collect then relink " + Chains.text(relinked) + " passes " + routes.passes()
                + " link writes " + routes.linkWrites() + " remembered " + routes.remembered());

        ListNode byValues = routes.byValues(lesson());
        System.out.println("move the values     " + Chains.text(byValues) + " passes " + routes.passes()
                + " link writes " + routes.linkWrites() + " value writes " + routes.valueWrites()
                + " remembered " + routes.remembered());

        System.out.println("five nodes          " + Chains.text(routes.twoChains(Chains.of(1, 2, 3, 4, 5))));
        System.out.println("two nodes           " + Chains.text(routes.twoChains(Chains.of(1, 2))));
        System.out.println("one node            " + Chains.text(routes.twoChains(Chains.of(9))));
        System.out.println("empty chain         " + Chains.text(routes.twoChains(null)));

        Q1670 queue = new Q1670();
        queue.pushFront(1);
        queue.pushBack(2);
        queue.pushMiddle(3);
        queue.pushMiddle(4);
        System.out.println("Design front middle back queue 1670");
        System.out.println("  after four pushes    " + queue.contents());
        System.out.println("  pop front, middle, back " + queue.popFront() + " " + queue.popMiddle() + " " + queue.popBack()
                + " left " + queue.contents());
        System.out.println("  pop front then empty " + queue.popFront() + " " + queue.contents() + " " + queue.popMiddle());

        Forest1110 forest = new Forest1110();
        TNode first = new TNode(1, new TNode(2, new TNode(4), new TNode(5)), new TNode(3, new TNode(6), new TNode(7)));
        List<String> one = Forest1110.readings(forest.delNodes(first, new int[] {3, 5}));
        System.out.println("Delete nodes and return forest 1110");
        System.out.println("  one two three four five six seven without three and five  " + one);
        TNode second = new TNode(1, new TNode(2, null, new TNode(3)), new TNode(4));
        System.out.println("  one two four with three under two without three           "
                + Forest1110.readings(forest.delNodes(second, new int[] {3})));
    }
}
