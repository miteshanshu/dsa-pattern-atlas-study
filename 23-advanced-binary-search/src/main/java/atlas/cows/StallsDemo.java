package atlas.cows;

/** Prints the row's lesson, the greedy count and both practice answers. */
public final class StallsDemo {
    private StallsDemo() { }

    public static void main(String[] args) {
        int[] stalls = {1, 2, 4, 8, 9};
        System.out.println("gap " + Stalls.maximiseGap(stalls, 3) + " then " + Stalls.maximiseGap(stalls, 4));
        System.out.println("placed " + Stalls.placed(new int[] {1, 2, 4, 8, 9}, 3) + " at 3");

        System.out.println("q1552 " + Q1552.maxDistance(new int[] {1, 2, 3, 4, 7}, 3)
                + " then " + Q1552.maxDistance(new int[] {5, 4, 3, 2, 1, 1000000000}, 2));

        System.out.println("q2517 " + Q2517.maxTastiness(new int[] {13, 5, 1, 8, 21, 2}, 3)
                + " then " + Q2517.maxTastiness(new int[] {1, 3, 1}, 2)
                + " then " + Q2517.maxTastiness(new int[] {7, 7, 7, 7}, 2));
    }
}
