package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings of the fourteenth row. */
class WindowMedianPracticeTest {

    @Test
    void theFirstWindowExample() {
        assertArrayEquals(new double[] {1.0, -1.0, -1.0, 3.0, 5.0, 6.0},
                Q480.medianSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3));
    }

    @Test
    void aWindowAsLongAsTheInputHasOneMedian() {
        assertArrayEquals(new double[] {1.5}, Q480.medianSlidingWindow(new int[] {1, 2}, 2));
    }

    @Test
    void aWindowOfOneRepeatsTheValues() {
        assertArrayEquals(new double[] {4.0, 2.0, 9.0}, Q480.medianSlidingWindow(new int[] {4, 2, 9}, 1));
    }

    @Test
    void theSlidingMediansMatchEverySortedSlice() {
        Random random = new Random(480);
        for (int trial = 0; trial < 100; trial++) {
            int length = 1 + random.nextInt(12);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) {
                values[i] = random.nextInt(30);
            }
            int k = 1 + random.nextInt(length);
            double[] got = Q480.medianSlidingWindow(values, k);
            for (int start = 0; start + k <= length; start++) {
                int[] slice = Arrays.copyOfRange(values, start, start + k);
                Arrays.sort(slice);
                double expected = k % 2 == 1
                        ? slice[k / 2]
                        : (slice[k / 2 - 1] + slice[k / 2]) / 2.0;
                assertEquals(expected, got[start], 1e-9, "trial " + trial + " window " + start);
            }
        }
    }

    @Test
    void theFirstPlatesExample() {
        Q1172 plates = new Q1172(2);
        plates.push(1);
        plates.push(2);
        plates.push(3);
        plates.push(4);
        plates.push(5);
        assertEquals(2, plates.popAtStack(0));
        assertEquals(5, plates.popAtStack(2));
        assertEquals(4, plates.pop());
        assertEquals(3, plates.pop());
        assertEquals(1, plates.pop());
        assertEquals(-1, plates.pop());
        assertEquals(-1, plates.pop());
    }

    @Test
    void theSecondPlatesExample() {
        Q1172 plates = new Q1172(1);
        plates.push(1);
        plates.push(2);
        assertEquals(2, plates.popAtStack(1));
        assertEquals(1, plates.pop());
        assertEquals(-1, plates.popAtStack(0));
    }

    @Test
    void thePlatesMatchAScanOfEveryStack() {
        Random random = new Random(1172);
        for (int trial = 0; trial < 100; trial++) {
            int capacity = 1 + random.nextInt(3);
            Q1172 plates = new Q1172(capacity);
            List<Deque<Integer>> model = new ArrayList<>();
            for (int step = 0; step < 40; step++) {
                int choice = random.nextInt(3);
                if (choice == 0) {
                    int value = random.nextInt(50);
                    plates.push(value);
                    int at = -1;
                    for (int i = 0; i < model.size(); i++) {
                        if (model.get(i).size() < capacity) {
                            at = i;
                            break;
                        }
                    }
                    if (at == -1) {
                        model.add(new ArrayDeque<>());
                        at = model.size() - 1;
                    }
                    model.get(at).push(value);
                } else if (choice == 1) {
                    int expected = -1;
                    for (int i = model.size() - 1; i >= 0; i--) {
                        if (!model.get(i).isEmpty()) {
                            expected = model.get(i).pop();
                            break;
                        }
                    }
                    assertEquals(expected, plates.pop(), "trial " + trial + " pop");
                } else {
                    int index = random.nextInt(model.size() + 1);
                    int expected = index < model.size() && !model.get(index).isEmpty()
                            ? model.get(index).pop()
                            : -1;
                    assertEquals(expected, plates.popAtStack(index), "trial " + trial + " popAt " + index);
                }
            }
        }
    }
}
