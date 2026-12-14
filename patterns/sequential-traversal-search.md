# Sequential Traversal: carry a proved prefix

[Linear search](../06-searching-algorithms/notes/01-linear-search.md) · [Searching](../06-searching-algorithms/README.md) · [Repository](../README.md)

This is the exact technique name for source row 06.01. I use it when an element can be tested directly but the data gives no safe rule for skipping the next element. The state is small: the next position and whatever the required answer needs to remember.

## Recognition and preconditions

An unsorted collection, a single membership question, a first qualifying record, or a list of every matching position suggests a scan. Random access is convenient for arrays, but sequential traversal also applies to iterators. The implementation here uses `int[]` and stable positions. If the collection changes while I traverse it, the prefix proof may no longer describe the same input.

The predicate must match the question. Here it is equality against an `int`, with a constant-time test. A scan of objects with expensive predicates has a different total cost. I cannot call the whole algorithm `O(n)` while hiding an unbounded check at every position.

## Invariant and template

At loop entry, all positions before `i` have been processed exactly once. For first search they are proved misses. For count, the accumulator is exactly the number of matches there. For all indices, the output contains exactly those matching positions, in increasing order. Initialization is the empty prefix. One test extends the prefix by one position. Termination gives the complete answer unless an early return already proves the required first match.

The [compiled generic template](../06-searching-algorithms/src/main/java/atlas/searching/LinearSearch.java) supplies first, last, all and count methods. This is the exact Java source, including the separate sorted-rank and word-membership variants discussed in the worked examples.

## Template implementation

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Sequential scans over original positions, plus explicitly sorted-rank tasks. */
public final class LinearSearch {
    private LinearSearch() { }

    public record FirstMatch(int index, int comparisons) {
        public FirstMatch {
            if (index < -1 || comparisons < 0 || (index >= 0 && comparisons != index + 1))
                throw new IllegalArgumentException("invalid first-match observation");
        }
    }

    /** Comparisons count only equality tests against target. */
    public static FirstMatch inspectFirst(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) return new FirstMatch(i, i + 1);
        }
        return new FirstMatch(-1, values.length);
    }

    public static int firstIndex(int[] values, int target) {
        return inspectFirst(values, target).index();
    }

    public static int lastIndex(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        for (int i = values.length - 1; i >= 0; i--) {
            if (values[i] == target) return i;
        }
        return -1;
    }

    public static List<Integer> allIndices(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        List<Integer> answer = new ArrayList<>();
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) answer.add(i);
        }
        return List.copyOf(answer);
    }

    public static int count(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int answer = 0;
        for (int value : values) if (value == target) answer++;
        return answer;
    }

    /** Baseline for a different contract: positions AFTER sorting, not source indices. */
    public static List<Integer> sortedTargetIndicesBySorting(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        return allIndices(sorted, target);
    }

    /** Sorted equal values occupy the rank interval [less, less + equal). */
    public static List<Integer> sortedTargetIndicesByCounting(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int less = 0, equal = 0;
        for (int value : values) {
            if (value < target) less++;
            else if (value == target) equal++;
        }
        List<Integer> answer = new ArrayList<>();
        for (int i = less; i < less + equal; i++) answer.add(i);
        return List.copyOf(answer);
    }

    /** Generic UTF-16-unit membership. Empty words and empty arrays are allowed. */
    public static List<Integer> wordsContaining(String[] words, char target) {
        Objects.requireNonNull(words, "words");
        for (String word : words) Objects.requireNonNull(word, "word");
        List<Integer> answer = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == target) {
                    answer.add(i);
                    break;
                }
            }
        }
        return List.copyOf(answer);
    }
}
```

![Diagram: Sequential search reasoning](diagrams/sequential-traversal-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start: processed region is empty"] --> H{"More values?"}
 H -->|Yes| B["Read next value"]
 H -->|No| I["Return collected answer or absence"]
 B --> C{"Does it match?"}
 C -->|No| D["Extend proved region"]
 C -->|Yes| E{"Required result?"}
 E -->|First in this direction| F["Return current position"]
 E -->|All or count| G["Record contribution"]
 G --> D
 D --> H
```

</details>

For target `4` in `[7, 4, 4]`, iteration `0` rejects `7`. Iteration `1` proves the first match. First-index search returns `1`. All-match search saves `1`, continues, saves `2`, then returns `[1, 2]`. Counting returns `2`. Reverse search starts at `2` and returns `2` immediately. The meaning of the processed region changes with direction, but the proof has the same shape.

## Choosing the stopping rule

A first-match scan has nothing left to prove after its first equality. An all-match scan does: another equal value may still be unread. A last-match scan from the front must either continue and overwrite the saved index or switch direction. Reversing direction is valid because the query asks for a maximum position, not the chronological first observation in a stream.

Best-case first/last time is constant for a nonempty array. Worst-case time is `Theta(n)`. All/count read every element. First/last/count use constant auxiliary state. All-match output and the immutable-copy step use `O(k)` memory for `k` answers. See [the trace](../worked-examples/linear-search-prefix-and-stop.md) for actual equality counts, not a guessed average.

## Variants and failure conditions

A stream may not support reverse traversal. Remember the latest matching position while consuming it instead. A generic predicate may have side effects, so changing traversal order can change behaviour; this library only compares values. A sorted sequence permits extra arguments about discarded ranges, but those belong to binary search and require an order invariant. Unsorted data does not support that shortcut.

If the query asks for sorted ranks, use [the counting derivation](../worked-examples/linear-search-sorted-ranks.md), not original indices. If it asks whether each word contains a letter, scan words and stop each inner scan at its first equality. Do not stop the entire outer scan. If the query repeats often, compare preprocessing cost with saved work before building a data structure.

An off-by-one bound, an incorrect absence sentinel and an early return in an all-match query are different bugs. Test them separately. The [practice](../problem-sets/linear-search-practice.md) requires choosing between two such contracts. The [comparison](../comparisons/linear-search-scan-sort-and-index.md) explains when a more elaborate method is actually useful.
