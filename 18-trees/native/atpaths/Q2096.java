package atlas.atpaths;

/** LeetCode 2096, Step-By-Step Directions From a Binary Tree Node to Another. */
public final class Q2096 {

    private Q2096() {
    }

    public static String getDirections(PathsNode root, int startValue, int destValue) {
        String fromRootToStart = route(root, startValue, new StringBuilder());
        String fromRootToDest = route(root, destValue, new StringBuilder());
        int shared = 0;
        while (shared < fromRootToStart.length() && shared < fromRootToDest.length()
                && fromRootToStart.charAt(shared) == fromRootToDest.charAt(shared)) {
            shared++;
        }
        StringBuilder answer = new StringBuilder();
        for (int step = shared; step < fromRootToStart.length(); step++) {
            answer.append('U');
        }
        answer.append(fromRootToDest, shared, fromRootToDest.length());
        return answer.toString();
    }

    private static String route(PathsNode node, int value, StringBuilder steps) {
        if (node == null) {
            return null;
        }
        if (node.value == value) {
            return steps.toString();
        }
        if (node.left != null) {
            steps.append('L');
            String found = route(node.left, value, steps);
            if (found != null) {
                return found;
            }
            steps.setLength(steps.length() - 1);
        }
        if (node.right != null) {
            steps.append('R');
            String found = route(node.right, value, steps);
            if (found != null) {
                return found;
            }
            steps.setLength(steps.length() - 1);
        }
        return null;
    }
}
