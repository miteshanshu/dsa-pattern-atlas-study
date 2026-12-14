package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PartitionLabelsTest {

    @Test
    void theLessonPartsIntoThree() {
        String lesson = "ababcbacadefegdehijhklij";
        assertEquals(Arrays.asList(9, 7, 8), PartitionLabels.partition(lesson));
        assertEquals(Arrays.asList(9, 7, 8), PartitionLabels.partitionByClosure(lesson));
        assertEquals(Arrays.asList(9, 7, 8), PartitionLabels.brute(lesson));
    }

    @Test
    void oneLetterIsOnePart() {
        assertEquals(Arrays.asList(1), PartitionLabels.partition("a"));
    }

    @Test
    void aRepeatedLetterIsOnePart() {
        assertEquals(Arrays.asList(4), PartitionLabels.partition("aaaa"));
    }

    @Test
    void lettersThatNeverReturnPartApart() {
        assertEquals(Arrays.asList(1, 1, 1), PartitionLabels.partition("abc"));
    }

    @Test
    void aReturningLetterStretchesThePart() {
        assertEquals(Arrays.asList(3, 1), PartitionLabels.partition("abac"));
    }

    @Test
    void twoBlocksStayTwo() {
        assertEquals(Arrays.asList(10), PartitionLabels.partition("eccbbbbdec"));
    }

    @Test
    void anEmptyStringHasNoParts() {
        assertEquals(List.of(), PartitionLabels.partition(""));
    }

    @Test
    void thePartsAddUpToTheString() {
        Random random = new Random(2117);
        for (int trial = 0; trial < 200; trial++) {
            String word = randomWord(random, random.nextInt(10) + 1, 4);
            int total = 0;
            for (int size : PartitionLabels.partition(word)) {
                total += size;
            }
            assertEquals(word.length(), total);
        }
    }

    @Test
    void noCharacterCrossesAPart() {
        Random random = new Random(2118);
        for (int trial = 0; trial < 200; trial++) {
            String word = randomWord(random, random.nextInt(10) + 1, 4);
            assertEquals(true, clean(word, PartitionLabels.partition(word)));
        }
    }

    @Test
    void theClosureReadingAgrees() {
        Random random = new Random(2119);
        for (int trial = 0; trial < 300; trial++) {
            String word = randomWord(random, random.nextInt(9) + 1, 5);
            assertEquals(PartitionLabels.partition(word), PartitionLabels.partitionByClosure(word));
        }
    }

    @Test
    void theSearchAgreesOnRandomWords() {
        Random random = new Random(2120);
        for (int trial = 0; trial < 300; trial++) {
            String word = randomWord(random, random.nextInt(8) + 1, 4);
            assertEquals(PartitionLabels.partition(word), PartitionLabels.brute(word));
        }
    }

    @Test
    void theSearchAgreesOnSingleLetterWords() {
        for (char c = 'a'; c <= 'e'; c++) {
            String word = String.valueOf(c);
            assertEquals(PartitionLabels.partition(word), PartitionLabels.brute(word));
        }
    }

    @Test
    void aHundredLettersPartIntoBlocks() {
        StringBuilder text = new StringBuilder();
        for (int block = 0; block < 20; block++) {
            for (int repeat = 0; repeat < 5; repeat++) {
                text.append((char) ('a' + block));
            }
        }
        assertEquals(20, PartitionLabels.partition(text.toString()).size());
    }

    private static boolean clean(String word, List<Integer> sizes) {
        int start = 0;
        int[] part = new int[26];
        for (int index = 0; index < sizes.size(); index++) {
            int size = sizes.get(index);
            for (int i = start; i < start + size; i++) {
                int c = word.charAt(i) - 'a';
                if (part[c] == 0) {
                    part[c] = index + 1;
                } else if (part[c] != index + 1) {
                    return false;
                }
            }
            start += size;
        }
        return start == word.length();
    }

    private static String randomWord(Random random, int length, int alphabet) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append((char) ('a' + random.nextInt(alphabet)));
        }
        return text.toString();
    }
}
