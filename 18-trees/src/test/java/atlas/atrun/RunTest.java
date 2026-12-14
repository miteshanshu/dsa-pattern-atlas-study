package atlas.atrun;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RunTest {

    static RunNode lesson() {
        return new RunNode(1,
                new RunNode(2, new RunNode(4), new RunNode(5)),
                new RunNode(3, null, new RunNode(6)));
    }

    @Test
    void theLessonSumsAreSevenEightAndTen() {
        Running walk = new Running();
        assertEquals(1, walk.hits(lesson(), 8));
        assertEquals(6, walk.visits());
        assertEquals(3, walk.leaves());
    }

    @Test
    void noLessonPathCanBePermutedIntoAPalindrome() {
        Running walk = new Running();
        assertEquals(0, walk.pseudoPalindromic(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(3, walk.leaves());
    }

    @Test
    void theLessonGapIsFive() {
        Running walk = new Running();
        assertEquals(5, walk.maxDifference(lesson()));
        assertEquals(6, walk.visits());
    }

    @Test
    void anEmptyTreeAnswersZero() {
        Running walk = new Running();
        assertEquals(0, walk.hits(null, 0));
        assertEquals(0, walk.pseudoPalindromic(null));
        assertEquals(0, walk.maxDifference(null));
        assertEquals(0, walk.visits());
        assertEquals(0, walk.leaves());
    }

    @Test
    void aSingleNodeIsItsOwnPath() {
        Running walk = new Running();
        assertEquals(1, walk.hits(new RunNode(4), 4));
        assertEquals(0, walk.hits(new RunNode(4), 5));
        assertEquals(1, walk.pseudoPalindromic(new RunNode(3)));
        assertEquals(0, walk.maxDifference(new RunNode(7)));
        assertEquals(1, walk.visits());
    }

    @Test
    void aChainCarriesEveryPrefix() {
        Running walk = new Running();
        RunNode chain = new RunNode(1, new RunNode(2, new RunNode(3), null), null);
        assertEquals(1, walk.hits(chain, 6));
        assertEquals(0, walk.hits(chain, 3), "only a leaf closes a path");
        assertEquals(3, walk.visits());
        assertEquals(1, walk.leaves());
    }

    @Test
    void theCountersResetBetweenWalks() {
        Running walk = new Running();
        walk.hits(lesson(), 8);
        assertEquals(0, walk.hits(null, 8));
        assertEquals(0, walk.visits());
        assertEquals(0, walk.leaves());
        assertEquals(0, walk.paths());
    }

    @Test
    void everySumHitAgreesWithTheArrayForm() {
        Random random = new Random(1839);
        Running walk = new Running();
        for (int round = 0; round < 150; round++) {
            RunNode root = randomTree(random, random.nextInt(12) + 1, 9);
            int target = random.nextInt(40);
            assertEquals(RunOracle.hits(slotsOf(root), target), walk.hits(root, target), "round " + round);
        }
    }

    @Test
    void everyGapAgreesWithTheArrayForm() {
        Random random = new Random(1840);
        Running walk = new Running();
        for (int round = 0; round < 150; round++) {
            RunNode root = randomTree(random, random.nextInt(12) + 1, 9);
            assertEquals(RunOracle.maxDifference(slotsOf(root)), walk.maxDifference(root), "round " + round);
        }
    }

    static RunNode randomTree(Random random, int size, int bound) {
        List<RunNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new RunNode(random.nextInt(bound) + 1));
        }
        for (int value = 2; value <= size; value++) {
            int placed = 0;
            while (placed == 0) {
                int above = random.nextInt(value - 1);
                if (nodes.get(above).left == null && random.nextBoolean()) {
                    nodes.get(above).left = nodes.get(value - 1);
                    placed = 1;
                } else if (nodes.get(above).right == null) {
                    nodes.get(above).right = nodes.get(value - 1);
                    placed = 1;
                }
            }
        }
        return nodes.get(0);
    }

    static Integer[] slotsOf(RunNode root) {
        List<RunNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            RunNode node = queue.get(at);
            int index = where.get(at);
            at++;
            while (values.size() <= index) {
                values.add(null);
            }
            values.set(index, node.value);
            if (node.left != null) {
                queue.add(node.left);
                where.add(2 * index + 1);
            }
            if (node.right != null) {
                queue.add(node.right);
                where.add(2 * index + 2);
            }
        }
        return values.toArray(new Integer[0]);
    }
}
