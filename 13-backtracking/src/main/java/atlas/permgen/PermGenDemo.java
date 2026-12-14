package atlas.permgen;

import java.util.Arrays;
import java.util.List;

/** Prints the arrangements of a small set, the two ways to build them, and the three practice answers. */
public final class PermGenDemo {
    private PermGenDemo() { }

    public static void main(String[] args) {
        int[] values = {1, 2, 3};
        Permutations.Result swapped = Permutations.bySwapping(values);
        Permutations.Result marked = Permutations.byUsedArray(values);
        System.out.println("values " + Arrays.toString(values));
        System.out.println("by swapping " + swapped.permutations());
        System.out.println("by used array " + marked.permutations());
        System.out.println("same answers " + PermutationOracle.sortedText(swapped.permutations())
                .equals(PermutationOracle.sortedText(marked.permutations())));
        System.out.println("calls " + swapped.calls() + " and " + marked.calls()
                + ", deepest placed " + swapped.depth() + ", count " + Permutations.countDistinct(3));

        int[] repeated = {1, 1, 2};
        System.out.println("repeating " + Arrays.toString(repeated) + " gives "
                + PermutationOracle.sortedText(Permutations.distinctByUsedArray(repeated).permutations()));
        System.out.println("swapping form agrees " + PermutationOracle.sortedText(
                Permutations.distinctBySwapping(repeated).permutations()).equals(
                PermutationOracle.sortedText(Permutations.distinctByUsedArray(repeated).permutations())));

        String steps = "IDID";
        System.out.println("942 " + steps + " -> " + Arrays.toString(DiStringMatch.diStringMatch(steps)));
        System.out.println("667 n=3 k=2 -> " + Arrays.toString(BeautifulArrangementII.constructArray(3, 2))
                + " gaps " + BeautifulArrangementII.gapSizes(BeautifulArrangementII.constructArray(3, 2)));
        System.out.println("903 DID -> " + DiPermutations.countValid("DID")
                + " and by brute " + DiPermutations.countValidByBrute("DID"));

        List<List<Integer>> four = Permutations.byUsedArray(new int[] {1, 2, 3, 4}).permutations();
        System.out.println("four values give " + four.size() + " arrangements, first " + four.get(0));
    }
}
