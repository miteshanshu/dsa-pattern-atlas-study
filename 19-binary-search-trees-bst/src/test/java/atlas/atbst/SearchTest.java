package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The second row's lesson: the descent, its path, the rank and the range. */
class SearchTest {

    private static BstEngine lesson() {
        return BstEngine.of(50, 30, 70, 20, 40, 60, 80);
    }

    @Test
    void aFindCostsOneStepPerLevel() {
        BstEngine tree = lesson();
        BstSearch search = new BstSearch();
        BstNode hit = search.find(tree.root(), 40);
        assertEquals(40, hit.value);
        assertEquals(3, search.steps());
        assertArrayEquals(new int[] {50, 30, 40}, search.pathTo(tree.root(), 40));
    }

    @Test
    void aMissEndsAtTheLeafWhereTheValueWouldBe() {
        BstEngine tree = lesson();
        BstSearch search = new BstSearch();
        assertNull(search.find(tree.root(), 45));
        assertEquals(3, search.steps());
        assertArrayEquals(new int[] {50, 30, 40}, search.pathTo(tree.root(), 45));
    }

    @Test
    void theRootAndADeepLeaf() {
        BstEngine tree = lesson();
        BstSearch search = new BstSearch();
        assertEquals(50, search.find(tree.root(), 50).value);
        assertEquals(1, search.steps());
        search.reset();
        assertEquals(20, search.find(tree.root(), 20).value);
        assertEquals(3, search.steps());
        assertArrayEquals(new int[] {50, 30, 20}, search.pathTo(tree.root(), 20));
    }

    @Test
    void theRecursionAgreesWithTheLoop() {
        BstEngine tree = lesson();
        for (int value = 15; value <= 85; value++) {
            BstSearch loop = new BstSearch();
            BstSearch recursion = new BstSearch();
            BstNode a = loop.find(tree.root(), value);
            BstNode b = recursion.findRecursive(tree.root(), value);
            assertEquals(a == null, b == null, "value " + value);
            if (a != null) {
                assertEquals(a.value, b.value);
            }
            assertEquals(loop.steps(), recursion.steps());
        }
    }

    @Test
    void theRankCountsWhatIsSmaller() {
        BstEngine tree = lesson();
        BstSearch search = new BstSearch();
        assertEquals(3, search.countLess(tree.root(), 50));
        assertEquals(0, search.countLess(tree.root(), 20));
        assertEquals(6, search.countLess(tree.root(), 80));
        assertEquals(7, search.countLess(tree.root(), 81));
        assertEquals(0, search.countLess(tree.root(), 19));
        assertEquals(4, search.countLess(tree.root(), 60));
    }

    @Test
    void aRangeSkipsTheSidesItRulesOut() {
        BstEngine tree = lesson();
        BstSearch search = new BstSearch();
        assertArrayEquals(new int[] {40, 50, 60}, search.inRange(tree.root(), 35, 65));
        assertEquals(5, search.visits());
        search.reset();
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, search.inRange(tree.root(), 20, 80));
        assertEquals(7, search.visits());
        search.reset();
        assertArrayEquals(new int[] {}, search.inRange(tree.root(), 45, 45));
        assertEquals(3, search.visits());
    }

    @Test
    void twoOrdersMergeIntoOne() {
        assertArrayEquals(new int[] {30, 40, 50, 60, 70, 80},
                BstSearch.merge(BstEngine.of(50, 30, 70).root(), BstEngine.of(40, 60, 80).root()));
        assertArrayEquals(new int[] {}, BstSearch.merge(null, null));
        assertArrayEquals(new int[] {1, 2, 3}, BstSearch.merge(BstEngine.of(2).root(), BstEngine.of(3, 1).root()));
    }

    @Test
    void anEmptyTreeAndASingleNode() {
        BstSearch search = new BstSearch();
        assertNull(search.find(null, 5));
        assertEquals(0, search.steps());
        assertEquals(0, search.countLess(null, 5));
        assertArrayEquals(new int[] {}, search.inRange(null, 1, 9));
        BstEngine one = BstEngine.of(5);
        assertEquals(5, search.find(one.root(), 5).value);
        assertNull(search.find(one.root(), 6));
        assertArrayEquals(new int[] {5}, search.inRange(one.root(), 1, 9));
        assertArrayEquals(new int[] {}, search.inRange(one.root(), 6, 9));
    }

    @Test
    void randomTreesAgreeWithTheirOrder() {
        Random random = new Random(1902);
        BstSearch search = new BstSearch();
        for (int round = 0; round < 300; round++) {
            int size = 1 + random.nextInt(30);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(100) - 50;
            }
            BstEngine tree = BstEngine.of(values);
            int[] order = tree.inorder();
            for (int step = 0; step < 23; step++) {
                final int probe = -55 + step * 5;
                BstNode found = search.find(tree.root(), probe);
                int[] path = search.pathTo(tree.root(), probe);
                boolean present = Arrays.stream(order).anyMatch(v -> v == probe);
                assertEquals(present, found != null, "probe " + probe);
                assertEquals(path.length, search.steps());
                for (int i = 1; i < path.length; i++) {
                    assertTrue(path[i] != path[i - 1]);
                }
                int less = 0;
                for (int value : order) {
                    if (value < probe) {
                        less++;
                    }
                }
                assertEquals(less, search.countLess(tree.root(), probe), "rank " + probe);
                int low = probe - 7;
                int high = probe + 7;
                int[] expected = Arrays.stream(order).filter(v -> v >= low && v <= high).toArray();
                assertArrayEquals(expected, search.inRange(tree.root(), low, high));
            }
        }
    }
}
