package atlas.greedy;

import java.util.List;
import java.util.Random;

/** Prints the cases the partition-labels row's ledger records. */
public final class PartitionLabelsDemo {

    private PartitionLabelsDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        String lesson = "ababcbacadefegdehijhklij";
        System.out.println("lesson " + show(PartitionLabels.partition(lesson)) + " closure "
                + show(PartitionLabels.partitionByClosure(lesson)) + " brute " + show(PartitionLabels.brute(lesson)));

        System.out.println("single letter " + show(PartitionLabels.partition("a")));
        System.out.println("all the same " + show(PartitionLabels.partition("aaaa")));
        System.out.println("all apart " + show(PartitionLabels.partition("abc")));
        System.out.println("last letter returns " + show(PartitionLabels.partition("abac")));
        System.out.println("two blocks " + show(PartitionLabels.partition("eccbbbbdec")));

        Random random = new Random(2117);
        int agreed = 0;
        for (int trial = 0; trial < 200; trial++) {
            int length = random.nextInt(8) + 1;
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) {
                text.append((char) ('a' + random.nextInt(4)));
            }
            String word = text.toString();
            if (show(PartitionLabels.partition(word)).equals(show(PartitionLabels.brute(word)))
                    && show(PartitionLabels.partitionByClosure(word)).equals(show(PartitionLabels.partition(word)))) {
                agreed++;
            }
        }
        System.out.println("two hundred words agree " + agreed);

        StringBuilder longText = new StringBuilder();
        for (int block = 0; block < 20; block++) {
            for (int repeat = 0; repeat < 5; repeat++) {
                longText.append((char) ('a' + block));
            }
        }
        List<Integer> sizes = PartitionLabels.partition(longText.toString());
        System.out.println("a hundred letters part into " + sizes.size() + " pieces");

        System.out.println("q763 lesson " + show(Q763.partitionLabels(lesson)) + " brute " + show(Q763.brute(lesson)));
        System.out.println("q2405 lesson " + Q2405.partitionString("abacaba") + " brute " + Q2405.brute("abacaba")
                + " apart " + Q2405.partitionString("ssssss"));
        System.out.println("q1525 lesson " + Q1525.numSplits("aacaba") + " brute " + Q1525.brute("aacaba")
                + " even " + Q1525.numSplits("abcd"));
    }

    private static String show(List<Integer> sizes) {
        StringBuilder text = new StringBuilder("[");
        for (int i = 0; i < sizes.size(); i++) {
            if (i > 0) {
                text.append(", ");
            }
            text.append(sizes.get(i));
        }
        return text.append("]").toString();
    }
}
