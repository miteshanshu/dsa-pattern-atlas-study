# Include / Exclude Recursion

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Walk through the items one position at a time. At each position the call asks whether the item may be included. If it may, the call includes it, calls for the next position, and takes it back out. Then the call excludes the item and calls for the next position. At the end of the items the included items are one subset. Each path from the first call to the end makes one choice for each position, and two paths differ in some choice, so every subset is reached once. The include side is where a rule can refuse an item, such as a sum that would pass a target or a letter already used, and a refusal cuts the whole branch below it.

## Recognition clues, uses and preconditions

Choose this when the statement asks for all the subsets, the best one, or the number of them, and the items number at most about 16 to 20. It fits best when an item has a cost or a rule, so that the include side can refuse it, and when the choice changes some state that the call must give back. The preconditions are a small number of items and a refusal test that never refuses a choice that could still succeed. The method does not remove equal values unless the items are sorted and the exclude call skips the run, and it does not scale beyond about 20 items.

## Implementation contract

The template lists every subset of at most 16 items with the include side first, lists the distinct subsets of items that repeat, and lists the subsets of positive items with an exact sum, with the include side refusing an item that would pass the target. It rejects a missing array, more than 16 items, an item below 1 and a negative target for the sum form, with an `IllegalArgumentException`. The records are copies, and the items are not changed.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Template: include or exclude: a call looks at one item and either includes it, which the include side may refuse, or excludes it. The plain form has 2^(n + 1) - 1 calls. This template has the plain form, a form for repeated values that makes each distinct subset once, and a guarded form where the include side refuses an item that would pass a sum. */
public final class IncludeExcludeTemplate {
    /** The most items accepted, so the 2^n subsets stay small. */
    public static final int MAX_ITEMS = 16;

    private IncludeExcludeTemplate() { }

    /** Every subset by the plain form, the include side first, recorded at the end of the items. */
    public static List<List<Integer>> all(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        plain(items, 0, new ArrayList<>(), found);
        return found;
    }

    private static void plain(int[] items, int index, List<Integer> path, List<List<Integer>> found) {
        if (index == items.length) {
            found.add(new ArrayList<>(path));
            return;
        }
        path.add(items[index]);
        plain(items, index + 1, path, found);
        path.remove(path.size() - 1);
        plain(items, index + 1, path, found);
    }

    /** Every distinct subset of items that may repeat, as sorted lists. Including an item goes on to the next item, and excluding it skips every copy of that value. */
    public static List<List<Integer>> distinct(int[] items) {
        check(items);
        int[] sorted = items.clone();
        Arrays.sort(sorted);
        List<List<Integer>> found = new ArrayList<>();
        distinctFrom(sorted, 0, new ArrayList<>(), found);
        return found;
    }

    private static void distinctFrom(int[] sorted, int index, List<Integer> path, List<List<Integer>> found) {
        if (index == sorted.length) {
            found.add(new ArrayList<>(path));
            return;
        }
        path.add(sorted[index]);
        distinctFrom(sorted, index + 1, path, found);
        path.remove(path.size() - 1);
        int next = index + 1;
        while (next < sorted.length && sorted[next] == sorted[index]) next++;
        distinctFrom(sorted, next, path, found);
    }

    /** Every subset of positive items whose sum is exactly target. The include side refuses an item that would pass the target, and a call that reaches the target records at once. */
    public static List<List<Integer>> withSum(int[] items, int target) {
        check(items);
        if (target < 0) throw new IllegalArgumentException("target out of range: " + target);
        for (int v : items) if (v < 1) throw new IllegalArgumentException("items must be positive: " + v);
        List<List<Integer>> found = new ArrayList<>();
        guarded(items, target, 0, 0, new ArrayList<>(), found);
        return found;
    }

    private static void guarded(int[] items, int target, int index, int sum, List<Integer> path, List<List<Integer>> found) {
        if (sum == target) {
            found.add(new ArrayList<>(path));
            return;
        }
        if (index == items.length) return;
        if (sum + items[index] <= target) {
            path.add(items[index]);
            guarded(items, target, index + 1, sum + items[index], path, found);
            path.remove(path.size() - 1);
        }
        guarded(items, target, index + 1, sum, path, found);
    }

    private static void check(int[] items) {
        if (items == null) throw new IllegalArgumentException("items are missing");
        if (items.length > MAX_ITEMS) throw new IllegalArgumentException("item count out of range: " + items.length);
    }
}
```

## Cost and limits

`n` items make up to `2^n` subsets and `2^(n + 1) - 1` calls in the plain form, so 8 and 15 for 3 items, and 65536 and 131071 for 16. The stack is at most `n + 1` calls deep. A refusal lowers the calls, with 22 instead of 31 for the items 1 2 3 4 and the sum 5. The loop form that records at every call makes exactly `2^n` calls. A loop over masks lists the same subsets with no stack.

![Diagram: the pattern](../12-recursion/diagrams/include-exclude-recursion-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call for the item at i"] --> B
 B["May the item be included?"] --> C
 C["Include, call, take it out"] --> D
 D["Exclude it and call for i + 1"] --> E
 E["Record a copy at the end"]
```

</details>

## Where it is used

The lesson [Generate Subsets](../12-recursion/notes/11-generate-subsets.md) walks the proof, the contract and the mistakes, and practices the template on problems 2706, 1239 and 1601. The guide [Pick / Not Pick](pick-not-pick.md) covers the plain form without a refusal, the guide [Subset enumeration](subset-enumeration.md) treats the same family from the side of enumeration, and the guide [Recursive branching](recursive-branching.md) covers calls that make more than one call.
