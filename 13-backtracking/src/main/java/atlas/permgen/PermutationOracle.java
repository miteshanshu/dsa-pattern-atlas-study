package atlas.permgen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * A second way to write down every arrangement, used only by the tests: start from the empty
 * arrangement and insert each value into every open slot. Equal values collapse in a set, which
 * gives the answers of the repeating case without any skipping rule.
 */
public final class PermutationOracle {
    private PermutationOracle() { }

    /** Every arrangement of the values, built by inserting one value at a time into every slot. */
    public static List<List<Integer>> byInsertion(int[] values) {
        List<List<Integer>> open = new ArrayList<>();
        open.add(new ArrayList<>());
        for (int value : values) {
            List<List<Integer>> next = new ArrayList<>();
            for (List<Integer> partial : open) {
                for (int slot = 0; slot <= partial.size(); slot++) {
                    List<Integer> longer = new ArrayList<>(partial);
                    longer.add(slot, value);
                    next.add(longer);
                }
            }
            open = next;
        }
        return open;
    }

    /** The different arrangements of values that may repeat, as a set of lists in sorted order. */
    public static List<List<Integer>> distinctByInsertion(int[] values) {
        Set<List<Integer>> seen = new LinkedHashSet<>(byInsertion(values));
        List<List<Integer>> out = new ArrayList<>(seen);
        out.sort((one, other) -> text(one).compareTo(text(other)));
        return out;
    }

    /** The arrangements as sorted text, so two runs can be compared whatever order they used. */
    public static List<String> sortedText(List<List<Integer>> permutations) {
        List<String> out = new ArrayList<>();
        for (List<Integer> one : permutations) {
            out.add(one.toString());
        }
        out.sort(null);
        return out;
    }

    /** One arrangement written as text, used only for sorting. */
    public static String text(List<Integer> values) {
        return Arrays.toString(values.toArray());
    }
}
