package atlas.searching;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

class RotatedMinimumJudgeTest {
    @Test void allFiveOfficialExamplesAndMaximumDomains() {
        assertEquals(1, RotatedMinimumJudge.findMin153(new int[]{3,4,5,1,2}));
        assertEquals(0, RotatedMinimumJudge.findMin153(new int[]{4,5,6,7,0,1,2}));
        assertEquals(11, RotatedMinimumJudge.findMin153(new int[]{11,13,15,17}));
        assertEquals(1, RotatedMinimumJudge.findMin154(new int[]{1,3,5}));
        assertEquals(0, RotatedMinimumJudge.findMin154(new int[]{2,2,2,0,1}));
        int[] distinct = new int[5000];
        for (int i = 0; i < distinct.length; i++) distinct[i] = ((i + 2713) % 5000) - 5000;
        assertEquals(-5000, RotatedMinimumJudge.findMin153(distinct));
        int[] equal = new int[5000]; Arrays.fill(equal, 5000);
        assertEquals(5000, RotatedMinimumJudge.findMin154(equal));
        equal[1234] = -5000;
        assertEquals(-5000, RotatedMinimumJudge.findMin154(equal));
    }
    @Test void invalidOfficialDomainsFailWithoutMutation() {
        for (int[] invalid : new int[][]{new int[0],new int[5001],{5001},{-5001},{2,1,3}}) {
            int[] before = invalid.clone();
            assertThrows(IllegalArgumentException.class, () -> RotatedMinimumJudge.findMin153(invalid));
            assertThrows(IllegalArgumentException.class, () -> RotatedMinimumJudge.findMin154(invalid));
            assertArrayEquals(before, invalid);
        }
        assertThrows(IllegalArgumentException.class, () -> RotatedMinimumJudge.findMin153(new int[]{2,2}));
        assertThrows(NullPointerException.class, () -> RotatedMinimumJudge.findMin153(null));
        assertThrows(NullPointerException.class, () -> RotatedMinimumJudge.findMin154(null));
    }
}
