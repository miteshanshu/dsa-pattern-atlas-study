# Pruning

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

A branch of a search can be dropped before it is entered when every answer it could produce is already known to be wrong. The strongest form of that statement is about the best and the worst completion of the branch: if the smallest sum the branch could still reach is already too large, every completion overshoots, and if the largest sum it could still reach is too small, every completion falls short.

For a set of numbers chosen in increasing order, the smallest completion takes the next values one after another, so it is the next value plus the values after it. The largest completion takes the top values the input allows. Both are one line, both are exact, and together they turn a walk over every subset into a walk over the branches that could still be answers.

![Diagram: Pruning](../13-backtracking/diagrams/pruning-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Smallest sum possible"] --> B
 B["Largest sum possible"] --> C
 C["Too small stops"] --> D
 D["Too large stops"] --> E
 E["Only reachable branches"] --> F
 F["Same answers, fewer calls"]
```

</details>

## Recognition clues, uses and preconditions

Choose this when the search carries a running total that must land on an exact value, and when the remaining choices are ordered so that the smallest and the largest completion can be computed. It also covers a search whose budget is a number of deletions, where a branch is entered only while its budget lasts. The preconditions are an exact target, an order over the remaining choices, and a bound that is a statement about all completions of the branch rather than about one of them.

## Implementation contract

The template has `all(int, int)` for every set of exactly k different numbers from 1 to 9 that adds up to n, with the two sums as the bounds, and `count(int, int)` for the number of those sets. It returns exactly the answers of the unbounded search, and the harness checks that on twenty one thousand random cases. A size outside 1 to 9 or a target outside 1 to 45 throws `IllegalArgumentException`.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/**
 * Template: the same bounded choice, with the bounds that stop a branch before it is entered.
 * Two sums decide it. The smallest sum that the open slots can still reach is the next value plus
 * the values after it, and if that already passes n the branch and every later value are dead. The
 * largest sum the open slots can reach is the top values up to 9, and if that falls short of n no
 * choice from here can finish.
 */
public final class PruningTemplate {
    /** The largest number of numbers an answer may hold. */
    public static final int MAX_K = 9;
    /** The largest target the search accepts. */
    public static final int MAX_N = 45;

    private PruningTemplate() { }

    /** Every set of exactly k different numbers from 1 to 9 that adds up to n. */
    public static List<List<Integer>> all(int k, int n) {
        if (k < 1 || k > MAX_K || n < 1 || n > MAX_N) {
            throw new IllegalArgumentException("k must be between 1 and 9 and n between 1 and 45");
        }
        List<List<Integer>> out = new ArrayList<>();
        walk(k, n, 1, new ArrayList<>(), out);
        return out;
    }

    /** The number of such sets, counted with the same bounds and without building an answer. */
    public static long count(int k, int n) {
        if (k < 1 || k > MAX_K || n < 1 || n > MAX_N) {
            throw new IllegalArgumentException("k must be between 1 and 9 and n between 1 and 45");
        }
        return count(k, n, 1, 0);
    }

    /** The smallest sum that the open slots can reach when the smallest allowed value is from. */
    static int smallestSum(int from, int slots) {
        return slots * from + slots * (slots - 1) / 2;
    }

    /** The largest sum that the open slots can reach when no value may pass 9. */
    static int largestSum(int slots) {
        return slots * MAX_K - slots * (slots - 1) / 2;
    }

    private static void walk(int k, int n, int from, List<Integer> current, List<List<Integer>> out) {
        int slots = k - current.size();
        if (slots == 0) {
            if (n == 0) {
                out.add(new ArrayList<>(current));
            }
            return;
        }
        if (from > MAX_K || smallestSum(from, slots) > n || largestSum(slots) < n) {
            return;
        }
        for (int value = from; value <= MAX_K; value++) {
            if (value > n || smallestSum(value, slots) > n) {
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
        if (from > MAX_K || smallestSum(from, slots) > n || largestSum(slots) < n) {
            return 0;
        }
        long total = 0;
        for (int value = from; value <= MAX_K; value++) {
            if (value > n || smallestSum(value, slots) > n) {
                break;
            }
            total += count(k, n - value, value + 1, used + 1);
        }
        return total;
    }
}
```

## Where the row uses it

The [lesson](../13-backtracking/notes/06-combination-sum-iii.md) computes both sums as two small methods and stops a branch before the loop, and the [invariant](../13-backtracking/explanations/combination-sum-iii-invariant.md) page argues why a bound that is wrong would show up as a missing answer. The [bounded combinations](bounded-combinations.md) guide is the search the bounds are applied to, and the [practice route](../13-backtracking/problem-sets/combination-sum-iii-practice.md) carries the idea to a deletion budget that must be spent exactly.

## Cost

The bounds cost a constant amount per call and remove whole levels of the search. On the row's case of 3 slots and a target of 7 the bounded search makes 5 calls where the full walk makes 512 visits, and the two bounds are what remove the last two levels.

## Common mistakes

- Using the largest sum of the whole input instead of the largest sum of the open slots, which lets branches through that cannot finish.
- Comparing the bound with the target instead of with what is left of the target.
- Breaking out of the loop on a bound that only some values fail, which skips values that could still answer.
