package atlas.sorting;

import java.util.List;

public final class MultiKeyOrderingDemo {
    private MultiKeyOrderingDemo() { }
    public static void main(String[] args) {
        var rows = List.of(new MultiKeyOrdering.Row(2, 90, "b"),
                new MultiKeyOrdering.Row(1, 70, "z"),
                new MultiKeyOrdering.Row(1, 90, "c"),
                new MultiKeyOrdering.Row(1, 90, "a"));
        var result = MultiKeyOrdering.measured(rows, MultiKeyOrdering.Tie.LABEL_ASCENDING);
        System.out.println(result.rows());
        for (var decision : result.decisions()) System.out.println(decision);
    }
}
