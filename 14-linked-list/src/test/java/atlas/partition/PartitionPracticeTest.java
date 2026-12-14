package atlas.partition;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PartitionPracticeTest {
    private static NextNode example() {
        return new NextNode(1,
                new NextNode(2, new NextNode(4), new NextNode(5)),
                new NextNode(3, null, new NextNode(7)));
    }

    private static NextNode tree(Random random, int depth) {
        if (depth == 0 || random.nextInt(5) == 0) {
            return null;
        }
        return new NextNode(random.nextInt(50), tree(random, depth - 1), tree(random, depth - 1));
    }

    /** The level order read by breadth first search, which is what the next pointers must reproduce. */
    private static String levels(NextNode root) {
        StringBuilder out = new StringBuilder();
        List<NextNode> level = new ArrayList<>();
        if (root != null) {
            level.add(root);
        }
        while (!level.isEmpty()) {
            List<NextNode> next = new ArrayList<>();
            for (NextNode node : level) {
                if (out.length() > 0) {
                    out.append(' ');
                }
                out.append(node.value);
                if (node.left != null) {
                    next.add(node.left);
                }
                if (node.right != null) {
                    next.add(node.right);
                }
            }
            out.append(" #");
            level = next;
        }
        return out.length() == 0 ? "empty" : out.toString();
    }

    @Test
    void populateNextFirstOfficialExample() {
        assertEquals("1 # 2 3 # 4 5 7 #", PopulateNext117.serialized(new PopulateNext117().connect(example())));
    }

    @Test
    void populateNextEmptyTree() {
        assertEquals("empty", PopulateNext117.serialized(new PopulateNext117().connect(null)));
    }

    @Test
    void populateNextOnAFullTree() {
        NextNode root = new NextNode(1, new NextNode(2, new NextNode(4), new NextNode(5)),
                new NextNode(3, new NextNode(6), new NextNode(7)));
        assertEquals("1 # 2 3 # 4 5 6 7 #", PopulateNext117.serialized(new PopulateNext117().connect(root)));
    }

    @Test
    void populateNextAgreesWithBreadthFirstSearch() {
        Random random = new Random(117);
        for (int i = 0; i < 200; i++) {
            NextNode root = tree(random, 4);
            String expected = levels(root);
            assertEquals(expected, PopulateNext117.serialized(new PopulateNext117().connect(root)), "case " + i);
        }
    }

    @Test
    void randomNodeOnASingleNodeAlwaysAnswersIt() {
        ListRandom382 picker = new ListRandom382(Chains.of(9), new Random(382));
        for (int i = 0; i < 20; i++) {
            assertEquals(9, picker.getRandom());
        }
        assertEquals(20, picker.draws());
    }

    @Test
    void randomNodeDrawsEveryValueAboutEquallyOften() {
        ListRandom382 picker = new ListRandom382(Chains.of(1, 2, 3), new Random(382));
        int[] counts = new int[4];
        int draws = 12000;
        for (int i = 0; i < draws; i++) {
            counts[picker.getRandom()]++;
        }
        for (int value = 1; value <= 3; value++) {
            assertTrue(Math.abs(counts[value] - draws / 3) < draws / 20, "value " + value + " count " + counts[value]);
        }
    }

    @Test
    void randomNodeOnlyEverAnswersAValueInTheChain() {
        Random random = new Random(3820);
        int[] values = {4, 8, 15, 16, 23, 42};
        ListRandom382 picker = new ListRandom382(Chains.of(values), new Random(382));
        boolean[] allowed = new boolean[50];
        for (int value : values) {
            allowed[value] = true;
        }
        for (int i = 0; i < 200; i++) {
            int drawn = picker.getRandom();
            assertTrue(drawn >= 0 && drawn < allowed.length && allowed[drawn], "draw " + drawn);
        }
    }

    @Test
    void randomNodeStaysFairOnAChainOfFive() {
        ListRandom382 picker = new ListRandom382(Chains.of(10, 20, 30, 40, 50), new Random(38200));
        int[] counts = new int[51];
        int draws = 20000;
        for (int i = 0; i < draws; i++) {
            counts[picker.getRandom()]++;
        }
        for (int value : new int[] {10, 20, 30, 40, 50}) {
            assertTrue(Math.abs(counts[value] - draws / 5) < draws / 12, "value " + value + " count " + counts[value]);
        }
    }
}
