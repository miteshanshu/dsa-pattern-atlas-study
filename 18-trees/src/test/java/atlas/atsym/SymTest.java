package atlas.atsym;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SymTest {

    static SymNode lesson() {
        return new SymNode(1,
                new SymNode(2, new SymNode(4), new SymNode(5)),
                new SymNode(3, null, new SymNode(6)));
    }

    static SymNode mirrorTree() {
        return new SymNode(1,
                new SymNode(2, new SymNode(3), new SymNode(4)),
                new SymNode(2, new SymNode(4), new SymNode(3)));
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

    static SymNode mirrored(SymNode node) {
        if (node == null) {
            return null;
        }
        return new SymNode(node.value, mirrored(node.right), mirrored(node.left));
    }

    @Test
    void theLessonTreeIsNotSymmetric() {
        SymMirror check = new SymMirror();
        assertFalse(check.symmetric(lesson()));
        assertEquals(1, check.pairs());
    }

    @Test
    void theMirrorTreeIsSymmetric() {
        SymMirror check = new SymMirror();
        assertTrue(check.symmetric(mirrorTree()));
        assertEquals(7, check.pairs());
    }

    @Test
    void anEmptyTreeIsSymmetric() {
        SymMirror check = new SymMirror();
        assertTrue(check.symmetric(null));
        assertEquals(0, check.pairs());
    }

    @Test
    void aSingleNodeIsSymmetric() {
        SymMirror check = new SymMirror();
        assertTrue(check.symmetric(new SymNode(7)));
        assertEquals(1, check.pairs());
    }

    @Test
    void twoEqualChildrenAreSymmetric() {
        SymMirror check = new SymMirror();
        assertTrue(check.symmetric(new SymNode(1, new SymNode(2), new SymNode(2))));
    }

    @Test
    void twoDifferentChildrenAreNot() {
        SymMirror check = new SymMirror();
        assertFalse(check.symmetric(new SymNode(1, new SymNode(2), new SymNode(3))));
    }

    @Test
    void aTreeAndItsMirrorAreSymmetricOnlyWhenTheTreeIs() {
        SymMirror check = new SymMirror();
        SymNode pair = new SymNode(1, new SymNode(2, new SymNode(4), null), new SymNode(2, null, new SymNode(4)));
        assertTrue(check.symmetric(pair));
        SymNode lopsided = new SymNode(1, new SymNode(2, new SymNode(4), null), new SymNode(3, null, new SymNode(4)));
        assertFalse(check.symmetric(lopsided));
        assertTrue(check.symmetric(new SymNode(9, mirrored(pair), null)) == false);
    }

    @Test
    void theCountersResetBetweenWalks() {
        SymMirror check = new SymMirror();
        check.symmetric(mirrorTree());
        check.symmetric(new SymNode(1));
        assertEquals(1, check.pairs());
    }

    @Test
    void theMirrorCheckAgreesWithTheArrayFormOnRandomTrees() {
        Random random = new Random(1821);
        for (int round = 0; round < 150; round++) {
            Integer[] slots = randomSlots(random, 1 + random.nextInt(14));
            SymMirror check = new SymMirror();
            assertEquals(SymOracle.symmetric(slots), check.symmetric(SymOracle.fromSlots(slots)));
        }
    }
}
