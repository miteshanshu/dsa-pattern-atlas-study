package atlas.sorting;
import java.util.Arrays;
public final class FrequencyOrderingDemo {
    private FrequencyOrderingDemo() { }
    public static void main(String[] args) {
        int[] values = {4, 2, 4, 7, 2, 4, 9};
        var direction = FrequencyOrdering.Direction.DECREASING;
        var tie = FrequencyOrdering.Tie.FIRST_APPEARANCE;
        System.out.println("Counted: " + FrequencyOrdering.trace(values, direction, tie).countedInFirstAppearanceOrder());
        System.out.println("Ranked: " + FrequencyOrdering.trace(values, direction, tie).ranked());
        System.out.println("Expanded: " + Arrays.toString(FrequencyOrdering.sorted(values, direction, tie)));
    }
}
