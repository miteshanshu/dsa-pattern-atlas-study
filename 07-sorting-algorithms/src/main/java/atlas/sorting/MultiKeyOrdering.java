package atlas.sorting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/** Group ascending, score descending, then an explicit tie policy. */
public final class MultiKeyOrdering {
    private MultiKeyOrdering() { }
    public enum Tie { INPUT_ORDER, LABEL_ASCENDING }
    public record Row(int group, long score, String label) { }
    public record Indexed(Row row, int sourceIndex) { }
    public record Decision(int leftIndex, int rightIndex, String field, int sign) { }
    public record Result(List<Row> rows, List<Decision> decisions, long comparisons) {
        public Result {
            rows = List.copyOf(rows);
            decisions = List.copyOf(decisions);
        }
    }

    public static Comparator<Row> comparator(Tie tie) {
        Objects.requireNonNull(tie, "tie");
        Comparator<Row> order = Comparator.comparingInt(Row::group)
                .thenComparing(Comparator.comparingLong(Row::score).reversed());
        if (tie == Tie.LABEL_ASCENDING) {
            order = order.thenComparing(Row::label,
                    Comparator.nullsLast(Comparator.naturalOrder()));
        }
        return order;
    }

    public static List<Row> sorted(List<Row> input, Tie tie) {
        List<Row> copy = checkedCopy(input);
        copy.sort(comparator(tie));
        return List.copyOf(copy);
    }

    /** Stable insertion is a direct small-input reference with the same tie contract. */
    public static List<Row> insertion(List<Row> input, Tie tie) {
        List<Row> copy = checkedCopy(input);
        Comparator<Row> order = comparator(tie);
        for (int i = 1; i < copy.size(); i++) {
            Row next = copy.get(i);
            int j = i;
            while (j > 0 && order.compare(next, copy.get(j - 1)) < 0) {
                copy.set(j, copy.get(j - 1));
                j--;
            }
            copy.set(j, next);
        }
        return List.copyOf(copy);
    }

    /** Sort least important fields first. Every individual pass must be stable. */
    public static List<Row> stablePasses(List<Row> input, Tie tie) {
        Objects.requireNonNull(tie, "tie");
        List<Row> copy = checkedCopy(input);
        if (tie == Tie.LABEL_ASCENDING) {
            copy.sort(Comparator.comparing(Row::label,
                    Comparator.nullsLast(Comparator.naturalOrder())));
        }
        copy.sort(Comparator.comparingLong(Row::score).reversed());
        copy.sort(Comparator.comparingInt(Row::group));
        return List.copyOf(copy);
    }

    /** Source indices make even complete ties explicit. Trace is limited to 32 rows. */
    public static Result measured(List<Row> input, Tie tie) {
        Objects.requireNonNull(tie, "tie");
        List<Row> copy = checkedCopy(input);
        List<Indexed> indexed = new ArrayList<>();
        for (int i = 0; i < copy.size(); i++) indexed.add(new Indexed(copy.get(i), i));
        Comparator<Row> order = comparator(tie);
        List<Decision> decisions = new ArrayList<>();
        long[] comparisons = {0};
        indexed.sort((a, b) -> {
            comparisons[0]++;
            int value = order.compare(a.row(), b.row());
            int result = value != 0 ? value : Integer.compare(a.sourceIndex(), b.sourceIndex());
            if (copy.size() <= 32) {
                decisions.add(new Decision(a.sourceIndex(), b.sourceIndex(),
                        decidingField(a.row(), b.row(), tie), Integer.signum(result)));
            }
            return result;
        });
        List<Row> rows = new ArrayList<>();
        for (Indexed item : indexed) rows.add(item.row());
        return new Result(rows, decisions, comparisons[0]);
    }

    private static String decidingField(Row a, Row b, Tie tie) {
        if (a.group() != b.group()) return "group";
        if (a.score() != b.score()) return "score";
        if (tie == Tie.LABEL_ASCENDING && !Objects.equals(a.label(), b.label())) return "label";
        return "sourceIndex";
    }

    private static List<Row> checkedCopy(List<Row> input) {
        Objects.requireNonNull(input, "input");
        List<Row> copy = new ArrayList<>(input.size());
        for (Row row : input) copy.add(Objects.requireNonNull(row, "row"));
        return copy;
    }
}
