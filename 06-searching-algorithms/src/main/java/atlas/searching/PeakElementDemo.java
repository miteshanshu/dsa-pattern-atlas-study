package atlas.searching;

public final class PeakElementDemo {
    private PeakElementDemo() { }
    public static void main(String[] args) {
        int[] values = {1, 2, 1, 3, 5, 6, 4};
        System.out.println(PeakElement.linearIndex(values));
        System.out.println(PeakElement.index(values));
        System.out.println(PeakElement.trace(values).steps());
        System.out.println(PeakElementJudge.peakIndexInMountainArray(new int[]{0, 10, 5, 2}));
        System.out.println(PeakElement.linearIndex(new int[]{1, 2, 2, 1}));
    }
}
