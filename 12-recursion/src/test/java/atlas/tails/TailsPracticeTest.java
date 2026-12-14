package atlas.tails;

import static org.junit.jupiter.api.Assertions.assertEquals;

import atlas.trees.TreeBuild;
import atlas.trees.TreeTraversal.TreeNode;
import java.util.Random;
import org.junit.jupiter.api.Test;

class TailsPracticeTest {
    private static TreeNode digitTree(Random r, int levels) {
        TreeNode n = new TreeNode(r.nextInt(10));
        if (levels > 1) {
            if (r.nextInt(4) != 0) n.left = digitTree(r, levels - 1);
            if (r.nextInt(4) != 0) n.right = digitTree(r, levels - 1);
        }
        return n;
    }

    @Test
    void binaryListExamplesAndTheTextOracle() {
        BinaryListValue b = new BinaryListValue();
        assertEquals(5, b.getDecimalValue(ListNode.of(1, 0, 1)));
        assertEquals(0, b.getDecimalValue(ListNode.of(0)));
        assertEquals(1, b.getDecimalValue(ListNode.of(1)));
        assertEquals((1 << 30) - 1, b.getDecimalValue(ones(30)));
        Random r = new Random(1290);
        for (int rep = 0; rep < 800; rep++) {
            int[] bits = new int[1 + r.nextInt(30)];
            for (int i = 0; i < bits.length; i++) bits[i] = r.nextInt(2);
            assertEquals(TailsOracle.decimalFromText(bits), b.getDecimalValue(ListNode.of(bits)));
        }
    }

    private static ListNode ones(int n) {
        int[] a = new int[n];
        java.util.Arrays.fill(a, 1);
        return ListNode.of(a);
    }

    @Test
    void rootLeafNumbersExamplesAndTheTextOracle() {
        RootLeafNumbers s = new RootLeafNumbers();
        assertEquals(25, s.sumNumbers(TreeBuild.fromLevelOrder(1, 2, 3)));
        assertEquals(1026, s.sumNumbers(TreeBuild.fromLevelOrder(4, 9, 0, 5, 1)));
        assertEquals(0, s.sumNumbers(TreeBuild.fromLevelOrder(0)));
        assertEquals(5, s.sumNumbers(TreeBuild.fromLevelOrder(0, 5)));
        Random r = new Random(129);
        for (int rep = 0; rep < 800; rep++) {
            TreeNode t = digitTree(r, 1 + r.nextInt(6));
            assertEquals(TailsOracle.sumRootToLeafByText(t), s.sumNumbers(t));
        }
    }

    @Test
    void rootLeafNumbersAtTheStatedDepthOfTen() {
        TreeNode chain = TreeBuild.chain(10, 1, true);
        assertEquals(1_111_111_111, new RootLeafNumbers().sumNumbers(chain));
    }

    @Test
    void countOfAtomsExamples() {
        CountOfAtoms c = new CountOfAtoms();
        assertEquals("H2O", c.countOfAtoms("H2O"));
        assertEquals("H2MgO2", c.countOfAtoms("Mg(OH)2"));
        assertEquals("K4N2O14S4", c.countOfAtoms("K4(ON(SO3)2)2"));
        assertEquals("H2He3Mg4O2", c.countOfAtoms("H2O2He3Mg4"));
        assertEquals("H10", c.countOfAtoms("(H2)5"));
        assertEquals("H", c.countOfAtoms("(H)"));
        assertEquals("H2", c.countOfAtoms("HH"));
    }

    private static final String[] NAMES = {"H", "He", "O", "Mg", "K", "Na", "Cl", "Ca", "S", "N"};

    private static String formula(Random r, int depth, int tokens) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < tokens; i++) {
            if (depth > 0 && r.nextInt(4) == 0) {
                b.append('(').append(formula(r, depth - 1, 1 + r.nextInt(3))).append(')');
            } else {
                b.append(NAMES[r.nextInt(NAMES.length)]);
            }
            int times = 1 + r.nextInt(3);
            if (times > 1) b.append(times);
        }
        return b.toString();
    }

    @Test
    void countOfAtomsRandomFormulasAndLimits() {
        CountOfAtoms c = new CountOfAtoms();
        Random r = new Random(726);
        for (int rep = 0; rep < 800; rep++) {
            String f = formula(r, 3, 1 + r.nextInt(5));
            assertEquals(TailsOracle.atomsFromRight(f), c.countOfAtoms(f), f);
        }
        assertEquals("H1000", c.countOfAtoms("H".repeat(1000)));
        assertEquals("H", c.countOfAtoms("(".repeat(499) + "H" + ")".repeat(499)));
        assertEquals("H2", c.countOfAtoms("(".repeat(300) + "H" + ")".repeat(300) + "H"));
    }
}
