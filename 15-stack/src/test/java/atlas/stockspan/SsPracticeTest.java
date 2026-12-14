package atlas.stockspan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SsPracticeTest {
    @Test
    void countSubarraysOfficialExamples() {
        assertEquals(2, Q2444.countSubarrays(new int[] {1, 3, 5, 2, 7, 5}, 1, 5));
        assertEquals(10, Q2444.countSubarrays(new int[] {1, 1, 1, 1}, 1, 1));
    }

    @Test
    void countSubarraysMatchesTheDefinition() {
        Random random = new Random(2444);
        for (int t = 0; t < 200; t++) {
            int n = 1 + random.nextInt(9);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = 1 + random.nextInt(5);
            }
            int minK = 1 + random.nextInt(5);
            int maxK = minK + random.nextInt(5 - minK + 1);
            assertEquals(SpanOracle.fixedBounds(nums, minK, maxK), Q2444.countSubarrays(nums, minK, maxK));
        }
    }

    @Test
    void countSubarraysWhenBoundsNeverMeet() {
        assertEquals(0, Q2444.countSubarrays(new int[] {5, 5, 5}, 1, 2));
        assertEquals(1, Q2444.countSubarrays(new int[] {1, 2, 3}, 1, 2));
        assertEquals(1, Q2444.countSubarrays(new int[] {4}, 4, 4));
    }

    @Test
    void smallestNumberOfficialExamples() {
        assertEquals("123549876", Q2375.smallestNumber("IIIDIDDD"));
        assertEquals("4321", Q2375.smallestNumber("DDD"));
    }

    @Test
    void smallestNumberMatchesTheSearch() {
        Random random = new Random(2375);
        for (int t = 0; t < 60; t++) {
            int n = 1 + random.nextInt(6);
            StringBuilder pattern = new StringBuilder();
            for (int i = 0; i < n; i++) {
                pattern.append(random.nextBoolean() ? 'I' : 'D');
            }
            assertEquals(SpanOracle.smallestNumber(pattern.toString()), Q2375.smallestNumber(pattern.toString()));
        }
    }

    @Test
    void smallestNumberOnSingleLetters() {
        assertEquals("12", Q2375.smallestNumber("I"));
        assertEquals("21", Q2375.smallestNumber("D"));
    }
}
