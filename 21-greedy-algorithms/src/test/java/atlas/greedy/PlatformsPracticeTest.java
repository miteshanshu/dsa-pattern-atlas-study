package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PlatformsPracticeTest {

    @Test
    void theFirstPaintingExampleMixesTwoSegments() {
        List<List<Long>> painting = Q1943.splitPainting(new int[][] {{1, 4, 5}, {4, 7, 7}, {1, 7, 9}});
        assertEquals(Arrays.asList(Arrays.asList(1L, 4L, 14L), Arrays.asList(4L, 7L, 16L)), painting);
    }

    @Test
    void theSecondPaintingExampleCutsAtEveryEndpoint() {
        List<List<Long>> painting = Q1943.splitPainting(new int[][] {{1, 7, 9}, {6, 8, 15}, {8, 10, 7}});
        assertEquals(Arrays.asList(Arrays.asList(1L, 6L, 9L), Arrays.asList(6L, 7L, 24L),
                Arrays.asList(7L, 8L, 15L), Arrays.asList(8L, 10L, 7L)), painting);
    }

    @Test
    void theThirdPaintingExampleKeepsEqualSumsApart() {
        List<List<Long>> painting = Q1943.splitPainting(new int[][] {{1, 4, 5}, {1, 4, 7}, {4, 7, 1}, {4, 7, 11}});
        assertEquals(Arrays.asList(Arrays.asList(1L, 4L, 12L), Arrays.asList(4L, 7L, 12L)), painting);
        assertEquals(0, Q1943.splitPainting(new int[][] {}).size());
    }

    @Test
    void theFirstFlowerExampleCountsTheBloomInclusive() {
        assertArrayEquals(new int[] {1, 2, 2, 2},
                Q2251.fullBloomFlowers(new int[][] {{1, 6}, {3, 7}, {9, 12}, {4, 13}}, new int[] {2, 3, 7, 11}));
    }

    @Test
    void theSecondFlowerExampleCountsASingleDayBloom() {
        assertArrayEquals(new int[] {2, 2, 1},
                Q2251.fullBloomFlowers(new int[][] {{1, 10}, {3, 3}}, new int[] {3, 3, 2}));
    }

    @Test
    void theFlowerCountsMatchACountOverEveryFlower() {
        Random random = new Random(2108);
        for (int trial = 0; trial < 200; trial++) {
            int[][] flowers = new int[1 + random.nextInt(8)][2];
            for (int i = 0; i < flowers.length; i++) {
                flowers[i][0] = 1 + random.nextInt(20);
                flowers[i][1] = flowers[i][0] + random.nextInt(6);
            }
            int[] people = new int[1 + random.nextInt(8)];
            for (int i = 0; i < people.length; i++) {
                people[i] = 1 + random.nextInt(26);
            }
            int[] expected = new int[people.length];
            for (int i = 0; i < people.length; i++) {
                int here = 0;
                for (int[] flower : flowers) {
                    if (flower[0] <= people[i] && people[i] <= flower[1]) {
                        here++;
                    }
                }
                expected[i] = here;
            }
            assertArrayEquals(expected, Q2251.fullBloomFlowers(flowers, people), "flowers");
        }
    }
}
