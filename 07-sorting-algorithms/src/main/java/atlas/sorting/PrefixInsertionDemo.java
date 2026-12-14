package atlas.sorting;

public final class PrefixInsertionDemo {
    private PrefixInsertionDemo() { }
    public static void main(String[] args) {
        int[] values = {4, 2, 3, 2};
        var trace = PrefixInsertion.trace(values);
        for (var pass : trace.passes()) {
            System.out.println("insert " + pass.key() + " at " + pass.insertionIndex()
                    + ": " + pass.after() + ", comparisons=" + pass.comparisons()
                    + ", shifts=" + pass.shifts());
        }
        System.out.println(trace.stats());
    }
}
