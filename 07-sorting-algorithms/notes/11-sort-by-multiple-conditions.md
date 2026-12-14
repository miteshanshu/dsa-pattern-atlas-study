# Sort by Multiple Conditions

[Sorting chapter](../README.md) | [Repository root](../../README.md)

## Decide which difference matters first

Suppose each row has a group, a score and a label. I want smaller groups first, higher scores inside one group, and alphabetical labels when both numbers tie. These conditions are not votes. A smaller group wins even when its score is worse. The score is consulted only when the groups are equal. The label is consulted only when both earlier fields are equal.

The PDF maps this row to **Custom Comparator; Tie-Breaking**. The main pattern is a lexicographic decision: compare the most important key, stop on a difference, and otherwise move to the next key. It applies to rankings, logs, schedules and geometric reductions where equal primary keys need a deliberate secondary order.

Read [merge sort](04-merge-sort.md) for stable merging, [insertion sort](03-insertion-sort.md) for the direct baseline, and [sort by frequency](10-sort-by-frequency.md) for a different task that first groups occurrences. This row sorts individual records. It does not count or merge repeated records. Sort Nearly Sorted Array is the next source row and remains unfinished.

![Diagram: 11-sort-by-multiple-conditions](../diagrams/11-sort-by-multiple-conditions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Compare group ascending<br/>If different, return this sign"] --> B["Only tied groups continue<br/>Compare score descending"]
 B --> C["If scores differ, return sign<br/>Only tied scores continue"]
 C --> D["Label tie policy: compare labels<br/>Null label after non-null"]
 D --> E["All requested keys tie<br/>Retain source order"]
```

</details>

## Start with a complete comparison rule

Write the contract before writing the comparator. For this library it is group ascending, score descending, then either retain input order or compare labels ascending with null labels last. Empty input is valid. A null list or null row is rejected. A row's nullable label is a separate case from a missing row.

A direct insertion sort grows an ordered prefix. Remove the next row conceptually, shift every larger predecessor right, and insert it into the gap. Shift only when the new row is strictly smaller. If it ties, leave the older row first. This gives the same stable tie policy as the faster method and makes a useful independent implementation for small inputs. It takes O(n²) row comparisons and shifts in the worst case, but O(n) comparisons on already ordered input. The library copies the input, so even this baseline uses O(n) storage rather than claiming an in-place API.

## Compose the keys in priority order

The main comparator uses `comparingInt(Row::group)`, then a reversed **score-only** comparator. The optional label comparator uses `nullsLast(naturalOrder())`. Reversing the entire finished chain would make groups descending as well. That would be a different contract.

`Integer.compare` and `Long.compare`, including their use through primitive comparator factories, avoid subtraction overflow. `MAX_VALUE - MIN_VALUE` is not a safe way to determine which signed number is larger. Negating a score is also unsafe for `Long.MIN_VALUE`. Reverse the comparison rather than transforming the data into a value that might not fit.

The public comparator with `INPUT_ORDER` deliberately returns zero for rows whose groups and scores tie even if their labels differ. It does not read input positions. The stable sort retains their existing order. With `LABEL_ASCENDING`, equal group, score and label values tie. Neither comparator removes rows. A zero comparison is a sorting equivalence class, not a command to deduplicate.

## Stability and an explicit final key

The [tie-policy guide](../comparisons/stability-and-explicit-ties.md) separates two ideas. A stable sort preserves the relative order that equal rows already have. An explicit source index makes that order part of the comparator itself. The measured method decorates each row with its original index and uses that index only after every requested key ties. Both methods give the same returned order here.

Stability cannot recover an earlier order that was lost before sorting. If rows came from an unordered source, retaining its encounter order is not the same as retaining an earlier arrival order. Store an arrival sequence if that is the required final key. Do not quietly add label order merely to make output look tidy when the contract says to retain input order.

## Why the order is correct

Each individual key comparison is lawful. For two rows, the first differing requested key decides their relative order, and later keys cannot override it. Reversing only the score order preserves its comparison laws. Lexicographic composition of these fixed orders is transitive and has symmetric signs. Rows in the same zero class compare the same way against a third row.

The sort then orders all copied rows by that comparator. Its stability retains source order for whole-comparator ties. The measured method reaches the same tie order by its final source index. No method changes a row's fields, drops rows or changes the caller's list. Immutable records with primitive fields and immutable String labels keep comparison keys fixed while the sort runs.

## Runnable Java implementation

`sorted` is the ordinary API. `insertion` is the direct reference. `stablePasses` is an alternative using separate stable sorts, not a preprocessing stage for `sorted`. `measured` records actual comparison decisions for at most 32 input rows. Above 32 rows it still counts comparisons but retains no decision list. This bound keeps teaching traces from becoming an unbounded extra output.


```java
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
```


The [demo](../src/main/java/atlas/sorting/MultiKeyOrderingDemo.java) prints the result and actual decision records. After building, run `java -cp 07-sorting-algorithms/target/classes atlas.sorting.MultiKeyOrderingDemo` from the repository root. The [worked ledger](../worked-examples/multiple-key-decision-ledger.md) explains the order without relying on one sorting implementation's comparison schedule.

## Dry run

For rows A=(2,90,b), B=(1,70,z), C=(1,90,c), D=(1,90,a), compare groups first. B, C and D all precede A. Inside group 1, score 90 precedes score 70, so C and D precede B. Their labels break the remaining tie, giving D, C, B, A. If the policy is `INPUT_ORDER`, C stays before D instead, giving C, D, B, A.

A different algorithm may compare different pairs along the way and still produce exactly this order. The measured comparison count is evidence about that run, not a fixed formula for every input or Java implementation.

## Costs and boundaries

For fixed numeric keys, the composed comparison takes O(1) time. Label comparison can inspect up to L UTF-16 code units, so the label-enabled sort has `O(n log n * (1 + L))` worst-case character work under the comparison-sort bound. Short-circuiting often avoids the label entirely. Do not call the cost O(n log n) regardless of an unbounded number or length of keys. For k arbitrary fixed-cost keys, a comparison can cost O(k).

The ordinary sort uses O(n) copied references, returned references and sort workspace in this implementation, excluding already existing immutable rows and strings. Copying references does not copy their text. The measured method also creates O(n) indexed records. Its retained decision list is limited to inputs of size at most 32, with O(n log n) decisions within that bounded domain. The input-order policy ignores labels, so its comparisons have no string-length factor.

Separate stable passes perform label first when requested, score second, group last. For a fixed number of keys the asymptotic bound is the same, but there are several sorting passes. Least important first is essential. Sorting group first and then score lets the last score sort destroy the primary grouping.

## Recognition and failure conditions

Use this pattern when the statement names priorities such as “smallest count, then lowest index” or “content first, identifier on ties.” Ask whether a tie should preserve input order, use another field, or represent genuine equivalence. Check numeric direction separately for every field.

Do not add comparator results together. A positive primary result and negative secondary result can cancel. Do not use a cyclic “rock beats scissors” preference as a sort order. Do not read changing scores from a mutable map during the sort. Contract violations may go undetected or produce an exception; an exception is not guaranteed. The [law guide](../comparisons/lexicographic-order-contracts.md) gives concrete failures and tests.

A multi-key sort may only prepare the next algorithm. [Russian Doll Envelopes](../solutions/multiple-conditions-354.md) still needs a strict increasing-subsequence computation after its special tie order. Sorting is not itself the nesting answer. Range queries, frequent rank updates and top-k selection may call for different data structures or algorithms.

## Edge cases and checks

Test an empty list, one row, all primary keys equal, all numeric keys equal, exact duplicates, null labels and signed integer/long extremes. Verify original object order among full ties, no input mutation, and no mutable result list. Check the trace boundary at 32 and 33 rows. Compare all three sorting alternatives with a direct selection oracle, then test sign symmetry, transitivity and consistent zero classes independently.

The [tests](../src/test/java/atlas/sorting/MultiKeyOrderingTest.java) use 6000 seeded lists, both tie policies, signed boundary triples and a 100000-row library case. Native practice is checked separately against independent oracles and maximum-size cases. Passing those checks does not claim a personal solve or an online submission.

## Practice, questions and revision

The [practice route](../problem-sets/multiple-conditions-practice.md) has Easy 1337 row strength, Medium 937 log order and Hard 354 envelopes, with increasing hints and original solutions.

Why does reversing only the score comparator differ from reversing the completed chain? Why can two unequal records compare as zero? Why do stable passes run in the reverse priority order? Why must equal-width envelopes have descending heights before strict LIS? What changes when label length is not bounded?

For revision, state the key priorities and directions before reading code. Return the first nonzero comparison. Treat whole-comparator ties deliberately. Keep keys fixed, avoid arithmetic shortcuts, and account for the cost of comparing the keys themselves.
