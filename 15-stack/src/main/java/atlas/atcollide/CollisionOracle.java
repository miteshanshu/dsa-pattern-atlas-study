package atlas.atcollide;

import java.util.ArrayList;
import java.util.List;

/** The reference the collision row is checked against, written as a plain list walk. */
public final class CollisionOracle {
    private CollisionOracle() {
    }

    public static int[] finalState(int[] asteroids) {
        List<Integer> list = new ArrayList<>();
        for (int a : asteroids) {
            list.add(a);
        }
        int i = 0;
        while (i + 1 < list.size()) {
            int left = list.get(i);
            int right = list.get(i + 1);
            if (left > 0 && right < 0) {
                if (left + right > 0) {
                    list.remove(i + 1);
                } else if (left + right < 0) {
                    list.remove(i);
                    i = Math.max(0, i - 1);
                } else {
                    list.remove(i + 1);
                    list.remove(i);
                    i = Math.max(0, i - 1);
                }
            } else {
                i++;
            }
        }
        int[] out = new int[list.size()];
        for (int j = 0; j < out.length; j++) {
            out[j] = list.get(j);
        }
        return out;
    }

    public static String removeDuplicates(String s, int k) {
        String cur = s;
        while (true) {
            int run = 1;
            boolean cut = false;
            for (int i = 1; i < cur.length(); i++) {
                if (cur.charAt(i) == cur.charAt(i - 1)) {
                    run++;
                } else {
                    run = 1;
                }
                if (run == k) {
                    cur = cur.substring(0, i - k + 1) + cur.substring(i + 1);
                    cut = true;
                    break;
                }
            }
            if (!cut) {
                return cur;
            }
        }
    }

    public static int minOperations(String[] logs) {
        List<String> path = new ArrayList<>();
        for (String log : logs) {
            if (log.equals("../")) {
                if (!path.isEmpty()) {
                    path.remove(path.size() - 1);
                }
            } else if (!log.equals("./")) {
                path.add(log);
            }
        }
        return path.size();
    }
}
