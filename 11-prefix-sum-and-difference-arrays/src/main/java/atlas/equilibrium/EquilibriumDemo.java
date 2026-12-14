package atlas.equilibrium;

import java.util.Arrays;

/** Prints the worked example used by the lesson, so the page numbers come from a run. */
public final class EquilibriumDemo {
    public static void main(String[] args) {
        int[] a = {4, 1, -1, 1, 1, -1, 6};
        System.out.println("a=" + Arrays.toString(a));
        System.out.println("total=" + Equilibrium.total(a) + " first=" + Equilibrium.firstIndex(a));
        System.out.println("all=" + Arrays.toString(Equilibrium.allIndices(a)) + " oracle=" + Arrays.toString(EquilibriumOracle.allIndices(a)));
        System.out.println("gaps=" + Arrays.toString(Equilibrium.leftRightDifferences(a)) + " oracle=" + Arrays.toString(EquilibriumOracle.leftRightDifferences(a)));
        int[] v = {4, 1, 7, 2, 6, 3};
        System.out.println("minAvg=" + Equilibrium.minAverageDifferenceIndex(v) + " oracle=" + EquilibriumOracle.minAverageDifferenceIndex(v));
        int[] b = {1, 3, 2, 2, 5, 1, 4};
        System.out.println("splits=" + Equilibrium.goodSplits(b) + " oracle=" + EquilibriumOracle.goodSplits(b));
    }
}
