package atlas.greedy;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the gas-station row's ledger records. */
public final class GasStationDemo {

    private GasStationDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[] gas = {1, 2, 3, 4, 5};
        int[] cost = {3, 4, 5, 1, 2};
        GasStation.Run lesson = GasStation.start(gas, cost);
        System.out.println("lesson start " + lesson.start() + " restarts " + lesson.restarts()
                + " steps " + lesson.steps() + " balances " + Arrays.toString(GasStation.balances(gas, cost, 3))
                + " search " + GasStation.brute(gas, cost));

        GasStation.Run none = GasStation.start(new int[] {2, 3, 4}, new int[] {3, 4, 3});
        System.out.println("no circuit start " + none.start() + " restarts " + none.restarts()
                + " steps " + none.steps() + " search " + GasStation.brute(new int[] {2, 3, 4}, new int[] {3, 4, 3}));

        System.out.println("one station start " + GasStation.start(new int[] {5}, new int[] {4}).start()
                + " short start " + GasStation.start(new int[] {3}, new int[] {4}).start());

        Random random = new Random(2109);
        int[] manyGas = new int[1000];
        int[] manyCost = new int[1000];
        for (int i = 0; i < manyGas.length; i++) {
            manyGas[i] = random.nextInt(20);
            manyCost[i] = random.nextInt(20);
        }
        manyGas[500] += 2000;
        GasStation.Run thousand = GasStation.start(manyGas, manyCost);
        System.out.println("thousand start " + thousand.start() + " restarts " + thousand.restarts()
                + " steps " + thousand.steps() + " search " + GasStation.brute(manyGas, manyCost));

        System.out.println("134 first " + Q134.canCompleteCircuit(new int[] {1, 2, 3, 4, 5}, new int[] {3, 4, 5, 1, 2}));
        System.out.println("134 second " + Q134.canCompleteCircuit(new int[] {2, 3, 4}, new int[] {3, 4, 3}));

        System.out.println("871 first " + Q871.minRefuelStops(1, 1, new int[][] {}));
        System.out.println("871 second " + Q871.minRefuelStops(100, 1, new int[][] {{10, 100}}));
        System.out.println("871 third " + Q871.minRefuelStops(100, 10,
                new int[][] {{10, 60}, {20, 30}, {30, 30}, {60, 40}}));
    }
}
