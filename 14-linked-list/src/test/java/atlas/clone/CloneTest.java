package atlas.clone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class CloneTest {
    private static RandomNode sample(Random random, int length) {
        int[] values = new int[length];
        int[] randomAt = new int[length];
        for (int i = 0; i < length; i++) {
            values[i] = random.nextInt(50);
            randomAt[i] = random.nextBoolean() ? -1 : random.nextInt(length);
        }
        return RandomList.of(values, randomAt);
    }

    private static RandomNode copy(RandomNode source) {
        RandomNode head = null;
        RandomNode tail = null;
        for (RandomNode walk = source; walk != null; walk = walk.next) {
            RandomNode node = new RandomNode(walk.value);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
        }
        return head;
    }

    @Test
    void mapRouteCopiesTheShape() {
        RandomNode head = CloneDemo.lesson();
        assertEquals(RandomList.shape(head), RandomList.shape(new CloneRoutes().withMap(head)));
    }

    @Test
    void interleavingRouteCopiesTheShape() {
        RandomNode head = CloneDemo.lesson();
        assertEquals(RandomList.shape(head), RandomList.shape(new CloneRoutes().byInterleaving(head)));
    }

    @Test
    void scanRouteCopiesTheShape() {
        RandomNode head = CloneDemo.lesson();
        assertEquals(RandomList.shape(head), RandomList.shape(new CloneRoutes().byScan(head)));
    }

    @Test
    void everyRouteReturnsNewNodesAndKeepsRandomsInside() {
        for (int route = 0; route < 3; route++) {
            RandomNode head = CloneDemo.lesson();
            RandomNode clone = route == 0 ? new CloneRoutes().withMap(head)
                    : route == 1 ? new CloneRoutes().byInterleaving(head) : new CloneRoutes().byScan(head);
            assertTrue(RandomList.disjoint(head, clone), "disjoint route " + route);
            assertTrue(RandomList.randomsInside(clone), "randoms route " + route);
            assertEquals(5, RandomList.length(clone), "length route " + route);
        }
    }

    @Test
    void theInterleavingRouteLeavesTheOriginalIntact() {
        RandomNode head = CloneDemo.lesson();
        String before = RandomList.shape(head);
        new CloneRoutes().byInterleaving(head);
        assertEquals(before, RandomList.shape(head));
        assertEquals(5, RandomList.length(head));
    }

    @Test
    void mapRouteCostsTwoPassesAndTenWrites() {
        CloneRoutes routes = new CloneRoutes();
        routes.withMap(CloneDemo.lesson());
        assertEquals(2, routes.passes());
        assertEquals(10, routes.writes());
        assertEquals(5, routes.remembered());
    }

    @Test
    void interleavingRouteCostsThreePassesAndTwentyFiveWrites() {
        CloneRoutes routes = new CloneRoutes();
        routes.byInterleaving(CloneDemo.lesson());
        assertEquals(3, routes.passes());
        assertEquals(25, routes.writes());
        assertEquals(0, routes.remembered());
    }

    @Test
    void scanRouteCostsElevenPassesAndNoMemory() {
        CloneRoutes routes = new CloneRoutes();
        routes.byScan(CloneDemo.lesson());
        assertEquals(11, routes.passes());
        assertEquals(10, routes.writes());
        assertEquals(0, routes.remembered());
    }

    @Test
    void singleNodeAndEmptyChainAreHandled() {
        RandomNode single = RandomList.of(new int[] {9}, new int[] {0});
        RandomNode clone = new CloneRoutes().withMap(single);
        assertEquals("9:0", RandomList.shape(clone));
        assertTrue(RandomList.disjoint(single, clone));
        assertNull(new CloneRoutes().withMap(null));
        assertNull(new CloneRoutes().byInterleaving(null));
        assertNull(new CloneRoutes().byScan(null));
    }

    @Test
    void randomChainsAgreeOnEveryRoute() {
        Random random = new Random(1424);
        for (int i = 0; i < 200; i++) {
            RandomNode head = sample(random, 1 + random.nextInt(8));
            String expected = RandomList.shape(head);
            for (int route = 0; route < 3; route++) {
                RandomNode clone = route == 0 ? new CloneRoutes().withMap(head)
                        : route == 1 ? new CloneRoutes().byInterleaving(head) : new CloneRoutes().byScan(head);
                assertEquals(expected, RandomList.shape(clone), "route " + route + " case " + i);
                assertTrue(RandomList.disjoint(head, clone), "disjoint " + route + " case " + i);
                assertTrue(RandomList.randomsInside(clone), "randoms " + route + " case " + i);
                assertEquals(expected, RandomList.shape(head), "original kept " + route + " case " + i);
            }
        }
    }

    @Test
    void aChainWithNoRandomLinksCopiesToo() {
        RandomNode head = RandomList.of(new int[] {1, 2, 3}, new int[] {-1, -1, -1});
        assertEquals("1:-1 2:-1 3:-1", RandomList.shape(new CloneRoutes().byInterleaving(head)));
        assertFalse(RandomList.disjoint(head, head));
    }
}
