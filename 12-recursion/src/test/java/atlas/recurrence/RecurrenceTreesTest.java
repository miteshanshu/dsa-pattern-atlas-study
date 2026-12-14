package atlas.recurrence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import atlas.recurrence.RecurrenceTrees.Profile;
import atlas.recurrence.RecurrenceTrees.Shape;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RecurrenceTreesTest {
    @Test
    void theLessonProfiles() {
        assertEquals(new Profile(6, 5, 6, List.of(1L, 1L, 1L, 1L, 1L, 1L)), RecurrenceTrees.profile(Shape.LINEAR, 5));
        assertEquals(new Profile(5, 4, 5, List.of(1L, 1L, 1L, 1L, 1L)), RecurrenceTrees.profile(Shape.HALVING, 16));
        assertEquals(new Profile(15, 3, 24, List.of(8L, 8L, 8L, 0L)), RecurrenceTrees.profile(Shape.SPLIT, 8));
        assertEquals(new Profile(11, 3, 16, List.of(6L, 6L, 4L, 0L)), RecurrenceTrees.profile(Shape.SPLIT, 6));
        assertEquals(new Profile(15, 4, 15, List.of(1L, 2L, 4L, 6L, 2L)), RecurrenceTrees.profile(Shape.FIBONACCI, 5));
        assertEquals(new Profile(6, 5, 15, List.of(5L, 4L, 3L, 2L, 1L, 0L)), RecurrenceTrees.profile(Shape.NESTED, 5));
        assertEquals(new Profile(1, 0, 1, List.of(1L)), RecurrenceTrees.profile(Shape.LINEAR, 0));
    }

    @Test
    void rejectedInputs() {
        assertThrows(IllegalArgumentException.class, () -> RecurrenceTrees.profile(Shape.LINEAR, -1));
        assertThrows(IllegalArgumentException.class, () -> RecurrenceTrees.profile(Shape.HALVING, 0));
        assertThrows(IllegalArgumentException.class, () -> RecurrenceTrees.profile(Shape.SPLIT, 0));
        assertThrows(IllegalArgumentException.class, () -> RecurrenceTrees.profile(Shape.LINEAR, 2001));
        assertThrows(IllegalArgumentException.class, () -> RecurrenceTrees.profile(Shape.FIBONACCI, 31));
        assertThrows(IllegalArgumentException.class, () -> RecurrenceTrees.profile(Shape.SPLIT, 100_001));
        assertThrows(IllegalArgumentException.class, () -> RecurrenceTrees.profile(null, 3));
    }

    @Test
    void everyShapeAgreesWithTheLevelListsAndTheClosedForms() {
        Random r = new Random(1219);
        for (int rep = 0; rep < 800; rep++) {
            Shape s = Shape.values()[r.nextInt(Shape.values().length)];
            int min = s == Shape.HALVING || s == Shape.SPLIT ? 1 : 0;
            int max = switch (s) { case LINEAR, NESTED -> 300; case HALVING, SPLIT -> 3000; case FIBONACCI -> 20; };
            int n = min + r.nextInt(max - min + 1);
            Profile p = RecurrenceTrees.profile(s, n);
            assertEquals(RecurrenceOracle.byLevels(s, n), p, s + " " + n);
            if (s == Shape.LINEAR) assertEquals(n + 1L, p.calls());
            if (s == Shape.HALVING) assertEquals(RecurrenceOracle.floorLog2(n) + 1L, p.calls());
            if (s == Shape.FIBONACCI) assertEquals(RecurrenceOracle.fibonacciCalls(n), p.calls());
            if (s == Shape.NESTED) assertEquals(n * (n + 1L) / 2, p.work());
            if (s == Shape.SPLIT) assertEquals(2L * n - 1, p.calls());
        }
    }

    @Test
    void thePowersOfTwoAndTheLargestSizes() {
        for (int k = 0; k <= 16; k++) {
            int n = 1 << k;
            Profile p = RecurrenceTrees.profile(Shape.SPLIT, n);
            assertEquals((long) k * n, p.work());
            assertEquals(k, p.height());
            for (int level = 0; level < k; level++) assertEquals(n, p.workPerLevel().get(level));
        }
        assertEquals(RecurrenceOracle.fibonacciCalls(30), RecurrenceTrees.profile(Shape.FIBONACCI, 30).calls());
        assertEquals(RecurrenceOracle.byLevels(Shape.SPLIT, 100_000), RecurrenceTrees.profile(Shape.SPLIT, 100_000));
        assertEquals(2001L * 2000 / 2, RecurrenceTrees.profile(Shape.NESTED, 2000).work());
        assertEquals(2001, RecurrenceTrees.profile(Shape.LINEAR, 2000).calls());
    }
}
