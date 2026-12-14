package atlas.clone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ClonePracticeTest {
    private static ListNode chain(int... values) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new ListNode(values[i], head);
        }
        return head;
    }

    private static String text(ListNode head) {
        StringBuilder out = new StringBuilder();
        for (ListNode walk = head; walk != null; walk = walk.next) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(walk.value);
        }
        return out.length() == 0 ? "empty" : out.toString();
    }

    private static TreeNode tree(Random random, int depth) {
        if (depth == 0 || random.nextInt(5) == 0) {
            return null;
        }
        return new TreeNode(random.nextInt(4), tree(random, depth - 1), tree(random, depth - 1));
    }

    private static boolean bruteForce(ListNode head, TreeNode root) {
        if (root == null) {
            return false;
        }
        return down(head, root) || bruteForce(head, root.left) || bruteForce(head, root.right);
    }

    private static boolean down(ListNode chain, TreeNode node) {
        if (chain == null) {
            return true;
        }
        if (node == null || node.value != chain.value) {
            return false;
        }
        return down(chain.next, node.left) || down(chain.next, node.right);
    }

    @Test
    void removeElementsFirstOfficialExample() {
        assertEquals("1 2 3 4 5", text(new RemoveElements203().removeElements(chain(1, 2, 6, 3, 4, 5, 6), 6)));
    }

    @Test
    void removeElementsEmptyChain() {
        assertNull(new RemoveElements203().removeElements(null, 1));
    }

    @Test
    void removeElementsEveryNode() {
        assertNull(new RemoveElements203().removeElements(chain(7, 7, 7, 7, 7, 7, 7), 7));
    }

    @Test
    void removeElementsAgreesWithAFilter() {
        Random random = new Random(203);
        for (int i = 0; i < 200; i++) {
            int length = random.nextInt(9);
            int[] values = new int[length];
            List<Integer> kept = new ArrayList<>();
            int drop = random.nextInt(4);
            for (int j = 0; j < length; j++) {
                values[j] = random.nextInt(4);
                if (values[j] != drop) {
                    kept.add(values[j]);
                }
            }
            ListNode head = chain(values);
            ListNode after = new RemoveElements203().removeElements(head, drop);
            assertEquals(kept.toString(), numbers(after), "case " + i);
        }
    }

    private static String numbers(ListNode head) {
        List<Integer> out = new ArrayList<>();
        for (ListNode walk = head; walk != null; walk = walk.next) {
            out.add(walk.value);
        }
        return out.toString();
    }

    @Test
    void listInTreeFirstOfficialExample() {
        TreeNode root = new TreeNode(1,
                new TreeNode(4, null, new TreeNode(2, new TreeNode(1), null)),
                new TreeNode(4, new TreeNode(2, new TreeNode(6), new TreeNode(8, new TreeNode(1), new TreeNode(3))), null));
        assertTrue(new ListInTree1367().isSubPath(chain(4, 2, 8), root));
    }

    @Test
    void listInTreeSecondOfficialExample() {
        TreeNode root = new TreeNode(1,
                new TreeNode(4, null, new TreeNode(2, new TreeNode(1), null)),
                new TreeNode(4, new TreeNode(2, new TreeNode(6), new TreeNode(8, new TreeNode(1), new TreeNode(3))), null));
        assertTrue(new ListInTree1367().isSubPath(chain(1, 4, 2, 6), root));
    }

    @Test
    void listInTreeThirdOfficialExample() {
        TreeNode root = new TreeNode(1,
                new TreeNode(4, null, new TreeNode(2, new TreeNode(1), null)),
                new TreeNode(4, new TreeNode(2, new TreeNode(6), new TreeNode(8, new TreeNode(1), new TreeNode(3))), null));
        assertFalse(new ListInTree1367().isSubPath(chain(1, 4, 2, 6, 8), root));
    }

    @Test
    void listInTreeAgreesWithABruteForceWalk() {
        Random random = new Random(1367);
        for (int i = 0; i < 200; i++) {
            TreeNode root = tree(random, 4);
            int length = 1 + random.nextInt(3);
            int[] values = new int[length];
            for (int j = 0; j < length; j++) {
                values[j] = random.nextInt(4);
            }
            ListNode head = chain(values);
            assertEquals(bruteForce(head, root), new ListInTree1367().isSubPath(head, root), "case " + i);
        }
    }
}
