package atlas.combdup;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ComboDupPracticeTest {
    @Test
    void officialExamplesOf350() {
        assertArrayEquals(new int[] {2, 2}, IntersectionTwo.intersect(new int[] {1, 2, 2, 1}, new int[] {2, 2}));
        assertArrayEquals(new int[] {4, 9}, IntersectionTwo.intersect(new int[] {4, 9, 5}, new int[] {9, 4, 9, 8, 4}));
        assertArrayEquals(new int[] {}, IntersectionTwo.intersect(new int[] {1}, new int[] {2}));
    }

    @Test
    void randomIntersectionAgainstTheCounts() {
        Random random = new Random(2063);
        for (int round = 0; round < 200; round++) {
            int[] first = new int[1 + random.nextInt(12)];
            int[] second = new int[1 + random.nextInt(12)];
            for (int i = 0; i < first.length; i++) {
                first[i] = random.nextInt(7);
            }
            for (int i = 0; i < second.length; i++) {
                second[i] = random.nextInt(7);
            }
            int[] want = ComboDupOracle.intersectByCount(first, second);
            int[] got = IntersectionTwo.intersect(first, second);
            Arrays.sort(got);
            assertArrayEquals(want, got, Arrays.toString(first) + " " + Arrays.toString(second));
        }
    }

    @Test
    void officialExamplesOf2305() {
        assertEquals(31, CookieFairness.distributeCookies(new int[] {8, 15, 10, 20, 8}, 2));
        assertEquals(7, CookieFairness.distributeCookies(new int[] {6, 1, 3, 2, 2, 4, 1, 2}, 3));
        assertEquals(8, CookieFairness.distributeCookies(new int[] {8}, 1));
    }

    @Test
    void randomCookiesAgainstEveryAssignment() {
        Random random = new Random(3063);
        for (int round = 0; round < 150; round++) {
            int bags = 1 + random.nextInt(7);
            int[] cookies = new int[bags];
            for (int i = 0; i < bags; i++) {
                cookies[i] = 1 + random.nextInt(12);
            }
            int children = 1 + random.nextInt(Math.min(4, bags));
            assertEquals(ComboDupOracle.cookiesBrute(cookies, children), CookieFairness.distributeCookies(cookies, children),
                    Arrays.toString(cookies) + " " + children);
        }
    }

    @Test
    void officialExamplesOf1723() {
        assertEquals(3, JobSchedule.minimumTimeRequired(new int[] {3, 2, 3}, 3));
        assertEquals(11, JobSchedule.minimumTimeRequired(new int[] {1, 2, 4, 7, 8}, 2));
        assertEquals(1, JobSchedule.minimumTimeRequired(new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, 12));
        assertEquals(20, JobSchedule.minimumTimeRequired(new int[] {5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, 3));
    }

    @Test
    void randomJobsAgainstEveryAssignment() {
        Random random = new Random(4063);
        for (int round = 0; round < 150; round++) {
            int count = 1 + random.nextInt(7);
            int[] jobs = new int[count];
            for (int i = 0; i < count; i++) {
                jobs[i] = 1 + random.nextInt(20);
            }
            int workers = 1 + random.nextInt(Math.min(3, count));
            assertEquals(ComboDupOracle.jobsBrute(jobs, workers), JobSchedule.minimumTimeRequired(jobs, workers),
                    Arrays.toString(jobs) + " " + workers);
        }
    }
}
