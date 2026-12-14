package atlas.midlist;

import java.util.Arrays;

public final class MiddleDemo {
    private MiddleDemo() {
    }

    public static void main(String[] args) {
        int[] values = {3, 1, 4, 1, 5};
        MiddleFinder finder = new MiddleFinder();
        finder.reset();
        MidNode head = MidNodeArray.of(values);
        MidNode mid = finder.middle(head);
        System.out.println("list A " + Arrays.toString(MidNodeArray.toArray(head)) + " size=" + MidNodeArray.size(head));
        System.out.println("middle -> " + mid.value + " steps=" + finder.steps() + " fastSteps=" + finder.fastSteps()
                + " comparisons=" + finder.comparisons() + " gap=" + finder.widestGap());
        finder.reset();
        MidNode first = finder.firstMiddle(head);
        System.out.println("firstMiddle -> " + first.value + " steps=" + finder.steps() + " fastSteps=" + finder.fastSteps());
        finder.reset();
        System.out.println("length -> " + finder.length(head) + " steps=" + finder.steps());
        finder.reset();
        System.out.println("isEven -> " + finder.isEven(head) + " fastSteps=" + finder.fastSteps());
        finder.reset();
        MidNode[] parts = finder.split(MidNodeArray.of(values));
        System.out.println("split -> " + Arrays.toString(MidNodeArray.toArray(parts[0])) + " "
                + Arrays.toString(MidNodeArray.toArray(parts[1])) + " steps=" + finder.steps());
        for (int n = 0; n <= 6; n++) {
            int[] small = new int[n];
            for (int i = 0; i < n; i++) small[i] = i + 1;
            MiddleFinder f = new MiddleFinder();
            f.reset();
            MidNode m = f.middle(MidNodeArray.of(small));
            System.out.println("n=" + n + " middle=" + (m == null ? "none" : String.valueOf(m.value))
                    + " first=" + describe(f, small) + " steps=" + f.steps() + " fastSteps=" + f.fastSteps());
        }
        MiddleFinder f2 = new MiddleFinder();
        f2.reset();
        System.out.println("oracle agreement=" + agreement(f2, 300));
        int[] sorted = {1, 2, 3, 4, 5, 6, 7};
        SortedListToBst109.BstNode root = SortedListToBst109.build(MidNodeArray.of(sorted));
        System.out.println("109 -> preorder=" + Arrays.toString(SortedListToBst109.preorder(root)) + " height=" + SortedListToBst109.height(root));
        System.out.println("328 -> " + Arrays.toString(MidNodeArray.toArray(OddEvenList328.oddEven(MidNodeArray.of(1, 2, 3, 4, 5)))));
        System.out.println("86 -> " + Arrays.toString(MidNodeArray.toArray(PartitionList86.partition(MidNodeArray.of(1, 4, 3, 2, 5, 2), 3))));
    }

    private static String describe(MiddleFinder finder, int[] values) {
        MidNode f = finder.firstMiddle(MidNodeArray.of(values));
        return f == null ? "none" : String.valueOf(f.value);
    }

    private static int agreement(MiddleFinder finder, int rounds) {
        int agree = 0;
        java.util.Random random = new java.util.Random(1409L);
        for (int r = 0; r < rounds; r++) {
            int n = random.nextInt(9);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = random.nextInt(50);
            finder.reset();
            MidNode m = finder.middle(MidNodeArray.of(values));
            int want = MiddleOracle.middle(values);
            if ((m == null && want == -1) || (m != null && m.value == want)) agree++;
            finder.reset();
            MidNode fm = finder.firstMiddle(MidNodeArray.of(values));
            int wantFirst = MiddleOracle.firstMiddle(values);
            if ((fm == null && wantFirst == -1) || (fm != null && fm.value == wantFirst)) agree++;
            finder.reset();
            if (finder.isEven(MidNodeArray.of(values)) == MiddleOracle.isEven(values)) agree++;
        }
        return agree;
    }
}
