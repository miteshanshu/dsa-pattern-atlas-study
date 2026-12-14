[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 561. Array Partition

## The statement

An array holds an even number of values. Group them into pairs so that the sum of the smaller member of every pair is as large as possible, and return that sum.

## Hints

1. Every value ends up in a pair, and each pair gives up its smaller member.
2. The smallest value is a minimum whatever it is paired with, so its partner should be the next smallest value.
3. Pair neighbours after sorting and add the values at the even positions.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;

/**
 * Takes the largest sum of pair minimums, by sorting and pairing neighbours.
 *
 * <p>Every number ends up in a pair and each pair contributes its smaller member. Sorting and pairing
 * neighbours gives up only every other value: the smallest number is a minimum whatever it is paired with,
 * and pairing it with the second smallest leaves the largest values free to be minimums themselves.</p>
 *
 * <p>The reading is one pass after the sort: the sum of the even positions. Any pairing that gives up a
 * larger value has to bury a smaller one beside it, which costs at least as much, so the sorted pairing is
 * the best there is.</p>
 */
public final class Q561 {

    private Q561() {
    }

    /** The largest possible sum of the smaller member of every pair. */
    public static int arrayPairSum(int[] nums) {
        int[] sorted = Arrays.copyOf(nums, nums.length);
        Arrays.sort(sorted);
        int total = 0;
        for (int i = 0; i < sorted.length; i += 2) {
            total += sorted[i];
        }
        return total;
    }

    /** The largest sum by trying every pairing, for small rows only. */
    public static int brute(int[] nums) {
        int[] sorted = Arrays.copyOf(nums, nums.length);
        Arrays.sort(sorted);
        return pair(sorted, 0, new boolean[sorted.length]);
    }

    private static int pair(int[] sorted, int taken, boolean[] used) {
        int first = -1;
        for (int i = 0; i < sorted.length; i++) {
            if (!used[i]) {
                first = i;
                break;
            }
        }
        if (first < 0) {
            return 0;
        }
        used[first] = true;
        int best = Integer.MIN_VALUE;
        for (int j = first + 1; j < sorted.length; j++) {
            if (!used[j]) {
                used[j] = true;
                best = Math.max(best, sorted[first] + pair(sorted, taken + 2, used));
                used[j] = false;
            }
        }
        used[first] = false;
        return best;
    }
}
```

## What it costs

One sort and one pass over half the values, so the values once after sorting, and no extra space beyond the sorted copy.

## On the official examples

- 1, 4, 3, 2 pairs as 1 with 2 and 3 with 4, which gives 1 plus 3, so 4.
- 6, 2, 6, 5, 1, 2 pairs as 1 with 2, 2 with 5 and 6 with 6, which gives 1 plus 2 plus 6, so 9.
- Minus one, minus two, minus three and minus four pair as minus four with minus three and minus two with minus one, which gives minus six.

## Why the neighbour pairing

The smallest value is a minimum in whatever pair it lands, so the only choice is which value to bury beside it, and burying the next smallest costs the least. Repeating that at every step leaves the sorted pairing, whose sum is the even positions. Any other pairing gives up a value at least as large at some step and cannot give up less overall.

![Diagram: pair neighbours and add the even positions](../diagrams/asg-solution-561.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the values"] --> B["The smallest is a minimum anyway"]
 B --> C["Pair it with the next smallest"]
 C --> D["Repeat along the sorted row"]
 D --> E["Add the even positions"]
```

</details>

## Where to read next

- [Sorted pair search](../../patterns/fixed-anchor-pair-search.md)
- [Boats to Save People](boats-to-save-people-881.md)
- [The practice route](../problem-sets/asg-practice.md)
