package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The official examples of both problems and the two answers against independent readings. */
class LcaPracticeTest {

    private static BstNode small() {
        return BstNode.fromQueue(new Integer[] {6, 2, 8, 0, 4, 7, 9, null, null, 3, 5});
    }

    private static BstNode general() {
        return BstNode.fromQueue(new Integer[] {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4});
    }

    @Test
    void q235OfficialExamples() {
        assertEquals(6, Q235.lowestCommonAncestor(small(), 2, 8).value);
        assertEquals(2, Q235.lowestCommonAncestor(small(), 2, 4).value);
        assertEquals(2, Q235.lowestCommonAncestor(BstNode.fromQueue(new Integer[] {2, 1}), 2, 1).value);
    }

    @Test
    void q236OfficialExamples() {
        assertEquals(3, Q236.lowestCommonAncestor(general(), 5, 1).value);
        assertEquals(5, Q236.lowestCommonAncestor(general(), 5, 4).value);
        assertEquals(1, Q236.lowestCommonAncestor(BstNode.fromQueue(new Integer[] {1, 2}), 1, 2).value);
    }

    @Test
    void q235AgreesWithThePathsRoute() {
        Random random = new Random(1916);
        BstLca lca = new BstLca();
        for (int round = 0; round < 200; round++) {
            BstNode root = BstEngine.of(randomStream(random)).root();
            List<Integer> values = inOrder(root, new ArrayList<>());
            int p = values.get(random.nextInt(values.size()));
            int q = values.get(random.nextInt(values.size()));
            lca.reset();
            assertEquals(lca.lca(root, p, q), Q235.lowestCommonAncestor(root, p, q).value);
        }
    }

    @Test
    void q236AgreesWithABruteForce() {
        Random random = new Random(1917);
        for (int round = 0; round < 200; round++) {
            List<Integer> values = new ArrayList<>();
            int size = 2 + random.nextInt(30);
            for (int i = 0; i < size; i++) {
                values.add(1 + random.nextInt(900));
            }
            Collections.shuffle(values, random);
            List<Integer> distinct = new ArrayList<>();
            for (int value : values) {
                if (!distinct.contains(value)) {
                    distinct.add(value);
                }
            }
            if (distinct.size() < 2) {
                continue;
            }
            BstNode root = build(distinct, 0, distinct.size(), random);
            int p = distinct.get(random.nextInt(distinct.size()));
            int q = distinct.get(random.nextInt(distinct.size()));
            List<Integer> pathP = new ArrayList<>();
            List<Integer> pathQ = new ArrayList<>();
            find(root, p, pathP);
            find(root, q, pathQ);
            int deepest = 0;
            while (deepest < pathP.size() && deepest < pathQ.size()
                    && pathP.get(deepest).equals(pathQ.get(deepest))) {
                deepest++;
            }
            assertEquals(pathP.get(deepest - 1), Q236.lowestCommonAncestor(root, p, q).value);
        }
    }

    @Test
    void q236OnAChain() {
        BstNode root = BstEngine.of(1, 2, 3, 4, 5, 6, 7).root();
        assertEquals(1, Q236.lowestCommonAncestor(root, 1, 7).value);
        assertEquals(4, Q236.lowestCommonAncestor(root, 4, 6).value);
        assertEquals(7, Q236.lowestCommonAncestor(root, 7, 7).value);
    }

    @Test
    void q235WhenOneValueIsTheRoot() {
        BstNode root = small();
        assertSame(root, Q235.lowestCommonAncestor(root, 6, 9));
        assertSame(root, Q235.lowestCommonAncestor(root, 0, 6));
        assertEquals(4, Q235.lowestCommonAncestor(root, 3, 5).value);
    }

    @Test
    void q236ReportsTheOneValueItFinds() {
        BstNode root = general();
        assertEquals(5, Q236.lowestCommonAncestor(root, 5, 42).value);
        assertNull(Q236.lowestCommonAncestor(root, 42, 43));
        assertEquals(2, Q236.lowestCommonAncestor(root, 7, 4).value);
    }

    private static BstNode build(List<Integer> values, int lo, int hi, Random random) {
        if (lo >= hi) {
            return null;
        }
        int mid = lo + random.nextInt(hi - lo);
        BstNode node = new BstNode(values.get(mid));
        node.left = build(values, lo, mid, random);
        node.right = build(values, mid + 1, hi, random);
        return node;
    }

    private static boolean find(BstNode node, int value, List<Integer> path) {
        if (node == null) {
            return false;
        }
        path.add(node.value);
        if (node.value == value) {
            return true;
        }
        if (find(node.left, value, path) || find(node.right, value, path)) {
            return true;
        }
        path.remove(path.size() - 1);
        return false;
    }

    private static List<Integer> inOrder(BstNode node, List<Integer> out) {
        if (node == null) {
            return out;
        }
        inOrder(node.left, out);
        out.add(node.value);
        inOrder(node.right, out);
        return out;
    }

    private static int[] randomStream(Random random) {
        int size = 1 + random.nextInt(40);
        int[] values = new int[size];
        for (int i = 0; i < size; i++) {
            values[i] = 1 + random.nextInt(500);
        }
        return values;
    }
}
