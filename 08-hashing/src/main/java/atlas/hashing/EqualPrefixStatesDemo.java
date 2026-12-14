package atlas.hashing;

public final class EqualPrefixStatesDemo {
    private EqualPrefixStatesDemo() {}
    public static void main(String[] args) {
        int[] values = {2, -2, 0, 2, -2};
        System.out.println("quadratic zero-sum count = " + EqualPrefixStates.zeroSumByExtending(values));
        System.out.println("hash-frequency count = " + EqualPrefixStates.zeroSumByHashFrequency(values));
        System.out.println("ordered-frequency count = " + EqualPrefixStates.zeroSumByOrderedFrequency(values));
        System.out.println("binary balanced count = " + EqualPrefixStates.equalBinaryCounts(new int[]{0, 1, 0, 1}));
        System.out.println("ternary balanced count = " + EqualPrefixStates.equalTernaryCounts(new int[]{0, 1, 2, 0, 1, 2}));
        System.out.println("1221 disjoint pieces = " + new atlas.hashing.adapters.equalprefix.Balanced1221().balancedStringSplit("RLRRLLRLRL"));
        System.out.println("525 longest balanced span = " + new atlas.hashing.adapters.equalprefix.Contiguous525().findMaxLength(new int[]{0, 1, 0, 1}));
        System.out.println("1542 longest awesome span = " + new atlas.hashing.adapters.equalprefix.Awesome1542().longestAwesome("3242415"));
    }
}
