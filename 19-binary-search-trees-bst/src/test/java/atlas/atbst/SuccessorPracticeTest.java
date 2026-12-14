package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** The tenth row's practice: the next letter, and the sum under an even grandparent. */
class SuccessorPracticeTest {

    @Test
    void theOfficialExamplesOfNextGreatestLetter() {
        assertEquals('c', Q744.nextGreatestLetter(new char[] {'c', 'f', 'j'}, 'a'));
        assertEquals('f', Q744.nextGreatestLetter(new char[] {'c', 'f', 'j'}, 'c'));
        assertEquals('x', Q744.nextGreatestLetter(new char[] {'x', 'x', 'y', 'y'}, 'z'));
    }

    @Test
    void theWrapGoesToTheFirstLetter() {
        assertEquals('c', Q744.nextGreatestLetter(new char[] {'c', 'f', 'j'}, 'j'));
        assertEquals('x', Q744.nextGreatestLetter(new char[] {'x', 'y'}, 'z'));
        assertEquals('a', Q744.nextGreatestLetter(new char[] {'a'}, 'a'));
    }

    @Test
    void theLetterAgreesWithALinearScan() {
        Random random = new Random(744);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(8);
            char[] letters = new char[size];
            for (int i = 0; i < size; i++) {
                letters[i] = (char) ('a' + random.nextInt(5));
            }
            Arrays.sort(letters);
            char target = (char) ('a' + random.nextInt(7));
            char expected = letters[0];
            for (char letter : letters) {
                if (letter > target) {
                    expected = letter;
                    break;
                }
            }
            assertEquals(expected, Q744.nextGreatestLetter(letters, target), new String(letters) + " " + target);
        }
    }

    @Test
    void theOfficialExampleOfTheGrandparentSum() {
        assertEquals(18, Q1315.sumEvenGrandparent(BstNode.fromQueue(
                new Integer[] {6, 7, 8, 2, 7, 1, 3, 9, null, 1, 4, null, null, null, 5})));
    }

    @Test
    void aTreeWithoutAnEvenGrandparentSumsToZero() {
        assertEquals(0, Q1315.sumEvenGrandparent(new BstNode(4)));
        assertEquals(0, Q1315.sumEvenGrandparent(null));
        assertEquals(0, Q1315.sumEvenGrandparent(BstNode.fromQueue(new Integer[] {1, 3, 5})));
        assertEquals(0, Q1315.sumEvenGrandparent(BstNode.fromQueue(new Integer[] {2, 1, 3})));
    }

    @Test
    void theGrandparentSumAgreesWithABruteForce() {
        Random random = new Random(1315);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(12);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(20);
            }
            BstNode root = new BstInsert().build(values);
            assertEquals(bruteForce(root), Q1315.sumEvenGrandparent(root), Arrays.toString(values));
        }
    }

    @Test
    void aChainOfEvenValuesSumsItsLowerNodes() {
        BstNode chain = new BstInsert().build(new int[] {2, 4, 6, 8});
        assertEquals(14, Q1315.sumEvenGrandparent(chain));
        assertEquals(0, Q1315.sumEvenGrandparent(new BstInsert().build(new int[] {1, 3, 5, 7})));
    }

    private static int bruteForce(BstNode node) {
        return bruteForce(node, new ArrayList<>());
    }

    private static int bruteForce(BstNode node, List<Integer> ancestors) {
        if (node == null) {
            return 0;
        }
        int inside = ancestors.size() >= 2 && ancestors.get(ancestors.size() - 2) % 2 == 0 ? node.value : 0;
        ancestors.add(node.value);
        int total = inside + bruteForce(node.left, ancestors) + bruteForce(node.right, ancestors);
        ancestors.remove(ancestors.size() - 1);
        return total;
    }
}
