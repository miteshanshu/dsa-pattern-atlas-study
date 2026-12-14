package atlas.atvrt;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** A level walk that carries each node's column, so the tree can be read column by column. */
public final class Columns {

    private int visits;
    private int levels;
    private int lowest;
    private int highest;

    public int visits() {
        return visits;
    }

    public int levels() {
        return levels;
    }

    public int lowest() {
        return lowest;
    }

    public int highest() {
        return highest;
    }

    /** The values read from the leftmost column to the rightmost, top to bottom inside a column. */
    public List<List<Integer>> vertical(VrtNode root) {
        reset();
        List<List<Integer>> found = new ArrayList<>();
        if (root == null) {
            return found;
        }
        Map<Integer, List<Integer>> byColumn = new TreeMap<>();
        Deque<VrtNode> nodes = new ArrayDeque<>();
        Deque<Integer> columns = new ArrayDeque<>();
        Deque<Integer> depth = new ArrayDeque<>();
        nodes.add(root);
        columns.add(0);
        depth.add(0);
        lowest = 0;
        highest = 0;
        while (!nodes.isEmpty()) {
            int size = nodes.size();
            levels++;
            for (int at = 0; at < size; at++) {
                VrtNode node = nodes.poll();
                int column = columns.poll();
                int row = depth.poll();
                visits++;
                lowest = Math.min(lowest, column);
                highest = Math.max(highest, column);
                byColumn.computeIfAbsent(column, key -> new ArrayList<>()).add(node.value);
                if (node.left != null) {
                    nodes.add(node.left);
                    columns.add(column - 1);
                    depth.add(row + 1);
                }
                if (node.right != null) {
                    nodes.add(node.right);
                    columns.add(column + 1);
                    depth.add(row + 1);
                }
            }
        }
        found.addAll(byColumn.values());
        return found;
    }

    private void reset() {
        visits = 0;
        levels = 0;
        lowest = 0;
        highest = 0;
    }
}
