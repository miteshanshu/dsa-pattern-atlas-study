# Min Window Practice

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [2762](https://leetcode.com/problems/continuous-subarrays/) (Medium), [2398](https://leetcode.com/problems/maximum-number-of-robots-within-budget/) (Hard) and [1499](https://leetcode.com/problems/max-value-of-equation/) (Hard). Solutions are in [2762](../solutions/continuous-subarrays-2762.md), [2398](../solutions/robot-budget-2398.md) and [1499](../solutions/point-equation-1499.md). Each page has complete native code that I tested against a direct oracle, not an online verdict.

None of the three states a plain "minimum of every window". The row technique appears as a mirror next to a maximum, as a window extreme beside a running sum, and as a window extreme over a transformed key.

![Diagram: Min Window Practice](../diagrams/min-window-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2762: max and min deques"] --> B
 B["2398: max deque plus a sum"] --> C
 C["1499: deque over y minus x"] --> D
 D["One structure: candidates in reach"]
```

</details>

[Editable diagram](../diagrams/min-window-practice.mmd).

## Easy

No Easy problem is selected in this lesson. The direct-scan exercise in the main note is a warm-up, not a verified Easy judge problem.

## Medium

### 2762 Continuous Subarrays (Medium)

Official 2762: count the non-empty subarrays in which every pair of values differs by at most 2. Official limits: `1 <= nums.length <= 100000` and `1 <= nums[i] <= 1000000000`.

<details>
<summary>Hint 1</summary>

Every pair differs by at most 2 exactly when the largest value minus the smallest is at most 2. Only two numbers per window matter.
</details>

<details>
<summary>Hint 2</summary>

Grow the right edge. When the rule breaks, move the left edge forward until it holds again. Count every valid start for this right edge at once.
</details>

<details>
<summary>Hint 3</summary>

Keep one deque for the maximum and one for the minimum. Drop each front whose index is before the left edge. The total can exceed an `int`.
</details>

## Hard

### 2398 Maximum Number of Robots Within Budget (Hard)

Official 2398: pick consecutive robots. The cost of a run of `k` robots is the largest charge time in it plus `k` times the sum of its running costs. Return the longest run whose cost does not exceed `budget`, or 0. Official limits: `n` up to 50000, values from 1 to 100000, and `1 <= budget <= 10^15`.

<details>
<summary>Hint 1</summary>

The cost needs the largest charge time in the run and the sum of running costs. Both change by one robot at a time.
</details>

<details>
<summary>Hint 2</summary>

Shrinking a run from the left never raises its cost. So the left edge only moves forward while the right edge grows.
</details>

<details>
<summary>Hint 3</summary>

Keep a running sum and a deque of non-increasing charge times. Do the product in `long`, and allow the run to become empty.
</details>

### 1499 Max Value of Equation (Hard)

Official 1499: points are sorted by strictly increasing `x`. Return the maximum of `yi + yj + |xi - xj|` over pairs `i < j` with `|xi - xj| <= k`. A valid pair is guaranteed to exist. Official limits: `2 <= points.length <= 100000`, coordinates from -100000000 to 100000000, and `0 <= k <= 200000000`.

<details>
<summary>Hint 1</summary>

Because `x` is strictly increasing, the absolute value is just `xj - xi` for `i < j`.
</details>

<details>
<summary>Hint 2</summary>

Split the value into `(yi - xi) + (yj + xj)`. For each `j` only the first part depends on the earlier point.
</details>

<details>
<summary>Hint 3</summary>

The best earlier point is the one with the largest `y - x` still within distance `k`. Keep a deque ordered by that key and expire by `x` distance.
</details>

## Order

Do 2762 first, since it is the two deque version of the lesson. Then 2398, which pairs the deque with a sum. Do 1499 last, because the key has to be found before the deque applies.
