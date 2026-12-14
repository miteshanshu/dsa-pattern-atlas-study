package atlas.atdecode;

/** 388: the longest absolute path of a file in the printed directory tree. */
public final class Q388 {
    private Q388() {
    }

    public static int lengthLongestPath(String input) {
        String[] lines = input.split("\n", -1);
        int[] path = new int[lines.length + 1];
        int best = 0;
        for (String line : lines) {
            int depth = 0;
            while (depth < line.length() && line.charAt(depth) == '\t') {
                depth++;
            }
            String name = line.substring(depth);
            path[depth + 1] = path[depth] + name.length() + (depth > 0 ? 1 : 0);
            if (name.indexOf('.') >= 0) {
                best = Math.max(best, path[depth + 1]);
            }
        }
        return best;
    }
}
