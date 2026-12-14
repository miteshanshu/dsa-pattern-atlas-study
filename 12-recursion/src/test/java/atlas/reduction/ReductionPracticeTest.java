package atlas.reduction;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ReductionPracticeTest {
    @Test
    void convertedDigitSumExamplesAndTheTextOracle() {
        assertEquals(36, new ConvertedDigitSum().getLucky("iiii", 1));
        assertEquals(6, new ConvertedDigitSum().getLucky("leetcode", 2));
        assertEquals(8, new ConvertedDigitSum().getLucky("zbax", 2));
        assertEquals(1, new ConvertedDigitSum().getLucky("a", 1));
        Random r = new Random(1945);
        for (int rep = 0; rep < 3000; rep++) {
            int n = 1 + r.nextInt(r.nextInt(10) == 0 ? 100 : 12);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append((char) ('a' + r.nextInt(26)));
            int k = 1 + r.nextInt(10);
            assertEquals(ReductionOracle.luckyByText(sb.toString(), k), new ConvertedDigitSum().getLucky(sb.toString(), k), sb + " " + k);
        }
        assertEquals(ReductionOracle.luckyByText("z".repeat(100), 10), new ConvertedDigitSum().getLucky("z".repeat(100), 10));
    }

    @Test
    void triangularSumExamplesAndThePascalOracle() {
        assertEquals(8, new TriangularSum().triangularSum(new int[] {1, 2, 3, 4, 5}));
        assertEquals(5, new TriangularSum().triangularSum(new int[] {5}));
        assertEquals(0, new TriangularSum().triangularSum(new int[] {0, 0}));
        Random r = new Random(2221);
        for (int rep = 0; rep < 2000; rep++) {
            int n = 1 + r.nextInt(40);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = r.nextInt(10);
            assertEquals(ReductionOracle.triangularByPascal(nums), new TriangularSum().triangularSum(nums.clone()), java.util.Arrays.toString(nums));
        }
        int[] big = new int[1000];
        for (int i = 0; i < big.length; i++) big[i] = r.nextInt(10);
        assertEquals(ReductionOracle.triangularByPascal(big), new TriangularSum().triangularSum(big.clone()));
    }

    @Test
    void targetStringWaysExamplesAndTwoOracles() {
        assertEquals(6, new TargetStringWays().numWays(new String[] {"acca", "bbbb", "caca"}, "aba"));
        assertEquals(4, new TargetStringWays().numWays(new String[] {"abba", "baab"}, "bab"));
        Random r = new Random(1639);
        for (int rep = 0; rep < 1500; rep++) {
            int w = 1 + r.nextInt(3), len = 1 + r.nextInt(6), t = 1 + r.nextInt(4);
            String[] words = new String[w];
            for (int i = 0; i < w; i++) words[i] = randomText(r, len, 3);
            String target = randomText(r, t, 3);
            int want = ReductionOracle.waysByTrying(words, target);
            assertEquals(want, new TargetStringWays().numWays(words, target), java.util.Arrays.toString(words) + " " + target);
            assertEquals(want, ReductionOracle.waysByColumns(words, target));
        }
        for (int rep = 0; rep < 200; rep++) {
            int w = 1 + r.nextInt(30), len = 1 + r.nextInt(40), t = 1 + r.nextInt(25);
            String[] words = new String[w];
            for (int i = 0; i < w; i++) words[i] = randomText(r, len, 3);
            String target = randomText(r, t, 3);
            assertEquals(ReductionOracle.waysByColumns(words, target), new TargetStringWays().numWays(words, target));
        }
    }

    @Test
    void targetStringWaysAtTheLargestInputs() {
        String[] words = new String[1000];
        java.util.Arrays.fill(words, "a".repeat(1000));
        String target = "a".repeat(1000);
        assertEquals(ReductionOracle.waysByColumns(words, target), new TargetStringWays().numWays(words, target));
        assertEquals(1_000_000, new TargetStringWays().numWays(words, "a"));
    }

    private static String randomText(Random r, int length, int letters) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) sb.append((char) ('a' + r.nextInt(letters)));
        return sb.toString();
    }
}
