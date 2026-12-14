package atlas.atcollide;

/** 1598: follow the folder log and report the depth it ends at. */
public final class Q1598 {
    private Q1598() {
    }

    public static int minOperations(String[] logs) {
        int depth = 0;
        for (String log : logs) {
            if (log.equals("../")) {
                if (depth > 0) {
                    depth--;
                }
            } else if (!log.equals("./")) {
                depth++;
            }
        }
        return depth;
    }
}
