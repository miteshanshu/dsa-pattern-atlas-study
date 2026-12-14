package atlas.hashing;

public final class FindDuplicatesDemo {
    private FindDuplicatesDemo() { }
    public static void main(String[] args) {
        int[] values = {8, 3, 3, 8, 3, -1, -1};
        System.out.println("first repeat: " + FindDuplicates.firstByMap(values));
        System.out.println("any repeat: " + FindDuplicates.anyBySet(values));
        System.out.println("second-arrival order: " + FindDuplicates.distinctRepeatedBySets(values));
        System.out.println("first-arrival counts: " + FindDuplicates.repeatedCounts(values));
    }
}
