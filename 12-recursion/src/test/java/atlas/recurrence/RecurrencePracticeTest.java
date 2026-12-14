package atlas.recurrence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import atlas.trees.TreeBuild;
import atlas.trees.TreeTraversal.TreeNode;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RecurrencePracticeTest {
    private static TreeNode randomTree(Random r, int levels, int bound) {
        TreeNode n = new TreeNode(r.nextInt(2 * bound + 1) - bound);
        if (levels > 1) {
            if (r.nextInt(4) != 0) n.left = randomTree(r, levels - 1, bound);
            if (r.nextInt(4) != 0) n.right = randomTree(r, levels - 1, bound);
        }
        return n;
    }

    private static TreeNode mirrorCopy(TreeNode x) {
        if (x == null) return null;
        TreeNode c = new TreeNode(x.val);
        c.left = mirrorCopy(x.right);
        c.right = mirrorCopy(x.left);
        return c;
    }

    private static TreeNode complete(int n) {
        TreeNode[] a = new TreeNode[n];
        for (int i = 0; i < n; i++) a[i] = new TreeNode(i % 50_000);
        for (int i = 0; i < n; i++) {
            if (2 * i + 1 < n) a[i].left = a[2 * i + 1];
            if (2 * i + 2 < n) a[i].right = a[2 * i + 2];
        }
        return n == 0 ? null : a[0];
    }

    @Test
    void symmetricTreeExamplesAndTheLevelListOracle() {
        SymmetricTree s = new SymmetricTree();
        assertTrue(s.isSymmetric(TreeBuild.fromLevelOrder(1, 2, 2, 3, 4, 4, 3)));
        assertFalse(s.isSymmetric(TreeBuild.fromLevelOrder(1, 2, 2, null, 3, null, 3)));
        assertTrue(s.isSymmetric(TreeBuild.fromLevelOrder(1)));
        Random r = new Random(101);
        for (int rep = 0; rep < 800; rep++) {
            TreeNode t = randomTree(r, 1 + r.nextInt(6), 3);
            TreeNode whole = new TreeNode(r.nextInt(5));
            whole.left = t;
            whole.right = rep % 2 == 0 ? mirrorCopy(t) : randomTree(r, 1 + r.nextInt(6), 3);
            assertEquals(RecurrenceOracle.symmetricByLevels(whole), s.isSymmetric(whole), "case " + rep);
            if (rep % 2 == 0) assertTrue(s.isSymmetric(whole));
        }
    }

    @Test
    void symmetricTreeAtTheStatedLimitOfAThousandNodes() {
        TreeNode root = new TreeNode(1);
        root.left = TreeBuild.chain(499, 7, true);
        root.right = TreeBuild.chain(499, 7, false);
        assertTrue(new SymmetricTree().isSymmetric(root));
        TreeNode bent = new TreeNode(1);
        bent.left = TreeBuild.chain(499, 7, true);
        bent.right = TreeBuild.chain(499, 7, true);
        assertFalse(new SymmetricTree().isSymmetric(bent));
    }

    @Test
    void countCompleteNodesExamplesAndTheQueueOracle() {
        assertEquals(6, new CountCompleteNodes().countNodes(TreeBuild.fromLevelOrder(1, 2, 3, 4, 5, 6)));
        assertEquals(0, new CountCompleteNodes().countNodes(null));
        assertEquals(1, new CountCompleteNodes().countNodes(TreeBuild.fromLevelOrder(1)));
        for (int n = 0; n <= 400; n++) {
            TreeNode t = complete(n);
            assertEquals(RecurrenceOracle.countByQueue(t), new CountCompleteNodes().countNodes(t), "n=" + n);
        }
    }

    @Test
    void countCompleteNodesAtTheLimitAndTheStepBound() {
        for (int n : new int[] {50_000, 32_767, 32_768, 49_999, 1, 2, 3}) {
            TreeNode t = complete(n);
            CountCompleteNodes c = new CountCompleteNodes();
            assertEquals(n, c.countNodes(t));
            int h = RecurrenceOracle.floorLog2(n) + 1;
            assertTrue(c.steps <= 2L * h * (2L * h + 1), "n=" + n + " steps=" + c.steps);
        }
        CountCompleteNodes big = new CountCompleteNodes();
        big.countNodes(complete(50_000));
        assertTrue(big.steps < 5_000);
    }

    private static String randomSpecial(Random r, int pairs) {
        StringBuilder b = new StringBuilder();
        int open = 0, used = 0;
        while (used < pairs || open > 0) {
            if (used < pairs && (open == 0 || r.nextBoolean())) {
                b.append('1');
                open++;
                used++;
            } else {
                b.append('0');
                open--;
            }
        }
        return b.toString();
    }

    @Test
    void specialBinaryExamplesTheSwapSearchAndTheLimitOfFifty() {
        SpecialBinary s = new SpecialBinary();
        assertEquals("11100100", s.makeLargestSpecial("11011000"));
        assertEquals("10", s.makeLargestSpecial("10"));
        assertEquals("1100", s.makeLargestSpecial("1100"));
        assertEquals("1010", s.makeLargestSpecial("1010"));
        Random r = new Random(761);
        for (int rep = 0; rep < 800; rep++) {
            String in = randomSpecial(r, 1 + r.nextInt(7));
            assertEquals(RecurrenceOracle.largestBySwapSearch(in), s.makeLargestSpecial(in), in);
        }
        for (int rep = 0; rep < 300; rep++) {
            String in = randomSpecial(r, 25);
            String out = s.makeLargestSpecial(in);
            assertEquals(50, out.length());
            assertTrue(out.compareTo(in) >= 0);
            assertEquals(out, s.makeLargestSpecial(out));
            int bal = 0;
            for (char c : out.toCharArray()) {
                bal += c == '1' ? 1 : -1;
                assertTrue(bal >= 0);
            }
            assertEquals(0, bal);
        }
        assertEquals("1".repeat(25) + "0".repeat(25), s.makeLargestSpecial("1".repeat(25) + "0".repeat(25)));
    }
}
