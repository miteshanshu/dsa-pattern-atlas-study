package atlas.atbst;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/**
 * The predecessor of a value, found by the left subtree or by the ancestors, and the same answer
 * found by a walk from the top of the order.
 *
 * <p>The predecessor is the previous value of the order: the rightmost value of the left subtree
 * when the node has one, and otherwise the last ancestor the descent went right from. The descent
 * therefore records the ancestors it passes on the right and answers both cases in one pass. The
 * same answer can be found by walking the order downwards and stopping at the first value below
 * the target, which costs more and needs no record.</p>
 */
public final class BstPredecessor {

    private int steps;
    private final List<Integer> path = new ArrayList<>();

    /** The previous value of the order, or null when the value is absent or is the smallest. */
    public Integer predecessor(BstNode root, int value) {
        BstNode node = root;
        BstNode ancestor = null;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (value > node.value) {
                ancestor = node;
                node = node.right;
            } else if (value < node.value) {
                node = node.left;
            } else {
                if (node.left != null) {
                    return rightmost(node.left);
                }
                return ancestor == null ? null : ancestor.value;
            }
        }
        return null;
    }

    /** The same answer as a recursion, which carries the record down the calls. */
    public Integer predecessorRecursive(BstNode node, int value, Integer best) {
        if (node == null) {
            return best;
        }
        steps++;
        path.add(node.value);
        if (value > node.value) {
            return predecessorRecursive(node.right, value, node.value);
        }
        if (value < node.value) {
            return predecessorRecursive(node.left, value, best);
        }
        if (node.left != null) {
            return rightmost(node.left);
        }
        return best;
    }

    /** The same answer by walking the order downwards and stopping at the first value below it. */
    public Integer predecessorByWalk(BstNode root, int value) {
        ArrayDeque<BstNode> stack = new ArrayDeque<>();
        BstNode node = root;
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                stack.push(node);
                node = node.right;
            }
            node = stack.pop();
            steps++;
            path.add(node.value);
            if (node.value < value) {
                return node.value;
            }
            node = node.left;
        }
        return null;
    }

    private int rightmost(BstNode node) {
        while (node.right != null) {
            steps++;
            path.add(node.right.value);
            node = node.right;
        }
        return node.value;
    }

    /** The two routes to one answer, with what each of them costs. */
    public String routes(BstNode root, int value) {
        reset();
        Integer byDescent = predecessor(root, value);
        int descentSteps = steps;
        reset();
        Integer byWalk = predecessorByWalk(root, value);
        return "descent " + (byDescent == null ? "none" : byDescent) + " in " + descentSteps
                + " steps, walk " + (byWalk == null ? "none" : byWalk) + " in " + steps + " visits";
    }

    /** The values the search compared, from the root down. */
    public int[] visited() {
        return path.stream().mapToInt(Integer::intValue).toArray();
    }

    public int steps() {
        return steps;
    }

    public void reset() {
        steps = 0;
        path.clear();
    }
}
