package atlas.searching;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class RotatedSearchJudgeTest {
    @Test void officialExamplesDomainsAndMaximumShapes() {
        assertEquals(4, RotatedSearchJudge.search33(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));
        assertEquals(-1, RotatedSearchJudge.search33(new int[]{4, 5, 6, 7, 0, 1, 2}, 3));
        assertEquals(-1, RotatedSearchJudge.search33(new int[]{1}, 0));
        assertTrue(RotatedSearchJudge.search81(new int[]{2, 5, 6, 0, 0, 1, 2}, 0));
        assertFalse(RotatedSearchJudge.search81(new int[]{2, 5, 6, 0, 0, 1, 2}, 3));
        assertThrows(NullPointerException.class, () -> RotatedSearchJudge.search33(null, 0));
        assertThrows(IllegalArgumentException.class, () -> RotatedSearchJudge.search33(new int[0], 0));
        assertThrows(IllegalArgumentException.class, () -> RotatedSearchJudge.search81(new int[5001], 0));
        assertThrows(IllegalArgumentException.class, () -> RotatedSearchJudge.search33(new int[]{0}, 10001));
        assertThrows(IllegalArgumentException.class, () -> RotatedSearchJudge.search81(new int[]{-10001}, 0));
        assertThrows(IllegalArgumentException.class, () -> RotatedSearchJudge.search33(new int[]{1, 1}, 1));
        assertThrows(IllegalArgumentException.class, () -> RotatedSearchJudge.search81(new int[]{2, 1, 3}, 1));
        int[] values = new int[5000];
        for (int i = 0; i < values.length; i++) values[i] = ((i + 2111) % 5000) * 4 - 10000;
        for (int target : new int[]{-10000, -9996, 9996, 10000, 0})
            assertEquals(RotatedSearch.linear(values, target), RotatedSearchJudge.search33(values, target));
        Arrays.fill(values, 10000); values[3189] = -10000;
        assertTrue(RotatedSearchJudge.search81(values, -10000));
        assertFalse(RotatedSearchJudge.search81(values, 0));
    }
}
