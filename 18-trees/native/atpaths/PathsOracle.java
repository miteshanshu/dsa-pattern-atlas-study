package atlas.atpaths;

import java.util.ArrayList;
import java.util.List;

/** The same answers read from the array form, so none comes from a walk over references. */
public final class PathsOracle {

    private PathsOracle() {
    }

    /** Every root to leaf path in the slots, in left to right order. */
    public static List<List<Integer>> allPaths(Integer[] slots) {
        List<List<Integer>> found = new ArrayList<>();
        if (slots.length == 0 || slots[0] == null) {
            return found;
        }
        gather(slots, 0, new ArrayList<>(), found);
        return found;
    }

    private static void gather(Integer[] slots, int index, List<Integer> path, List<List<Integer>> found) {
        if (index >= slots.length || slots[index] == null) {
            return;
        }
        path.add(slots[index]);
        int left = 2 * index + 1;
        int right = 2 * index + 2;
        boolean leaf = (left >= slots.length || slots[left] == null) && (right >= slots.length || slots[right] == null);
        if (leaf) {
            found.add(new ArrayList<>(path));
        } else {
            gather(slots, left, path, found);
            gather(slots, right, path, found);
        }
        path.remove(path.size() - 1);
    }

    /** The directions from the root to the slot holding the value, found by walking up. */
    public static String pathTo(Integer[] slots, int value) {
        int at = -1;
        for (int index = 0; index < slots.length; index++) {
            if (slots[index] != null && slots[index] == value) {
                at = index;
                break;
            }
        }
        if (at <= 0) {
            return "";
        }
        StringBuilder steps = new StringBuilder();
        while (at > 0) {
            int parent = (at - 1) / 2;
            steps.append(at == 2 * parent + 1 ? 'L' : 'R');
            at = parent;
        }
        return steps.reverse().toString();
    }

    /** The array form written back as references. */
    public static PathsNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        PathsNode[] built = new PathsNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            PathsNode node = new PathsNode(slots[index]);
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < slots.length) {
                node.left = built[left];
            }
            if (right < slots.length) {
                node.right = built[right];
            }
            built[index] = node;
        }
        return built[0];
    }
}
