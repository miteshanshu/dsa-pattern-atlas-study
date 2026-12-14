package atlas.attop;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** LeetCode 863, All Nodes Distance K in Binary Tree: a walk out from the target in every direction. */
public final class Q863 {

    private Q863() {
    }

    public static List<Integer> distanceK(TopNode root, int target, int k) {
        List<Integer> found = new ArrayList<>();
        if (root == null) {
            return found;
        }
        Map<Integer, Integer> parent = new HashMap<>();
        TopNode start = link(root, -1, parent, target);
        if (start == null) {
            return found;
        }
        Set<Integer> seen = new HashSet<>();
        Deque<TopNode> queue = new ArrayDeque<>();
        Deque<Integer> steps = new ArrayDeque<>();
        queue.add(start);
        steps.add(0);
        seen.add(start.value);
        while (!queue.isEmpty()) {
            TopNode node = queue.poll();
            int step = steps.poll();
            if (step == k) {
                found.add(node.value);
                continue;
            }
            for (TopNode next : new TopNode[] {node.left, node.right}) {
                if (next != null && seen.add(next.value)) {
                    queue.add(next);
                    steps.add(step + 1);
                }
            }
            Integer above = parent.get(node.value);
            if (above != null && above != -1 && seen.add(above)) {
                queue.add(find(root, above));
                steps.add(step + 1);
            }
        }
        return found;
    }

    private static TopNode link(TopNode node, int above, Map<Integer, Integer> parent, int target) {
        if (node == null) {
            return null;
        }
        parent.put(node.value, above);
        TopNode found = node.value == target ? node : null;
        TopNode left = link(node.left, node.value, parent, target);
        TopNode right = link(node.right, node.value, parent, target);
        if (found != null) {
            return found;
        }
        return left != null ? left : right;
    }

    private static TopNode find(TopNode node, int value) {
        if (node == null) {
            return null;
        }
        if (node.value == value) {
            return node;
        }
        TopNode left = find(node.left, value);
        return left != null ? left : find(node.right, value);
    }
}
