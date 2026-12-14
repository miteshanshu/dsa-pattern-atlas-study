package atlas.flatten;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class FlattenTest {
    private static FlatNode randomChain(Random random, int levels) {
        int length = 1 + random.nextInt(5);
        int[] values = new int[length];
        for (int i = 0; i < length; i++) {
            values[i] = random.nextInt(20);
        }
        FlatNode head = FlatList.of(values);
        if (levels > 1 && length > 0) {
            int at = random.nextInt(length);
            FlatList.withChild(head, at, randomChain(random, levels - 1));
        }
        return head;
    }

    @Test
    void recursiveMatchesTheDepthFirstOrder() {
        FlatNode head = FlattenDemo.lesson();
        new FlattenRoutes().recursive(head);
        assertArrayEquals(FlattenOracle.array(FlattenDemo.lesson()), FlatList.toArray(head));
    }

    @Test
    void stackMatchesTheDepthFirstOrder() {
        FlatNode head = FlattenDemo.lesson();
        new FlattenRoutes().stack(head);
        assertArrayEquals(FlattenOracle.array(FlattenDemo.lesson()), FlatList.toArray(head));
    }

    @Test
    void collectThenRelinkMatchesTheDepthFirstOrder() {
        FlatNode head = FlattenDemo.lesson();
        new FlattenRoutes().collectThenRelink(head);
        assertArrayEquals(FlattenOracle.array(FlattenDemo.lesson()), FlatList.toArray(head));
    }

    @Test
    void everyRouteLeavesTheLinksConsistent() {
        for (int route = 0; route < 3; route++) {
            FlatNode head = FlattenDemo.lesson();
            FlattenRoutes routes = new FlattenRoutes();
            if (route == 0) {
                routes.recursive(head);
            } else if (route == 1) {
                routes.stack(head);
            } else {
                routes.collectThenRelink(head);
            }
            assertTrue(FlatList.prevLinksHold(head), "prev links route " + route);
            assertTrue(FlatList.noChildren(head), "children left route " + route);
        }
    }

    @Test
    void everyRouteKeepsEveryNode() {
        for (int route = 0; route < 3; route++) {
            FlatNode head = FlattenDemo.lesson();
            FlatRoutesCall call = new FlatRoutesCall(route);
            call.run(head);
            assertEquals(12, FlatList.length(head), "node count route " + route);
        }
    }

    @Test
    void theRecursiveRouteCostsTenWritesOnTheLessonChain() {
        FlattenRoutes routes = new FlattenRoutes();
        routes.recursive(FlattenDemo.lesson());
        assertEquals(10, routes.writes());
        assertEquals(12, routes.visits());
    }

    @Test
    void theStackRouteCostsTwentyFiveWritesOnTheLessonChain() {
        FlattenRoutes routes = new FlattenRoutes();
        routes.stack(FlattenDemo.lesson());
        assertEquals(25, routes.writes());
    }

    @Test
    void theCollectRouteCostsTwentySixWritesOnTheLessonChain() {
        FlattenRoutes routes = new FlattenRoutes();
        routes.collectThenRelink(FlattenDemo.lesson());
        assertEquals(26, routes.writes());
    }

    @Test
    void breadthOrderIsNotTheFlattenOrder() {
        FlatNode head = FlattenDemo.lesson();
        int[] breadth = FlatList.toArray(new FlattenRoutes().breadth(head));
        int[] depth = FlattenOracle.array(FlattenDemo.lesson());
        assertFalse(java.util.Arrays.equals(breadth, depth));
        assertArrayEquals(new int[] {1, 2, 3, 7, 4, 8, 5, 9, 11, 6, 10, 12}, breadth);
    }

    @Test
    void singleNodeAndEmptyChainAreHandled() {
        FlatNode single = FlatList.of(7);
        new FlattenRoutes().recursive(single);
        assertEquals("7", FlatList.toText(single));
        assertNull(new FlattenRoutes().recursive(null));
        assertNull(new FlattenRoutes().stack(null));
        assertNull(new FlattenRoutes().collectThenRelink(null));
    }

    @Test
    void randomChainsAgreeWithTheOrderOnEveryRoute() {
        Random random = new Random(1423);
        for (int i = 0; i < 200; i++) {
            FlatNode sample = randomChain(random, 1 + random.nextInt(4));
            int[] expected = FlattenOracle.array(sample);
            int count = FlatList.countAll(sample);
            for (int route = 0; route < 3; route++) {
                FlatNode head = randomChainCopy(sample);
                new FlatRoutesCall(route).run(head);
                assertArrayEquals(expected, FlatList.toArray(head), "route " + route + " case " + i);
                assertEquals(count, FlatList.length(head), "count route " + route + " case " + i);
                assertTrue(FlatList.prevLinksHold(head), "prev route " + route);
                assertTrue(FlatList.noChildren(head), "child route " + route);
            }
        }
    }

    /** Rebuilds the same shape so each route starts from an unflattened chain. */
    private static FlatNode randomChainCopy(FlatNode source) {
        return copyInto(source);
    }

    private static FlatNode copyInto(FlatNode source) {
        int length = FlatList.length(source);
        int[] values = new int[length];
        int at = 0;
        for (FlatNode walk = source; walk != null; walk = walk.next) {
            values[at++] = walk.value;
        }
        FlatNode head = FlatList.of(values);
        at = 0;
        for (FlatNode walk = source; walk != null; walk = walk.next) {
            if (walk.child != null) {
                FlatList.withChild(head, at, copyInto(walk.child));
            }
            at++;
        }
        return head;
    }

    private static final class FlatRoutesCall {
        private final int route;

        FlatRoutesCall(int route) {
            this.route = route;
        }

        void run(FlatNode head) {
            FlattenRoutes routes = new FlattenRoutes();
            if (route == 0) {
                routes.recursive(head);
            } else if (route == 1) {
                routes.stack(head);
            } else {
                routes.collectThenRelink(head);
            }
        }
    }
}
