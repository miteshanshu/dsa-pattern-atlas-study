package atlas.kpartition;

/**
 * Problem 2206: whether a list of 2 * n numbers can be split into n pairs of equal numbers. It is the smallest
 * form of the same question, a list split into equal groups of a fixed size, and it needs no search: a value can
 * only be paired with itself, so every value has to appear an even number of times.
 */
public final class EqualPairs2206 {
    public boolean divideArray(int[] nums) {
        int[] count = new int[501];
        for (int value : nums) {
            count[value]++;
        }
        for (int value = 1; value < count.length; value++) {
            if (count[value] % 2 != 0) {
                return false;
            }
        }
        return true;
    }
}
