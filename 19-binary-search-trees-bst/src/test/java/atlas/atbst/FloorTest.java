package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The ninth row's lesson: the floor, the ceiling, their paths and what they cost. */
class FloorTest {

    private static BstNode lesson() {
        return new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
    }

    @Test
    void theFloorAndCeilOfAGapValue() {
        BstFloorCeil search = new BstFloorCeil();
        assertEquals(40, search.floor(lesson(), 45));
        assertEquals(3, search.steps());
        assertArrayEquals(new int[] {50, 30, 40}, search.visited());
        search.reset();
        assertEquals(50, search.ceil(lesson(), 45));
        assertEquals(3, search.steps());
        assertArrayEquals(new int[] {50, 30, 40}, search.visited());
    }

    @Test
    void anExactValueIsBothAnswers() {
        BstFloorCeil search = new BstFloorCeil();
        assertEquals(40, search.floor(lesson(), 40));
        assertEquals(3, search.steps());
        search.reset();
        assertEquals(40, search.ceil(lesson(), 40));
        assertEquals(3, search.steps());
    }

    @Test
    void belowEveryValueHasNoFloor() {
        BstFloorCeil search = new BstFloorCeil();
        assertNull(search.floor(lesson(), 10));
        assertEquals(3, search.steps());
        assertArrayEquals(new int[] {50, 30, 20}, search.visited());
        search.reset();
        assertEquals(20, search.ceil(lesson(), 10));
    }

    @Test
    void aboveEveryValueHasNoCeil() {
        BstFloorCeil search = new BstFloorCeil();
        assertEquals(80, search.floor(lesson(), 90));
        search.reset();
        assertNull(search.ceil(lesson(), 90));
        assertEquals(3, search.steps());
        assertArrayEquals(new int[] {50, 70, 80}, search.visited());
    }

    @Test
    void theRecursionAgreesWithTheLoop() {
        Random random = new Random(1909);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(12);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(100);
            }
            BstNode root = new BstInsert().build(values);
            int target = random.nextInt(110) - 5;
            BstFloorCeil loop = new BstFloorCeil();
            BstFloorCeil recursion = new BstFloorCeil();
            assertEquals(loop.floor(root, target), recursion.floorRecursive(root, target, null));
            assertEquals(loop.steps(), recursion.steps(), "floor " + target);
            loop.reset();
            recursion.reset();
            assertEquals(loop.ceil(root, target), recursion.ceilRecursive(root, target, null));
            assertEquals(loop.steps(), recursion.steps(), "ceil " + target);
        }
    }

    @Test
    void anEmptyTreeHasNeither() {
        BstFloorCeil search = new BstFloorCeil();
        assertNull(search.floor(null, 45));
        assertEquals(0, search.steps());
        assertNull(search.ceil(null, 45));
        assertEquals("floor none in 0 steps, ceil none in 0 steps", search.both(null, 45));
    }

    @Test
    void theAnswersAreTheNeighboursInTheOrder() {
        Random random = new Random(909);
        for (int round = 0; round < 300; round++) {
            int size = 1 + random.nextInt(14);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(120) - 60;
            }
            BstEngine engine = BstEngine.of(values);
            int[] order = engine.inorder();
            int target = random.nextInt(140) - 70;
            Integer expectedFloor = null;
            Integer expectedCeil = null;
            for (int value : order) {
                if (value <= target) {
                    expectedFloor = value;
                }
                if (value >= target && expectedCeil == null) {
                    expectedCeil = value;
                }
            }
            assertEquals(expectedFloor, new BstFloorCeil().floor(engine.root(), target), "floor " + target);
            assertEquals(expectedCeil, new BstFloorCeil().ceil(engine.root(), target), "ceil " + target);
        }
    }

    @Test
    void theStepsAreThePathLength() {
        BstNode tree = lesson();
        int height = BstEngine.wrapping(tree).height();
        for (int target = 5; target <= 95; target += 5) {
            BstFloorCeil search = new BstFloorCeil();
            search.floor(tree, target);
            assertEquals(search.visited().length, search.steps(), "floor " + target);
            assertEquals(50, search.visited()[0], "floor " + target);
            assertTrue(search.steps() <= height + 1, "floor " + target);
        }
    }

    @Test
    void theBothStringNamesBothAnswers() {
        BstFloorCeil search = new BstFloorCeil();
        assertEquals("floor 40 in 3 steps, ceil 50 in 3 steps", search.both(lesson(), 45));
        assertEquals("floor none in 3 steps, ceil 20 in 3 steps", search.both(lesson(), 10));
        assertEquals("floor 80 in 3 steps, ceil none in 3 steps", search.both(lesson(), 90));
        assertEquals("floor 50 in 1 steps, ceil 50 in 1 steps", search.both(lesson(), 50));
    }
}
