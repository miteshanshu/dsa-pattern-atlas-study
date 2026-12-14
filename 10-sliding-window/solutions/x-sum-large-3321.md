# Solution: Find X-Sum of All K-Long Subarrays II (3321)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 3321: the statement and the x-sum rule are the same as in 3318. Return an array `answer` of length `n - k + 1` where `answer[i]` is the x-sum of `nums[i..i + k - 1]`. Official limits: `1 <= n <= 10^5`, `1 <= nums[i] <= 10^9` and `1 <= x <= k <= n`.

![Diagram: Solution: Find X-Sum of All K-Long Subarrays II (3321)](../diagrams/sliding-median-solution-3321.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pair: count, value, ordered together"] --> B
 B["Top set holds the best x pairs"] --> C
 C["Rest set holds the other pairs"] --> D
 D["A count change: take pair out, put new pair in"] --> E
 E["Refill top, then swap while rest beats top"]
```

</details>

[Editable diagram](../diagrams/sliding-median-solution-3321.mmd).

## Approach

Keep one count per value in a hash map, and keep every distinct value as a pair `(count, value)` in one of two ordered sets. The order is the x-sum order: a bigger count is better, and on equal counts the bigger value is better. The top set holds the best `x` pairs and the rest set holds the others. A running `sum` adds `count * value` for each pair in the top set. When one value changes its count by one, take its old pair out of whichever set holds it, fix `sum` if it was in the top set, and put the new pair in the rest set. Then fill the top set from the best of the rest while it holds fewer than `x` pairs. Then swap while the best pair of the rest beats the worst pair of the top. A swap fixes `sum` by the difference of the two products. The loop adds the new value and, once the window is longer than `k`, removes the oldest one. When it holds `k` values it writes `sum`. It is the second technique of the row, balanced ordered sets, with a pair as the key and a count of copies folded into the pair.

## Native code

```java
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

/** Standalone solution: x-sum of every window with two ordered sets of (count, value) pairs, the top x and the rest. */
public final class XSumLargeWindow {
    private final Comparator<long[]> order = (a, b) -> a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1]);
    private final TreeSet<long[]> top = new TreeSet<>(order);
    private final TreeSet<long[]> rest = new TreeSet<>(order);
    private final Map<Integer, Integer> count = new HashMap<>();
    private long sum;
    private int x;

    private void change(int value, int delta) {
        int have = count.getOrDefault(value, 0);
        if (have > 0) {
            long[] old = {have, value};
            if (top.remove(old)) sum -= have * (long) value; else rest.remove(old);
        }
        have += delta;
        if (have > 0) { count.put(value, have); rest.add(new long[] {have, value}); } else count.remove(value);
        while (top.size() < x && !rest.isEmpty()) {
            long[] e = rest.pollLast();
            top.add(e);
            sum += e[0] * e[1];
        }
        while (!rest.isEmpty() && !top.isEmpty() && order.compare(rest.last(), top.first()) > 0) {
            long[] up = rest.pollLast();
            long[] down = top.pollFirst();
            top.add(up);
            rest.add(down);
            sum += up[0] * up[1] - down[0] * down[1];
        }
    }

    public long[] findXSum(int[] nums, int k, int x) {
        this.x = x;
        long[] answer = new long[nums.length - k + 1];
        for (int i = 0; i < nums.length; i++) {
            change(nums[i], 1);
            if (i >= k) change(nums[i - k], -1);
            if (i >= k - 1) answer[i - k + 1] = sum;
        }
        return answer;
    }
}
```

## Complexity

Time O(n log k). Each slide makes two count changes, and each change does a bounded number of set operations on at most `k` pairs. Space O(k) for the two sets and the map. The sum can reach `k` times 10^9, about 10^14, so `sum` and the answers are `long`, and each product is formed with a `long` operand. The comparator uses `Long.compare` and never a subtraction.

## What was tested

The native class returns `[6,10,12]` and `[11,15,15,15,12]` on the two official examples. It matches the direct count on 2000 random arrays of length 1 to 16 with values from a span of 4 or of 10^9, in `SlidingMedianPracticeTest`. The test `largeInputsUseLongAndStayFast` fills 100000 values of 10^9 with `k = 100000` and `x = 1`, and checks the exact sum 10^14, which is above the `int` range. The separate harness (seed 1019, 30000 cases) printed `ok 30000 seed 1019`. The saved official data has no Java method template, so `findXSum` follows the problem title and was not run against an online judge.

## Mistakes to avoid

Comparing pairs by value first. Updating the sum when a pair moves but forgetting it when a count changes inside the top set. Removing a pair that is no longer in the set because the count map was changed first. Using `int` for the sum or for a product. Letting `x` exceed the number of distinct values: the top set then simply holds all of them. Keeping one set only, which makes the top `x` a linear scan.

## A dry run on 1 1 2 2 3 4 2 3 with k = 6 and x = 2

Official example 1 answers `[6,10,12]`.

- **Window 0.** The pairs are (1,3), (1,4), (2,1), (2,2). The top set holds the best two, (2,1) and (2,2), and `sum = 6`.
- **Slide to window 1.** Add a 2. Its count goes from 2 to 3. The pair (2,2) is in the top set, so it leaves and the sum drops to 2. The new pair (3,2) goes to the rest set. The top set has one pair, so the best of the rest, (3,2), refills it and the sum rises to 8. Then remove a 1. Its count goes from 2 to 1. The pair (2,1) leaves the top set and the sum drops to 6. The new pair (1,1) goes to the rest. The top set has one pair, so the best of the rest, (1,4), refills it and the sum is 10. The answer is 10, which matches the official `answer[1]`.

## Why the swap loop is enough

Before one count changes, the top set holds the best `x` pairs. One change removes one pair and adds one. The refill step restores the size. After that, only the new pair can be out of place, because every other pair keeps its place in the order. A single swap loop that moves the best of the rest up while it beats the worst of the top puts the new pair where it belongs. The sum is the sum over the top set and each move updates it by the same products that moved.
