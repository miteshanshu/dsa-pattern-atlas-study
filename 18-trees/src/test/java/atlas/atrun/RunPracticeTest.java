package atlas.atrun;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class RunPracticeTest {

    private static RunNode tree(Integer[] slots) {
        return RunOracle.fromSlots(slots);
    }

    @Test
    void official1457Examples() {
        assertEquals(2, Q1457.pseudoPalindromicPaths(tree(new Integer[] {2, 3, 1, 3, 1, null, 1})));
        assertEquals(1, Q1457.pseudoPalindromicPaths(tree(new Integer[] {2, 1, 1, 1, 3, null, null, null, null, null, 1})));
        assertEquals(1, Q1457.pseudoPalindromicPaths(tree(new Integer[] {9})));
    }

    @Test
    void official1457Edges() {
        assertEquals(0, Q1457.pseudoPalindromicPaths(null));
        assertEquals(1, Q1457.pseudoPalindromicPaths(new RunNode(2)));
        assertEquals(1, Q1457.pseudoPalindromicPaths(tree(new Integer[] {1, 1})), "two equal digits make a palindrome");
        assertEquals(0, Q1457.pseudoPalindromicPaths(tree(new Integer[] {1, 2})));
    }

    @Test
    void official1026Examples() {
        assertEquals(7, Q1026.maxAncestorDiff(tree(new Integer[] {8, 3, 10, 1, 6, null, 14, null, null, 4, 7, 13})));
        assertEquals(3, Q1026.maxAncestorDiff(tree(new Integer[] {1, null, 2, null, null, null, 0, null, null, null, null, null, null, 3})));
    }

    @Test
    void official1026Edges() {
        assertEquals(0, Q1026.maxAncestorDiff(null));
        assertEquals(0, Q1026.maxAncestorDiff(new RunNode(5)));
        assertEquals(4, Q1026.maxAncestorDiff(tree(new Integer[] {1, null, 5})));
        assertEquals(6, Q1026.maxAncestorDiff(tree(new Integer[] {6, null, 0})));
    }

    @Test
    void q1457AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1841);
        for (int round = 0; round < 200; round++) {
            RunNode root = RunTest.randomTree(random, random.nextInt(12) + 1, 9);
            assertEquals(RunOracle.pseudoPalindromic(RunTest.slotsOf(root)), Q1457.pseudoPalindromicPaths(root), "round " + round);
        }
    }

    @Test
    void q1026AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1842);
        for (int round = 0; round < 200; round++) {
            RunNode root = RunTest.randomTree(random, random.nextInt(12) + 1, 9);
            assertEquals(RunOracle.maxDifference(RunTest.slotsOf(root)), Q1026.maxAncestorDiff(root), "round " + round);
        }
    }

    @Test
    void theTwoProblemsReadDifferentStates() {
        RunNode lesson = RunTest.lesson();
        assertEquals(0, Q1457.pseudoPalindromicPaths(lesson));
        assertEquals(5, Q1026.maxAncestorDiff(lesson));
    }
}
