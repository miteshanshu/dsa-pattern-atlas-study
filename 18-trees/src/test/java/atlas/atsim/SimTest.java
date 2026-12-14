package atlas.atsim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SimTest {

    static SimNode lesson() {
        return new SimNode(1,
                new SimNode(2, new SimNode(4), new SimNode(5)),
                new SimNode(3, null, new SimNode(6)));
    }

    static SimNode lastLeafChanged() {
        return new SimNode(1,
                new SimNode(2, new SimNode(4), new SimNode(5)),
                new SimNode(3, null, new SimNode(7)));
    }

    static Integer[] randomSlots(Random random, int size) {
        Integer[] slots = new Integer[size];
        int next = 1;
        slots[0] = next++;
        for (int i = 1; i < size; i++) {
            int parent = (i - 1) / 2;
            if (slots[parent] == null || random.nextInt(3) == 0) {
                slots[i] = null;
            } else {
                slots[i] = next++;
            }
        }
        return slots;
    }

    @Test
    void aTreeWithItsCopyIsTheSame() {
        SimSame check = new SimSame();
        SimNode tree = lesson();
        assertTrue(check.same(tree, check.copy(tree)));
        assertEquals(13, check.pairs());
    }

    @Test
    void oneChangedLeafMakesThemDifferent() {
        SimSame check = new SimSame();
        assertFalse(check.same(lesson(), lastLeafChanged()));
        assertEquals(11, check.pairs());
    }

    @Test
    void twoEmptyTreesAreTheSame() {
        SimSame check = new SimSame();
        assertTrue(check.same(null, null));
        assertEquals(1, check.pairs());
    }

    @Test
    void oneEmptySideIsNeverTheSame() {
        SimSame check = new SimSame();
        assertFalse(check.same(null, new SimNode(1)));
        assertFalse(check.same(new SimNode(1), null));
    }

    @Test
    void aShapeDifferenceAnswersAtTheSecondPair() {
        SimSame check = new SimSame();
        assertFalse(check.same(new SimNode(1, new SimNode(2), null), new SimNode(1, null, new SimNode(2))));
        assertEquals(2, check.pairs());
    }

    @Test
    void theSameValuesInADifferentPlaceAreDifferent() {
        SimSame check = new SimSame();
        assertFalse(check.same(new SimNode(1, new SimNode(2), new SimNode(3)),
                new SimNode(1, new SimNode(3), new SimNode(2))));
    }

    @Test
    void theCountersResetBetweenWalks() {
        SimSame check = new SimSame();
        check.same(lesson(), lastLeafChanged());
        check.same(null, null);
        assertEquals(1, check.pairs());
    }

    @Test
    void aPartIsFoundOnlyWhereItsWholeShapeMatches() {
        SimSame check = new SimSame();
        assertTrue(check.subtree(lesson(), new SimNode(3, null, new SimNode(6))));
        assertEquals(9, check.pairs());
        assertFalse(check.subtree(lesson(), new SimNode(3)));
        assertTrue(check.subtree(lesson(), null));
    }

    @Test
    void theWalkAgreesWithTheArrayFormOnRandomTrees() {
        Random random = new Random(1822);
        for (int round = 0; round < 150; round++) {
            Integer[] one = randomSlots(random, 1 + random.nextInt(14));
            Integer[] other = random.nextInt(3) == 0 ? one.clone() : randomSlots(random, 1 + random.nextInt(14));
            SimSame check = new SimSame();
            assertEquals(SimOracle.same(one, other), check.same(SimOracle.fromSlots(one), SimOracle.fromSlots(other)));
        }
    }
}
