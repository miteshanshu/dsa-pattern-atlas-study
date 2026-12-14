package atlas.greedy;

import java.util.Arrays;

/**
 * Gives out as many cookies as possible, by sorting both rows and spending the smallest cookie that fits.
 *
 * <p>A child takes one cookie and is content when the cookie is at least as big as the child's greed. Sorting
 * both rows turns the question into a walk: the smallest unfed child and the smallest unused cookie are the
 * only pair worth looking at, because a cookie too small for the smallest child is too small for every child,
 * and a cookie that fits the smallest child is best spent on it rather than on a greedier one.</p>
 *
 * <p>The walk moves one pointer or the other and never backtracks. When the current cookie fits the current
 * child both advance and the child is content; when it does not, only the cookie advances, because no larger
 * child can be satisfied by a smaller cookie. The count of content children is the answer, and the number of
 * pointer moves is the work.</p>
 */
public final class AssignCookies {

    private AssignCookies() {
    }

    /** The content children, the cookies spent and the pointer moves the walk made. */
    public static final class Run {

        private final int content;
        private final int spent;
        private final int steps;

        Run(int content, int spent, int steps) {
            this.content = content;
            this.spent = spent;
            this.steps = steps;
        }

        /** How many children end up content. */
        public int content() {
            return content;
        }

        /** How many cookies were handed out. */
        public int spent() {
            return spent;
        }

        /** How many times a pointer moved. */
        public int steps() {
            return steps;
        }
    }

    /** Sorts both rows and walks them together, spending the smallest cookie that fits. */
    public static Run assign(int[] greed, int[] cookies) {
        int[] children = Arrays.copyOf(greed, greed.length);
        int[] jar = Arrays.copyOf(cookies, cookies.length);
        Arrays.sort(children);
        Arrays.sort(jar);
        int child = 0;
        int cookie = 0;
        int content = 0;
        int steps = 0;
        while (child < children.length && cookie < jar.length) {
            steps++;
            if (jar[cookie] >= children[child]) {
                content++;
                child++;
                cookie++;
            } else {
                cookie++;
            }
        }
        return new Run(content, content, steps);
    }

    /**
     * The same count by searching the jar for each child instead of walking it.
     *
     * <p>Children are fed smallest first, and each one takes the smallest cookie left that fits, found by a
     * binary search over the sorted jar. A cookie that has been spent is skipped by moving a floor forward,
     * which keeps the search honest without removing anything from the array.</p>
     */
    public static int bySearch(int[] greed, int[] cookies) {
        int[] children = Arrays.copyOf(greed, greed.length);
        int[] jar = Arrays.copyOf(cookies, cookies.length);
        Arrays.sort(children);
        Arrays.sort(jar);
        int floor = 0;
        int content = 0;
        for (int need : children) {
            int at = lowerBound(jar, floor, need);
            if (at == jar.length) {
                break;
            }
            content++;
            floor = at + 1;
        }
        return content;
    }

    private static int lowerBound(int[] sorted, int from, int target) {
        int low = from;
        int high = sorted.length;
        while (low < high) {
            int mid = (low + high) >>> 1;
            if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    /**
     * The best count by trying every assignment of cookies to children.
     *
     * <p>Each child either stays unfed or takes one of the cookies nobody has taken yet. The search returns
     * the largest number of content children over every such assignment, so it pins the answer without
     * relying on the reading. It is exponential and meant for small rows only.</p>
     */
    public static int brute(int[] greed, int[] cookies) {
        return feed(greed, cookies, 0, new boolean[cookies.length]);
    }

    private static int feed(int[] greed, int[] cookies, int child, boolean[] used) {
        if (child == greed.length) {
            return 0;
        }
        int best = feed(greed, cookies, child + 1, used);
        for (int i = 0; i < cookies.length; i++) {
            if (!used[i] && cookies[i] >= greed[child]) {
                used[i] = true;
                best = Math.max(best, 1 + feed(greed, cookies, child + 1, used));
                used[i] = false;
            }
        }
        return best;
    }
}
