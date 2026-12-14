package atlas.partition;

import java.util.Random;

/** Prints the partition lesson's numbers and the official examples of its two problems. */
public final class PartitionDemo {
    private PartitionDemo() {
    }

    /** The lesson chain and its value: six nodes, three below three and three at or above it. */
    public static ListNode lesson() {
        return Chains.of(1, 4, 3, 2, 5, 2);
    }

    public static void main(String[] args) {
        int x = 3;
        System.out.println("six nodes, x is three");
        System.out.println("original            " + Chains.text(lesson()));

        PartitionRoutes routes = new PartitionRoutes();
        ListNode twoDummy = routes.twoDummy(lesson(), x);
        System.out.println("two dummy lists     " + Chains.text(twoDummy) + " passes " + routes.passes()
                + " link writes " + routes.linkWrites() + " remembered " + routes.remembered());

        ListNode placed = routes.countThenPlace(lesson(), x);
        System.out.println("count then place    " + Chains.text(placed) + " passes " + routes.passes()
                + " link writes " + routes.linkWrites() + " remembered " + routes.remembered());

        ListNode byValues = routes.byValues(lesson(), x);
        System.out.println("move the values     " + Chains.text(byValues) + " passes " + routes.passes()
                + " link writes " + routes.linkWrites() + " value writes " + routes.valueWrites()
                + " remembered " + routes.remembered());

        System.out.println("order is stable     " + Chains.partitioned(twoDummy, x));
        System.out.println("all nodes below x   " + Chains.text(routes.twoDummy(Chains.of(1, 2), 3)));
        System.out.println("all nodes at or above " + Chains.text(routes.twoDummy(Chains.of(4, 5), 3)));
        System.out.println("empty chain         " + Chains.text(routes.twoDummy(null, 3)));

        NextNode root = new NextNode(1,
                new NextNode(2, new NextNode(4), new NextNode(5)),
                new NextNode(3, null, new NextNode(7)));
        System.out.println("Populating next pointers 117");
        System.out.println("  one two three four five seven   " + PopulateNext117.serialized(new PopulateNext117().connect(root)));
        System.out.println("  empty tree                      " + PopulateNext117.serialized(new PopulateNext117().connect(null)));

        ListRandom382 picker = new ListRandom382(Chains.of(1, 2, 3), new Random(1425));
        StringBuilder draws = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            if (draws.length() > 0) {
                draws.append(' ');
            }
            draws.append(picker.getRandom());
        }
        System.out.println("Linked list random node 382");
        System.out.println("  five draws from one two three  " + draws);
        ListRandom382 single = new ListRandom382(Chains.of(9), new Random(1425));
        System.out.println("  one node, five draws           " + single.getRandom() + " " + single.getRandom()
                + " " + single.getRandom() + " " + single.getRandom() + " " + single.getRandom());
    }
}
