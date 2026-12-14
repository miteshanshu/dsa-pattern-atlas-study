package atlas.oddeven;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class OddEvenTest {
    @Test
    void twoChainsPutsTheOddPositionsFirst() {
        assertEquals("2 3 6 7 1 5 4", Chains.text(new OddEvenRoutes().twoChains(OddEvenDemo.lesson())));
        assertTrue(Chains.holds(new OddEvenRoutes().twoChains(OddEvenDemo.lesson()), OddEvenOracle.expected(OddEvenDemo.lesson())));
    }

    @Test
    void collectThenRelinkGivesTheSameOrder() {
        ListNode head = OddEvenDemo.lesson();
        assertTrue(Chains.holds(new OddEvenRoutes().collectThenRelink(head), OddEvenOracle.expected(OddEvenDemo.lesson())));
    }

    @Test
    void movingTheValuesGivesTheSameOrder() {
        ListNode head = OddEvenDemo.lesson();
        assertTrue(Chains.holds(new OddEvenRoutes().byValues(head), OddEvenOracle.expected(OddEvenDemo.lesson())));
    }

    @Test
    void twoChainsCostsOnePassAndSevenLinkWrites() {
        OddEvenRoutes routes = new OddEvenRoutes();
        routes.twoChains(OddEvenDemo.lesson());
        assertEquals(1, routes.passes());
        assertEquals(7, routes.linkWrites());
        assertEquals(0, routes.remembered());
        assertEquals(0, routes.valueWrites());
    }

    @Test
    void collectThenRelinkCostsTwoPassesAndSevenLinkWrites() {
        OddEvenRoutes routes = new OddEvenRoutes();
        routes.collectThenRelink(OddEvenDemo.lesson());
        assertEquals(2, routes.passes());
        assertEquals(7, routes.linkWrites());
        assertEquals(7, routes.remembered());
    }

    @Test
    void movingTheValuesWritesNoLink() {
        OddEvenRoutes routes = new OddEvenRoutes();
        routes.byValues(OddEvenDemo.lesson());
        assertEquals(2, routes.passes());
        assertEquals(0, routes.linkWrites());
        assertEquals(7, routes.valueWrites());
        assertEquals(7, routes.remembered());
    }

    @Test
    void theTwoChainRouteReusesItsNodes() {
        ListNode head = OddEvenDemo.lesson();
        ListNode answer = new OddEvenRoutes().twoChains(head);
        assertEquals(7, Chains.length(answer));
        assertEquals(head, answer);
        assertEquals(7, Chains.length(head));
    }

    @Test
    void shortChainsAreAnswered() {
        OddEvenRoutes routes = new OddEvenRoutes();
        assertNull(routes.twoChains(null));
        assertEquals("9", Chains.text(routes.twoChains(Chains.of(9))));
        assertEquals("1 2", Chains.text(routes.twoChains(Chains.of(1, 2))));
        assertEquals("1 3 2", Chains.text(routes.twoChains(Chains.of(1, 2, 3))));
        assertEquals("1 3 2 4", Chains.text(routes.twoChains(Chains.of(1, 2, 3, 4))));
    }

    @Test
    void theOddPartTakesTheExtraNodeWhenTheCountIsOdd() {
        assertEquals("1 3 5 7 2 4 6", Chains.text(new OddEvenRoutes().twoChains(Chains.of(1, 2, 3, 4, 5, 6, 7))));
        assertEquals("1 3 5 7 2 4 6 8", Chains.text(new OddEvenRoutes().twoChains(Chains.of(1, 2, 3, 4, 5, 6, 7, 8))));
    }

    @Test
    void movingTheValuesLeavesTheLinksWhereTheyWere() {
        ListNode head = OddEvenDemo.lesson();
        ListNode second = head.next;
        new OddEvenRoutes().byValues(head);
        assertEquals(second, head.next);
        assertEquals(7, Chains.length(head));
    }

    @Test
    void randomChainsAgreeWithTheOracleOnEveryRoute() {
        Random random = new Random(1426);
        for (int i = 0; i < 200; i++) {
            int length = 1 + random.nextInt(10);
            int[] values = new int[length];
            for (int j = 0; j < length; j++) {
                values[j] = random.nextInt(50);
            }
            int[] order = OddEvenOracle.expected(Chains.of(values));
            for (int route = 0; route < 3; route++) {
                OddEvenRoutes routes = new OddEvenRoutes();
                ListNode head = Chains.of(values);
                ListNode answer = route == 0 ? routes.twoChains(head)
                        : route == 1 ? routes.collectThenRelink(head) : routes.byValues(head);
                assertTrue(Chains.holds(answer, order), "route " + route + " case " + i);
                assertEquals(length, Chains.length(answer), "length route " + route + " case " + i);
            }
        }
    }
}
