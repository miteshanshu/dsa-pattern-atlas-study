package atlas.atcount;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** LeetCode 1104. Path In Zigzag Labelled Binary Tree. */
public final class Q1104 {

    private Q1104() {
    }

    public static List<Integer> pathInZigZagTree(int label) {
        List<Integer> path = new ArrayList<>();
        int level = 31 - Integer.numberOfLeadingZeros(label);
        int at = label;
        while (at >= 1) {
            path.add(at);
            int first = 1 << level;
            int last = (1 << (level + 1)) - 1;
            at = (first + last - at) / 2;
            level--;
        }
        Collections.reverse(path);
        return path;
    }
}
