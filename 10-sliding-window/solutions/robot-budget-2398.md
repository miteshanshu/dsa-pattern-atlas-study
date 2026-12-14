# Solution: Maximum Number of Robots Within Budget (2398)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2398: pick consecutive robots. The cost of a run of `k` robots is the largest charge time in it plus `k` times the sum of its running costs. Return the longest run whose cost does not exceed `budget`, or 0. Official limits: `n` up to 50000, values from 1 to 100000, and `1 <= budget <= 10^15`.

![Diagram: Solution: Maximum Number of Robots Within Budget (2398)](../diagrams/deque-min-solution-2398.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add right: sum and max deque"] --> B
 B["Cost above budget? Drop left"] --> C
 C["Expire the max front if it left"] --> D
 D["Record the window length"]
```

</details>

[Editable diagram](../diagrams/deque-min-solution-2398.mmd).

## Approach

The cost uses a window maximum and a window sum. Keep a running sum and a deque of indices whose charge times are non-increasing. After adding `right`, while the cost of `[left, right]` is above the budget, subtract the running cost at `left`, drop the deque front if it equals `left`, and move `left` forward. Dropping robots from the left never raises the cost: the maximum cannot grow, the sum cannot grow, and the length shrinks. So a window that fits stays fit when shrunk, and the left edge only moves forward. Record `right - left + 1`.

The row technique appears here as a window extreme next to a second quantity. The deque keeps the maximum, and the sum is separate arithmetic.

## Native code

```java
/** Standalone solution: longest run of robots whose max charge plus length times running sum fits the budget. */
public final class RobotBudgetWindow {
    public int maximumRobots(int[] chargeTimes, int[] runningCosts, long budget) {
        int n = chargeTimes.length;
        int[] deque = new int[n];
        int head = 0, tail = 0, left = 0, best = 0;
        long sum = 0;
        for (int right = 0; right < n; right++) {
            sum += runningCosts[right];
            while (tail > head && chargeTimes[deque[tail - 1]] <= chargeTimes[right]) tail--;
            deque[tail++] = right;
            while (left <= right && chargeTimes[deque[head]] + (long) (right - left + 1) * sum > budget) {
                sum -= runningCosts[left];
                if (deque[head] == left) head++;
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
```

## Complexity

Time O(n). Space O(n) for the index array. The cost can be near 5 * 10^4 * 5 * 10^4 * 10^5, which needs `long` in the product and the sum. The window can become empty (`left` passes `right`), which is why the shrink loop tests `left <= right`.

## What was tested

The native class returns 3 and 0 on the two official examples. It matches a direct check of every start and end on 4000 random cases, with charge times 1 to 12, running costs 1 to 6 and budgets 1 to 120. A run of 50000 robots with charge time and running cost 100000 each and a budget of 10^15 returns 50000, which also checks that the products do not overflow. These are local checks, not an online verdict.

## Mistakes to avoid

Computing the product in `int`. Forgetting that the window can be empty. Removing the deque front without comparing it to `left`. Using the sum alone and forgetting the maximum term.

## A dry run on the first official example

Charge times 3 6 1 3 4, running costs 2 1 3 4 5, budget 25. The official answer is 3.

- **right 0.** Sum 2, max 3, cost 3 + 1 * 2 = 5. Fits. Best 1.
- **right 1.** Sum 3, max 6, cost 6 + 2 * 3 = 12. Fits. Best 2.
- **right 2.** Sum 6, max 6, cost 6 + 3 * 6 = 24. Fits. Best 3.
- **right 3.** Sum 10, max 6, cost 6 + 4 * 10 = 46. Too much, so drop robot 0 (sum 8, cost 6 + 3 * 8 = 30), then robot 1 (sum 7, max 3, cost 3 + 2 * 7 = 17). Length 2. Best stays 3.
- **right 4.** Sum 12, max 4, cost 4 + 3 * 12 = 40. Too much, so drop robot 2 (sum 9, cost 4 + 2 * 9 = 22). Length 2. Best stays 3.

The answer is 3.

## Why the deque is enough

The cost needs only the largest charge time in the window. The deque front is that value for the current window, once expired fronts are removed. The sum is kept as a number, so nothing else about the window has to be stored.
