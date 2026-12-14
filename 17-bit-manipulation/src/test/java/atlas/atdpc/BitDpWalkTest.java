package atlas.atdpc;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class BitDpWalkTest {

    @Test
    void theLessonTableCountsZeroToFive() {
        assertArrayEquals(new int[] {0, 1, 1, 2, 1, 2}, BitDpWalk.byHalving(5));
        assertArrayEquals(new int[] {0, 1, 1, 2, 1, 2}, BitDpWalk.byDropLowest(5));
        assertEquals(new BitDpStats(5, 2, 7), BitDpWalk.countByHalving(5));
        assertEquals(new BitDpStats(5, 2, 7), BitDpWalk.countByDropLowest(5));
    }

    @Test
    void zeroIsASingleEmptyCell() {
        assertArrayEquals(new int[] {0}, BitDpWalk.byHalving(0));
        assertEquals(new BitDpStats(0, 0, 0), BitDpWalk.countByHalving(0));
        assertEquals(new BitDpStats(0, 0, 0), BitDpWalk.countByDropLowest(0));
    }

    @Test
    void oneFillsOneCell() {
        assertEquals(new BitDpStats(1, 1, 1), BitDpWalk.countByHalving(1));
        assertEquals(new BitDpStats(1, 1, 1), BitDpWalk.countByDropLowest(1));
    }

    @Test
    void bothRoutesAgreeWithTheOracleOnEveryValueToSixtyFour() {
        for (int n = 0; n <= 64; n++) {
            assertArrayEquals(BitDpOracle.table(n), BitDpWalk.byHalving(n), "halving " + n);
            assertArrayEquals(BitDpOracle.table(n), BitDpWalk.byDropLowest(n), "dropping " + n);
        }
    }

    @Test
    void bothRoutesAgreeWithTheOracleOnThreeHundredRandomLimits() {
        Random random = new Random(1717);
        for (int i = 0; i < 300; i++) {
            int n = random.nextInt(4096);
            assertArrayEquals(BitDpOracle.table(n), BitDpWalk.byHalving(n), "halving " + n);
            assertArrayEquals(BitDpOracle.table(n), BitDpWalk.byDropLowest(n), "dropping " + n);
            assertEquals(BitDpOracle.total(n), BitDpWalk.countByHalving(n).total(), "total " + n);
            assertEquals(BitDpOracle.total(n), BitDpWalk.countByDropLowest(n).total(), "total " + n);
        }
    }

    @Test
    void theStepsAreTheCellsTheRecurrenceFilled() {
        assertEquals(0, BitDpWalk.countByHalving(0).steps());
        assertEquals(5, BitDpWalk.countByHalving(5).steps());
        assertEquals(1024, BitDpWalk.countByHalving(1024).steps());
        assertEquals(1024, BitDpWalk.countByDropLowest(1024).steps());
    }

    @Test
    void theLastCellIsTheCountOfTheLimit() {
        Random random = new Random(9171);
        for (int i = 0; i < 200; i++) {
            int n = random.nextInt(100000);
            assertEquals(BitDpOracle.count(n), BitDpWalk.byHalving(n)[n], "halving " + n);
            assertEquals(BitDpOracle.count(n), BitDpWalk.byDropLowest(n)[n], "dropping " + n);
        }
    }

    @Test
    void theTotalIsTheSumOfTheTable() {
        assertEquals(7, BitDpWalk.countByHalving(5).total());
        assertEquals(1, BitDpWalk.countByHalving(1).total());
        assertEquals(BitDpWalk.sum(BitDpOracle.table(64)), BitDpWalk.countByHalving(64).total());
    }

    @Test
    void aNegativeLimitIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> BitDpWalk.byHalving(-1));
        assertThrows(IllegalArgumentException.class, () -> BitDpWalk.byDropLowest(-1));
        assertThrows(IllegalArgumentException.class, () -> BitDpWalk.countByHalving(-5));
        assertThrows(IllegalArgumentException.class, () -> BitDpOracle.table(-1));
        assertThrows(IllegalArgumentException.class, () -> BitDpOracle.total(-1));
    }
}
