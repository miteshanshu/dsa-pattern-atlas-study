# Pick or Not Pick for Subsets

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Decide about one item at a time and let the recursion carry both answers. At index i the call makes two calls at i + 1, one that leaves the item out and one that takes it. Every item is decided exactly once, so a leaf of the tree holds one complete subset, and every choice of keep or leave is one path to a leaf. The count follows: n items give 2 to the n leaves and 2^(n+1) - 1 calls. The [Include or Exclude](include-exclude.md) guide covers the other shape, which keeps a subset at every call instead of at every leaf, and [Subset Enumeration](subset-enumeration.md) covers the counting view.

![Diagram: Pick or Not Pick for Subsets](../13-backtracking/diagrams/pick-not-pick-for-subsets-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Decide about one item"] --> B
 B["Leave it out and recurse"] --> C
 C["Take it and recurse"] --> D
 D["Leaf keeps a copy"] --> E
 E["Two to the n leaves"] --> F
 F["Two to the n plus 1 minus 1 calls"]
```

</details>

## Recognition clues, uses and preconditions

Choose this when a problem is a choice of keep or leave for each of a small number of items, when every item is decided exactly once, and when a complete answer is only known after the last item. The preconditions are that the items are few enough for 2 to the n answers and that the decision about one item does not depend on the order of the others. A problem with a fixed size, or with a rule that the next item must come after the last, is usually the include or exclude loop instead.

## Implementation contract

The template has `all(int[])` for every subset in the order of the recursion, and `calls(int)` for the number of calls, which is 2^(n+1) - 1. A missing array, or one longer than 20 items, throws `IllegalArgumentException`. The answer holds new lists, so a caller may change one without changing the others.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: the pick or not pick decision. At every index the recursion makes two calls, one that leaves the item out and one that takes it, and a leaf keeps a copy of the current list. The tree has 2^n leaves and 2^(n+1) - 1 calls. */
public final class PickNotPickTemplate {
    private PickNotPickTemplate() { }

    /** Every subset of the items, in the order of the recursion. */
    public static List<List<Integer>> all(int[] items) {
        if (items == null || items.length > 20) throw new IllegalArgumentException("items missing or too many");
        List<List<Integer>> out = new ArrayList<>();
        decide(items, 0, new ArrayList<>(), out);
        return out;
    }

    private static void decide(int[] items, int i, List<Integer> current, List<List<Integer>> out) {
        if (i == items.length) {
            out.add(List.copyOf(current));
            return;
        }
        decide(items, i + 1, current, out);
        current.add(items[i]);
        decide(items, i + 1, current, out);
        current.remove(current.size() - 1);
    }

    /** The calls made for n items, which is 2^(n+1) - 1. */
    public static long calls(int n) {
        if (n < 0 || n > 30) throw new IllegalArgumentException("size outside 0 to 30");
        return (1L << (n + 1)) - 1;
    }
}
```
