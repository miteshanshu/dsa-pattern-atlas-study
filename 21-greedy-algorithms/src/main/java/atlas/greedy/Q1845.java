package atlas.greedy;

import java.util.PriorityQueue;

/**
 * Hands out the smallest free seat and takes seats back as they are released.
 *
 * <p>Every free seat is a candidate for the next reservation, and the best candidate is the smallest one, so the
 * free seats sit in a min-heap and a reservation is a pop. A release puts its seat back on the heap, which is why
 * the candidate set has to be maintained rather than sorted once.</p>
 *
 * <p>Scanning the seats for the smallest free one each time is the check.</p>
 */
public final class Q1845 {

    private Q1845() {
    }

    /** The seat each reservation took, in order, with minus one where the operation released a seat. */
    public static int[] simulate(int seats, String[] operations, int[] arguments) {
        PriorityQueue<Integer> free = new PriorityQueue<>();
        for (int seat = 1; seat <= seats; seat++) {
            free.add(seat);
        }
        int[] out = new int[operations.length];
        for (int at = 0; at < operations.length; at++) {
            if (operations[at].equals("reserve")) {
                out[at] = free.isEmpty() ? -1 : free.poll();
            } else {
                free.add(arguments[at]);
                out[at] = -1;
            }
        }
        return out;
    }

    /** The same seats, scanning for the smallest free seat each reservation. */
    public static int[] brute(int seats, String[] operations, int[] arguments) {
        boolean[] taken = new boolean[seats + 1];
        int[] out = new int[operations.length];
        for (int at = 0; at < operations.length; at++) {
            if (operations[at].equals("reserve")) {
                int found = -1;
                for (int seat = 1; seat <= seats; seat++) {
                    if (!taken[seat]) {
                        found = seat;
                        taken[seat] = true;
                        break;
                    }
                }
                out[at] = found;
            } else {
                taken[arguments[at]] = false;
                out[at] = -1;
            }
        }
        return out;
    }
}
