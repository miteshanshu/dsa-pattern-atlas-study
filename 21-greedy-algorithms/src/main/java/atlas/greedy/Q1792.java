package atlas.greedy;

import java.util.PriorityQueue;

/**
 * Spends each extra student on the class where it raises the average the most.
 *
 * <p>The gain of adding one student to a class of p passing out of t is (p+1)/(t+1) minus p/t, which is
 * (t-p)/(t*(t+1)) and shrinks as the class grows, so the best candidate changes after every placement. A max-heap
 * over the current gains makes each placement a pop, and putting the class back with its new gain keeps every
 * class in the list of candidates.</p>
 *
 * <p>Handing the students out every way for small cases is the check.</p>
 */
public final class Q1792 {

    private Q1792() {
    }

    /** The largest average pass ratio after placing every extra student. */
    public static double maxAverageRatio(int[][] classes, int extraStudents) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((one, other) -> Double.compare(gain(other), gain(one)));
        for (int[] group : classes) {
            heap.add(new int[] {group[0], group[1]});
        }
        for (int placed = 0; placed < extraStudents && !heap.isEmpty(); placed++) {
            int[] top = heap.poll();
            top[0]++;
            top[1]++;
            heap.add(top);
        }
        double sum = 0;
        for (int[] group : heap) {
            sum += (double) group[0] / group[1];
        }
        return sum / classes.length;
    }

    /** The gain of one more student in a class of passing out of total. */
    private static double gain(int[] group) {
        return (double) (group[1] - group[0]) / ((long) group[1] * (group[1] + 1));
    }

    /** The same answer by handing the students out every way for small cases. */
    public static double brute(int[][] classes, int extraStudents) {
        return best(classes, 0, extraStudents, new int[classes.length]) / classes.length;
    }

    private static double best(int[][] classes, int at, int left, int[] given) {
        if (at == classes.length) {
            return left == 0 ? total(classes, given) : Double.NEGATIVE_INFINITY;
        }
        double out = Double.NEGATIVE_INFINITY;
        for (int take = 0; take <= left; take++) {
            given[at] = take;
            out = Math.max(out, best(classes, at + 1, left - take, given));
        }
        return out;
    }

    private static double total(int[][] classes, int[] given) {
        double sum = 0;
        for (int i = 0; i < classes.length; i++) {
            sum += (double) (classes[i][0] + given[i]) / (classes[i][1] + given[i]);
        }
        return sum;
    }
}
