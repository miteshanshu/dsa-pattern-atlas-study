package atlas.twopointers;
import java.util.Arrays;
public final class OppositeEndsDemo {
    private OppositeEndsDemo() {}
    public static void main(String[] args) {
        int[] values = {2,5,6,8,11,15,21};
        System.out.println("sorted witness = " + OppositeEnds.sortedPair(values, 14));
        int[] reverse = OppositeEnds.reversedCopy(values);
        System.out.println("reverse copy = " + Arrays.toString(reverse));
        System.out.println("input unchanged = " + Arrays.toString(values));
        System.out.println("palindrome = " + OppositeEnds.isPalindrome(new int[]{7,2,7}));
        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println("enumerated container = " + OppositeEnds.containerByEnumeration(height));
        System.out.println("converging container = " + OppositeEnds.container(height));
    }
}
