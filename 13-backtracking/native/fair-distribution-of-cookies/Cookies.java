import java.util.Arrays;

/** Standalone native for problem 2305: largest bag first, skipping a child whose load equals the previous child's load. */
public final class Cookies {
    private Cookies() { }

    public static int distributeCookies(int[] cookies, int k) {
        if (cookies == null || k < 1 || k > cookies.length) {
            throw new IllegalArgumentException("cookies are required and k must be between 1 and the number of bags");
        }
        int[] bags = cookies.clone();
        Arrays.sort(bags);
        for (int i = 0, j = bags.length - 1; i < j; i++, j--) {
            int swap = bags[i];
            bags[i] = bags[j];
            bags[j] = swap;
        }
        return walk(bags, 0, new int[k], Integer.MAX_VALUE);
    }

    private static int walk(int[] bags, int index, int[] loads, int best) {
        if (index == bags.length) {
            int worst = 0;
            for (int load : loads) {
                worst = Math.max(worst, load);
            }
            return Math.min(best, worst);
        }
        for (int child = 0; child < loads.length; child++) {
            if (child > 0 && loads[child] == loads[child - 1]) {
                continue;
            }
            if (loads[child] + bags[index] >= best) {
                continue;
            }
            loads[child] += bags[index];
            best = walk(bags, index + 1, loads, best);
            loads[child] -= bags[index];
            if (loads[child] == 0) {
                break;
            }
        }
        return best;
    }
}
