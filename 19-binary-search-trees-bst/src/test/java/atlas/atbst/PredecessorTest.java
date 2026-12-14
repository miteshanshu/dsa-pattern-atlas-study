package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/** The eleventh row's lesson: the predecessor, the walk and what each of them costs. */
class PredecessorTest {

    private static BstNode lesson() {
        return new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
    }

    @Test
    void thePredecessorFromTheLeftSubtree() {
        BstPredecessor search = new BstPredecessor();
        assertEquals(40, search.predecessor(lesson(), 50));
        assertEquals(2, search.steps());
        assertArrayEquals(new int[] {50, 40}, search.visited());
    }

    @Test
    void thePredecessorFromAnAncestor() {
        BstPredecessor search = new BstPredecessor();
        assertEquals(30, search.predecessor(lesson(), 40));
        assertEquals(3, search.steps());
        assertArrayEquals(new int[] {50, 30, 40}, search.visited());
        search.reset();
        assertEquals(70, search.predecessor(lesson(), 80));
        assertEquals(3, search.steps());
    }

    @Test
    void theSmallestValueHasNoPredecessor() {
        BstPredecessor search = new BstPredecessor();
        assertNull(search.predecessor(lesson(), 20));
        assertEquals(3, search.steps());
        assertArrayEquals(new int[] {50, 30, 20}, search.visited());
    }

    @Test
    void theRecursionAgreesWithTheDescent() {
        Random random = new Random(1911);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(12);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(100);
            }
            BstNode root = new BstInsert().build(values);
            for (int value : values) {
                BstPredecessor loop = new BstPredecessor();
                BstPredecessor recursion = new BstPredecessor();
                assertEquals(loop.predecessor(root, value), recursion.predecessorRecursive(root, value, null));
            }
        }
    }

    @Test
    void theWalkAgreesWithTheDescentOnPresentValues() {
        Random random = new Random(911);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(12);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(100);
            }
            BstNode root = new BstInsert().build(values);
            for (int value : values) {
                assertEquals(new BstPredecessor().predecessor(root, value),
                        new BstPredecessor().predecessorByWalk(root, value), "value " + value);
            }
        }
    }

    @Test
    void anAbsentValueDiffersBetweenTheTwoRoutes() {
        BstPredecessor search = new BstPredecessor();
        assertNull(search.predecessor(lesson(), 45));
        search.reset();
        assertEquals(40, search.predecessorByWalk(lesson(), 45));
        assertEquals(5, search.steps());
        assertEquals("descent none in 3 steps, walk 40 in 5 visits", search.routes(lesson(), 45));
    }

    @Test
    void theEmptyTreeHasNeither() {
        BstPredecessor search = new BstPredecessor();
        assertNull(search.predecessor(null, 50));
        assertEquals(0, search.steps());
        assertNull(search.predecessorByWalk(null, 50));
        assertEquals("descent none in 0 steps, walk none in 0 visits", search.routes(null, 50));
    }

    @Test
    void thePredecessorsAreThePreviousOfTheOrder() {
        Random random = new Random(1110);
        for (int round = 0; round < 300; round++) {
            int size = 1 + random.nextInt(14);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(120) - 60;
            }
            BstEngine engine = BstEngine.of(values);
            int[] order = engine.inorder();
            for (int i = 0; i < order.length; i++) {
                Integer expected = i > 0 ? order[i - 1] : null;
                assertEquals(expected, new BstPredecessor().predecessor(engine.root(), order[i]), "value " + order[i]);
            }
        }
    }

    @Test
    void theStepsAreThePathLength() {
        BstNode tree = lesson();
        for (int value : new int[] {50, 40, 20, 80, 45}) {
            BstPredecessor search = new BstPredecessor();
            search.predecessor(tree, value);
            assertEquals(search.visited().length, search.steps(), "value " + value);
            assertEquals(50, search.visited()[0], "value " + value);
        }
        assertEquals("descent 40 in 2 steps, walk 40 in 5 visits", new BstPredecessor().routes(tree, 50));
    }
}
