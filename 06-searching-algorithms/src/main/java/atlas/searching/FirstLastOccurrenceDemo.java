package atlas.searching;

public final class FirstLastOccurrenceDemo {
    private FirstLastOccurrenceDemo() { }
    public static void main(String[] args) {
        int[] values = {1,3,3,3,8,12};
        var result = FirstLastOccurrence.direct(values, 0, values.length, 3);
        System.out.println(result);
        System.out.println(result.count());
        System.out.println(FirstLastOccurrence.direct(values, 0, values.length, 4));
        System.out.println(FirstLastOccurrence.inspect(values, 0, values.length, 3));
        System.out.println(FirstLastOccurrenceJudge.targetIndices(new int[]{1,2,5,2,3},2));
    }
}
