package atlas.atmax;

import java.util.Arrays;

/** Prints the lesson, both routes, the oracle and both problems' official examples. */
public final class MaxDemo {

    private MaxDemo() {
    }

    public static void main(String[] args) {
        int[] values = {3, 10, 5, 25, 2, 8};
        System.out.println("lesson: three, ten, five, twenty five, two, eight");
        System.out.println("greedy " + MaxWalk.greedy(values));
        System.out.println("trie " + MaxWalk.trie(values));
        System.out.println("oracle " + MaxOracle.best(values));
        System.out.println("all agree " + (MaxWalk.greedy(values).best() == MaxWalk.trie(values).best()
                && MaxWalk.trie(values).best() == MaxOracle.best(values)));
        System.out.println("421 first -> " + Q421.findMaximumXOR(new int[] {3, 10, 5, 25, 2, 8}));
        System.out.println("421 second -> " + Q421.findMaximumXOR(new int[] {14, 70, 53, 83, 49, 91, 36, 80, 92, 51, 66, 70}));
        System.out.println("1707 first -> " + Arrays.toString(Q1707.maximizeXor(
                new int[] {0, 1, 2, 3, 4}, new int[][] {{3, 1}, {1, 3}, {5, 6}})));
        System.out.println("1707 second -> " + Arrays.toString(Q1707.maximizeXor(
                new int[] {5, 2, 4, 6, 6, 3}, new int[][] {{12, 4}, {8, 1}, {6, 3}})));
    }
}
