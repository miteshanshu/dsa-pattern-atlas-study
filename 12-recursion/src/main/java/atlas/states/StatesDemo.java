package atlas.states;

import java.util.List;

/** Prints actual results of the lesson classes and the official examples of the practice problems. */
public final class StatesDemo {
    private StatesDemo() { }

    public static void main(String[] args) {
        System.out.println("lesson C(5,2) plain=" + RepeatedStates.binomialPlain(5, 2) + " memo=" + RepeatedStates.binomialMemo(5, 2));
        System.out.println("lesson C(10,5) plain=" + RepeatedStates.binomialPlain(10, 5) + " memo=" + RepeatedStates.binomialMemo(10, 5));
        System.out.println("lesson C(24,12) plain=" + RepeatedStates.binomialPlain(24, 12) + " memo=" + RepeatedStates.binomialMemo(24, 12));
        System.out.println("lesson C(60,30) memo=" + RepeatedStates.binomialMemo(60, 30));
        System.out.println("lesson wrong key C(6,2)=" + RepeatedStates.binomialWrongKey(6, 2) + " right=" + RepeatedStates.binomialMemo(6, 2).value());
        System.out.println("1646 example1 answer=" + new GeneratedArrayMax().getMaximumGenerated(7));
        System.out.println("1646 example2 answer=" + new GeneratedArrayMax().getMaximumGenerated(2));
        System.out.println("1646 example3 answer=" + new GeneratedArrayMax().getMaximumGenerated(3));
        System.out.println("120 example1 answer=" + new TriangleMinPath().minimumTotal(List.of(List.of(2), List.of(3, 4), List.of(6, 5, 7), List.of(4, 1, 8, 3))));
        System.out.println("120 example2 answer=" + new TriangleMinPath().minimumTotal(List.of(List.of(-10))));
        System.out.println("312 example1 answer=" + new BurstBalloons().maxCoins(new int[] {3, 1, 5, 8}));
        System.out.println("312 example2 answer=" + new BurstBalloons().maxCoins(new int[] {1, 5}));
    }
}
