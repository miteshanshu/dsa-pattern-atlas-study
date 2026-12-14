package atlas.atminstack;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MinStackPracticeTest {

    @Test
    void minMaxGameOnTheOfficialExamples() {
        assertEquals(1, Q2293.minMaxGame(new int[]{1, 3, 5, 2, 4, 8, 2, 2}));
        assertEquals(3, Q2293.minMaxGame(new int[]{3}));
    }

    @Test
    void minMaxGameOnTheSmallSizes() {
        assertEquals(2, Q2293.minMaxGame(new int[]{2, 5}));
        assertEquals(2, Q2293.minMaxGame(new int[]{2, 5, 9, 1}));
        assertEquals(1, Q2293.minMaxGame(new int[]{1, 1, 1, 1}));
    }

    @Test
    void frequencyTrackerOnTheOfficialExamples() {
        Q2671 first = new Q2671();
        first.add(3);
        first.add(3);
        assertTrue(first.hasFrequency(2));
        Q2671 second = new Q2671();
        second.add(1);
        second.deleteOne(1);
        assertFalse(second.hasFrequency(1));
        Q2671 third = new Q2671();
        assertFalse(third.hasFrequency(2));
        third.add(3);
        assertTrue(third.hasFrequency(1));
    }

    @Test
    void frequencyTrackerOnTheEdges() {
        Q2671 tracker = new Q2671();
        tracker.deleteOne(7);
        assertFalse(tracker.hasFrequency(0));
        tracker.add(7);
        tracker.add(7);
        tracker.deleteOne(7);
        assertTrue(tracker.hasFrequency(1));
        tracker.deleteOne(7);
        assertFalse(tracker.hasFrequency(1));
        assertFalse(tracker.hasFrequency(2));
    }

    @Test
    void frequencyTrackerAgreesWithACountingScan() {
        Random random = new Random(2671);
        Q2671 tracker = new Q2671();
        Map<Integer, Integer> counts = new HashMap<>();
        for (int step = 0; step < 500; step++) {
            int number = random.nextInt(5);
            if (random.nextBoolean()) {
                tracker.add(number);
                counts.merge(number, 1, Integer::sum);
            } else {
                tracker.deleteOne(number);
                counts.merge(number, -1, Integer::sum);
                if (counts.get(number) <= 0) {
                    counts.remove(number);
                }
            }
            int asked = 1 + random.nextInt(4);
            boolean expected = counts.containsValue(asked);
            assertEquals(expected, tracker.hasFrequency(asked), "step " + step + " asked " + asked);
        }
    }
}
