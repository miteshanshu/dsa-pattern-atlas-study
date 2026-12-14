package atlas.greedy;

/**
 * Finds the station a car can start from to drive round a circuit, by keeping a running balance and
 * restarting whenever it goes negative.
 *
 * <p>The balance is the gas taken on so far minus the cost of the roads driven so far. When it turns
 * negative at a station, the start the reading is on cannot work, and neither can any station between it
 * and the failing one, because each of those starts arrives at that station with a balance no larger. So
 * the reading restarts at the next station, which is the whole of the greedy step.</p>
 *
 * <p>The circuit closes only if the total gas is at least the total cost, and when it is, the last restart
 * is the answer. The restart is safe because the balance is what decides, and the total is what decides
 * whether any start works at all.</p>
 */
public final class GasStation {

    private GasStation() {
    }

    /** The starting station, how many times the reading restarted, and how many stations it read. */
    public static final class Run {

        private final int start;
        private final int restarts;
        private final int steps;

        Run(int start, int restarts, int steps) {
            this.start = start;
            this.restarts = restarts;
            this.steps = steps;
        }

        /** The station to start from, or minus one when the circuit cannot be closed. */
        public int start() {
            return start;
        }

        /** How many times the running balance went negative and the reading restarted. */
        public int restarts() {
            return restarts;
        }

        /** How many stations the reading looked at. */
        public int steps() {
            return steps;
        }
    }

    /** Keeps the running balance and restarts at the next station whenever it goes negative. */
    public static Run start(int[] gas, int[] cost) {
        int balance = 0;
        int total = 0;
        int start = 0;
        int restarts = 0;
        int steps = 0;
        for (int at = 0; at < gas.length; at++) {
            steps++;
            int net = gas[at] - cost[at];
            balance += net;
            total += net;
            if (balance < 0) {
                restarts++;
                start = at + 1;
                balance = 0;
            }
        }
        return new Run(total >= 0 && gas.length > 0 ? start % gas.length : -1, restarts, steps);
    }

    /** The balance after every station on a circuit started at the given station, for printing. */
    public static int[] balances(int[] gas, int[] cost, int start) {
        int[] balances = new int[gas.length];
        int balance = 0;
        for (int step = 0; step < gas.length; step++) {
            int at = (start + step) % gas.length;
            balance += gas[at] - cost[at];
            balances[step] = balance;
        }
        return balances;
    }

    /** Tries every start and drives the whole circuit from each, for small inputs. */
    public static int brute(int[] gas, int[] cost) {
        for (int start = 0; start < gas.length; start++) {
            int balance = 0;
            boolean closed = true;
            for (int step = 0; step < gas.length; step++) {
                int at = (start + step) % gas.length;
                balance += gas[at] - cost[at];
                if (balance < 0) {
                    closed = false;
                    break;
                }
            }
            if (closed) {
                return start;
            }
        }
        return -1;
    }
}
