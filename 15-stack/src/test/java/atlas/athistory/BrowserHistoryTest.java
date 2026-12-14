package atlas.athistory;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BrowserHistoryTest {

    @Test
    void theLessonStepsBackAndForward() {
        BrowserHistory history = new BrowserHistory("a");
        history.visit("b");
        history.visit("c");
        assertEquals("b", history.back(1));
        assertEquals("a", history.back(5));
        assertEquals("b", history.forward(1));
        assertEquals("b", history.current());
    }

    @Test
    void theLessonCountsTwoVisitsTwoBacksAndOneForward() {
        BrowserHistory history = new BrowserHistory("a");
        history.visit("b");
        history.visit("c");
        history.back(1);
        history.back(5);
        history.forward(1);
        HistoryStats s = history.stats();
        assertEquals(2, s.visits());
        assertEquals(2, s.backs());
        assertEquals(1, s.forwards());
        assertEquals(3, s.size());
    }

    @Test
    void aVisitAfterGoingBackDropsTheForwardPages() {
        BrowserHistory history = new BrowserHistory("a");
        history.visit("b");
        history.visit("c");
        history.back(2);
        history.visit("d");
        assertEquals("a", history.back(1));
        assertEquals("d", history.forward(1));
        assertEquals("d", history.forward(1));
    }

    @Test
    void stepsPastEitherEndStopAtTheEnd() {
        BrowserHistory history = new BrowserHistory("a");
        history.visit("b");
        assertEquals("a", history.back(100));
        assertEquals("a", history.back(1));
        assertEquals("b", history.forward(100));
        assertEquals("b", history.forward(1));
    }

    @Test
    void theHistoryAgreesWithTheListOracle() {
        Random random = new Random(1524);
        for (int round = 0; round < 60; round++) {
            BrowserHistory history = new BrowserHistory("home");
            HistoryOracle oracle = new HistoryOracle("home");
            for (int step = 0; step < 40; step++) {
                int op = random.nextInt(10);
                if (op < 4) {
                    String url = "p" + random.nextInt(20);
                    history.visit(url);
                    oracle.visit(url);
                } else if (op < 7) {
                    int steps = random.nextInt(5);
                    assertEquals(oracle.back(steps), history.back(steps));
                } else {
                    int steps = random.nextInt(5);
                    assertEquals(oracle.forward(steps), history.forward(steps));
                }
                assertEquals(oracle.current(), history.current());
            }
        }
    }

    @Test
    void theUndoHistoryWalksBackAndForward() {
        UndoHistory undo = new UndoHistory("s0");
        undo.apply("s1");
        undo.apply("s2");
        assertEquals("s1", undo.undo());
        assertEquals("s2", undo.redo());
        assertEquals("s2", undo.state());
    }

    @Test
    void aNewChangeClearsWhatWasUndone() {
        UndoHistory undo = new UndoHistory("s0");
        undo.apply("s1");
        undo.apply("s2");
        undo.undo();
        undo.apply("s3");
        assertEquals("s3", undo.state());
        assertEquals("s1", undo.undo());
        assertEquals("s3", undo.redo());
        assertEquals("s1", undo.undo());
        assertEquals("s0", undo.undo());
        assertEquals("s0", undo.undo());
    }
}
