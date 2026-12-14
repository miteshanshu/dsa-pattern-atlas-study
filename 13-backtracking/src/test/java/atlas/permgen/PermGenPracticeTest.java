package atlas.permgen;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;
import org.junit.jupiter.api.Test;

/** Checks the three practice problems of the row against their official cases and a slow search. */
class PermGenPracticeTest {
    @Test
    void diStringMatchOfficialCases() {
        assertTrue(DiStringMatch.follows("IDID", DiStringMatch.diStringMatch("IDID")));
        assertTrue(DiStringMatch.follows("III", DiStringMatch.diStringMatch("III")));
        assertTrue(DiStringMatch.follows("DDI", DiStringMatch.diStringMatch("DDI")));
        assertTrue(DiStringMatch.follows("D", DiStringMatch.diStringMatch("D")));
        assertEquals("[0, 1, 2, 3]", Arrays.toString(DiStringMatch.diStringMatch("III")));
        assertEquals("[3, 2, 0, 1]", Arrays.toString(DiStringMatch.diStringMatch("DDI")));
        assertEquals("[0, 4, 1, 3, 2]", Arrays.toString(DiStringMatch.diStringMatch("IDID")));
        assertThrows(IllegalArgumentException.class, () -> DiStringMatch.diStringMatch(null));
        assertThrows(IllegalArgumentException.class, () -> DiStringMatch.diStringMatch("IX"));
    }

    @Test
    void diStringMatchFollowsEveryShortString() {
        for (int length = 1; length <= 12; length++) {
            for (int mask = 0; mask < (1 << length); mask++) {
                StringBuilder text = new StringBuilder();
                for (int step = 0; step < length; step++) {
                    text.append((mask & (1 << step)) != 0 ? 'I' : 'D');
                }
                String s = text.toString();
                assertTrue(DiStringMatch.follows(s, DiStringMatch.diStringMatch(s)), s);
            }
        }
    }

    @Test
    void beautifulArrangementOfficialCases() {
        int[] threeOne = BeautifulArrangementII.constructArray(3, 1);
        assertEquals("[1, 2, 3]", Arrays.toString(threeOne));
        assertEquals(1, BeautifulArrangementII.gapSizes(threeOne));
        int[] threeTwo = BeautifulArrangementII.constructArray(3, 2);
        assertEquals("[1, 3, 2]", Arrays.toString(threeTwo));
        assertEquals(2, BeautifulArrangementII.gapSizes(threeTwo));
        assertThrows(IllegalArgumentException.class, () -> BeautifulArrangementII.constructArray(3, 3));
        assertThrows(IllegalArgumentException.class, () -> BeautifulArrangementII.constructArray(1, 0));
    }

    @Test
    void beautifulArrangementHitsTheGapCountEveryTime() {
        for (int n = 2; n <= 60; n++) {
            for (int k = 1; k < n; k++) {
                int[] answer = BeautifulArrangementII.constructArray(n, k);
                assertTrue(BeautifulArrangementII.isArrangementOfOneToN(answer), n + " " + k);
                assertEquals(k, BeautifulArrangementII.gapSizes(answer), n + " " + k);
            }
        }
    }

    @Test
    void diPermutationsOfficialCases() {
        assertEquals(5, DiPermutations.countValid("DID"));
        assertEquals(1, DiPermutations.countValid("D"));
        assertEquals(1, DiPermutations.countValid("I"));
        assertEquals(2, DiPermutations.countValid("ID"));
        assertEquals(5, DiPermutations.countValidByBrute("DID"));
        assertThrows(IllegalArgumentException.class, () -> DiPermutations.countValid(null));
        assertThrows(IllegalArgumentException.class, () -> DiPermutations.countValid("IX"));
        StringBuilder longText = new StringBuilder();
        for (int step = 0; step < 201; step++) {
            longText.append('I');
        }
        assertThrows(IllegalArgumentException.class, () -> DiPermutations.countValid(longText.toString()));
    }

    @Test
    void diPermutationsAgreesWithTheSlowSearch() {
        for (int length = 1; length <= 7; length++) {
            for (int mask = 0; mask < (1 << length); mask++) {
                StringBuilder text = new StringBuilder();
                for (int step = 0; step < length; step++) {
                    text.append((mask & (1 << step)) != 0 ? 'I' : 'D');
                }
                String s = text.toString();
                assertEquals(DiPermutations.countValidByBrute(s), DiPermutations.countValid(s), s);
            }
        }
    }

    @Test
    void theCountsAreTheKnownTable() {
        assertEquals(1, DiPermutations.countValid("DD"));
        assertEquals(1, DiPermutations.countValid("II"));
        assertEquals(3, DiPermutations.countValid("DDI"));
        assertEquals(1, DiPermutations.countValid("III"));
        assertEquals(2, DiPermutations.countValid("ID"));
        assertEquals(2, DiPermutations.countValid("DI"));
        assertEquals(DiPermutations.countValidByBrute("DIDIDID"), DiPermutations.countValid("DIDIDID"));
        assertEquals(7936, DiPermutations.countValid("DIDIDIDI"));
    }

    @Test
    void everyArrangementOfAFourSetIsSeenOnce() {
        List<List<Integer>> answers = Permutations.byUsedArray(new int[] {5, 6, 7, 8}).permutations();
        List<String> texts = PermutationOracle.sortedText(answers);
        assertEquals(24, texts.size());
        assertEquals(24, new TreeSet<>(texts).size());
        Random random = new Random(7065);
        int[] shuffled = {1, 2, 3, 4};
        for (int round = 0; round < 50; round++) {
            for (int index = shuffled.length - 1; index > 0; index--) {
                int other = random.nextInt(index + 1);
                int held = shuffled[index];
                shuffled[index] = shuffled[other];
                shuffled[other] = held;
            }
            List<String> got = PermutationOracle.sortedText(Permutations.bySwapping(shuffled.clone()).permutations());
            assertEquals(texts.size(), got.size());
        }
    }

    @Test
    void distinctAnswersMatchTheInsertionSet() {
        int[][] samples = {{1, 2}, {1, 1}, {1, 2, 3}, {2, 1, 2}, {3, 3, 1, 1}, {1, 2, 2, 3}};
        for (int[] sample : samples) {
            List<String> want = PermutationOracle.sortedText(PermutationOracle.distinctByInsertion(sample));
            List<String> used = PermutationOracle.sortedText(
                    Permutations.distinctByUsedArray(sample.clone()).permutations());
            List<String> swapped = PermutationOracle.sortedText(
                    Permutations.distinctBySwapping(sample.clone()).permutations());
            assertEquals(want, used, Arrays.toString(sample));
            assertEquals(want, swapped, Arrays.toString(sample));
        }
    }

    @Test
    void anEmptySetHasOneArrangementAndTheFirstValueShowsInEveryRow() {
        List<List<Integer>> empty = Permutations.bySwapping(new int[0]).permutations();
        assertEquals(1, empty.size());
        assertTrue(empty.get(0).isEmpty());
        List<List<Integer>> answers = new ArrayList<>(Permutations.byUsedArray(new int[] {9, 4}).permutations());
        assertEquals(2, answers.size());
        for (List<Integer> one : answers) {
            assertEquals(2, one.size());
        }
    }
}
