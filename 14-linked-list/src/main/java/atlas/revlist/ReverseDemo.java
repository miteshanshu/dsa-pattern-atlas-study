package atlas.revlist;

import java.util.Arrays;
import java.util.Random;

public final class ReverseDemo {
    private ReverseDemo() {
    }

    public static void main(String[] args) {
        ReverseList a = ReverseList.of(3, 1, 4, 1, 5);
        System.out.println("list A " + Arrays.toString(a.toArray()) + " size=" + a.size());
        a.resetCounters();
        System.out.println("reverse -> " + Arrays.toString(RevNodeArray.toArray(a.reverse())) + " steps=" + a.steps() + " writes=" + a.writes());
        a.resetCounters();
        System.out.println("reverse again -> " + Arrays.toString(RevNodeArray.toArray(a.reverse())) + " steps=" + a.steps() + " writes=" + a.writes());
        ReverseList b = ReverseList.of(3, 1, 4, 1, 5);
        b.resetCounters();
        System.out.println("reverseFrom 2 5 -> " + Arrays.toString(RevNodeArray.toArray(b.reverseFrom(2, 5))) + " steps=" + b.steps() + " writes=" + b.writes());
        ReverseList c = ReverseList.of(3, 1, 4, 1, 5);
        c.resetCounters();
        System.out.println("reverseFrom 1 5 -> " + Arrays.toString(RevNodeArray.toArray(c.reverseFrom(1, 5))) + " steps=" + c.steps() + " writes=" + c.writes());
        ReverseList d = ReverseList.of(3, 1, 4, 1, 5);
        d.resetCounters();
        System.out.println("reverseFrom 3 3 -> " + Arrays.toString(RevNodeArray.toArray(d.reverseFrom(3, 3))) + " steps=" + d.steps() + " writes=" + d.writes());
        ReverseList e = ReverseList.of(3, 1, 4, 1, 5);
        e.resetCounters();
        System.out.println("reverseInGroups 2 -> " + Arrays.toString(RevNodeArray.toArray(e.reverseInGroups(2))) + " steps=" + e.steps() + " writes=" + e.writes());
        ReverseList f = ReverseList.of(3, 1, 4, 1, 5);
        f.resetCounters();
        System.out.println("reverseInGroups 1 -> " + Arrays.toString(RevNodeArray.toArray(f.reverseInGroups(1))) + " steps=" + f.steps() + " writes=" + f.writes());
        ReverseList g = ReverseList.of(3, 1, 4, 1, 5);
        g.resetCounters();
        System.out.println("reverseByValues -> " + Arrays.toString(RevNodeArray.toArray(g.reverseByValues())) + " valueWrites=" + g.valueWrites() + " nextWrites=" + g.writes());
        ReverseList single = ReverseList.of(7);
        single.resetCounters();
        System.out.println("single reverse -> " + Arrays.toString(RevNodeArray.toArray(single.reverse())) + " steps=" + single.steps() + " writes=" + single.writes());
        ReverseList empty = new ReverseList();
        empty.resetCounters();
        System.out.println("empty reverse -> " + Arrays.toString(RevNodeArray.toArray(empty.reverse())) + " steps=" + empty.steps() + " writes=" + empty.writes());
        System.out.println("oracle agreement=" + oracleAgreement());
        System.out.println("2074 -> " + Arrays.toString(RevNodeArray.toArray(ReverseEvenGroups2074.reverseEvenLengthGroups(RevNodeArray.of(5, 2, 6, 3, 9, 1, 7, 3, 8, 4))))
                + " " + Arrays.toString(RevNodeArray.toArray(ReverseEvenGroups2074.reverseEvenLengthGroups(RevNodeArray.of(1, 1, 0, 6))))
                + " " + Arrays.toString(RevNodeArray.toArray(ReverseEvenGroups2074.reverseEvenLengthGroups(RevNodeArray.of(1, 1, 0, 6, 5)))));
        RevNode twinChain = RevNodeArray.of(5, 4, 2, 1);
        System.out.println("2130 -> " + MaxTwinSum2130.pairSum(twinChain) + " " + MaxTwinSum2130.pairSum(RevNodeArray.of(4, 2, 2, 3))
                + " " + MaxTwinSum2130.pairSum(RevNodeArray.of(1, 100000)) + " chain after=" + Arrays.toString(RevNodeArray.toArray(twinChain)));
        System.out.println("2816 -> " + Arrays.toString(RevNodeArray.toArray(DoubleIt2816.doubleIt(RevNodeArray.of(1, 8, 9))))
                + " " + Arrays.toString(RevNodeArray.toArray(DoubleIt2816.doubleIt(RevNodeArray.of(9, 9, 9))))
                + " " + Arrays.toString(RevNodeArray.toArray(DoubleIt2816.doubleIt(RevNodeArray.of(0)))));
    }

    private static int oracleAgreement() {
        Random random = new Random(1407);
        int families = 0;
        for (int family = 0; family < 5; family++) {
            for (int round = 0; round < 200; round++) {
                int length = random.nextInt(9);
                int[] values = new int[length];
                for (int i = 0; i < length; i++) values[i] = random.nextInt(20);
                ReverseList whole = ReverseList.of(values);
                if (!Arrays.equals(whole.toArray(), values)) return -1;
                if (!Arrays.equals(RevNodeArray.toArray(whole.reverse()), ReverseOracle.reversed(values))) return -1;
                if (!Arrays.equals(RevNodeArray.toArray(whole.reverse()), values)) return -1;
                if (length > 0) {
                    int left = 1 + random.nextInt(length);
                    int right = left + random.nextInt(length - left + 1);
                    ReverseList segment = ReverseList.of(values);
                    if (!Arrays.equals(RevNodeArray.toArray(segment.reverseFrom(left, right)), ReverseOracle.reversedFrom(values, left, right))) return -1;
                }
                int k = 1 + random.nextInt(4);
                ReverseList grouped = ReverseList.of(values);
                if (!Arrays.equals(RevNodeArray.toArray(grouped.reverseInGroups(k)), ReverseOracle.reversedInGroups(values, k))) return -1;
                ReverseList copied = ReverseList.of(values);
                if (!Arrays.equals(RevNodeArray.toArray(copied.reverseByValues()), ReverseOracle.reversed(values))) return -1;
                if (!Arrays.equals(RevNodeArray.toArray(ReverseEvenGroups2074.reverseEvenLengthGroups(RevNodeArray.of(values))), ReverseOracle.reverseEvenGroups(values))) return -1;
                if (length >= 2 && length % 2 == 0) {
                    RevNode chain = RevNodeArray.of(values);
                    if (MaxTwinSum2130.pairSum(chain) != ReverseOracle.maxTwinSum(values)) return -1;
                    if (!Arrays.equals(RevNodeArray.toArray(chain), values)) return -1;
                }
                if (length >= 1 && values[0] != 0) {
                    if (!Arrays.equals(RevNodeArray.toArray(DoubleIt2816.doubleIt(RevNodeArray.of(values))), ReverseOracle.doubled(values))) return -1;
                }
            }
            families++;
        }
        return families;
    }
}
