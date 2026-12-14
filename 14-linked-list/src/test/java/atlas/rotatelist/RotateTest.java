package atlas.rotatelist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RotateTest {
    private static final int[] SEVEN = {1, 2, 3, 4, 5, 6, 7};

    @Test
    @DisplayName("the circular route rotates seven nodes by three")
    void circularOrder() {
        assertEquals("[5, 6, 7, 1, 2, 3, 4]", TNodeList.text(new Rotator().byCircular(TNodeList.of(SEVEN), 3)));
    }

    @Test
    @DisplayName("the circular route costs nine moves and two writes")
    void circularCost() {
        Rotator rotator = new Rotator();
        rotator.byCircular(TNodeList.of(SEVEN), 3);
        assertEquals(9, rotator.moves());
        assertEquals(2, rotator.writes());
        assertEquals(1, rotator.passes());
    }

    @Test
    @DisplayName("the array route answers the same order in fourteen moves and twenty one writes")
    void arrayCost() {
        Rotator rotator = new Rotator();
        assertEquals("[5, 6, 7, 1, 2, 3, 4]", TNodeList.text(rotator.byArray(TNodeList.of(SEVEN), 3)));
        assertEquals(14, rotator.moves());
        assertEquals(21, rotator.writes());
    }

    @Test
    @DisplayName("the three reversal route answers the same order in twenty five moves and nineteen writes")
    void reversalCost() {
        Rotator rotator = new Rotator();
        assertEquals("[5, 6, 7, 1, 2, 3, 4]", TNodeList.text(rotator.byReversals(TNodeList.of(SEVEN), 3)));
        assertEquals(25, rotator.moves());
        assertEquals(19, rotator.writes());
    }

    @Test
    @DisplayName("a shift of one walks the whole chain to find the new tail")
    void shiftOfOne() {
        Rotator rotator = new Rotator();
        assertEquals("[7, 1, 2, 3, 4, 5, 6]", TNodeList.text(rotator.byCircular(TNodeList.of(SEVEN), 1)));
        assertEquals(11, rotator.moves());
        assertEquals(2, rotator.writes());
    }

    @Test
    @DisplayName("a shift equal to the length counts the chain and writes nothing")
    void shiftEqualToLength() {
        Rotator rotator = new Rotator();
        assertEquals("[1, 2, 3, 4, 5, 6, 7]", TNodeList.text(rotator.byCircular(TNodeList.of(SEVEN), 7)));
        assertEquals(6, rotator.moves());
        assertEquals(0, rotator.writes());
    }

    @Test
    @DisplayName("a shift larger than the length is taken modulo the length")
    void shiftLargerThanLength() {
        Rotator rotator = new Rotator();
        assertEquals("[6, 7, 1, 2, 3, 4, 5]", TNodeList.text(rotator.byCircular(TNodeList.of(SEVEN), 9)));
        assertEquals(10, rotator.moves());
        assertEquals(2, rotator.writes());
    }

    @Test
    @DisplayName("a shift of zero, a single node and a negative shift all cost nothing")
    void nothingToDo() {
        Rotator zero = new Rotator();
        assertEquals("[1, 2, 3, 4, 5, 6, 7]", TNodeList.text(zero.byCircular(TNodeList.of(SEVEN), 0)));
        assertEquals(0, zero.moves());
        assertEquals(0, zero.writes());
        Rotator single = new Rotator();
        assertEquals("[9]", TNodeList.text(single.byCircular(TNodeList.of(9), 4)));
        assertEquals(0, single.moves());
        Rotator negative = new Rotator();
        assertEquals("[1, 2, 3, 4, 5, 6, 7]", TNodeList.text(negative.byCircular(TNodeList.of(SEVEN), -1)));
        assertEquals(0, negative.writes());
    }

    @Test
    @DisplayName("two nodes and a shift of one cost one move and two writes")
    void twoNodes() {
        Rotator rotator = new Rotator();
        assertEquals("[2, 1]", TNodeList.text(rotator.byCircular(TNodeList.of(1, 2), 1)));
        assertEquals(1, rotator.moves());
        assertEquals(2, rotator.writes());
    }

    @Test
    @DisplayName("all three routes agree with the value reference on two hundred random chains")
    void agreement() {
        Random random = new Random(1420);
        for (int round = 0; round < 200; round++) {
            int length = random.nextInt(13);
            int k = random.nextInt(20);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) {
                values[i] = random.nextInt(9);
            }
            int[] want = RotateOracle.rotated(values, k);
            assertTrue(RotateOracle.same(want, TNodeList.values(new Rotator().byCircular(TNodeList.of(values), k))));
            assertTrue(RotateOracle.same(want, TNodeList.values(new Rotator().byArray(TNodeList.of(values), k))));
            assertTrue(RotateOracle.same(want, TNodeList.values(new Rotator().byReversals(TNodeList.of(values), k))));
            assertEquals(length, TNodeList.size(new Rotator().byCircular(TNodeList.of(values), k)));
        }
    }
}
