# Swapping Permutations

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Keep the items in one array. A call is given an index. The items before the index are fixed, and the items from the index on are free. The call swaps each free item into the index, calls for the next index, and swaps back. At the end of the array the whole array is one permutation. The swap back puts the array in the state the call received, so the next free item is swapped into the same state. Each call at index `i` makes `n - i` children that differ in the item at `i`, so every permutation is reached once, with `n!` leaves.

## Recognition clues, uses and preconditions

Choose this when the statement asks for every ordering of a small list, or the best of them, and the list may be changed in place or copied cheaply. It fits when no flags or path list are wanted and when a refusal test can sit in the loop before the swap. The preconditions are at most about 9 items and a refusal test that never refuses an item that could still lead to an answer. For repeated values it needs a set of the values already swapped into the position, or the output will repeat.

## Implementation contract

The template lists every permutation of at most 8 items in the order of the calls, and lists the distinct permutations of items that repeat, with a set of the values swapped into each position. It rejects a missing array and more than 8 items with an `IllegalArgumentException`. The records are copies, and the input array is not changed.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Template: generate permutations by swapping. A call fixes one position by swapping each later item into it, calls for the next position, and swaps back. The distinct form swaps a value into a position only once. */
public final class SwappingTemplate {
    /** The most items accepted, so the n! permutations stay small. */
    public static final int MAX_ITEMS = 8;

    private SwappingTemplate() { }

    /** Every permutation, in the order the calls reach them. */
    public static List<List<Integer>> all(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        plain(items.clone(), 0, found);
        return found;
    }

    private static void plain(int[] a, int index, List<List<Integer>> found) {
        if (index == a.length) {
            found.add(toList(a));
            return;
        }
        for (int j = index; j < a.length; j++) {
            swap(a, index, j);
            plain(a, index + 1, found);
            swap(a, index, j);
        }
    }

    /** Every distinct permutation of items that may repeat. */
    public static List<List<Integer>> distinct(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        distinctFrom(items.clone(), 0, found);
        return found;
    }

    private static void distinctFrom(int[] a, int index, List<List<Integer>> found) {
        if (index == a.length) {
            found.add(toList(a));
            return;
        }
        Set<Integer> seen = new HashSet<>();
        for (int j = index; j < a.length; j++) {
            if (!seen.add(a[j])) continue;
            swap(a, index, j);
            distinctFrom(a, index + 1, found);
            swap(a, index, j);
        }
    }

    private static List<Integer> toList(int[] a) {
        List<Integer> list = new ArrayList<>(a.length);
        for (int v : a) list.add(v);
        return list;
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    private static void check(int[] items) {
        if (items == null) throw new IllegalArgumentException("items is null");
        if (items.length > MAX_ITEMS) throw new IllegalArgumentException("too many items: " + items.length);
    }
}
```

## Cost and limits

`n` items make `n!` permutations and the sum of `n! / (n - k)!` calls, so 6 and 16 for 3 items, and 40320 and 109601 for 8. The stack is at most `n + 1` calls deep. A refusal lowers the calls. The order of the permutations differs from the order of the used-array form after the first few.

![Diagram: the pattern](../12-recursion/diagrams/swapping-permutations-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call is given an index"] --> B
 B["Swap each free item into it"] --> C
 C["Call for the next index"] --> D
 D["Swap back"] --> E
 E["Record a copy at the end"]
```

</details>

## Where it is used

The lesson [Generate Permutations](../12-recursion/notes/12-generate-permutations.md) walks the proof, the contract and the mistakes. Problem 2231 practices the form with a refusal test. The guide [Used-array permutations](used-array-permutations.md) is the other form of the same row, the guide [Permutation enumeration](permutation-enumeration.md) treats the family from another side, and the guide [In-place swapping](in-place-swapping.md) covers a different use of swaps.
