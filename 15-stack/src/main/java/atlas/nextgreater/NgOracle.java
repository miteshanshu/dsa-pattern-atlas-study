package atlas.nextgreater;

/** The reference: the same question answered by a plain pair of loops, sharing no code with either route. */
public final class NgOracle {
    private NgOracle() {
    }

    public static int[] nextGreater(int[] a) {
        int[] answers = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            answers[i] = -1;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] > a[i]) {
                    answers[i] = j;
                    break;
                }
            }
        }
        return answers;
    }

    public static int steps(int[] nums) {
        int[] a = nums.clone();
        int steps = 0;
        while (true) {
            java.util.List<Integer> kept = new java.util.ArrayList<>();
            boolean removed = false;
            for (int i = 0; i < a.length; i++) {
                if (i > 0 && a[i - 1] > a[i]) {
                    removed = true;
                    continue;
                }
                kept.add(a[i]);
            }
            if (!removed) {
                return steps;
            }
            steps++;
            a = new int[kept.size()];
            for (int i = 0; i < a.length; i++) {
                a[i] = kept.get(i);
            }
        }
    }

    public static int[] visible(int[] heights) {
        int n = heights.length;
        int[] seen = new int[n];
        for (int i = 0; i < n; i++) {
            int tallest = 0;
            for (int j = i + 1; j < n; j++) {
                if (tallest < Math.min(heights[i], heights[j])) {
                    seen[i]++;
                }
                tallest = Math.max(tallest, heights[j]);
            }
        }
        return seen;
    }
}
