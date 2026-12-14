# Used-Array Permutations

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Build a path one item at a time, and keep a flag for each item that the path holds. A call tries each item that is not flagged, flags it, adds it to the path, calls, removes it and clears the flag. When the path holds every item, it is one permutation. The flag is set before the call and cleared after it, so a child sees the flag and the next sibling does not. Each call at depth `k` makes `n - k` children that differ in the item added, so every permutation is reached once. For repeated values, sort the items and skip an item that equals the one before it when that one is not flagged. Copies then enter the path in order, and each distinct permutation is made once.

## Recognition clues, uses and preconditions

Choose this when the statement asks for every ordering, the count of orderings, or the number of sequences of any length, and the items are few. It fits when the input should stay in order, when each path of every length matters, and when a refusal test compares an item with the last one placed. The preconditions are at most about 9 items, and sorted items for the skip rule. The skip rule needs the sort. It must test the flag of the item before, and not the flag of the item itself.

## Implementation contract

The template lists every permutation of at most 8 items in the order of their positions, and lists the distinct permutations of items that repeat, in sorted order. It rejects a missing array and more than 8 items with an `IllegalArgumentException`. The records are copies, and the input array is not changed.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Template: generate permutations with a used array. A call extends the path by each unused item, marks it used while the path holds it, and clears the mark when the call returns. The distinct form sorts the items and skips an item that equals the one before it when that one is not used. */
public final class UsedArrayTemplate {
    /** The most items accepted, so the n! permutations stay small. */
    public static final int MAX_ITEMS = 8;

    private UsedArrayTemplate() { }

    /** Every permutation, in the order of the positions of the items. */
    public static List<List<Integer>> all(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        extend(items, new boolean[items.length], new ArrayList<>(), found, false);
        return found;
    }

    /** Every distinct permutation of items that may repeat, in sorted order. */
    public static List<List<Integer>> distinct(int[] items) {
        check(items);
        int[] sorted = items.clone();
        Arrays.sort(sorted);
        List<List<Integer>> found = new ArrayList<>();
        extend(sorted, new boolean[sorted.length], new ArrayList<>(), found, true);
        return found;
    }

    private static void extend(int[] items, boolean[] used, List<Integer> path, List<List<Integer>> found, boolean skipCopies) {
        if (path.size() == items.length) {
            found.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < items.length; i++) {
            if (used[i]) continue;
            if (skipCopies && i > 0 && items[i] == items[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            path.add(items[i]);
            extend(items, used, path, found, skipCopies);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

    private static void check(int[] items) {
        if (items == null) throw new IllegalArgumentException("items is null");
        if (items.length > MAX_ITEMS) throw new IllegalArgumentException("too many items: " + items.length);
    }
}
```

## Cost and limits

`n` items make `n!` permutations and the sum of `n! / (n - k)!` calls, so 6 and 16 for 3 items, and 40320 and 109601 for 8. The stack is at most `n + 1` calls deep, and the flags take `n` booleans. The distinct form for `1 1 2` makes 3 permutations in 9 calls. A refusal test lowers the calls, as in problem 996, which made 725 calls for twelve triangular numbers.

![Diagram: the pattern](../12-recursion/diagrams/used-array-permutations-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call extends the path"] --> B
 B["Try each unused item"] --> C
 C["Flag it, add it, call"] --> D
 D["Remove it, clear the flag"] --> E
 E["Record a copy when full"]
```

</details>

## Where it is used

The lesson [Generate Permutations](../12-recursion/notes/12-generate-permutations.md) walks the proof, the contract and the mistakes. Problems 1079 and 996 practice the form on repeated values, one counting every path and one with a refusal test. The guide [Swapping permutations](swapping-permutations.md) is the other form of the same row, the guide [Permutation enumeration](permutation-enumeration.md) treats the family from another side, and the guide [Set uniqueness tracking](set-uniqueness-tracking.md) covers another use of sets.
