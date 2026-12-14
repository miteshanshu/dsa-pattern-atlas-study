package atlas.attreeterm;

/**
 * The same vocabulary worked out without walking the node objects: a tree is written as one parent
 * index per value, and every answer comes from those indices alone.
 */
public final class TreeOracle {

    private TreeOracle() {
    }

    /** One depth per value, counted by following the parent chain up to the root. */
    public static int[] depths(int[] parent) {
        if (parent == null || parent.length == 0) {
            return new int[0];
        }
        int[] depth = new int[parent.length];
        for (int value = 0; value < parent.length; value++) {
            int steps = 0;
            int at = value;
            while (parent[at] >= 0) {
                at = parent[at];
                steps++;
                if (steps > parent.length) {
                    throw new IllegalArgumentException("the parent chain loops");
                }
            }
            depth[value] = steps;
        }
        return depth;
    }

    /** The longest depth, which is the height of the tree. */
    public static int height(int[] parent) {
        int tallest = -1;
        for (int depth : depths(parent)) {
            if (depth > tallest) {
                tallest = depth;
            }
        }
        return tallest;
    }

    /** How many values have no child at all. */
    public static int leaves(int[] parent) {
        boolean[] hasChild = new boolean[parent.length];
        for (int index : parent) {
            if (index >= 0) {
                hasChild[index] = true;
            }
        }
        int count = 0;
        for (boolean parentOfSomeone : hasChild) {
            if (!parentOfSomeone) {
                count++;
            }
        }
        return count;
    }

    /** The one value whose parent index is missing, which is the root. */
    public static int root(int[] parent) {
        for (int value = 0; value < parent.length; value++) {
            if (parent[value] < 0) {
                return value;
            }
        }
        throw new IllegalArgumentException("the tree has no root");
    }
}
