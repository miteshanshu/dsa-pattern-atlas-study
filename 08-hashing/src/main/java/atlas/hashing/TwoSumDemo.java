package atlas.hashing;
public final class TwoSumDemo {
    private TwoSumDemo() { }
    public static void main(String[] args) {
        int[] a={2,3,3,4};
        System.out.println("prefix = "+TwoSum.byComplement(a,6).orElseThrow());
        System.out.println("sorted copy = "+TwoSum.bySortedCopy(a,6).orElseThrow());
        System.out.println("one 3 reused = "+TwoSum.byComplement(new int[]{3},6));
        System.out.println("wrapped sum rejected = "+TwoSum.byComplement(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE},-2));
        System.out.println("same average = "+new TwoSum805().splitArraySameAverage(new int[]{1,2,3,4,5,6,7,8}));
    }
}
