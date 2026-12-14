package atlas.dandc;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import atlas.trees.TreeBuild;
import atlas.trees.TreeTraversal.TreeNode;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

class DandcPracticeTest {
    private static TreeNode randomTree(Random r, int levels) {
        TreeNode n = new TreeNode(r.nextInt(21) - 10);
        if (levels > 1) {
            if (r.nextInt(3) != 0) n.left = randomTree(r, levels - 1);
            if (r.nextInt(3) != 0) n.right = randomTree(r, levels - 1);
        }
        return n;
    }

    @Test
    void mergeTreesExamplesAndThePathOracle() {
        MergeTrees m = new MergeTrees();
        assertEquals(java.util.Arrays.asList(3, 4, 5, 5, 4, null, 7), TreeBuild.toLevelOrder(m.mergeTrees(
            TreeBuild.fromLevelOrder(1, 3, 2, 5), TreeBuild.fromLevelOrder(2, 1, 3, null, 4, null, 7))));
        assertEquals(List.of(2, 2), TreeBuild.toLevelOrder(m.mergeTrees(TreeBuild.fromLevelOrder(1), TreeBuild.fromLevelOrder(1, 2))));
        assertNull(m.mergeTrees(null, null));
        Random r = new Random(617);
        for (int rep = 0; rep < 800; rep++) {
            TreeNode a = r.nextInt(8) == 0 ? null : randomTree(r, 1 + r.nextInt(5));
            TreeNode b = r.nextInt(8) == 0 ? null : randomTree(r, 1 + r.nextInt(5));
            var expected = DandcOracle.expectedMerge(a, b);
            assertEquals(expected, DandcOracle.byPath(m.mergeTrees(a, b)), "case " + rep);
        }
    }

    @Test
    void mergeTreesAtTheLimitOfTwoThousandNodes() {
        TreeNode a = TreeBuild.chain(2000, 5, true), b = TreeBuild.chain(2000, -5, true);
        TreeNode m = new MergeTrees().mergeTrees(a, b);
        int count = 0;
        for (TreeNode x = m; x != null; x = x.left) {
            assertEquals(0, x.val);
            count++;
        }
        assertEquals(2000, count);
        TreeNode right = new MergeTrees().mergeTrees(TreeBuild.chain(2000, 1, true), TreeBuild.chain(2000, 2, false));
        assertEquals(3, right.val);
        assertEquals(1, right.left.val);
        assertEquals(2, right.right.val);
    }

    @Test
    void differentWaysExamplesAndTheOrdersOracle() {
        DifferentWays d = new DifferentWays();
        List<Integer> one = d.diffWaysToCompute("2-1-1");
        Collections.sort(one);
        assertEquals(List.of(0, 2), one);
        List<Integer> two = d.diffWaysToCompute("2*3-4*5");
        Collections.sort(two);
        assertEquals(List.of(-34, -14, -10, -10, 10), two);
        assertEquals(List.of(7), d.diffWaysToCompute("7"));
        Random r = new Random(241);
        for (int rep = 0; rep < 800; rep++) {
            int ops = r.nextInt(7);
            StringBuilder b = new StringBuilder().append(r.nextInt(100));
            for (int i = 0; i < ops; i++) b.append("+-*".charAt(r.nextInt(3))).append(r.nextInt(100));
            List<Integer> got = d.diffWaysToCompute(b.toString());
            assertEquals(DandcOracle.catalan(ops), got.size(), b.toString());
            assertEquals(DandcOracle.valuesByOrders(b.toString()), new HashSet<>(got), b.toString());
        }
    }

    @Test
    void differentWaysAtTheLimitOfTwentyCharacters() {
        DifferentWays d = new DifferentWays();
        List<Integer> all = d.diffWaysToCompute("1+1+1+1+1+1+1+1+1+1");
        assertEquals(DandcOracle.catalan(9), all.size());
        assertEquals(Set.of(10), new HashSet<>(all));
        List<Integer> mixed = d.diffWaysToCompute("2*2*2*2*2*2*2*2*2*2");
        assertEquals(4862, mixed.size());
        assertEquals(Set.of(1024), new HashSet<>(mixed));
        List<Integer> sub = d.diffWaysToCompute("9-8-7-6-5-4-3-2-1-0");
        assertEquals(4862, sub.size());
        assertEquals(DandcOracle.valuesByOrders("9-8-7-6-5-4-3-2-1"), new HashSet<>(d.diffWaysToCompute("9-8-7-6-5-4-3-2-1")));
    }

    @Test
    void createMaximumNumberExamplesAndTheSubsetOracle() {
        CreateMaximumNumber c = new CreateMaximumNumber();
        assertArrayEquals(new int[] {9, 8, 6, 5, 3}, c.maxNumber(new int[] {3, 4, 6, 5}, new int[] {9, 1, 2, 5, 8, 3}, 5));
        assertArrayEquals(new int[] {6, 7, 6, 0, 4}, c.maxNumber(new int[] {6, 7}, new int[] {6, 0, 4}, 5));
        assertArrayEquals(new int[] {9, 8, 9}, c.maxNumber(new int[] {3, 9}, new int[] {8, 9}, 3));
        Random r = new Random(321);
        for (int rep = 0; rep < 800; rep++) {
            int m = 1 + r.nextInt(5), n = 1 + r.nextInt(5);
            int[] a = new int[m], b = new int[n];
            int digits = 1 + r.nextInt(10);
            for (int i = 0; i < m; i++) a[i] = r.nextInt(digits);
            for (int i = 0; i < n; i++) b[i] = r.nextInt(digits);
            int k = 1 + r.nextInt(m + n);
            assertArrayEquals(DandcOracle.bestBySubsets(a, b, k), c.maxNumber(a, b, k), "case " + rep);
        }
    }

    @Test
    void createMaximumNumberAtTheLimitsAndAgainstTheSearch() {
        CreateMaximumNumber c = new CreateMaximumNumber();
        int[] nines = new int[500], eights = new int[500];
        java.util.Arrays.fill(nines, 9);
        java.util.Arrays.fill(eights, 8);
        int[] want = new int[1000];
        for (int i = 0; i < 1000; i++) want[i] = i < 500 ? 9 : 8;
        assertArrayEquals(want, c.maxNumber(eights, nines, 1000));
        int[] want600 = new int[600];
        for (int i = 0; i < 600; i++) want600[i] = i < 500 ? 9 : 8;
        assertArrayEquals(want600, c.maxNumber(nines, eights, 600));
        Random r = new Random(3210);
        for (int rep = 0; rep < 200; rep++) {
            int m = 1 + r.nextInt(60), n = 1 + r.nextInt(60);
            int[] a = new int[m], b = new int[n];
            int digits = 2 + r.nextInt(9);
            for (int i = 0; i < m; i++) a[i] = r.nextInt(digits);
            for (int i = 0; i < n; i++) b[i] = r.nextInt(digits);
            int k = 1 + r.nextInt(m + n);
            int[] got = c.maxNumber(a, b, k);
            assertArrayEquals(DandcOracle.bestBySearch(a, b, k), got, "case " + rep);
            assertArrayEquals(got, c.maxNumber(b, a, k));
        }
        int[] a = new int[500], b = new int[500];
        for (int i = 0; i < 500; i++) {
            a[i] = r.nextInt(10);
            b[i] = r.nextInt(10);
        }
        int[] big = c.maxNumber(a, b, 1000);
        assertEquals(1000, big.length);
        assertArrayEquals(big, c.maxNumber(b, a, 1000));
    }
}
