package atlas.attop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class TopPracticeTest {

    private static TopNode tree(Integer[] slots) {
        return TopOracle.fromSlots(slots);
    }

    private static List<Integer> sorted(List<Integer> values) {
        List<Integer> copy = new ArrayList<>(values);
        java.util.Collections.sort(copy);
        return copy;
    }

    @Test
    void official863Examples() {
        assertEquals(List.of(1, 4, 7), sorted(Q863.distanceK(
                tree(new Integer[] {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4}), 5, 2)));
        assertTrue(Q863.distanceK(tree(new Integer[] {1}), 1, 3).isEmpty());
    }

    @Test
    void official863Edges() {
        assertEquals(List.of(4), Q863.distanceK(TopTest.lesson(), 4, 0), "distance zero is the target itself");
        assertEquals(List.of(2, 3), sorted(Q863.distanceK(TopTest.lesson(), 1, 1)));
        assertEquals(List.of(4, 5, 6), sorted(Q863.distanceK(TopTest.lesson(), 1, 2)));
    }

    @Test
    void official1161Examples() {
        assertEquals(2, Q1161.maxLevelSum(tree(new Integer[] {1, 7, 0, 7, -8, null, null})));
        assertEquals(2, Q1161.maxLevelSum(tree(new Integer[] {989, null, 10250, 98693, -89388, null, null, null, -32127})));
    }

    @Test
    void official1161Edges() {
        assertEquals(0, Q1161.maxLevelSum(null));
        assertEquals(1, Q1161.maxLevelSum(new TopNode(5)));
        assertEquals(1, Q1161.maxLevelSum(tree(new Integer[] {1, -2, -3})), "a negative second level loses to the root");
    }

    @Test
    void q863AgreesWithAPlainReadingOnTwoHundredRandomTrees() {
        Random random = new Random(1864);
        for (int round = 0; round < 200; round++) {
            int size = random.nextInt(12) + 1;
            TopNode root = TopTest.randomTree(random, size);
            int target = random.nextInt(size) + 1;
            int distance = random.nextInt(4);
            assertEquals(sorted(plainDistance(TopTest.slotsOf(root), target, distance)),
                    sorted(Q863.distanceK(root, target, distance)), "round " + round);
        }
    }

    @Test
    void q1161AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1865);
        for (int round = 0; round < 200; round++) {
            TopNode root = TopTest.randomTree(random, random.nextInt(12) + 1);
            assertEquals(TopOracle.bestLevel(TopTest.slotsOf(root)), Q1161.maxLevelSum(root), "round " + round);
        }
    }

    @Test
    void theTwoProblemsReadDifferentThings() {
        assertEquals(List.of(4, 2, 1, 3, 6), new Views().top(TopTest.lesson()));
        assertEquals(3, Q1161.maxLevelSum(TopTest.lesson()));
        assertEquals(List.of(4, 5, 6), sorted(Q863.distanceK(TopTest.lesson(), 1, 2)));
    }

    private static List<Integer> plainDistance(Integer[] slots, int target, int distance) {
        List<Integer> found = new ArrayList<>();
        int at = -1;
        for (int index = 0; index < slots.length; index++) {
            if (slots[index] != null && slots[index] == target) {
                at = index;
                break;
            }
        }
        if (at < 0) {
            return found;
        }
        for (int index = 0; index < slots.length; index++) {
            if (slots[index] == null) {
                continue;
            }
            int steps = stepsBetween(slots, at, index);
            if (steps == distance) {
                found.add(slots[index]);
            }
        }
        return found;
    }

    private static int stepsBetween(Integer[] slots, int one, int other) {
        int up = one;
        int down = other;
        int steps = 0;
        while (up != down) {
            if (up > down) {
                up = (up - 1) / 2;
            } else {
                down = (down - 1) / 2;
            }
            steps++;
        }
        return steps;
    }
}
