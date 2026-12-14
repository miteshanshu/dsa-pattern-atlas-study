package atlas.atmorris;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 501. Find Mode in Binary Search Tree. */
public final class Q501 {

    private Q501() {
    }

    public static int[] findMode(MorNode root) {
        List<Integer> modes = new ArrayList<>();
        MorNode current = root;
        MorNode previous = null;
        int run = 0;
        int best = 0;
        while (current != null) {
            if (current.left == null) {
                if (previous != null && previous.value == current.value) {
                    run++;
                } else {
                    run = 1;
                }
                if (run > best) {
                    best = run;
                    modes.clear();
                }
                if (run == best) {
                    modes.add(current.value);
                }
                previous = current;
                current = current.right;
            } else {
                MorNode last = current.left;
                while (last.right != null && last.right != current) {
                    last = last.right;
                }
                if (last.right == null) {
                    last.right = current;
                    current = current.left;
                } else {
                    last.right = null;
                    if (previous != null && previous.value == current.value) {
                        run++;
                    } else {
                        run = 1;
                    }
                    if (run > best) {
                        best = run;
                        modes.clear();
                    }
                    if (run == best) {
                        modes.add(current.value);
                    }
                    previous = current;
                    current = current.right;
                }
            }
        }
        int[] out = new int[modes.size()];
        for (int at = 0; at < out.length; at++) {
            out[at] = modes.get(at);
        }
        return out;
    }
}
