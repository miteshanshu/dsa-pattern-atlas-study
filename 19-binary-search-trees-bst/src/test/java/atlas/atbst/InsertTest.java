package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The third row's lesson: the descent of an insert, and the shape the arrival order builds. */
class InsertTest {

    private static final int[] LESSON = new int[] {50, 30, 70, 20, 40, 60, 80};

    @Test
    void aStreamBuildsTheTreeInItsOrder() {
        BstInsert insert = new BstInsert();
        BstNode root = insert.build(LESSON);
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, BstEngine.wrapping(root).inorder());
        assertEquals(7, BstEngine.wrapping(root).size());
        assertEquals(2, BstEngine.wrapping(root).height());
        assertEquals(10, insert.stepsFor(LESSON));
    }

    @Test
    void thePathNamesWhereAValueGoes() {
        BstInsert insert = new BstInsert();
        BstNode root = insert.build(LESSON);
        assertArrayEquals(new int[] {50, 70, 80}, insert.pathTo(root, 90));
        assertArrayEquals(new int[] {50, 30, 20}, insert.pathTo(root, 10));
        assertArrayEquals(new int[] {50}, insert.pathTo(root, 50));
        assertArrayEquals(new int[] {50, 30, 40}, insert.pathTo(root, 45));
    }

    @Test
    void anInsertAddsOneNodeAndKeepsTheOrder() {
        BstInsert insert = new BstInsert();
        BstNode root = insert.build(LESSON);
        BstNode wider = insert.insert(root, 90);
        assertEquals(8, BstEngine.wrapping(wider).size());
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80, 90}, BstEngine.wrapping(wider).inorder());
        assertEquals(3, BstEngine.wrapping(wider).height());
        BstNode lower = insert.insert(insert.build(LESSON), 10);
        assertArrayEquals(new int[] {10, 20, 30, 40, 50, 60, 70, 80}, BstEngine.wrapping(lower).inorder());
        assertEquals(3, BstEngine.wrapping(lower).height());
    }

    @Test
    void theRecursionAgreesWithTheLoop() {
        BstInsert loop = new BstInsert();
        BstNode built = loop.build(LESSON);
        BstInsert recursion = new BstInsert();
        BstNode other = null;
        for (int value : LESSON) {
            other = recursion.insertRecursive(other, value);
        }
        assertArrayEquals(BstEngine.wrapping(built).inorder(), BstEngine.wrapping(other).inorder());
        assertEquals(BstEngine.wrapping(built).height(), BstEngine.wrapping(other).height());
        assertEquals(loop.steps(), recursion.steps());
    }

    @Test
    void theArrivalOrderDecidesTheShape() {
        BstInsert insert = new BstInsert();
        BstNode chain = insert.build(new int[] {1, 2, 3, 4, 5, 6, 7});
        assertEquals(6, BstEngine.wrapping(chain).height());
        assertEquals(21, insert.stepsFor(new int[] {1, 2, 3, 4, 5, 6, 7}));
        BstNode shallow = insert.build(new int[] {4, 2, 6, 1, 3, 5, 7});
        assertEquals(2, BstEngine.wrapping(shallow).height());
        assertEquals(10, insert.stepsFor(new int[] {4, 2, 6, 1, 3, 5, 7}));
    }

    @Test
    void aDuplicateLeavesTheTreeAlone() {
        BstInsert insert = new BstInsert();
        BstNode root = insert.build(new int[] {50, 50, 30});
        assertArrayEquals(new int[] {30, 50}, BstEngine.wrapping(root).inorder());
        assertEquals(2, BstEngine.wrapping(root).size());
        insert.reset();
        insert.insert(root, 50);
        assertEquals(1, insert.steps());
    }

    @Test
    void anEmptyTreeAndAnEmptyStream() {
        BstInsert insert = new BstInsert();
        BstNode one = insert.insert(null, 7);
        assertEquals(7, one.value);
        assertArrayEquals(new Integer[] {7}, BstNode.toQueue(one));
        assertEquals(0, insert.stepsFor(new int[] {}));
        assertEquals(-1, BstEngine.wrapping(null).height());
    }

    @Test
    void randomStreamsStayOrderedAndKeepTheirOrder() {
        Random random = new Random(1903);
        for (int round = 0; round < 300; round++) {
            int size = 1 + random.nextInt(30);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(200) - 100;
            }
            BstInsert loop = new BstInsert();
            BstNode root = loop.build(values);
            int[] order = BstEngine.wrapping(root).inorder();
            for (int i = 1; i < order.length; i++) {
                assertTrue(order[i - 1] < order[i], Arrays.toString(order));
            }
            Set<Integer> distinct = new HashSet<>();
            for (int value : values) {
                distinct.add(value);
            }
            assertEquals(distinct.size(), BstEngine.wrapping(root).size());
            BstInsert recursion = new BstInsert();
            BstNode other = null;
            for (int value : values) {
                other = recursion.insertRecursive(other, value);
            }
            assertArrayEquals(order, BstEngine.wrapping(other).inorder());
            assertEquals(loop.steps(), recursion.steps());
            assertTrue(BstEngine.wrapping(root).isValidBounded());
        }
    }

    @Test
    void anInsertCostsOneComparisonPerNodeOnItsPath() {
        Random random = new Random(1903);
        for (int round = 0; round < 100; round++) {
            int size = 1 + random.nextInt(20);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(60);
            }
            BstInsert insert = new BstInsert();
            BstNode root = insert.build(values);
            int before = BstEngine.wrapping(root).size();
            int probe = 1000 + round;
            int[] path = insert.pathTo(root, probe);
            assertEquals(path.length, insert.steps());
            BstNode wider = insert.insert(root, probe);
            assertEquals(before + 1, BstEngine.wrapping(wider).size());
            assertTrue(BstEngine.wrapping(wider).isValidBounded());
            int[] order = BstEngine.wrapping(wider).inorder();
            assertEquals(probe, order[order.length - 1]);
        }
    }
}
