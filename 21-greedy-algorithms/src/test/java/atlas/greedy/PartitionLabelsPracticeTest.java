package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PartitionLabelsPracticeTest {

    @Test
    void partitionOfficialFirst() {
        assertEquals(Arrays.asList(9, 7, 8), Q763.partitionLabels("ababcbacadefegdehijhklij"));
    }

    @Test
    void partitionOfficialSecond() {
        assertEquals(Arrays.asList(10), Q763.partitionLabels("eccbbbbdec"));
    }

    @Test
    void partitionAgreesWithTheSearch() {
        Random random = new Random(2121);
        for (int trial = 0; trial < 200; trial++) {
            StringBuilder text = new StringBuilder();
            int length = random.nextInt(8) + 1;
            for (int i = 0; i < length; i++) {
                text.append((char) ('a' + random.nextInt(4)));
            }
            String word = text.toString();
            assertEquals(Q763.partitionLabels(word), Q763.brute(word));
        }
    }

    @Test
    void partitionClosureAgrees() {
        assertEquals(Q763.partitionLabels("ababcbacadefegdehijhklij"),
                Q763.partitionByClosure("ababcbacadefegdehijhklij"));
    }

    @Test
    void optimalPartitionOfficialFirst() {
        assertEquals(4, Q2405.partitionString("abacaba"));
    }

    @Test
    void optimalPartitionOfficialSecond() {
        assertEquals(6, Q2405.partitionString("ssssss"));
    }

    @Test
    void optimalPartitionSingleLetter() {
        assertEquals(1, Q2405.partitionString("a"));
    }

    @Test
    void optimalPartitionAgreesWithTheSearch() {
        Random random = new Random(2122);
        for (int trial = 0; trial < 200; trial++) {
            StringBuilder text = new StringBuilder();
            int length = random.nextInt(8) + 1;
            for (int i = 0; i < length; i++) {
                text.append((char) ('a' + random.nextInt(3)));
            }
            String word = text.toString();
            assertEquals(Q2405.brute(word), Q2405.partitionString(word));
        }
    }

    @Test
    void goodWaysOfficialFirst() {
        assertEquals(2, Q1525.numSplits("aacaba"));
    }

    @Test
    void goodWaysAllDistinct() {
        assertEquals(1, Q1525.numSplits("abcd"));
    }

    @Test
    void goodWaysTwoLetters() {
        assertEquals(1, Q1525.numSplits("aa"));
    }

    @Test
    void goodWaysAgreesWithTheRecount() {
        Random random = new Random(2123);
        for (int trial = 0; trial < 200; trial++) {
            StringBuilder text = new StringBuilder();
            int length = random.nextInt(8) + 2;
            for (int i = 0; i < length; i++) {
                text.append((char) ('a' + random.nextInt(3)));
            }
            String word = text.toString();
            assertEquals(Q1525.brute(word), Q1525.numSplits(word));
        }
    }
}
