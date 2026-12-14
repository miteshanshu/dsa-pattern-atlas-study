package atlas.productself;

import java.util.Arrays;

/** Prints the worked example used by the lesson, so the page numbers come from a run. */
public final class ProductExceptSelfDemo {
    public static void main(String[] args) {
        int[] a = {3, 2, 5, 4};
        System.out.println("a=" + Arrays.toString(a));
        System.out.println("pre=" + Arrays.toString(ProductExceptSelf.prefixProducts(a)) + " suf=" + Arrays.toString(ProductExceptSelf.suffixProducts(a)));
        System.out.println("except=" + Arrays.toString(ProductExceptSelf.exceptSelf(a)) + " oracle=" + Arrays.toString(ProductExceptSelfOracle.exceptSelf(a)));
        int[] z = {2, 0, 3, 4};
        System.out.println("zero=" + Arrays.toString(ProductExceptSelf.exceptSelf(z)) + " division=" + Arrays.toString(ProductExceptSelf.exceptSelfByDivision(z)));
        int[] zz = {2, 0, 3, 0};
        System.out.println("twoZeros=" + Arrays.toString(ProductExceptSelf.exceptSelf(zz)));
        int[] s = {-1, 2, -3, 4, 3};
        System.out.println("sign=" + ProductExceptSelf.signOfProduct(s) + " oracle=" + ProductExceptSelfOracle.signOfProduct(s));
        ProductOfNumbers stream = new ProductOfNumbers();
        for (int v : new int[] {3, 0, 2, 5, 4}) stream.add(v);
        System.out.println("last2=" + stream.getProduct(2) + " last3=" + stream.getProduct(3) + " last4=" + stream.getProduct(4));
        int[] b = {1, 3, 2, 5, 4, 6, 7};
        System.out.println("beauty=" + ProductExceptSelf.beautySum(b) + " oracle=" + ProductExceptSelfOracle.beautySum(b));
    }
}
