package atlas.load;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LoadsPracticeTest {

    @Test
    void minimumMaximumOfTheFirstOfficialArray() {
        assertEquals(5, Q2439.minimizeMax(new int[] {3, 7, 1, 6}));
    }

    @Test
    void minimumMaximumOfTheSecondOfficialArray() {
        assertEquals(10, Q2439.minimizeMax(new int[] {10, 1}));
    }

    @Test
    void prefixReadingAndSearchAgree() {
        int[][] cases = {{3, 7, 1, 6}, {10, 1}, {0, 0, 0}, {1000000000, 1000000000}, {5, 0, 5, 0, 5}};
        for (int[] nums : cases) {
            assertEquals(Q2439.bySearch(nums), Q2439.minimizeMax(nums));
        }
    }

    @Test
    void maximumDifferenceOfTheFirstOfficialArray() {
        assertEquals(1, Q2616.minimizeMax(new int[] {10, 1, 2, 7, 1, 3}, 2));
    }

    @Test
    void maximumDifferenceOfTheSecondOfficialArray() {
        assertEquals(0, Q2616.minimizeMax(new int[] {4, 2, 1, 2}, 1));
    }
}
