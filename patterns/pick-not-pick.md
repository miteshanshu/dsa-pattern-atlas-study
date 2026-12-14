# Pick / Not Pick

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Walk through the items one position at a time, and at each position ask one question: keep this item, or leave it out. A call is given the position and the items kept so far. It keeps the item and calls for the next position, takes the item back out, and calls for the next position again. At the end of the items the kept items are one subsequence. Each path from the first call to the end makes one choice for each position, and two paths differ in some choice, so every subsequence is reached once. The calls make a tree with `2^(n + 1) - 1` calls for `n` items.

## Recognition clues, uses and preconditions

Choose this when the statement asks for all the subsets or subsequences, the best one, or the number of them, and the items number at most about 16 to 20. It fits best when a choice carries something that the call must give back, such as a running total, a count of letters or a number of items kept. The preconditions are a small number of items, and a decision for each item that can be undone. The method does not remove equal values, and it does not scale beyond about 20 items.

## Implementation contract

The template lists every subsequence of at most 16 items, in the order of the calls with the kept item first, and lists the subsequences with exactly `k` items with a call cut when the list is full or when too few items are left. It rejects a missing array, more than 16 items and a negative `k` with an `IllegalArgumentException`. The records are copies, and the items are not changed.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: pick or not pick: one call decides one item, and the two calls that follow either keep it or leave it out. A call for item i with n items has two children until i reaches n, so n items give 2^n subsequences and 2^(n + 1) - 1 calls. */
public final class PickNotPickTemplate {
    /** The most items accepted, so the 2^n subsequences stay small. */
    public static final int MAX_ITEMS = 16;

    private PickNotPickTemplate() { }

    /** Every subsequence of the items, the picked item first, in the order the calls reach them. */
    public static List<List<Integer>> all(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        decide(items, 0, new ArrayList<>(), found);
        return found;
    }

    private static void decide(int[] items, int index, List<Integer> path, List<List<Integer>> found) {
        if (index == items.length) {
            found.add(new ArrayList<>(path));
            return;
        }
        path.add(items[index]);
        decide(items, index + 1, path, found);
        path.remove(path.size() - 1);
        decide(items, index + 1, path, found);
    }

    /** Every subsequence with exactly k items, stopping a call when too few items are left to reach k. */
    public static List<List<Integer>> pickExactly(int[] items, int k) {
        check(items);
        if (k < 0) throw new IllegalArgumentException("k out of range: " + k);
        List<List<Integer>> found = new ArrayList<>();
        exactly(items, k, 0, new ArrayList<>(), found, new int[1]);
        return found;
    }

    private static void exactly(int[] items, int k, int index, List<Integer> path, List<List<Integer>> found, int[] calls) {
        calls[0]++;
        if (path.size() == k) {
            found.add(new ArrayList<>(path));
            return;
        }
        if (index == items.length || path.size() + items.length - index < k) return;
        path.add(items[index]);
        exactly(items, k, index + 1, path, found, calls);
        path.remove(path.size() - 1);
        exactly(items, k, index + 1, path, found, calls);
    }

    private static void check(int[] items) {
        if (items == null) throw new IllegalArgumentException("items are missing");
        if (items.length > MAX_ITEMS) throw new IllegalArgumentException("item count out of range: " + items.length);
    }
}
```

## Cost and limits

`n` items make `2^n` subsequences and `2^(n + 1) - 1` calls, so 8 and 15 for 3 items, and 65536 and 131071 for 16. The stack is at most `n + 1` calls deep. A cut call, as in `pickExactly`, lowers the calls, with 19 instead of 31 for 4 items and `k = 2`. A loop over masks lists the same subsequences with no stack.

![Diagram: the pattern](../12-recursion/diagrams/pick-not-pick-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call for the item at i"] --> B
 B["Past the end: record a copy"] --> C
 C["Keep it and call for i + 1"] --> D
 D["Take it back out"] --> E
 E["Call for i + 1 without it"]
```

</details>

## Where it is used

The lesson [Generate Subsequences](../12-recursion/notes/10-generate-subsequences.md) walks the proof, the contract and the mistakes, and practices the template on problems 401, 2044 and 1255. The guide [Subset enumeration](subset-enumeration.md) treats the same family from the side of enumeration, and the guide [Recursive branching](recursive-branching.md) covers calls that make more than one call. The label Pick / Not Pick also names the techniques of other rows, which keep their own entries in the pattern inventory.
