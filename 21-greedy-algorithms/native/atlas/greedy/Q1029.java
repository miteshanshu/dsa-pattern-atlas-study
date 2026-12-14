package atlas.greedy;

import java.util.Arrays;

/** LeetCode 1029. Two City Scheduling. */
public final class Q1029 {

    private Q1029() {
    }

    /**
     * Returns the smallest cost of flying half the people to each city.
     *
     * <p>The reading is the row's exchange argument: the cost of sending a person to the second city
     * instead of the first is the difference of the two costs, so sorting by that difference and
     * sending the first half to the first city puts the people who gain most from the first city
     * there. Swapping any two people across the halves never lowers the total once the order is by
     * the difference, which is what makes the sort safe.</p>
     */
    public static int twoCitySchedCost(int[][] costs) {
        int n = costs.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(costs[one][0] - costs[one][1],
                costs[other][0] - costs[other][1]));
        int total = 0;
        for (int place = 0; place < n; place++) {
            total += place < n / 2 ? costs[order[place]][0] : costs[order[place]][1];
        }
        return total;
    }
}
