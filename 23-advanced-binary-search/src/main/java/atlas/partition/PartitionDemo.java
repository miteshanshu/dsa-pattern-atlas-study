package atlas.partition;

/** Prints every number the chapter 23.14 pages quote. */
public final class PartitionDemo {

    private PartitionDemo() {
    }

    public static void main(String[] args) {
        System.out.println("median of 1,3 and 2: " + Median.findMedianSortedArrays(new int[] {1, 3}, new int[] {2}));
        System.out.println("median of 1,2 and 3,4: " + Median.findMedianSortedArrays(new int[] {1, 2}, new int[] {3, 4}));
        System.out.println("median of empty and 1: " + Median.findMedianSortedArrays(new int[] {}, new int[] {1}));

        int[] ridge = {1, 2, 3, 4, 5, 3, 1};
        Q1095.MountainArray first = mountain(ridge);
        System.out.println("q1095 first: " + Q1095.findInMountainArray(3, first));
        System.out.println("q1095 second: " + Q1095.findInMountainArray(4, mountain(ridge)));
        System.out.println("q1095 third: " + Q1095.findInMountainArray(3, mountain(new int[] {0, 1, 2, 4, 2, 1})));

        Q1237.CustomFunction sum = (x, y) -> x + y;
        var pairs = Q1237.findSolution(sum, 5);
        System.out.println("q1237 count for 5: " + pairs.size());
        System.out.println("q1237 first pair: " + pairs.get(0).get(0) + "," + pairs.get(0).get(1));
    }

    private static Q1095.MountainArray mountain(int[] values) {
        return new Q1095.MountainArray() {
            public int get(int index) {
                return values[index];
            }

            public int length() {
                return values.length;
            }
        };
    }
}
