package atlas.atpaths;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PathsPracticeTest {

    private static PathsNode tree(Integer[] slots) {
        return PathsOracle.fromSlots(slots);
    }

    @Test
    void official988Examples() {
        assertEquals("dba", Q988.smallestFromLeaf(tree(new Integer[] {0, 1, 2, 3, 4, 3, 4})));
        assertEquals("adz", Q988.smallestFromLeaf(tree(new Integer[] {25, 1, 3, 1, 3, 0, 2})));
        assertEquals("abc", Q988.smallestFromLeaf(tree(new Integer[] {2, 2, 1, null, 1, 0, null, 0})));
    }

    @Test
    void official988Edges() {
        assertEquals("", Q988.smallestFromLeaf(null));
        assertEquals("a", Q988.smallestFromLeaf(new PathsNode(0)));
        assertEquals("z", Q988.smallestFromLeaf(new PathsNode(25)));
        assertEquals("ab", Q988.smallestFromLeaf(tree(new Integer[] {1, 0})));
        assertEquals("aa", Q988.smallestFromLeaf(tree(new Integer[] {0, 0})), "equal letters on one path");
    }

    @Test
    void official2096Examples() {
        assertEquals("UURL", Q2096.getDirections(tree(new Integer[] {5, 1, 2, 3, null, 6, 4}), 3, 6));
        assertEquals("L", Q2096.getDirections(tree(new Integer[] {2, 1}), 2, 1));
    }

    @Test
    void official2096Edges() {
        assertEquals("L", Q2096.getDirections(tree(new Integer[] {1, 2}), 1, 2), "the start is the root");
        assertEquals("U", Q2096.getDirections(tree(new Integer[] {1, 2}), 2, 1), "the destination is the root");
        assertEquals("UR", Q2096.getDirections(PathsTest.lesson(), 4, 5));
        assertEquals("RR", Q2096.getDirections(PathsTest.lesson(), 1, 6));
    }

    @Test
    void q988AgreesWithAPlainReadingOnTwoHundredRandomTrees() {
        Random random = new Random(1845);
        for (int round = 0; round < 200; round++) {
            PathsNode root = PathsTest.randomTree(random, random.nextInt(12) + 1);
            assertEquals(plainSmallest(PathsTest.slotsOf(root)), Q988.smallestFromLeaf(root), "round " + round);
        }
    }

    @Test
    void q2096AgreesWithAPlainReadingOnTwoHundredRandomTrees() {
        Random random = new Random(1846);
        for (int round = 0; round < 200; round++) {
            int size = random.nextInt(12) + 1;
            PathsNode root = PathsTest.randomTree(random, size);
            int start = random.nextInt(size) + 1;
            int dest = start == size ? 1 : start + 1;
            assertEquals(plainDirections(PathsTest.slotsOf(root), start, dest), Q2096.getDirections(root, start, dest), "round " + round);
        }
    }

    @Test
    void theTwoProblemsReadDifferentThings() {
        assertEquals("ecb", Q988.smallestFromLeaf(PathsTest.lesson()));
        assertEquals("RR", Q2096.getDirections(PathsTest.lesson(), 1, 6));
    }

    private static String plainSmallest(Integer[] slots) {
        String best = null;
        for (List<Integer> path : PathsOracle.allPaths(slots)) {
            StringBuilder reading = new StringBuilder();
            for (int at = path.size() - 1; at >= 0; at--) {
                reading.append((char) ('a' + path.get(at)));
            }
            String text = reading.toString();
            if (best == null || text.compareTo(best) < 0) {
                best = text;
            }
        }
        return best;
    }

    private static String plainDirections(Integer[] slots, int start, int dest) {
        String toStart = PathsOracle.pathTo(slots, start);
        String toDest = PathsOracle.pathTo(slots, dest);
        int shared = 0;
        while (shared < toStart.length() && shared < toDest.length() && toStart.charAt(shared) == toDest.charAt(shared)) {
            shared++;
        }
        StringBuilder answer = new StringBuilder();
        for (int step = shared; step < toStart.length(); step++) {
            answer.append('U');
        }
        answer.append(toDest.substring(shared));
        return answer.toString();
    }
}
