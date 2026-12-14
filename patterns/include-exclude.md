# Include or Exclude

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Keep the current list as one answer and then, for every index from a start position, add that item and call again from the next index. The start position is what keeps the choices in increasing index order, so each subset is built once, in the order of its indices. Every call is one subset, so n items give exactly 2 to the n calls, and a fixed size turns the same loop into the choices of exactly that many items. The [Pick or Not Pick for Subsets](pick-not-pick-for-subsets.md) guide covers the leaf shape of the same enumeration.

![Diagram: Include or Exclude](../13-backtracking/diagrams/include-exclude-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep the current list"] --> B
 B["Try every later index"] --> C
 C["Add the item and recurse"] --> D
 D["Remove the item"] --> E
 E["One subset per call"] --> F
 F["Two to the n calls"]
```

</details>

## Recognition clues, uses and preconditions

Choose this when the next item must come after the last one, when the size of the answer is fixed, or when a rule about the order of the items must hold, such as three increasing indices or a text that must stay in order. The preconditions are that the choices are made in index order and that the loop bound leaves room for the items still needed. A problem whose answer is only complete at the last item is usually the pick or not pick form instead.

## Implementation contract

The template has `all(int[])` for every subset, `ofSize(int[], int)` for the subsets of exactly k items with a negative k meaning every subset, and `calls(int)` for the number of calls, which is 2 to the n with no fixed size. A missing array, one longer than 20 items, or a size above the number of items throws `IllegalArgumentException`.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: the include or exclude loop. Every call keeps the current list as one subset and then tries every later index as the next item, so a call is one subset and n items make 2^n calls. */
public final class IncludeExcludeTemplate {
    private IncludeExcludeTemplate() { }

    /** Every subset of the items, one subset per call. */
    public static List<List<Integer>> all(int[] items) {
        return ofSize(items, -1);
    }

    /** The subsets of exactly k items, or every subset when k is negative. */
    public static List<List<Integer>> ofSize(int[] items, int k) {
        if (items == null || items.length > 20) throw new IllegalArgumentException("items missing or too many");
        if (k > items.length) throw new IllegalArgumentException("size above the number of items");
        List<List<Integer>> out = new ArrayList<>();
        walk(items, 0, new ArrayList<>(), k, out);
        return out;
    }

    private static void walk(int[] items, int start, List<Integer> current, int k, List<List<Integer>> out) {
        if (k < 0 || current.size() == k) out.add(List.copyOf(current));
        if (k >= 0 && current.size() == k) return;
        for (int i = start; i < items.length; i++) {
            current.add(items[i]);
            walk(items, i + 1, current, k, out);
            current.remove(current.size() - 1);
        }
    }

    /** The calls made for n items with no fixed size, which is 2^n. */
    public static long calls(int n) {
        if (n < 0 || n > 30) throw new IllegalArgumentException("size outside 0 to 30");
        return 1L << n;
    }
}
```
