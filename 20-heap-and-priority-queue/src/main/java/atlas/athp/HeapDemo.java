package atlas.athp;

import java.util.Arrays;

/** Prints the first row's lesson readings and both practice problems. */
public final class HeapDemo {

    private HeapDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        MinHeap lesson = MinHeap.of(50, 30, 70, 20, 40, 60, 80);
        System.out.println("lesson " + Arrays.toString(lesson.toArray()) + " holds "
                + lesson.invariantHolds() + " first break " + lesson.firstBreak());
        lesson.resetCounts();
        lesson.siftDown(0);
        System.out.println("root sift " + Arrays.toString(lesson.toArray()) + " holds "
                + lesson.invariantHolds() + " first break " + lesson.firstBreak()
                + " comparisons " + lesson.comparisons() + " swaps " + lesson.swaps());

        MinHeap ready = MinHeap.of(10, 20, 30, 40, 50);
        ready.resetCounts();
        ready.siftDown(0);
        System.out.println("ready " + Arrays.toString(ready.toArray()) + " comparisons "
                + ready.comparisons() + " swaps " + ready.swaps());

        MinHeap broken = MinHeap.of(30, 10, 20, 40, 50);
        broken.resetCounts();
        broken.siftDown(0);
        System.out.println("one break " + Arrays.toString(broken.toArray()) + " holds "
                + broken.invariantHolds() + " comparisons " + broken.comparisons()
                + " swaps " + broken.swaps());

        MinHeap deep = MinHeap.of(90, 20, 30, 40, 50, 60, 70);
        deep.resetCounts();
        deep.siftDown(0);
        System.out.println("two levels " + Arrays.toString(deep.toArray()) + " holds "
                + deep.invariantHolds() + " comparisons " + deep.comparisons()
                + " swaps " + deep.swaps());

        MinHeap leaf = MinHeap.of(1, 2, 3);
        leaf.resetCounts();
        leaf.siftDown(2);
        System.out.println("leaf comparisons " + leaf.comparisons() + " swaps " + leaf.swaps());

        System.out.println("indexes parent " + MinHeap.parent(3) + " left " + MinHeap.leftChild(3)
                + " right " + MinHeap.rightChild(3));

        Q2336 set = new Q2336();
        int first = set.popSmallest();
        int second = set.popSmallest();
        set.addBack(1);
        int again = set.popSmallest();
        System.out.println("2336 " + first + " " + second + " " + again);
        System.out.println("1962 first " + Q1962.minStoneSum(new int[] {5, 4, 9}, 2)
                + " second " + Q1962.minStoneSum(new int[] {4, 3, 6, 7}, 3));
    }
}
