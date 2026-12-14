package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class HuffmanTest {

    @Test
    void theLessonCostsNineteen() {
        Huffman.Run run = Huffman.merge(new int[] {1, 2, 3, 4});
        assertEquals(19, run.cost());
        assertEquals(3, run.steps());
        assertArrayEquals(new int[] {3, 3, 2, 1}, run.lengths());
        assertEquals(19, Huffman.brute(new int[] {1, 2, 3, 4}));
    }

    @Test
    void aLevelSetCostsTwentyFive() {
        Huffman.Run run = Huffman.merge(new int[] {5, 5, 5});
        assertEquals(25, run.cost());
        assertArrayEquals(new int[] {2, 2, 1}, run.lengths());
        assertEquals(25, Huffman.brute(new int[] {5, 5, 5}));
    }

    @Test
    void oneWeightCostsNothing() {
        assertEquals(0, Huffman.cost(new int[] {7}));
        assertEquals(0, Huffman.merge(new int[] {7}).steps());
        assertArrayEquals(new int[] {0}, Huffman.merge(new int[] {7}).lengths());
    }

    @Test
    void aHeavyWeightStaysShallow() {
        Huffman.Run run = Huffman.merge(new int[] {1, 1, 1, 1, 100});
        assertEquals(112, run.cost());
        assertArrayEquals(new int[] {3, 3, 3, 3, 1}, run.lengths());
        assertEquals(112, Huffman.brute(new int[] {1, 1, 1, 1, 100}));
    }

    @Test
    void twoWeightsCostTheirSum() {
        assertEquals(9, Huffman.cost(new int[] {4, 5}));
        assertArrayEquals(new int[] {1, 1}, Huffman.merge(new int[] {4, 5}).lengths());
    }

    @Test
    void noWeightsCostNothing() {
        assertEquals(0, Huffman.cost(new int[] {}));
        assertEquals(0, Huffman.merge(new int[] {}).steps());
    }

    @Test
    void theCostIsTheWeightedDepths() {
        Random random = new Random(2113);
        for (int trial = 0; trial < 100; trial++) {
            int size = random.nextInt(8) + 2;
            int[] weights = new int[size];
            for (int i = 0; i < size; i++) {
                weights[i] = random.nextInt(30) + 1;
            }
            Huffman.Run run = Huffman.merge(weights);
            int weighted = 0;
            for (int at = 0; at < size; at++) {
                weighted += weights[at] * run.lengths()[at];
            }
            assertEquals(run.cost(), weighted, "size " + size);
        }
    }

    @Test
    void theLengthsSatisfyTheKraftEquality() {
        Random random = new Random(2114);
        for (int trial = 0; trial < 100; trial++) {
            int size = random.nextInt(7) + 2;
            int[] weights = new int[size];
            for (int i = 0; i < size; i++) {
                weights[i] = random.nextInt(30) + 1;
            }
            double space = 0;
            for (int length : Huffman.merge(weights).lengths()) {
                space += Math.pow(2, -length);
            }
            assertEquals(1.0, space, 1e-9, "size " + size);
        }
    }

    @Test
    void theHeapMatchesTheSearchOnRandomSets() {
        Random random = new Random(2115);
        for (int trial = 0; trial < 200; trial++) {
            int size = random.nextInt(6) + 2;
            int[] weights = new int[size];
            for (int i = 0; i < size; i++) {
                weights[i] = random.nextInt(20) + 1;
            }
            assertEquals(Huffman.brute(weights), Huffman.cost(weights), "size " + size);
        }
    }

    @Test
    void aHundredWeightsTakeNinetyNineMerges() {
        Random random = new Random(2113);
        int[] weights = new int[100];
        for (int i = 0; i < 100; i++) {
            weights[i] = random.nextInt(50) + 1;
        }
        Huffman.Run run = Huffman.merge(weights);
        assertEquals(99, run.steps());
        int weighted = 0;
        for (int at = 0; at < 100; at++) {
            weighted += weights[at] * run.lengths()[at];
        }
        assertEquals(run.cost(), weighted);
    }

    @Test
    void theWeightsAreNotModified() {
        int[] weights = {4, 1, 3};
        int[] copy = weights.clone();
        Huffman.merge(weights);
        assertArrayEquals(copy, weights);
    }

    @Test
    void aSingleWeightHasLengthZero() {
        assertArrayEquals(new int[] {0}, Huffman.merge(new int[] {42}).lengths());
    }

    @Test
    void equalWeightsGiveEqualLengths() {
        assertArrayEquals(new int[] {2, 2, 2, 2}, Huffman.merge(new int[] {3, 3, 3, 3}).lengths());
        assertEquals(24, Huffman.cost(new int[] {3, 3, 3, 3}));
    }
}
