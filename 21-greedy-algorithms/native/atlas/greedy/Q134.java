package atlas.greedy;

/** LeetCode 134. Gas Station. */
public final class Q134 {

    private Q134() {
    }

    /**
     * Returns the station to start from to drive round the circuit once, or minus one.
     *
     * @param gas the gas available at every station
     * @param cost the gas spent driving from every station to the next
     * @return the starting station, or minus one when the circuit cannot be closed
     */
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int balance = 0;
        int total = 0;
        int start = 0;
        for (int at = 0; at < gas.length; at++) {
            int net = gas[at] - cost[at];
            balance += net;
            total += net;
            if (balance < 0) {
                start = at + 1;
                balance = 0;
            }
        }
        return total >= 0 ? start % gas.length : -1;
    }
}
