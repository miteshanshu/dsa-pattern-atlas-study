# Sorting + Duplicate Skipping

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Sort the values first, so that equal values sit next to each other. Then, at one position of the answer, the loop tries the values from the start position onward and skips a value that equals the value just tried at that same position. Two copies of a value lead to the same answers, because everything after that position is chosen from the same rest of the array, so the skip loses nothing and removes every repeated answer. The count follows: a value that appears k times can be used 0 to k times, so the number of distinct answers is the product over distinct values of k plus one. The [Include or Exclude](include-exclude.md) guide covers the loop itself, and [Include or Exclude Recursion](include-exclude-recursion.md) covers the same loop when a rule may refuse a value.

![Diagram: Sorting + Duplicate Skipping](../13-backtracking/diagrams/sorting-duplicate-skipping-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the values"] --> B
 B["Equal values are neighbours"] --> C
 C["Loop from the start position"] --> D
 D["Skip a value already tried"] --> E
 E["Recurse from the next index"] --> F
 F["Count is the product"]
```

</details>

## Recognition clues, uses and preconditions

Choose this when the input may hold repeated values and the answers are lists or sets whose order does not matter, so that two copies of a value would build the same answer twice. It also fits a problem that only needs a canonical key per answer, such as the set of letters of a word. The preconditions are that the answers are built in the order of the sorted values, and that the skip is applied at one position of the answer and not across the whole recursion. A problem whose answers must count each copy separately does not skip.

## Implementation contract

The template has `distinct(int[])` for every distinct subset, `repeatsAtSameLevel(int[], int, int)` for the skip test, and `count(int[])` for the closed count. A missing array, or one longer than 16 items for the subsets, throws `IllegalArgumentException`. The methods sort a copy, so the array of the caller is unchanged.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Template: sorting plus duplicate skipping. Sorting puts equal values next to each other, the loop at one position skips a value equal to the one just tried, and each distinct subset is then built once. */
public final class DuplicateSkippingTemplate {
    private DuplicateSkippingTemplate() { }

    /** Every distinct subset of the values, each built once. */
    public static List<List<Integer>> distinct(int[] values) {
        if (values == null || values.length > 16) throw new IllegalArgumentException("values missing or too many");
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        List<List<Integer>> out = new ArrayList<>();
        walk(sorted, 0, new ArrayList<>(), out);
        return out;
    }

    private static void walk(int[] values, int start, List<Integer> current, List<List<Integer>> out) {
        out.add(List.copyOf(current));
        for (int i = start; i < values.length; i++) {
            if (repeatsAtSameLevel(values, start, i)) continue;
            current.add(values[i]);
            walk(values, i + 1, current, out);
            current.remove(current.size() - 1);
        }
    }

    /** Whether the value at an index repeats one already tried at the same position. The values must be sorted. */
    public static boolean repeatsAtSameLevel(int[] values, int start, int index) {
        if (values == null || index <= start) return false;
        if (index >= values.length || start < 0) throw new IllegalArgumentException("index outside the values");
        return values[index] == values[index - 1];
    }

    /** The number of distinct subsets: the product over distinct values of its count plus one. */
    public static long count(int[] values) {
        if (values == null || values.length > 30) throw new IllegalArgumentException("values missing or too many");
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        long total = 1;
        int i = 0;
        while (i < sorted.length) {
            int j = i;
            while (j < sorted.length && sorted[j] == sorted[i]) j++;
            total *= (j - i + 1);
            i = j;
        }
        return total;
    }
}
```
