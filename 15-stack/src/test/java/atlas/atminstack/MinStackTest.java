package atlas.atminstack;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MinStackTest {

    @Test
    void theLessonSequenceGivesTheSameMinimumsInBothForms() {
        AuxStack aux = new AuxStack();
        EncodedStack enc = new EncodedStack();
        for (int v : new int[]{5, 2, 7}) {
            aux.push(v);
            enc.push(v);
        }
        assertEquals(2, aux.min());
        assertEquals(2, enc.min());
        assertEquals(7, aux.pop());
        assertEquals(7, enc.pop());
        assertEquals(2, aux.min());
        assertEquals(2, enc.min());
        assertEquals(2, aux.pop());
        assertEquals(2, enc.pop());
        assertEquals(5, aux.min());
        assertEquals(5, enc.min());
        MinStats s = aux.stats();
        assertEquals(3, s.pushes());
        assertEquals(2, s.pops());
        assertEquals(3, s.minReads());
        assertEquals(1, s.size());
        assertEquals(1, enc.stats().size());
        assertEquals(3, enc.stats().pushes());
    }

    @Test
    void theTopIsTheNewestValue() {
        AuxStack aux = new AuxStack();
        EncodedStack enc = new EncodedStack();
        aux.push(4);
        enc.push(4);
        aux.push(9);
        enc.push(9);
        assertEquals(9, aux.top());
        assertEquals(9, enc.top());
        aux.pop();
        enc.pop();
        assertEquals(4, aux.top());
        assertEquals(4, enc.top());
    }

    @Test
    void aRepeatedMinimumSurvivesOnePop() {
        AuxStack aux = new AuxStack();
        EncodedStack enc = new EncodedStack();
        for (int v : new int[]{2, 2, 3}) {
            aux.push(v);
            enc.push(v);
        }
        aux.pop();
        enc.pop();
        assertEquals(2, aux.min());
        assertEquals(2, enc.min());
        aux.pop();
        enc.pop();
        assertEquals(2, aux.min());
        assertEquals(2, enc.min());
    }

    @Test
    void anEmptyStackIsRefused() {
        AuxStack aux = new AuxStack();
        EncodedStack enc = new EncodedStack();
        assertThrows(IllegalStateException.class, aux::pop);
        assertThrows(IllegalStateException.class, aux::top);
        assertThrows(IllegalStateException.class, aux::min);
        assertThrows(IllegalStateException.class, enc::pop);
        assertThrows(IllegalStateException.class, enc::top);
        assertThrows(IllegalStateException.class, enc::min);
    }

    @Test
    void theEncodedFormRestoresTheOldMinimum() {
        EncodedStack enc = new EncodedStack();
        enc.push(5);
        enc.push(2);
        assertEquals(2, enc.min());
        assertEquals(2, enc.pop());
        assertEquals(5, enc.min());
        assertEquals(5, enc.top());
    }

    @Test
    void negativeValuesAreEncodedToo() {
        EncodedStack enc = new EncodedStack();
        AuxStack aux = new AuxStack();
        for (int v : new int[]{0, -3, 4, -5, 1}) {
            enc.push(v);
            aux.push(v);
        }
        assertEquals(-5, enc.min());
        assertEquals(-5, aux.min());
        assertEquals(1, enc.pop());
        assertEquals(1, aux.pop());
        assertEquals(-5, enc.min());
        enc.pop();
        aux.pop();
        assertEquals(-3, enc.min());
        assertEquals(-3, aux.min());
    }

    @Test
    void bothFormsAgreeWithTheScanReferenceOnRandomOperations() {
        Random random = new Random(1521);
        for (int round = 0; round < 200; round++) {
            AuxStack aux = new AuxStack();
            EncodedStack enc = new EncodedStack();
            MinStackOracle oracle = new MinStackOracle();
            for (int step = 0; step < 30; step++) {
                boolean push = oracle.size() == 0 || random.nextInt(3) != 0;
                if (push) {
                    int v = random.nextInt(21) - 10;
                    aux.push(v);
                    enc.push(v);
                    oracle.push(v);
                } else {
                    int expected = oracle.pop();
                    assertEquals(expected, aux.pop());
                    assertEquals(expected, enc.pop());
                }
                if (oracle.size() > 0) {
                    assertEquals(oracle.min(), aux.min());
                    assertEquals(oracle.min(), enc.min());
                    assertEquals(oracle.top(), aux.top());
                    assertEquals(oracle.top(), enc.top());
                }
            }
        }
    }
}
