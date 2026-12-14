package atlas.sorting;

public final class HeapBoundaryDemo {
    private HeapBoundaryDemo() { }
    public static void main(String[] args) {
        int[] a = {4, 1, 7, 3, 2};
        for (HeapBoundary.Frame f : HeapBoundary.trace(a).frames())
            System.out.println(f.phase() + " active=" + f.active() + " " + f.values());
        ExtremumFrontier q = new ExtremumFrontier(new int[]{7, 3, 9}, ExtremumFrontier.Order.MAX);
        System.out.println(q.poll()); q.offer(8); System.out.println(q.poll());
    }
}
