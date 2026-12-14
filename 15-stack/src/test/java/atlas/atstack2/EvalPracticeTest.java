package atlas.atstack2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class EvalPracticeTest {
    @Test
    void booleanTreeOfficialExamples() {
        assertTrue(Q2331.evaluateTree(new BoolNode(2, new BoolNode(1), new BoolNode(3, new BoolNode(0), new BoolNode(1)))));
        assertEquals(false, Q2331.evaluateTree(new BoolNode(0)));
    }

    @Test
    void booleanTreeEdges() {
        assertEquals(true, Q2331.evaluateTree(new BoolNode(1)));
        assertEquals(false, Q2331.evaluateTree(new BoolNode(3, new BoolNode(0), new BoolNode(1))));
        assertEquals(true, Q2331.evaluateTree(new BoolNode(2, new BoolNode(0), new BoolNode(1))));
        assertEquals(false, Q2331.evaluateTree(new BoolNode(2, new BoolNode(0), new BoolNode(3, new BoolNode(1), new BoolNode(0)))));
    }

    @Test
    void booleanTreeMatchesAPlainRecursion() {
        Random random = new Random(2331);
        for (int t = 0; t < 150; t++) {
            BoolNode root = tree(random, 3);
            assertEquals(plain(root), Q2331.evaluateTree(root));
        }
    }

    @Test
    void splitOfficialExamplesAreValid() {
        check("(()())", Q1111.maxDepthAfterSplit("(()())"));
        check("()(())()", Q1111.maxDepthAfterSplit("()(())()"));
    }

    @Test
    void splitEdgesAreValid() {
        check("()", Q1111.maxDepthAfterSplit("()"));
        check("((()))", Q1111.maxDepthAfterSplit("((()))"));
        check("()()()", Q1111.maxDepthAfterSplit("()()()"));
        check("(()(()))", Q1111.maxDepthAfterSplit("(()(()))"));
    }

    @Test
    void splitIsValidOnRandomStrings() {
        Random random = new Random(1111);
        for (int t = 0; t < 150; t++) {
            String seq = sequence(random, 3);
            check(seq, Q1111.maxDepthAfterSplit(seq));
        }
    }

    private static void check(String seq, int[] answer) {
        assertEquals(seq.length(), answer.length, seq);
        int depth = 0;
        int deepest = 0;
        int[] side = new int[2];
        for (int i = 0; i < seq.length(); i++) {
            int d = seq.charAt(i) == '(' ? ++depth : depth--;
            deepest = Math.max(deepest, d);
            side[answer[i]] += seq.charAt(i) == '(' ? 1 : -1;
            assertTrue(side[answer[i]] >= 0, seq + " leaves a closer first on side " + answer[i]);
        }
        assertEquals(0, side[0], seq);
        assertEquals(0, side[1], seq);
        int[] peak = new int[2];
        int[] open = new int[2];
        for (int i = 0; i < seq.length(); i++) {
            open[answer[i]] += seq.charAt(i) == '(' ? 1 : -1;
            peak[answer[i]] = Math.max(peak[answer[i]], open[answer[i]]);
        }
        assertTrue(Math.max(peak[0], peak[1]) <= (deepest + 1) / 2, seq);
    }

    private static BoolNode tree(Random random, int depth) {
        if (depth == 0 || random.nextInt(3) == 0) {
            return new BoolNode(random.nextInt(2));
        }
        return new BoolNode(2 + random.nextInt(2), tree(random, depth - 1), tree(random, depth - 1));
    }

    private static boolean plain(BoolNode node) {
        if (node.left == null) {
            return node.val == 1;
        }
        boolean left = plain(node.left);
        boolean right = plain(node.right);
        return node.val == 2 ? left || right : left && right;
    }

    private static String sequence(Random random, int depth) {
        if (depth == 0 || random.nextInt(3) == 0) {
            return "()";
        }
        int kind = random.nextInt(3);
        if (kind == 0) {
            return "(" + sequence(random, depth - 1) + ")";
        }
        return sequence(random, depth - 1) + sequence(random, depth - 1);
    }
}
