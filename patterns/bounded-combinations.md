# Bounded Combinations

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

A combination is a choice of a fixed number of different items, and the cheapest way to build every one of them is to choose the items in a fixed order. The loop at each call starts at the position after the last choice, so the items of an answer are always taken in increasing order, and a set of items has exactly one increasing order. That single rule is what keeps every combination once: no set can be built twice, because the second build would need a smaller item after a larger one.

The size is the bound. The call knows how many slots are still open, and the loop stops as soon as the items left cannot fill them, so a branch that could never complete is never entered. The same two numbers, the slots open and the value to beat, are the whole state of the search.

![Diagram: Bounded combinations](../13-backtracking/diagrams/bounded-combinations-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at the next value"] --> B
 B["Exactly k slots"] --> C
 C["Slots left bound"] --> D
 D["Value must not pass n"] --> E
 E["Answer at zero slots"]
```

</details>

## Recognition clues, uses and preconditions

Choose this when the answer is a set of a fixed size drawn from an ordered input, when an item may be used at most once, and when the answers must come out distinct. It fits a search whose answers are counted rather than listed, because the same loop with the list removed counts them. The preconditions are an ordered input or a natural order over the values, a size that must be met exactly, and an additional test on the sum or on the values that the loop can use to stop early.

## Implementation contract

The template has `all(int, int)` for every set of exactly k different numbers from 1 to 9 that adds up to n, and `count(int, int)` for the number of those sets without building them. A size outside 1 to 9 or a target outside 1 to 45 throws `IllegalArgumentException`. Every answer is a new list in increasing order, and the two methods share the same bounds, so a count and a list can never disagree.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/**
 * Template: choose exactly k different numbers from 1 to 9 that add up to n.
 * The next number is always larger than the one before, which is what keeps every answer once, and
 * the number of slots left is the bound that stops a branch: a branch that runs out of numbers
 * before the slots are filled cannot be an answer.
 */
public final class BoundedCombinationsTemplate {
    /** The largest number of numbers an answer may hold. */
    public static final int MAX_K = 9;
    /** The largest target the search accepts. */
    public static final int MAX_N = 45;

    private BoundedCombinationsTemplate() { }

    /** Every set of exactly k different numbers from 1 to 9 that adds up to n. */
    public static List<List<Integer>> all(int k, int n) {
        if (k < 1 || k > MAX_K || n < 1 || n > MAX_N) {
            throw new IllegalArgumentException("k must be between 1 and 9 and n between 1 and 45");
        }
        List<List<Integer>> out = new ArrayList<>();
        walk(k, n, 1, new ArrayList<>(), out);
        return out;
    }

    /** The number of such sets, counted without building any of them. */
    public static long count(int k, int n) {
        if (k < 1 || k > MAX_K || n < 1 || n > MAX_N) {
            throw new IllegalArgumentException("k must be between 1 and 9 and n between 1 and 45");
        }
        return count(k, n, 1, 0);
    }

    private static void walk(int k, int n, int from, List<Integer> current, List<List<Integer>> out) {
        int slots = k - current.size();
        if (slots == 0) {
            if (n == 0) {
                out.add(new ArrayList<>(current));
            }
            return;
        }
        for (int value = from; value <= MAX_K; value++) {
            if (value > n) {
                break;
            }
            current.add(value);
            walk(k, n - value, value + 1, current, out);
            current.remove(current.size() - 1);
        }
    }

    private static long count(int k, int n, int from, int used) {
        int slots = k - used;
        if (slots == 0) {
            return n == 0 ? 1 : 0;
        }
        long total = 0;
        for (int value = from; value <= MAX_K; value++) {
            if (value > n) {
                break;
            }
            total += count(k, n - value, value + 1, used + 1);
        }
        return total;
    }
}
```

## Where the row uses it

The [lesson](../13-backtracking/notes/06-combination-sum-iii.md) builds every set of k different numbers from 1 to 9 that adds up to n with this rule, and the [ledger](../13-backtracking/worked-examples/combination-sum-iii-ledger.md) shows one case line by line. The [pruning](pruning.md) guide adds the two sums that stop a branch before it is entered, and the [practice route](../13-backtracking/problem-sets/combination-sum-iii-practice.md) takes the same size bound to a design class that hands out combinations of a fixed length.

## Cost

The depth is at most k, because every take fills a slot, and the widest level is the number of values. The number of calls is the number of partial sets the bounds allow, which is far below the number of subsets of the input, and the count costs the same walk with no list work.

## Common mistakes

- Taking a value and leaving the start index unchanged, which uses the value twice.
- Stopping only when the slots are full, without a test on the sum, which walks branches that cannot finish.
- Applying the size bound only at the leaf instead of before the loop, which is where it saves the work.
