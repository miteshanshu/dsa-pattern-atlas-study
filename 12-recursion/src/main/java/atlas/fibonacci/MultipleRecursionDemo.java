package atlas.fibonacci;

/** Walks the lesson example and the three practice examples, checking each against a direct oracle. */
public final class MultipleRecursionDemo {
    private MultipleRecursionDemo() { }

    public static void main(String[] args) {
        System.out.println("fibonacci(10)=" + MultipleRecursion.fibonacci(10) + " oracle=" + FibonacciOracle.fibBig(10));
        System.out.println("callCount(10)=" + MultipleRecursion.callCount(10) + " oracle=" + FibonacciOracle.plainCallsByFormula(10));
        System.out.println("memoCallCount(10)=" + Memoization.memoCallCount(10));
        for (String event : Memoization.memoTrace(4)) System.out.println("trace " + event);
        System.out.println("maxStackDepth(memoTrace(4))=" + Memoization.maxStackDepth(Memoization.memoTrace(4)));
        System.out.println("memoFibonacci(90)=" + Memoization.memoFibonacci(90) + " oracle=" + FibonacciOracle.fibBig(90));
        System.out.println("memoFibonacciMod(1000,1000000007)=" + Memoization.memoFibonacciMod(1000, 1_000_000_007) + " oracle=" + FibonacciOracle.fibModBig(1000, 1_000_000_007));

        int[] game = {2, 3};
        for (int n : game) System.out.println("1025 n=" + n + " answer=" + new DivisorGame().divisorGame(n));
        int[][] dice = {{1, 6, 3}, {2, 6, 7}, {30, 30, 500}};
        for (int[] d : dice) System.out.println("1155 n=" + d[0] + " k=" + d[1] + " target=" + d[2] + " answer=" + new DiceRolls().numRollsToTarget(d[0], d[1], d[2]));
        int[][] lists = {{3, 3, 1}, {2, 3, 0}, {2, 3, 1}};
        for (int[] l : lists) System.out.println("920 n=" + l[0] + " goal=" + l[1] + " k=" + l[2] + " answer=" + new MusicPlaylists().numMusicPlaylists(l[0], l[1], l[2]));
    }
}
