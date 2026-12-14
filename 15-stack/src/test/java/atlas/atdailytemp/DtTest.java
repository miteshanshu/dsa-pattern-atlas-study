package atlas.atdailytemp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class DtTest {
    private static final int[] LESSON = {60, 65, 62, 70, 66, 64, 72, 68};

    @Test
    void bruteAndStackAgreeOnLesson() {
        assertArrayEquals(new int[] {1, 2, 1, 3, 2, 1, 0, 0}, DailyTemperatures.stack(LESSON).waits());
        assertArrayEquals(DailyTemperatures.brute(LESSON).waits(), DailyTemperatures.stack(LESSON).waits());
    }

    @Test
    void lessonReadsAndWork() {
        assertEquals(11, DailyTemperatures.brute(LESSON).reads());
        TempResult stack = DailyTemperatures.stack(LESSON);
        assertEquals(8, stack.reads());
        assertEquals(8, stack.pushes());
        assertEquals(6, stack.pops());
        assertEquals(2, stack.waiting());
        assertEquals(10, stack.total());
    }

    @Test
    void risingTemperaturesPopEveryWaitingDay() {
        TempResult stack = DailyTemperatures.stack(new int[] {50, 55, 60});
        assertArrayEquals(new int[] {1, 1, 0}, stack.waits());
        assertEquals(2, stack.pops());
        assertEquals(1, stack.waiting());
    }

    @Test
    void fallingTemperaturesPopNothing() {
        TempResult stack = DailyTemperatures.stack(new int[] {60, 55, 50});
        assertArrayEquals(new int[] {0, 0, 0}, stack.waits());
        assertEquals(0, stack.pops());
        assertEquals(3, stack.waiting());
    }

    @Test
    void equalTemperaturesAreNotWarmer() {
        TempResult stack = DailyTemperatures.stack(new int[] {70, 70, 70});
        assertArrayEquals(new int[] {0, 0, 0}, stack.waits());
        assertEquals(0, stack.pops());
    }

    @Test
    void waitsMatchTheDefinition() {
        Random random = new Random(101);
        for (int t = 0; t < 200; t++) {
            int n = 1 + random.nextInt(12);
            int[] temperatures = new int[n];
            for (int i = 0; i < n; i++) {
                temperatures[i] = 50 + random.nextInt(8);
            }
            int[] expected = TempOracle.waits(temperatures);
            assertArrayEquals(expected, DailyTemperatures.stack(temperatures).waits());
            assertArrayEquals(expected, DailyTemperatures.brute(temperatures).waits());
        }
    }

    @Test
    void stackReadsEachDayOnce() {
        Random random = new Random(102);
        for (int t = 0; t < 100; t++) {
            int n = 1 + random.nextInt(12);
            int[] temperatures = new int[n];
            for (int i = 0; i < n; i++) {
                temperatures[i] = 50 + random.nextInt(8);
            }
            TempResult stack = DailyTemperatures.stack(temperatures);
            assertEquals(n, stack.reads());
            assertEquals(n, stack.pushes());
            assertEquals(n, stack.pops() + stack.waiting());
        }
    }

    @Test
    void singleDayWaitsForever() {
        assertEquals(0, DailyTemperatures.stack(new int[] {72}).at(0));
        assertEquals(0, DailyTemperatures.stack(new int[] {72}).pops());
    }
}
