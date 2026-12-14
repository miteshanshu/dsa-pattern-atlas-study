package atlas.partition;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PartitionTest {
    private static ListNode sample(Random random, int length) {
        int[] values = new int[length];
        for (int i = 0; i < length; i++) {
            values[i] = random.nextInt(10);
        }
        return Chains.of(values);
    }

    @Test
    void twoDummyKeepsTheOrderOfEachPart() {
        ListNode head = PartitionDemo.lesson();
        assertEquals("1 2 2 4 3 5", Chains.text(new PartitionRoutes().twoDummy(head, 3)));
        assertTrue(Chains.partitioned(new PartitionRoutes().twoDummy(PartitionDemo.lesson(), 3), 3));
    }

    @Test
    void countThenPlaceKeepsTheOrderOfEachPart() {
        ListNode head = PartitionDemo.lesson();
        assertEquals("1 2 2 4 3 5", Chains.text(new PartitionRoutes().countThenPlace(head, 3)));
        assertTrue(Chains.partitioned(new PartitionRoutes().countThenPlace(PartitionDemo.lesson(), 3), 3));
    }

    @Test
    void movingTheValuesGivesTheSameOrder() {
        ListNode head = PartitionDemo.lesson();
        assertEquals("1 2 2 4 3 5", Chains.text(new PartitionRoutes().byValues(head, 3)));
        assertTrue(Chains.partitioned(new PartitionRoutes().byValues(PartitionDemo.lesson(), 3), 3));
    }

    @Test
    void twoDummyCostsOnePassAndEightLinkWrites() {
        PartitionRoutes routes = new PartitionRoutes();
        routes.twoDummy(PartitionDemo.lesson(), 3);
        assertEquals(1, routes.passes());
        assertEquals(8, routes.linkWrites());
        assertEquals(0, routes.remembered());
        assertEquals(0, routes.valueWrites());
    }

    @Test
    void countThenPlaceCostsThreePassesAndSixLinkWrites() {
        PartitionRoutes routes = new PartitionRoutes();
        routes.countThenPlace(PartitionDemo.lesson(), 3);
        assertEquals(3, routes.passes());
        assertEquals(6, routes.linkWrites());
        assertEquals(6, routes.remembered());
    }

    @Test
    void movingTheValuesWritesNoLink() {
        PartitionRoutes routes = new PartitionRoutes();
        routes.byValues(PartitionDemo.lesson(), 3);
        assertEquals(2, routes.passes());
        assertEquals(0, routes.linkWrites());
        assertEquals(6, routes.valueWrites());
        assertEquals(6, routes.remembered());
    }

    @Test
    void theTwoDummyRouteReusesTheNodesItWasGiven() {
        ListNode head = PartitionDemo.lesson();
        int[] order = PartitionOracle.expected(head, 3);
        ListNode answer = new PartitionRoutes().twoDummy(head, 3);
        assertTrue(Chains.holds(answer, order));
        assertEquals(6, Chains.length(answer));
        assertEquals(6, Chains.length(head));
    }

    @Test
    void onePartCanBeEmpty() {
        PartitionRoutes routes = new PartitionRoutes();
        assertEquals("1 2", Chains.text(routes.twoDummy(Chains.of(1, 2), 3)));
        assertEquals("4 5", Chains.text(routes.twoDummy(Chains.of(4, 5), 3)));
        assertNull(routes.twoDummy(null, 3));
        assertEquals("7", Chains.text(routes.twoDummy(Chains.of(7), 3)));
        assertEquals("1", Chains.text(routes.twoDummy(Chains.of(1), 3)));
    }

    @Test
    void valuesEqualToTheValueGoToTheSecondPart() {
        PartitionRoutes routes = new PartitionRoutes();
        assertEquals("1 3 4 3", Chains.text(routes.twoDummy(Chains.of(3, 1, 4, 3), 3)));
        assertEquals("2 2 3 3", Chains.text(routes.twoDummy(Chains.of(3, 2, 3, 2), 3)));
    }

    @Test
    void movingTheValuesLeavesTheLinksWhereTheyWere() {
        ListNode head = PartitionDemo.lesson();
        ListNode walkBefore = head.next;
        new PartitionRoutes().byValues(head, 3);
        assertEquals(walkBefore, head.next);
        assertEquals(6, Chains.length(head));
    }

    @Test
    void randomChainsAgreeWithTheOracleOnEveryRoute() {
        Random random = new Random(1425);
        for (int i = 0; i < 200; i++) {
            int length = 1 + random.nextInt(9);
            int[] values = new int[length];
            for (int j = 0; j < length; j++) {
                values[j] = random.nextInt(10);
            }
            int x = random.nextInt(10);
            int[] order = PartitionOracle.expected(Chains.of(values), x);
            for (int route = 0; route < 3; route++) {
                PartitionRoutes routes = new PartitionRoutes();
                ListNode head = Chains.of(values);
                ListNode answer = route == 0 ? routes.twoDummy(head, x)
                        : route == 1 ? routes.countThenPlace(head, x) : routes.byValues(head, x);
                assertTrue(Chains.holds(answer, order), "route " + route + " case " + i);
                assertTrue(Chains.partitioned(answer, x), "partitioned " + route + " case " + i);
                assertEquals(length, Chains.length(answer), "length " + route + " case " + i);
            }
        }
    }
}
