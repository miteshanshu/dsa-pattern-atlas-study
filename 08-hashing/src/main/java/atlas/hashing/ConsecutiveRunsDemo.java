package atlas.hashing;

public final class ConsecutiveRunsDemo {
    private ConsecutiveRunsDemo() {}
    public static void main(String[] args) {
        for (int[] values : new int[][]{{100,4,200,1,3,2},{1,0,1,2},{},{Integer.MAX_VALUE,Integer.MIN_VALUE}}) {
            System.out.println(java.util.Arrays.toString(values) + " -> " + ConsecutiveRuns.measure(values));
            System.out.println("sorted-copy length: " + ConsecutiveRuns.bySortingCopy(values));
        }
    }
}
