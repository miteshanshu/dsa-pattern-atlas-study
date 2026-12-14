package atlas.cyc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class FloydDetectorTest {
    private static final int[] VALUES = {3, 1, 4, 1, 5};

    @Test
    void straightChainHasNoCycle() {
        FloydDetector detector = new FloydDetector();
        detector.reset();
        assertFalse(detector.hasCycle(CycNodeArray.of(VALUES)));
        assertEquals(2, detector.tortoiseSteps());
        assertEquals(4, detector.hareSteps());
        assertEquals(5, detector.tests());
    }

    @Test
    void emptyAndSingleChainsHaveNoCycle() {
        FloydDetector detector = new FloydDetector();
        detector.reset();
        assertFalse(detector.hasCycle(null));
        assertFalse(detector.hasCycle(CycNodeArray.of(7)));
        assertNull(detector.cycleStart(null));
        assertEquals(0, detector.cycleLength(CycNodeArray.of(7)));
    }

    @Test
    void cycleIsFoundAtTheTailLink() {
        FloydDetector detector = new FloydDetector();
        detector.reset();
        assertTrue(detector.hasCycle(CycNodeArray.withCycle(VALUES, 1)));
        assertEquals(4, detector.tortoiseSteps());
        assertEquals(8, detector.hareSteps());
    }

    @Test
    void cycleStartIsTheNodeTheTailPointsAt() {
        FloydDetector detector = new FloydDetector();
        for (int position = 0; position < VALUES.length; position++) {
            detector.reset();
            CycNode start = detector.cycleStart(CycNodeArray.withCycle(VALUES, position));
            assertEquals(VALUES[position], start.value, "position " + position);
        }
    }

    @Test
    void cycleLengthCountsTheLoopOnly() {
        FloydDetector detector = new FloydDetector();
        detector.reset();
        assertEquals(4, detector.cycleLength(CycNodeArray.withCycle(VALUES, 1)));
        detector.reset();
        assertEquals(1, detector.cycleLength(CycNodeArray.withCycle(VALUES, 4)));
        detector.reset();
        assertEquals(5, detector.cycleLength(CycNodeArray.withCycle(VALUES, 0)));
        detector.reset();
        assertEquals(0, detector.cycleLength(CycNodeArray.of(VALUES)));
    }

    @Test
    void wholeChainCycleStartsAtTheHead() {
        FloydDetector detector = new FloydDetector();
        detector.reset();
        CycNode head = CycNodeArray.withCycle(VALUES, 0);
        assertSame(head, detector.cycleStart(head));
    }

    @Test
    void meetPointIsOnTheCycle() {
        FloydDetector detector = new FloydDetector();
        detector.reset();
        CycNode chain = CycNodeArray.withCycle(VALUES, 1);
        CycNode meet = detector.meetPoint(chain);
        CycNode walker = chain;
        boolean seen = false;
        for (int i = 0; i < 8; i++) {
            if (walker == meet) seen = true;
            walker = walker.next;
        }
        assertTrue(seen);
    }

    @Test
    void tortoiseStepsNeverExceedHareSteps() {
        FloydDetector detector = new FloydDetector();
        for (int position = -1; position < VALUES.length; position++) {
            detector.reset();
            detector.hasCycle(CycNodeArray.withCycle(VALUES, position));
            assertTrue(detector.tortoiseSteps() <= detector.hareSteps(), "position " + position);
        }
    }

    @Test
    void countersStartAtZeroAfterReset() {
        FloydDetector detector = new FloydDetector();
        detector.reset();
        detector.hasCycle(CycNodeArray.withCycle(VALUES, 2));
        detector.reset();
        assertEquals(0, detector.tortoiseSteps());
        assertEquals(0, detector.hareSteps());
        assertEquals(0, detector.tests());
    }

    @Test
    void agreementWithTheArrayOracle() {
        FloydDetector detector = new FloydDetector();
        Random random = new Random(1410L);
        for (int r = 0; r < 400; r++) {
            int n = 1 + random.nextInt(9);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = random.nextInt(50);
            int position = random.nextInt(n + 1) - 1;
            detector.reset();
            assertEquals(CycleOracle.hasCycle(values, position), detector.hasCycle(CycNodeArray.withCycle(values, position)));
            detector.reset();
            CycNode start = detector.cycleStart(CycNodeArray.withCycle(values, position));
            assertEquals(CycleOracle.cycleStartValue(values, position), start == null ? -1 : start.value);
            detector.reset();
            assertEquals(CycleOracle.cycleLength(values, position), detector.cycleLength(CycNodeArray.withCycle(values, position)));
        }
    }

    @Test
    void cycleOfTwoIsFound() {
        FloydDetector detector = new FloydDetector();
        detector.reset();
        CycNode head = CycNodeArray.withCycle(new int[] {1, 2}, 0);
        assertTrue(detector.hasCycle(head));
        detector.reset();
        assertEquals(2, detector.cycleLength(head));
        detector.reset();
        assertEquals(1, detector.cycleStart(head).value);
    }

    @Test
    void detectionDoesNotChangeTheChain() {
        FloydDetector detector = new FloydDetector();
        detector.reset();
        CycNode head = CycNodeArray.withCycle(VALUES, 2);
        detector.hasCycle(head);
        assertEquals(5, CycNodeArray.toArray(head, 5).length);
        assertEquals(3, head.value);
    }
}
