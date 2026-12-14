package atlas.subsequences;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Prints actual results of the pick or not pick class and the official examples of the practice problems. */
public final class PickDemo {
    private PickDemo() { }

    public static void main(String[] args) {
        for (String e : PickNotPick.trace(new int[] {1, 2, 3})) System.out.println("trace " + e);
        System.out.println("count(3)=" + PickNotPick.count(3) + " callCount(3)=" + PickNotPick.callCount(3) + " count(16)=" + PickNotPick.count(16) + " callCount(16)=" + PickNotPick.callCount(16));
        System.out.println("pickExactly([1,2,3,4],2)=" + PickNotPick.pickExactly(new int[] {1, 2, 3, 4}, 2) + " calls(4,2)=" + PickNotPick.pickExactlyCalls(4, 2) + " calls(4,0)=" + PickNotPick.pickExactlyCalls(4, 0) + " calls(4,5)=" + PickNotPick.pickExactlyCalls(4, 5));
        List<String> one = new BinaryWatch().readBinaryWatch(1);
        Collections.sort(one);
        System.out.println("401 turnedOn=1 answer=" + one);
        System.out.println("401 turnedOn=9 answer=" + new BinaryWatch().readBinaryWatch(9));
        MaxOrSubsets m = new MaxOrSubsets();
        System.out.println("2044 nums=[3, 1] answer=" + m.countMaxOrSubsets(new int[] {3, 1}));
        System.out.println("2044 nums=[2, 2, 2] answer=" + m.countMaxOrSubsets(new int[] {2, 2, 2}));
        System.out.println("2044 nums=[3, 2, 1, 5] answer=" + m.countMaxOrSubsets(new int[] {3, 2, 1, 5}));
        WordScore w = new WordScore();
        int[] s1 = {1, 0, 9, 5, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int[] s2 = {4, 4, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5, 0, 10};
        int[] s3 = {0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0};
        System.out.println("1255 example1 answer=" + w.maxScoreWords(new String[] {"dog", "cat", "dad", "good"}, new char[] {'a', 'a', 'c', 'd', 'd', 'd', 'g', 'o', 'o'}, s1));
        System.out.println("1255 example2 answer=" + w.maxScoreWords(new String[] {"xxxz", "ax", "bx", "cx"}, new char[] {'z', 'a', 'b', 'c', 'x', 'x', 'x'}, s2));
        System.out.println("1255 example3 answer=" + w.maxScoreWords(new String[] {"leetcode"}, new char[] {'l', 'e', 't', 'c', 'o', 'd'}, s3));
    }
}
