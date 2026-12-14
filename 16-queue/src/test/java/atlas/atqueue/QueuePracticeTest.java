package atlas.atqueue;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class QueuePracticeTest {
    @Test
    void theFrontMiddleBackQueueAnswersItsOfficialExample() {
        Q1670 q = new Q1670();
        q.pushFront(1);
        q.pushBack(2);
        q.pushMiddle(3);
        q.pushMiddle(4);
        assertEquals(1, q.popFront());
        assertEquals(3, q.popMiddle());
        assertEquals(4, q.popMiddle());
        assertEquals(2, q.popBack());
        assertEquals(-1, q.popFront());
    }

    @Test
    void theFrontMiddleBackQueueAgreesWithThePlainList() {
        Random random = new Random(1670);
        for (int round = 0; round < 40; round++) {
            Q1670 q = new Q1670();
            QueueOracle model = new QueueOracle();
            for (int step = 0; step < 40; step++) {
                int choice = random.nextInt(6);
                int value = random.nextInt(100);
                if (choice == 0) {
                    q.pushFront(value);
                    model.pushFront(value);
                } else if (choice == 1) {
                    q.pushMiddle(value);
                    model.pushMiddle(value);
                } else if (choice == 2) {
                    q.pushBack(value);
                    model.pushBack(value);
                } else if (choice == 3) {
                    assertEquals(model.popFront(), q.popFront());
                } else if (choice == 4) {
                    assertEquals(model.popMiddle(), q.popMiddle());
                } else {
                    assertEquals(model.popBack(), q.popBack());
                }
                assertEquals(model.size(), q.size());
            }
        }
    }

    @Test
    void theSenateVoteAnswersItsOfficialExamples() {
        Q649 q = new Q649();
        assertEquals("Radiant", q.predictPartyVictory("RD"));
        assertEquals("Dire", q.predictPartyVictory("RDD"));
    }

    @Test
    void theSenateVoteAgreesWithASimulationOnRandomStrings() {
        Random random = new Random(649);
        for (int round = 0; round < 200; round++) {
            int n = 1 + random.nextInt(12);
            StringBuilder senate = new StringBuilder();
            for (int i = 0; i < n; i++) {
                senate.append(random.nextBoolean() ? 'R' : 'D');
            }
            assertEquals(simulate(senate.toString()), new Q649().predictPartyVictory(senate.toString()));
        }
    }

    private static String simulate(String senate) {
        boolean[] banned = new boolean[senate.length()];
        int alive = senate.length();
        while (true) {
            int radiant = 0;
            int dire = 0;
            for (int i = 0; i < senate.length(); i++) {
                if (!banned[i]) {
                    if (senate.charAt(i) == 'R') {
                        radiant++;
                    } else {
                        dire++;
                    }
                }
            }
            if (radiant == 0 || dire == 0) {
                return radiant == 0 ? "Dire" : "Radiant";
            }
            for (int i = 0; i < senate.length(); i++) {
                if (banned[i]) {
                    continue;
                }
                char party = senate.charAt(i);
                boolean bannedOne = false;
                for (int j = i + 1; j < senate.length() + i + 1 && !bannedOne; j++) {
                    int k = j % senate.length();
                    if (!banned[k] && senate.charAt(k) != party) {
                        banned[k] = true;
                        bannedOne = true;
                        alive--;
                    }
                }
            }
            if (alive == 0) {
                return "Radiant";
            }
        }
    }
}
