package atlas.midlist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MiddleFinderTest {
    @Test
    void middleOfOddChainIsTheCentre() {
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        MidNode mid = finder.middle(MidNodeArray.of(3, 1, 4, 1, 5));
        assertEquals(4, mid.value);
        assertEquals(2, finder.steps());
        assertEquals(4, finder.fastSteps());
        assertEquals(2, finder.widestGap());
    }

    @Test
    void middleOfEvenChainIsTheSecondOfTheTwo() {
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        assertEquals(3, finder.middle(MidNodeArray.of(1, 2, 3, 4)).value);
        assertEquals(4, finder.middle(MidNodeArray.of(1, 2, 3, 4, 5, 6)).value);
    }

    @Test
    void firstMiddleOfEvenChainIsTheFirstOfTheTwo() {
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        assertEquals(2, finder.firstMiddle(MidNodeArray.of(1, 2, 3, 4)).value);
        assertEquals(3, finder.firstMiddle(MidNodeArray.of(1, 2, 3, 4, 5)).value);
    }

    @Test
    void singleNodeIsItsOwnMiddle() {
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        MidNode mid = finder.middle(MidNodeArray.of(7));
        assertEquals(7, mid.value);
        assertEquals(0, finder.steps());
        assertEquals(0, finder.fastSteps());
    }

    @Test
    void emptyChainHasNoMiddle() {
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        assertNull(finder.middle(null));
        assertNull(finder.firstMiddle(null));
        assertEquals(0, finder.steps());
        assertEquals(0, finder.comparisons());
    }

    @Test
    void twoNodesTakeOneStep() {
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        assertEquals(2, finder.middle(MidNodeArray.of(1, 2)).value);
        assertEquals(1, finder.steps());
        assertEquals(2, finder.fastSteps());
    }

    @Test
    void lengthWalksEveryNode() {
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        assertEquals(5, finder.length(MidNodeArray.of(3, 1, 4, 1, 5)));
        assertEquals(5, finder.steps());
        finder.reset();
        assertEquals(0, finder.length(null));
        assertEquals(0, finder.steps());
    }

    @Test
    void parityComesFromWhereTheFastReferenceEnds() {
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        assertTrue(finder.isEven(MidNodeArray.of(1, 2)));
        finder.reset();
        assertFalse(finder.isEven(MidNodeArray.of(1, 2, 3)));
        finder.reset();
        assertTrue(finder.isEven(null));
    }

    @Test
    void splitLeavesTwoChainsWithTheMiddleInTheFirst() {
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        MidNode[] parts = finder.split(MidNodeArray.of(3, 1, 4, 1, 5));
        assertArrayEquals(new int[] {3, 1, 4}, MidNodeArray.toArray(parts[0]));
        assertArrayEquals(new int[] {1, 5}, MidNodeArray.toArray(parts[1]));
        MidNode[] one = finder.split(MidNodeArray.of(9));
        assertArrayEquals(new int[] {9}, MidNodeArray.toArray(one[0]));
        assertNull(one[1]);
        MidNode[] none = finder.split(null);
        assertNull(none[0]);
        assertNull(none[1]);
    }

    @Test
    void middleNeverMovesMoreThanHalfTheChain() {
        MiddleFinder finder = new MiddleFinder();
        for (int n = 0; n <= 40; n++) {
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = i;
            finder.reset();
            finder.middle(MidNodeArray.of(values));
            assertTrue(finder.steps() <= (n + 1) / 2, "n=" + n);
            assertTrue(finder.fastSteps() == 2 * finder.steps(), "n=" + n);
        }
    }

    @Test
    void agreementWithTheArrayOracle() {
        MiddleFinder finder = new MiddleFinder();
        Random random = new Random(1409L);
        for (int r = 0; r < 400; r++) {
            int n = random.nextInt(12);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = random.nextInt(100);
            finder.reset();
            MidNode mid = finder.middle(MidNodeArray.of(values));
            int want = MiddleOracle.middle(values);
            assertEquals(want, mid == null ? -1 : mid.value);
            finder.reset();
            MidNode first = finder.firstMiddle(MidNodeArray.of(values));
            int wantFirst = MiddleOracle.firstMiddle(values);
            assertEquals(wantFirst, first == null ? -1 : first.value);
            finder.reset();
            assertEquals(MiddleOracle.isEven(values), finder.isEven(MidNodeArray.of(values)));
        }
    }

    @Test
    void middleDoesNotChangeTheChain() {
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        MidNode head = MidNodeArray.of(5, 6, 7, 8);
        finder.middle(head);
        assertArrayEquals(new int[] {5, 6, 7, 8}, MidNodeArray.toArray(head));
    }

    @Test
    void splitDoesChangeOnlyTheMiddleLink() {
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        MidNode head = MidNodeArray.of(1, 2, 3, 4, 5);
        MidNode[] parts = finder.split(head);
        assertEquals(3, MidNodeArray.size(parts[0]));
        assertEquals(2, MidNodeArray.size(parts[1]));
        assertNull(parts[0].next.next.next);
    }

    @Test
    void comparisonsGrowWithTheWalk() {
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        finder.middle(MidNodeArray.of(1, 2, 3, 4, 5, 6, 7));
        assertEquals(4, finder.comparisons());
        finder.reset();
        finder.middle(MidNodeArray.of(1));
        assertEquals(1, finder.comparisons());
    }

    @Test
    void resetClearsEveryCounter() {
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        finder.middle(MidNodeArray.of(1, 2, 3, 4));
        finder.reset();
        assertEquals(0, finder.steps());
        assertEquals(0, finder.fastSteps());
        assertEquals(0, finder.comparisons());
        assertEquals(0, finder.widestGap());
    }
}
