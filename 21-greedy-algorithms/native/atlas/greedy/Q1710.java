package atlas.greedy;

import java.util.Arrays;

/** LeetCode 1710. Maximum Units on a Truck. */
public final class Q1710 {

    private Q1710() {
    }

    /**
     * Returns the most units a truck of the given size can carry.
     *
     * @param boxTypes pairs of a number of boxes and the units each box holds
     * @param truckSize how many boxes the truck holds
     * @return the most units the truck can carry
     */
    public static int maximumUnits(int[][] boxTypes, int truckSize) {
        int[][] byUnits = boxTypes.clone();
        Arrays.sort(byUnits, (one, other) -> Integer.compare(other[1], one[1]));
        int room = truckSize;
        int units = 0;
        for (int[] type : byUnits) {
            if (room == 0) {
                break;
            }
            int taken = Math.min(type[0], room);
            units += taken * type[1];
            room -= taken;
        }
        return units;
    }
}
