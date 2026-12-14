package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The lesson's counters and the agreement of the three readings of one descent. */
class LcaTest {

    private static BstNode lesson() {
        return BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
    }

    private static List<Integer> order(BstNode node, List<Integer> out) {
        if (node == null) {
            return out;
        }
        order(node.left, out);
        out.add(node.value);
        order(node.right, out);
        return out;
    }

    private static boolean ancestor(BstNode node, int value) {
        while (node != null) {
            if (node.value == value) {
                return true;
            }
            node = value < node.value ? node.left : node.right;
        }
        return false;
    }

    @Test
    void lessonPairsAndTheirSteps() {
        BstLca lca = new BstLca();
        assertEquals(30, lca.lca(lesson(), 20, 40));
        assertEquals(2, lca.steps());
        assertArrayEquals(new int[] {50, 30}, lca.visited());
        lca.reset();
        assertEquals(50, lca.lca(lesson(), 20, 70));
        assertEquals(1, lca.steps());
        assertArrayEquals(new int[] {50}, lca.visited());
        lca.reset();
        assertEquals(70, lca.lca(lesson(), 60, 80));
        assertEquals(2, lca.steps());
        assertArrayEquals(new int[] {50, 70}, lca.visited());
    }

    @Test
    void theNodeItselfIsTheAnswer() {
        BstLca lca = new BstLca();
        assertEquals(50, lca.lca(lesson(), 40, 50));
        assertEquals(1, lca.steps());
        lca.reset();
        assertEquals(50, lca.lca(lesson(), 50, 80));
        assertEquals(1, lca.steps());
        lca.reset();
        assertEquals(40, lca.lca(lesson(), 40, 40));
        assertEquals(3, lca.steps());
    }

    @Test
    void thePathsRouteAgreesWithTheDescent() {
        BstLca lca = new BstLca();
        assertEquals(50, lca.lcaByPaths(lesson(), 20, 70));
        assertEquals(5, lca.steps());
        lca.reset();
        assertEquals(70, lca.lcaByPaths(lesson(), 60, 80));
        assertEquals(6, lca.steps());
        lca.reset();
        assertEquals(30, lca.lcaByPaths(lesson(), 20, 40));
        assertEquals(6, lca.steps());
    }

    @Test
    void theRecursionMatchesTheLoop() {
        BstLca loop = new BstLca();
        BstLca recursion = new BstLca();
        Random random = new Random(1912);
        for (int round = 0; round < 300; round++) {
            BstNode root = BstEngine.of(randomStream(random)).root();
            List<Integer> values = order(root, new ArrayList<>());
            int a = values.get(random.nextInt(values.size()));
            int b = values.get(random.nextInt(values.size()));
            loop.reset();
            recursion.reset();
            assertEquals(loop.lca(root, a, b), recursion.lcaRecursive(root, a, b));
            assertEquals(loop.steps(), recursion.steps());
        }
    }

    @Test
    void bothRoutesAgreeOnEveryPair() {
        BstLca lca = new BstLca();
        Random random = new Random(1913);
        for (int round = 0; round < 300; round++) {
            BstNode root = BstEngine.of(randomStream(random)).root();
            List<Integer> values = order(root, new ArrayList<>());
            for (int i = 0; i < 5; i++) {
                int a = values.get(random.nextInt(values.size()));
                int b = values.get(random.nextInt(values.size()));
                lca.reset();
                Integer down = lca.lca(root, a, b);
                Integer byPaths = lca.lcaByPaths(root, a, b);
                assertEquals(down, byPaths);
                assertTrue(ancestor(root, down));
            }
        }
    }

    @Test
    void theAnswerIsAnAncestorOfBothValues() {
        BstLca lca = new BstLca();
        Random random = new Random(1914);
        for (int round = 0; round < 300; round++) {
            BstNode root = BstEngine.of(randomStream(random)).root();
            List<Integer> values = order(root, new ArrayList<>());
            int a = values.get(random.nextInt(values.size()));
            int b = values.get(random.nextInt(values.size()));
            int answer = lca.lca(root, a, b);
            assertTrue(ancestor(root, answer));
            List<Integer> pathA = new ArrayList<>();
            List<Integer> pathB = new ArrayList<>();
            pathTo(root, a, pathA);
            pathTo(root, b, pathB);
            assertEquals(pathA.get(pathA.size() - 1), a);
            assertEquals(pathB.get(pathB.size() - 1), b);
            int deepest = 0;
            while (deepest < pathA.size() && deepest < pathB.size()
                    && pathA.get(deepest).equals(pathB.get(deepest))) {
                deepest++;
            }
            assertEquals(pathA.get(deepest - 1), answer);
        }
    }

    @Test
    void valuesOutsideTheTreeAreRefusedByBothRoutes() {
        BstLca lca = new BstLca();
        assertNull(lca.lca(lesson(), 10, 15));
        assertEquals(3, lca.steps());
        assertArrayEquals(new int[] {50, 30, 20}, lca.visited());
        lca.reset();
        assertNull(lca.lcaByPaths(lesson(), 10, 15));
        assertEquals(6, lca.steps());
        lca.reset();
        assertNull(lca.lca(lesson(), 90, 100));
        assertEquals(3, lca.steps());
    }

    @Test
    void stepsAreThePathLength() {
        BstLca lca = new BstLca();
        Random random = new Random(1915);
        for (int round = 0; round < 200; round++) {
            BstNode root = BstEngine.of(randomStream(random)).root();
            List<Integer> values = order(root, new ArrayList<>());
            int a = values.get(random.nextInt(values.size()));
            int b = values.get(random.nextInt(values.size()));
            lca.reset();
            lca.lca(root, a, b);
            assertEquals(lca.steps(), lca.visited().length);
        }
    }

    @Test
    void theTwoRoutesAndTheEmptyTree() {
        BstLca lca = new BstLca();
        assertEquals("descent 30 in 2 steps, paths 30 in 6 steps", lca.routes(lesson(), 20, 40));
        assertEquals("descent 70 in 2 steps, paths 70 in 6 steps", lca.routes(lesson(), 60, 80));
        assertEquals("descent null in 0 steps, paths null in 0 steps", lca.routes(null, 20, 40));
        lca.reset();
        assertNull(lca.lca(null, 20, 40));
        assertEquals(0, lca.steps());
        BstNode single = new BstNode(7);
        assertEquals(7, lca.lca(single, 7, 7));
    }

    private static void pathTo(BstNode node, int value, List<Integer> out) {
        while (node != null) {
            out.add(node.value);
            if (node.value == value) {
                return;
            }
            node = value < node.value ? node.left : node.right;
        }
    }

    private static int[] randomStream(Random random) {
        int size = 1 + random.nextInt(40);
        int[] values = new int[size];
        for (int i = 0; i < size; i++) {
            values[i] = 1 + random.nextInt(500);
        }
        return values;
    }
}
