package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The official examples of both problems and their answers against a brute force. */
class TwoSumPracticeTest {

    @Test
    void q167OfficialExamples() {
        assertArrayEquals(new int[] {1, 2}, Q167.twoSum(new int[] {2, 7, 11, 15}, 9));
        assertArrayEquals(new int[] {1, 3}, Q167.twoSum(new int[] {2, 3, 4}, 6));
        assertArrayEquals(new int[] {1, 2}, Q167.twoSum(new int[] {-1, 0}, -1));
    }

    @Test
    void q1OfficialExamples() {
        assertArrayEquals(new int[] {0, 1}, Q1.twoSum(new int[] {2, 7, 11, 15}, 9));
        assertArrayEquals(new int[] {1, 2}, Q1.twoSum(new int[] {3, 2, 4}, 6));
        assertArrayEquals(new int[] {0, 1}, Q1.twoSum(new int[] {3, 3}, 6));
    }

    @Test
    void q167AgreesWithABruteForce() {
        Random random = new Random(1916);
        for (int round = 0; round < 200; round++) {
            int size = 2 + random.nextInt(30);
            int[] numbers = new int[size];
            int value = -50 + random.nextInt(20);
            for (int i = 0; i < size; i++) {
                value += 1 + random.nextInt(9);
                numbers[i] = value;
            }
            int a = random.nextInt(size);
            int b = random.nextInt(size);
            if (a == b) {
                continue;
            }
            int target = numbers[a] + numbers[b];
            int[] answer = Q167.twoSum(numbers, target);
            assertEquals(2, answer.length);
            assertTrue(answer[0] < answer[1]);
            assertEquals(target, numbers[answer[0] - 1] + numbers[answer[1] - 1]);
        }
    }

    @Test
    void q167WithoutAPair() {
        assertArrayEquals(new int[0], Q167.twoSum(new int[] {1, 2, 3}, 100));
        assertArrayEquals(new int[] {1, 2}, Q167.twoSum(new int[] {1, 2}, 3));
    }

    @Test
    void q1AgreesWithABruteForce() {
        Random random = new Random(1917);
        for (int round = 0; round < 200; round++) {
            int size = 2 + random.nextInt(30);
            int[] nums = new int[size];
            for (int i = 0; i < size; i++) {
                nums[i] = -50 + random.nextInt(100);
            }
            int a = random.nextInt(size);
            int b = random.nextInt(size);
            if (a == b) {
                continue;
            }
            int target = nums[a] + nums[b];
            int[] answer = Q1.twoSum(nums, target);
            assertEquals(2, answer.length);
            assertEquals(target, nums[answer[0]] + nums[answer[1]]);
            assertTrue(answer[0] < answer[1]);
        }
    }

    @Test
    void q1WithoutAPair() {
        assertArrayEquals(new int[0], Q1.twoSum(new int[] {1, 2, 3}, 100));
        assertArrayEquals(new int[0], Q1.twoSum(new int[] {1}, 2));
    }

    @Test
    void q1KeepsTheFirstIndexOfARepeatedValue() {
        assertArrayEquals(new int[] {0, 2}, Q1.twoSum(new int[] {3, 1, 3}, 6));
        assertArrayEquals(new int[] {2, 3}, Q1.twoSum(new int[] {1, 2, 3, 4}, 7));
        int[] large = new int[1000];
        for (int i = 0; i < large.length; i++) {
            large[i] = i;
        }
        assertArrayEquals(new int[] {499, 500}, Q1.twoSum(large, 999));
    }
}
