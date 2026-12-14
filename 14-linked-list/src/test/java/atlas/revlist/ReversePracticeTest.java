package atlas.revlist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class ReversePracticeTest {

    private static int[] evenGroups(int... values) {
        return RevNodeArray.toArray(ReverseEvenGroups2074.reverseEvenLengthGroups(RevNodeArray.of(values)));
    }

    @Test
    void evenGroupsOnTheFirstOfficialCase() {
        assertArrayEquals(new int[] {5, 6, 2, 3, 9, 1, 4, 8, 3, 7}, evenGroups(5, 2, 6, 3, 9, 1, 7, 3, 8, 4));
    }

    @Test
    void evenGroupsOnTheSecondOfficialCase() {
        assertArrayEquals(new int[] {1, 0, 1, 6}, evenGroups(1, 1, 0, 6));
    }

    @Test
    void evenGroupsOnTheThirdOfficialCase() {
        assertArrayEquals(new int[] {1, 0, 1, 5, 6}, evenGroups(1, 1, 0, 6, 5));
    }

    @Test
    void evenGroupsOnASingleNode() {
        assertArrayEquals(new int[] {4}, evenGroups(4));
    }

    @Test
    void evenGroupsAgreeWithAnArrayOnRandomChains() {
        Random random = new Random(2074);
        for (int round = 0; round < 400; round++) {
            int length = random.nextInt(12);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) values[i] = random.nextInt(9);
            assertArrayEquals(ReverseOracle.reverseEvenGroups(values), evenGroups(values));
        }
    }

    @Test
    void twinSumOnTheOfficialCases() {
        assertEquals(6, MaxTwinSum2130.pairSum(RevNodeArray.of(5, 4, 2, 1)));
        assertEquals(7, MaxTwinSum2130.pairSum(RevNodeArray.of(4, 2, 2, 3)));
        assertEquals(100001, MaxTwinSum2130.pairSum(RevNodeArray.of(1, 100000)));
    }

    @Test
    void twinSumLeavesTheChainAsItFoundIt() {
        RevNode head = RevNodeArray.of(5, 4, 2, 1);
        MaxTwinSum2130.pairSum(head);
        assertArrayEquals(new int[] {5, 4, 2, 1}, RevNodeArray.toArray(head));
    }

    @Test
    void twinSumOfTwoNodes() {
        assertEquals(30, MaxTwinSum2130.pairSum(RevNodeArray.of(10, 20)));
    }

    @Test
    void twinSumAgreesWithAnArrayOnRandomEvenChains() {
        Random random = new Random(2130);
        for (int round = 0; round < 300; round++) {
            int length = 2 * (1 + random.nextInt(6));
            int[] values = new int[length];
            for (int i = 0; i < length; i++) values[i] = random.nextInt(1000);
            RevNode head = RevNodeArray.of(values);
            assertEquals(ReverseOracle.maxTwinSum(values), MaxTwinSum2130.pairSum(head));
            assertArrayEquals(values, RevNodeArray.toArray(head));
        }
    }

    @Test
    void doubleItOnTheOfficialCases() {
        assertArrayEquals(new int[] {3, 7, 8}, RevNodeArray.toArray(DoubleIt2816.doubleIt(RevNodeArray.of(1, 8, 9))));
        assertArrayEquals(new int[] {1, 9, 9, 8}, RevNodeArray.toArray(DoubleIt2816.doubleIt(RevNodeArray.of(9, 9, 9))));
    }

    @Test
    void doubleItOnZero() {
        assertArrayEquals(new int[] {0}, RevNodeArray.toArray(DoubleIt2816.doubleIt(RevNodeArray.of(0))));
    }

    @Test
    void doubleItAgreesWithAnArrayOnRandomNumbers() {
        Random random = new Random(2816);
        for (int round = 0; round < 300; round++) {
            int length = 1 + random.nextInt(7);
            int[] values = new int[length];
            values[0] = 1 + random.nextInt(9);
            for (int i = 1; i < length; i++) values[i] = random.nextInt(10);
            assertArrayEquals(ReverseOracle.doubled(values), RevNodeArray.toArray(DoubleIt2816.doubleIt(RevNodeArray.of(values))));
        }
    }

    @Test
    void doublingALongRunOfNinesGrowsTheChainByOneNode() {
        int[] values = new int[6];
        for (int i = 0; i < values.length; i++) values[i] = 9;
        int[] out = RevNodeArray.toArray(DoubleIt2816.doubleIt(RevNodeArray.of(values)));
        assertEquals(7, out.length);
        assertArrayEquals(new int[] {1, 9, 9, 9, 9, 9, 8}, out);
    }
}
