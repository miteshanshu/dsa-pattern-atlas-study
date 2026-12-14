package atlas.pages;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Random;
import org.junit.jupiter.api.Test;

class AllocatePagesPracticeTest {
    @Test
    void minimumSizeOnTheOfficialExamples() {
        assertEquals(3, Q1760.minimumSize(new int[] {9}, 2));
        assertEquals(2, Q1760.minimumSize(new int[] {2, 4, 8, 2}, 4));
    }

    @Test
    void minimumSizeOnTheEdges() {
        assertEquals(1, Q1760.minimumSize(new int[] {1}, 0));
        assertEquals(5, Q1760.minimumSize(new int[] {10}, 1));
        assertEquals(1, Q1760.minimumSize(new int[] {4, 4}, 6));
    }

    @Test
    void minCapabilityOnTheOfficialExamples() {
        assertEquals(5, Q2560.minCapability(new int[] {2, 3, 5, 9}, 2));
        assertEquals(2, Q2560.minCapability(new int[] {2, 7, 9, 3, 1}, 2));
    }

    @Test
    void minCapabilityOnTheEdges() {
        assertEquals(5, Q2560.minCapability(new int[] {5}, 1));
        assertEquals(2, Q2560.minCapability(new int[] {2, 3}, 1));
        assertEquals(3, Q2560.minCapability(new int[] {2, 3}, 2));
    }

    @Test
    void bothAnswersMatchAScanOverEveryLimit() {
        Random random = new Random(2304);
        for (int trial = 0; trial < 200; trial++) {
            int n = 1 + random.nextInt(6);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = 1 + random.nextInt(12);
            }
            int operations = random.nextInt(6);
            int expected = 1;
            while (Q1760.splitsNeeded(nums, expected) > operations) {
                expected++;
            }
            assertEquals(expected, Q1760.minimumSize(nums, operations));

            int k = 1 + random.nextInt((n + 1) / 2);
            int cap = 1;
            while (Q2560.housesReachable(nums, cap) < k) {
                cap++;
            }
            assertEquals(cap, Q2560.minCapability(nums, k));
        }
    }
}
