package atlas.mergek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Runs the lesson chains through every route and prints what each route did. */
public final class MergeKDemo {
    public static void main(String[] args) {
        KWayMerger merger = new KWayMerger();
        int[][] lesson = {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}};

        merger.reset();
        KNode heap = merger.mergeHeap(KNodeArray.chains(lesson));
        System.out.println("heap route " + KNodeArray.text(heap)
                + " polls=" + merger.polls() + " pushes=" + merger.pushes() + " writes=" + merger.writes());

        merger.reset();
        KNode divided = merger.mergeDivide(KNodeArray.chains(lesson));
        System.out.println("divide route " + KNodeArray.text(divided)
                + " comparisons=" + merger.comparisons() + " writes=" + merger.writes());

        merger.reset();
        KNode sequential = merger.mergeSequential(KNodeArray.chains(lesson));
        System.out.println("sequential route " + KNodeArray.text(sequential)
                + " comparisons=" + merger.comparisons() + " writes=" + merger.writes());

        merger.reset();
        KNode oneChain = merger.mergeHeap(KNodeArray.chains(new int[]{2, 3}));
        System.out.println("one chain " + KNodeArray.text(oneChain) + " polls=" + merger.polls());

        merger.reset();
        KNode empty = merger.mergeHeap(new ArrayList<>());
        System.out.println("no chains " + (empty == null ? "null" : KNodeArray.text(empty)) + " polls=" + merger.polls());

        merger.reset();
        KNode emptyInside = merger.mergeHeap(KNodeArray.chains(new int[]{}, new int[]{4, 5}, new int[]{}));
        System.out.println("empty chains inside " + KNodeArray.text(emptyInside) + " polls=" + merger.polls());

        merger.reset();
        KNode ties = merger.mergeHeap(KNodeArray.chains(new int[]{1, 1}, new int[]{1, 2}));
        System.out.println("ties " + KNodeArray.text(ties) + " polls=" + merger.polls());

        List<int[]> lists = new ArrayList<>();
        lists.add(new int[]{4, 10, 15, 24, 26});
        lists.add(new int[]{0, 9, 12, 20});
        lists.add(new int[]{5, 18, 22, 30});
        System.out.println("632 first example -> " + Arrays.toString(SmallestRange632.smallestRange(lists)));
        List<int[]> same = new ArrayList<>();
        same.add(new int[]{1, 2, 3});
        same.add(new int[]{1, 2, 3});
        same.add(new int[]{1, 2, 3});
        System.out.println("632 second example -> " + Arrays.toString(SmallestRange632.smallestRange(same)));

        System.out.println("1439 k=5 -> " + KthSmallestSum1439.kthSmallest(new int[][]{{1, 3, 11}, {2, 4, 6}}, 5));
        System.out.println("1439 k=9 -> " + KthSmallestSum1439.kthSmallest(new int[][]{{1, 3, 11}, {2, 4, 6}}, 9));
        System.out.println("1439 three rows k=7 -> " + KthSmallestSum1439.kthSmallest(new int[][]{{1, 10, 10}, {1, 4, 5}, {2, 3, 6}}, 7));
    }
}
