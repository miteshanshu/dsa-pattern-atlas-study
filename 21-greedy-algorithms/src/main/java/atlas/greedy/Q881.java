package atlas.greedy;

import java.util.Arrays;

/**
 * Counts the fewest boats that carry everyone, pairing the heaviest person with the lightest who still fits.
 *
 * <p>Each boat takes at most two people and at most the limit in weight. Sorting the weights and putting a
 * pointer at each end is the whole reading: the heaviest person left must travel in some boat, and if the
 * lightest person left cannot share it then nobody can, so the heaviest travels alone. When the lightest does
 * fit, sharing costs nothing and saves a boat, so both leave together.</p>
 */
public final class Q881 {

    private Q881() {
    }

    /** The fewest boats that carry every person, two at most to a boat. */
    public static int numRescueBoats(int[] people, int limit) {
        int[] weights = Arrays.copyOf(people, people.length);
        Arrays.sort(weights);
        int light = 0;
        int heavy = weights.length - 1;
        int boats = 0;
        while (light <= heavy) {
            if (weights[light] + weights[heavy] <= limit) {
                light++;
            }
            heavy--;
            boats++;
        }
        return boats;
    }

    /** The fewest boats by trying every pairing of the people, for small rows only. */
    public static int brute(int[] people, int limit) {
        int[] weights = Arrays.copyOf(people, people.length);
        Arrays.sort(weights);
        return load(weights, 0, new boolean[weights.length], limit);
    }

    private static int load(int[] weights, int seated, boolean[] used, int limit) {
        int first = -1;
        for (int i = 0; i < weights.length; i++) {
            if (!used[i]) {
                first = i;
                break;
            }
        }
        if (first < 0) {
            return 0;
        }
        used[first] = true;
        int best = 1 + load(weights, seated + 1, used, limit);
        for (int j = first + 1; j < weights.length; j++) {
            if (!used[j] && weights[first] + weights[j] <= limit) {
                used[j] = true;
                best = Math.min(best, 1 + load(weights, seated + 2, used, limit));
                used[j] = false;
            }
        }
        used[first] = false;
        return best;
    }
}
