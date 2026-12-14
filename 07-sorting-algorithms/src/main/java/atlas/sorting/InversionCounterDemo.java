package atlas.sorting;

public final class InversionCounterDemo {
    private InversionCounterDemo() {}
    public static void main(String[] args) {
        int[] values = {3, -1, 3, 2, -1};
        var trace = InversionCounter.trace(values);
        for (var batch : trace.batches()) System.out.println(batch);
        System.out.println(trace.result());
        System.out.println("Original: " + java.util.Arrays.toString(values));
    }
}
