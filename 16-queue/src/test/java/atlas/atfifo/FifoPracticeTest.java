package atlas.atfifo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import org.junit.jupiter.api.Test;

class FifoPracticeTest {
    @Test
    void theRecentCounterAnswersItsOfficialExample() {
        Q933 counter = new Q933();
        assertEquals(1, counter.ping(1));
        assertEquals(2, counter.ping(100));
        assertEquals(3, counter.ping(3001));
        assertEquals(3, counter.ping(3002));
    }

    @Test
    void theRecentCounterAgreesWithACountOfTheWindow() {
        Random random = new Random(933);
        int[] times = new int[200];
        int now = 0;
        for (int i = 0; i < times.length; i++) {
            now += 1 + random.nextInt(700);
            times[i] = now;
        }
        Q933 counter = new Q933();
        Deque<Integer> window = new ArrayDeque<>();
        for (int i = 0; i < times.length; i++) {
            window.addLast(times[i]);
            while (window.peekFirst() < times[i] - 3000) {
                window.removeFirst();
            }
            assertEquals(window.size(), counter.ping(times[i]));
        }
    }

    @Test
    void theLunchLineAnswersItsOfficialExamples() {
        Q1700 lunch = new Q1700();
        assertEquals(0, lunch.countStudents(new int[] {1, 1, 0, 0}, new int[] {0, 1, 0, 1}));
        assertEquals(3, lunch.countStudents(new int[] {1, 1, 1, 0, 0, 1}, new int[] {1, 0, 0, 0, 1, 1}));
    }

    @Test
    void theLunchLineAgreesWithTheCountsOfEachPreference() {
        Random random = new Random(1700);
        for (int round = 0; round < 200; round++) {
            int n = 1 + random.nextInt(8);
            int[] students = new int[n];
            int[] sandwiches = new int[n];
            for (int i = 0; i < n; i++) {
                students[i] = random.nextInt(2);
                sandwiches[i] = random.nextInt(2);
            }
            assertEquals(slowCount(students, sandwiches), new Q1700().countStudents(students, sandwiches));
        }
    }

    private static int slowCount(int[] students, int[] sandwiches) {
        int zeros = 0;
        for (int student : students) {
            if (student == 0) {
                zeros++;
            }
        }
        int ones = students.length - zeros;
        for (int sandwich : sandwiches) {
            if (sandwich == 0) {
                if (zeros == 0) {
                    return ones;
                }
                zeros--;
            } else {
                if (ones == 0) {
                    return zeros;
                }
                ones--;
            }
        }
        return 0;
    }
}
