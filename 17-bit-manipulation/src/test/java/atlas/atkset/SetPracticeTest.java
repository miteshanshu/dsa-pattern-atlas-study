package atlas.atkset;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SetPracticeTest {

    /** The sum found by writing each index out as bits and counting its ones, used as the check on 2859. */
    private static int slowSum(List<Integer> nums, int k) {
        int sum = 0;
        for (int index = 0; index < nums.size(); index++) {
            if (Integer.bitCount(index) == k) {
                sum += nums.get(index);
            }
        }
        return sum;
    }

    /** The steps found by simulating the number as a string, used as the check on 1404. */
    private static int slowSteps(String s) {
        StringBuilder bits = new StringBuilder(s);
        int steps = 0;
        while (bits.length() > 1) {
            if (bits.charAt(bits.length() - 1) == '1') {
                int i = bits.length() - 1;
                while (i >= 0 && bits.charAt(i) == '1') {
                    bits.setCharAt(i, '0');
                    i--;
                }
                if (i < 0) {
                    bits.insert(0, '1');
                } else {
                    bits.setCharAt(i, '1');
                }
            } else {
                bits.setLength(bits.length() - 1);
            }
            steps++;
        }
        return steps;
    }

    @Test
    @DisplayName("2859 answers both of its official examples")
    void sumOfficial() {
        assertEquals(13, Q2859.sumIndicesWithKSetBits(List.of(5, 10, 1, 5, 2), 1));
        assertEquals(1, Q2859.sumIndicesWithKSetBits(List.of(4, 3, 2, 1), 2));
    }

    @Test
    @DisplayName("2859 answers an empty list, k of zero and k past every index")
    void sumEdges() {
        assertEquals(0, Q2859.sumIndicesWithKSetBits(List.of(), 1));
        assertEquals(1, Q2859.sumIndicesWithKSetBits(List.of(1, 2, 3), 0));
        assertEquals(0, Q2859.sumIndicesWithKSetBits(List.of(1, 2, 3), 5));
        assertThrows(IllegalArgumentException.class, () -> Q2859.sumIndicesWithKSetBits(null, 1));
        assertThrows(IllegalArgumentException.class, () -> Q2859.sumIndicesWithKSetBits(List.of(1), -1));
        List<Integer> withNull = new ArrayList<>(Arrays.asList(1, null));
        assertThrows(IllegalArgumentException.class, () -> Q2859.sumIndicesWithKSetBits(withNull, 1));
    }

    @Test
    @DisplayName("2859 agrees with a written-out count of each index's ones on five hundred random lists")
    void sumRandom() {
        Random random = new Random(2859);
        for (int trial = 0; trial < 500; trial++) {
            int size = random.nextInt(40);
            List<Integer> nums = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                nums.add(random.nextInt(1000));
            }
            int k = random.nextInt(6);
            assertEquals(slowSum(nums, k), Q2859.sumIndicesWithKSetBits(nums, k), "trial " + trial);
        }
    }

    @Test
    @DisplayName("1404 answers all three of its official examples")
    void stepsOfficial() {
        assertEquals(6, Q1404.numSteps("1101"));
        assertEquals(1, Q1404.numSteps("10"));
        assertEquals(0, Q1404.numSteps("1"));
    }

    @Test
    @DisplayName("1404 answers a run of ones and a single one followed by zeros")
    void stepsEdges() {
        assertEquals(3, Q1404.numSteps("11"));
        assertEquals(2, Q1404.numSteps("100"));
        assertEquals(4, Q1404.numSteps("111"));
        assertEquals(3, Q1404.numSteps("1000"));
    }

    @Test
    @DisplayName("1404 agrees with a simulated string on five hundred random numbers")
    void stepsRandom() {
        Random random = new Random(1404);
        for (int trial = 0; trial < 500; trial++) {
            int length = 1 + random.nextInt(18);
            StringBuilder bits = new StringBuilder();
            bits.append('1');
            for (int i = 1; i < length; i++) {
                bits.append(random.nextBoolean() ? '1' : '0');
            }
            assertEquals(slowSteps(bits.toString()), Q1404.numSteps(bits.toString()), "trial " + trial);
        }
    }

    @Test
    @DisplayName("1404 refuses an empty string and a string that is not binary")
    void stepsRefusals() {
        assertThrows(IllegalArgumentException.class, () -> Q1404.numSteps(""));
        assertThrows(IllegalArgumentException.class, () -> Q1404.numSteps(null));
        assertThrows(IllegalArgumentException.class, () -> Q1404.numSteps("102"));
        assertThrows(IllegalArgumentException.class, () -> Q1404.numSteps("1x0"));
    }
}
