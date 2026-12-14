package atlas.atheap;

/** Prints the lesson on both heaps, their counts, and the official examples of the two problems. */
public final class HeapDemo {
    private HeapDemo() {}

    public static void main(String[] args) {
        int[] script = {5, 3, 8, 1, 9, 2};
        MinHeap min = new MinHeap(4);
        MaxHeap max = new MaxHeap(4);
        HeapOracle oracle = new HeapOracle();
        for (int value : script) {
            min.offer(value);
            max.offer(value);
            oracle.offerMin(value);
            oracle.offerMax(value);
        }
        System.out.println("script  " + script.length + " values, block " + min.capacity() + " cells");
        System.out.println("roots   min " + min.peek() + " " + oracle.peekMin() + " max " + max.peek() + " " + oracle.peekMax());
        StringBuilder mins = new StringBuilder();
        StringBuilder maxs = new StringBuilder();
        while (!min.isEmpty()) {
            mins.append(min.poll()).append(' ');
            maxs.append(max.poll()).append(' ');
        }
        System.out.println("polled  min " + mins.toString().trim() + " | max " + maxs.toString().trim());
        System.out.println("counts  min " + min.stats());
        System.out.println("counts  max " + max.stats());
        Q2558 gifts = new Q2558();
        System.out.println("2558    " + gifts.pickGifts(new int[] {25, 64, 9, 4, 100}, 4) + " "
                + gifts.pickGifts(new int[] {1, 1, 1, 1}, 4));
        Q1642 climb = new Q1642();
        System.out.println("1642    " + climb.furthestBuilding(new int[] {4, 2, 7, 6, 9, 14, 12}, 5, 1) + " "
                + climb.furthestBuilding(new int[] {4, 12, 2, 7, 3, 18, 20, 3, 19}, 10, 2) + " "
                + climb.furthestBuilding(new int[] {14, 3, 19, 3}, 17, 0));
    }
}
