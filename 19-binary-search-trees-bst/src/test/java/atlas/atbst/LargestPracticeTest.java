package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The eighth row's practice: the running sum of larger values, and the kth largest of a stream. */
class LargestPracticeTest {

    private static BstNode official() {
        return BstNode.fromQueue(new Integer[] {4, 1, 6, 0, 2, 5, 7, null, null, null, 3, null, null, null, 8});
    }

    @Test
    void theOfficialExamplesOfGreaterSum() {
        assertArrayEquals(new Integer[] {30, 36, 21, 36, 35, 26, 15, null, null, null, 33, null, null, null, 8},
                BstNode.toQueue(Q1038.bstToGst(official())));
        assertArrayEquals(new Integer[] {1, null, 1},
                BstNode.toQueue(Q1038.bstToGst(BstNode.fromQueue(new Integer[] {0, null, 1}))));
    }

    @Test
    void theRootBecomesTheTotal() {
        BstNode tree = new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
        BstNode greater = Q1038.bstToGst(tree);
        assertEquals(260, greater.value);
        assertEquals(350, BstEngine.wrapping(greater).inorderOf(greater)[0]);
        assertEquals(350, BstNode.toQueue(Q1038.bstToGst(new BstNode(350)))[0]);
    }

    @Test
    void theGreaterSumKeepsTheOrder() {
        Random random = new Random(1038);
        for (int round = 0; round < 200; round++) {
            List<Integer> values = new ArrayList<>();
            int size = 1 + random.nextInt(12);
            while (values.size() < size) {
                int value = random.nextInt(100);
                if (!values.contains(value)) {
                    values.add(value);
                }
            }
            int[] stream = values.stream().mapToInt(Integer::intValue).toArray();
            BstEngine engine = BstEngine.of(stream);
            int[] order = engine.inorder();
            BstNode greater = Q1038.bstToGst(engine.root());
            int[] after = BstEngine.wrapping(greater).inorderOf(greater);
            assertEquals(order.length, after.length, Arrays.toString(stream));
            for (int i = 0; i < after.length; i++) {
                int original = order[i];
                int expected = 0;
                for (int value : order) {
                    if (value >= original) {
                        expected += value;
                    }
                }
                assertEquals(expected, after[i], Arrays.toString(stream));
            }
        }
    }

    @Test
    void theOfficialExamplesOfTheStream() {
        Q703.KthLargest first = new Q703.KthLargest(3, new int[] {4, 5, 8, 2});
        assertEquals(4, first.add(3));
        assertEquals(5, first.add(5));
        assertEquals(5, first.add(10));
        assertEquals(8, first.add(9));
        assertEquals(8, first.add(4));
        Q703.KthLargest second = new Q703.KthLargest(4, new int[] {7, 7, 7, 7, 8, 3});
        assertEquals(7, second.add(2));
        assertEquals(7, second.add(10));
        assertEquals(7, second.add(9));
        assertEquals(8, second.add(9));
    }

    @Test
    void theStreamMatchesASortedList() {
        Random random = new Random(703);
        for (int round = 0; round < 200; round++) {
            int k = 1 + random.nextInt(5);
            List<Integer> pool = new ArrayList<>();
            for (int i = 0; i < k; i++) {
                pool.add(random.nextInt(40));
            }
            Q703.KthLargest stream = new Q703.KthLargest(k, pool.stream().mapToInt(Integer::intValue).toArray());
            List<Integer> sorted = new ArrayList<>(pool);
            Collections.sort(sorted);
            for (int step = 0; step < 8; step++) {
                int value = random.nextInt(40);
                sorted.add(value);
                Collections.sort(sorted);
                assertEquals(sorted.get(sorted.size() - k), stream.add(value), "step " + step);
            }
        }
    }

    @Test
    void theStreamAcceptsDuplicates() {
        Q703.KthLargest stream = new Q703.KthLargest(2, new int[] {5, 5, 5});
        assertEquals(5, stream.add(5));
        assertEquals(5, stream.add(1));
        assertEquals(5, stream.add(9));
        assertTrue(stream.add(9) == 9);
    }

    @Test
    void aStreamOfExactlyKValuesAnswersWithItsSmallest() {
        Q703.KthLargest stream = new Q703.KthLargest(3, new int[] {9, 1, 4});
        assertEquals(1, stream.add(0));
        assertEquals(4, stream.add(100));
    }
}
