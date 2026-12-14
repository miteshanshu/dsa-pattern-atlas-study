package atlas.partition;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PartitionPracticeTest {

    private static Q1095.MountainArray mountain(int... values) {
        return new Q1095.MountainArray() {
            public int get(int index) {
                return values[index];
            }

            public int length() {
                return values.length;
            }
        };
    }

    @Test
    void q1095FirstOfficialExample() {
        assertEquals(2, Q1095.findInMountainArray(3, mountain(1, 2, 3, 4, 5, 3, 1)));
    }

    @Test
    void q1095SecondOfficialExample() {
        assertEquals(-1, Q1095.findInMountainArray(3, mountain(0, 1, 2, 4, 2, 1)));
    }

    @Test
    void q1095FindsTheLaterSideWhenTheFirstSideMisses() {
        assertEquals(2, Q1095.findInMountainArray(3, mountain(1, 2, 3, 4, 5, 3, 1)));
        assertEquals(4, Q1095.findInMountainArray(5, mountain(1, 2, 3, 4, 5, 3, 1)));
    }

    @Test
    void q1095PeakIsTheLargestIndex() {
        assertEquals(4, Q1095.peakIndex(mountain(1, 2, 3, 4, 5, 3, 1)));
    }

    @Test
    void q1237FirstOfficialExample() {
        List<List<Integer>> pairs = Q1237.findSolution((x, y) -> x + y, 5);
        assertEquals(4, pairs.size());
        assertEquals(List.of(1, 4), pairs.get(0));
        assertEquals(List.of(4, 1), pairs.get(3));
    }

    @Test
    void q1237SecondOfficialExample() {
        List<List<Integer>> pairs = Q1237.findSolution((x, y) -> x * y, 5);
        assertEquals(2, pairs.size());
        assertEquals(List.of(1, 5), pairs.get(0));
        assertEquals(List.of(5, 1), pairs.get(1));
    }

    @Test
    void q1237HandlesAFormulaThatNeverMatches() {
        assertTrue(Q1237.findSolution((x, y) -> x + y + 1000000, 5).isEmpty());
    }
}
