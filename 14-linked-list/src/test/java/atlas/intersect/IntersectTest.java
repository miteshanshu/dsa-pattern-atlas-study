package atlas.intersect;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class IntersectTest {
    private static INode[] lesson() {
        return INodeList.join(new int[]{1, 2, 3, 4}, new int[]{5, 6}, new int[]{7, 8, 9});
    }

    @Test
    @DisplayName("the alignment route finds the first shared node of the lesson chains")
    void alignmentRoute() {
        INode[] chains = lesson();
        assertEquals(7, new IntersectionFinder().byAlignment(chains[0], chains[1]).value);
    }

    @Test
    @DisplayName("the switching route finds the same node")
    void switchingRoute() {
        INode[] chains = lesson();
        assertEquals(7, new IntersectionFinder().bySwitching(chains[0], chains[1]).value);
    }

    @Test
    @DisplayName("alignment costs eighteen moves and three comparisons, switching eighteen moves, eleven comparisons and two switches")
    void costs() {
        IntersectionFinder finder = new IntersectionFinder();
        INode[] chains = lesson();
        finder.byAlignment(chains[0], chains[1]);
        assertEquals(18, finder.moves());
        assertEquals(3, finder.comparisons());
        finder.bySwitching(chains[0], chains[1]);
        assertEquals(18, finder.moves());
        assertEquals(11, finder.comparisons());
        assertEquals(2, finder.switches());
    }

    @Test
    @DisplayName("equal lengths make the switching route cheaper because it needs no length pass")
    void equalLengths() {
        IntersectionFinder finder = new IntersectionFinder();
        INode[] chains = INodeList.join(new int[]{1, 2}, new int[]{3, 4}, new int[]{5, 6});
        assertEquals(5, finder.byAlignment(chains[0], chains[1]).value);
        assertEquals(12, finder.moves());
        INode[] again = INodeList.join(new int[]{1, 2}, new int[]{3, 4}, new int[]{5, 6});
        assertEquals(5, finder.bySwitching(again[0], again[1]).value);
        assertEquals(4, finder.moves());
    }

    @Test
    @DisplayName("two chains with no shared node answer nothing on both routes")
    void noSharedNode() {
        IntersectionFinder finder = new IntersectionFinder();
        INode[] chains = INodeList.join(new int[]{1, 2, 3}, new int[]{4, 5}, new int[]{});
        assertNull(finder.byAlignment(chains[0], chains[1]));
        assertEquals(10, finder.moves());
        assertNull(finder.bySwitching(chains[0], chains[1]));
        assertEquals(10, finder.moves());
    }

    @Test
    @DisplayName("an empty chain answers nothing on both routes")
    void emptyChain() {
        IntersectionFinder finder = new IntersectionFinder();
        INode only = INodeList.of(1, 2);
        assertNull(finder.byAlignment(null, only));
        assertEquals(4, finder.moves());
        assertNull(finder.bySwitching(null, only));
    }

    @Test
    @DisplayName("one chain that is the other chain answers its own head")
    void sameChain() {
        IntersectionFinder finder = new IntersectionFinder();
        INode chain = INodeList.of(1, 2, 3);
        assertSame(chain, finder.byAlignment(chain, chain));
        assertEquals(1, finder.comparisons());
        assertSame(chain, finder.bySwitching(chain, chain));
    }

    @Test
    @DisplayName("a shared tail of one node is found at that node")
    void sharedTailOfOne() {
        IntersectionFinder finder = new IntersectionFinder();
        INode[] chains = INodeList.join(new int[]{1, 2, 3, 4, 5}, new int[]{6}, new int[]{9});
        assertEquals(9, finder.byAlignment(chains[0], chains[1]).value);
        assertEquals(9, finder.bySwitching(chains[0], chains[1]).value);
    }

    @Test
    @DisplayName("both routes agree with the identity set on two hundred random pairs")
    void agreement() {
        Random random = new Random(1416);
        for (int round = 0; round < 200; round++) {
            int[] first = new int[random.nextInt(6)];
            int[] second = new int[random.nextInt(6)];
            int[] shared = new int[random.nextInt(5)];
            for (int i = 0; i < first.length; i++) {
                first[i] = random.nextInt(9);
            }
            for (int i = 0; i < second.length; i++) {
                second[i] = random.nextInt(9);
            }
            for (int i = 0; i < shared.length; i++) {
                shared[i] = random.nextInt(9);
            }
            INode[] one = INodeList.join(first, second, shared);
            INode[] two = INodeList.join(first, second, shared);
            INode expected = IntersectionOracle.firstShared(one[0], one[1]);
            INode aligned = new IntersectionFinder().byAlignment(two[0], two[1]);
            INode switched = new IntersectionFinder().bySwitching(two[0], two[1]);
            if (expected == null) {
                assertNull(aligned);
                assertNull(switched);
            } else {
                assertArrayEquals(INodeList.values(expected), INodeList.values(aligned));
                assertArrayEquals(INodeList.values(expected), INodeList.values(switched));
            }
        }
    }

    @Test
    @DisplayName("the switching route terminates on a pair that shares nothing and reports both switches")
    void switchingTerminates() {
        IntersectionFinder finder = new IntersectionFinder();
        INode[] chains = INodeList.join(new int[]{1, 2, 3}, new int[]{4, 5}, new int[]{});
        assertNull(finder.bySwitching(chains[0], chains[1]));
        assertEquals(2, finder.switches());
        assertEquals(10, finder.moves());
    }
}
