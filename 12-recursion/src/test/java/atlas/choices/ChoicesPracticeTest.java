package atlas.choices;

import static org.junit.jupiter.api.Assertions.assertEquals;

import atlas.trees.TreeBuild;
import atlas.trees.TreeTraversal.TreeNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ChoicesPracticeTest {
    private static List<String> sorted(List<String> a) {
        List<String> c = new ArrayList<>(a);
        Collections.sort(c);
        return c;
    }

    private static TreeNode randomTree(Random r, int nodes) {
        if (nodes == 0) return null;
        TreeNode root = new TreeNode(r.nextInt(201) - 100);
        List<TreeNode> open = new ArrayList<>();
        open.add(root);
        for (int i = 1; i < nodes; i++) {
            TreeNode parent = open.get(r.nextInt(open.size()));
            TreeNode child = new TreeNode(r.nextInt(201) - 100);
            if (parent.left == null && (parent.right != null || r.nextBoolean())) parent.left = child;
            else if (parent.right == null) parent.right = child;
            else {
                open.remove(parent);
                i--;
                continue;
            }
            open.add(child);
            if (parent.left != null && parent.right != null) open.remove(parent);
        }
        return root;
    }

    @Test
    void binaryTreePathsExamplesAndTheStackOracle() {
        BinaryTreePaths p = new BinaryTreePaths();
        assertEquals(List.of("1->2->5", "1->3"), p.binaryTreePaths(TreeBuild.fromLevelOrder(1, 2, 3, null, 5)));
        assertEquals(List.of("1"), p.binaryTreePaths(TreeBuild.fromLevelOrder(1)));
        assertEquals(List.of("-5->-100"), p.binaryTreePaths(TreeBuild.fromLevelOrder(-5, -100)));
        Random r = new Random(257);
        for (int rep = 0; rep < 800; rep++) {
            TreeNode t = randomTree(r, 1 + r.nextInt(100));
            assertEquals(ChoicesOracle.pathsByStack(t), p.binaryTreePaths(t));
        }
    }

    @Test
    void binaryTreePathsOfAChainOfOneHundredNodes() {
        TreeNode chain = TreeBuild.chain(100, 7, true);
        List<String> got = new BinaryTreePaths().binaryTreePaths(chain);
        assertEquals(1, got.size());
        assertEquals(100 + 99 * 2, got.get(0).length());
    }

    @Test
    void letterCombinationsExamplesAndTheQueueOracle() {
        LetterCombinations l = new LetterCombinations();
        assertEquals(List.of("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"), l.letterCombinations("23"));
        assertEquals(List.of("a", "b", "c"), l.letterCombinations("2"));
        assertEquals(List.of(), l.letterCombinations(""));
        assertEquals(16, l.letterCombinations("79").size());
        Random r = new Random(17);
        for (int rep = 0; rep < 800; rep++) {
            int n = 1 + r.nextInt(4);
            StringBuilder d = new StringBuilder();
            for (int i = 0; i < n; i++) d.append((char) ('2' + r.nextInt(8)));
            assertEquals(ChoicesOracle.lettersByQueue(d.toString()), l.letterCombinations(d.toString()), d.toString());
        }
        assertEquals(256, l.letterCombinations("7777").size());
    }

    @Test
    void expressionOperatorsExamplesAndTheBruteForce() {
        ExpressionAddOperators e = new ExpressionAddOperators();
        assertEquals(List.of("1*2*3", "1+2+3"), sorted(e.addOperators("123", 6)));
        assertEquals(List.of("2*3+2", "2+3*2"), sorted(e.addOperators("232", 8)));
        assertEquals(List.of(), e.addOperators("3456237490", 9191));
        assertEquals(List.of("1*0+5", "10-5"), sorted(e.addOperators("105", 5)));
        assertEquals(List.of("0*0", "0+0", "0-0"), sorted(e.addOperators("00", 0)));
        assertEquals(List.of("2147483647"), e.addOperators("2147483647", 2147483647));
        Random r = new Random(282);
        for (int rep = 0; rep < 400; rep++) {
            int n = 1 + r.nextInt(7);
            StringBuilder d = new StringBuilder();
            for (int i = 0; i < n; i++) d.append((char) ('0' + r.nextInt(r.nextInt(3) == 0 ? 10 : 4)));
            int target = r.nextInt(61) - 20;
            assertEquals(ChoicesOracle.expressionsByBruteForce(d.toString(), target), sorted(e.addOperators(d.toString(), target)), d + " " + target);
        }
    }

    @Test
    void expressionOperatorsOfTheLongestStrings() {
        ExpressionAddOperators e = new ExpressionAddOperators();
        for (String num : new String[] {"9999999999", "1234567890", "0000000000", "2147483647"}) {
            for (int target : new int[] {0, 1, 100, -2147483648, 2147483647}) {
                assertEquals(ChoicesOracle.expressionsByBruteForce(num, target), sorted(e.addOperators(num, target)), num + " " + target);
            }
        }
    }
}
