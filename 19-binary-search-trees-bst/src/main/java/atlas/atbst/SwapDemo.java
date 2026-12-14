package atlas.atbst;

import java.util.Arrays;

/** Prints the fifteenth row's lesson readings and both practice problems. */
public final class SwapDemo {

    private SwapDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        BstNode clean = BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
        BstNode broken = BstSwaps.exchange(clean, 20, 60);
        BstSwaps swaps = BstSwaps.of(broken).detect();
        System.out.println("broken order " + swaps.orderValues());
        System.out.println("broken inversions " + swaps.inversions() + " comparisons " + swaps.comparisons());
        System.out.println("broken first " + swaps.firstValue() + " second " + swaps.secondValue()
                + " adjacent " + swaps.adjacentPair());
        BstSwaps repaired = BstSwaps.of(swaps.repaired()).detect();
        System.out.println("repaired order " + repaired.orderValues() + " found " + repaired.found());

        BstNode chain = BstEngine.of(10, 20, 30).root();
        BstSwaps near = BstSwaps.of(BstSwaps.exchange(chain, 20, 30)).detect();
        System.out.println("near order " + near.orderValues() + " inversions " + near.inversions()
                + " first " + near.firstValue() + " second " + near.secondValue()
                + " adjacent " + near.adjacentPair());

        BstSwaps empty = BstSwaps.of(null).detect();
        System.out.println("empty comparisons " + empty.comparisons() + " inversions " + empty.inversions()
                + " found " + empty.found());

        BstSwaps.ArrayForm form = new BstSwaps.ArrayForm(new int[] {60, 30, 40, 50, 20, 70, 80});
        System.out.println("array inversions " + form.inversions() + " comparisons " + form.comparisons()
                + " first " + form.firstValue() + " second " + form.secondValue()
                + " repaired " + Arrays.toString(form.repaired()));

        System.out.println("98 clean " + Q98.isValidBST(clean) + " broken " + Q98.isValidBST(broken));
        System.out.println("501 modes " + Arrays.toString(Q501.findMode(clean)));
    }
}
