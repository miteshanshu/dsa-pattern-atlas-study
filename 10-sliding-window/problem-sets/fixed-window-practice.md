# Fixed-window practice route

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/01-fixed-size-sliding-window.md)

## Keep the state choice visible

These problems share exact-width geometry, but their answer state changes. I would solve the sum reduction first, then an exact integer threshold, then a frequency condition. The official statements, constraints and Java starters were checked. The linked solutions are original local implementations, not copied editorials or claims of personal online acceptance.

## Easy 643, Maximum Average Subarray I

[Official problem](https://leetcode.com/problems/maximum-average-subarray-i/) | [Separate solution](../solutions/average-643.md)

Every candidate has exactly k elements, values may be negative, and the result is a double. n is at most 100,000 and each value lies between -10,000 and 10,000. The accepted calculation error is below 1e-5. The recognition step is that a fixed positive denominator preserves sum order.

<details>
<summary>Hint 1: compare candidates before dividing</summary>

Two length-k averages have the same positive denominator. Which integer quantity can be compared instead?

</details>

<details>
<summary>Hint 2: retain the common positions</summary>

Build the first sum. Each next candidate loses the old left contribution and gains one right contribution. Include the first observation.

</details>

<details>
<summary>Hint 3: protect the numerical contract</summary>

Initialize best from a real block, not zero. Widen sum arithmetic and convert to double before the final division.

</details>

## Medium 1343, Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold

[Official problem](https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/) | [Separate solution](../solutions/average-threshold-1343.md)

The statement uses positive array values, fitting k and a nonnegative threshold. n is at most 100,000. We count qualifying full windows, rather than selecting only a largest one. The answer is an int because the number of candidates is at most n.

<details>
<summary>Hint 1: rewrite the average comparison</summary>

For positive k, sum/k >= threshold is equivalent to sum >= k times threshold over exact arithmetic.

</details>

<details>
<summary>Hint 2: avoid a false rounding problem</summary>

Do not divide a sum as integers and then reason about fractions. Compare a long sum against a widened product directly.

</details>

<details>
<summary>Hint 3: count only completed blocks</summary>

Test the initialized first block, then test once after each complete remove/add pair. There are n-k+1 tests.

</details>

## Medium 2461, Maximum Sum of Distinct Subarrays With Length K

[Official problem](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/) | [Separate solution](../solutions/distinct-sum-2461.md)

All values are positive and at most 100,000, and n is at most 100,000. Return a long maximum, or zero if no full block has all distinct values. This adds a multiplicity condition to the same fixed width. A sum alone is not enough, and deleting an outgoing value from a set can lose a still-live duplicate.

<details>
<summary>Hint 1: state the live multiplicities</summary>

Keep a positive count for every value in the current block. A fixed block of k positions is all distinct exactly when it has k live keys.

</details>

<details>
<summary>Hint 2: coordinate the two states</summary>

Update both the long sum and the outgoing frequency, deleting a zero key. Then update both for the incoming value. Observe only after both sides agree on the new block.

</details>

<details>
<summary>Hint 3: justify the zero default</summary>

The judge guarantees positive values and asks for zero when no block qualifies. The general signed core needs OptionalLong instead; do not merge these contracts.

</details>

## Hard 239, Sliding Window Maximum, contrast only

[Official problem](https://leetcode.com/problems/sliding-window-maximum/)

The official task returns the maximum of every block of length k. Values can be negative, n is at most 100,000 and k fits the input. Explain why a scalar maximum loses replacement information when its occurrence expires. Then describe what a monotonic deque would need to retain and expire. [The comparison](../comparisons/fixed-width-prefix-and-validity.md) gives an indistinguishable-state counterexample.

This checkpoint does not provide or count a Hard 239 implementation. A full deque solution belongs to its own later source row and needs its own proof, code, tests and visual review. It is better to name that boundary than to make a sum template look universal.

## Local checks and revision order

The current new module has two JUnit classes with nine methods. Independent rebuilt-state checks and separately compiled native programs test the algorithms locally. Run `mvn -pl 10-sliding-window -am test` from the root. No local result is an online judge verdict.

Before reading a solution, write the interval, outgoing index, state invariant and observation point. Then estimate repeated baseline work and identify exactly what is reused. After implementing, test all-negative sums, k=1, k=n, duplicate expiry, same outgoing/incoming value, full-int differences and no eligible result. Only use invalid-width behavior that the selected API actually promises.

## Visual reasoning

![Diagram: Fixed-window practice route](../diagrams/fixed-window-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["643 Easy<br/>same denominator, compare sums"] --> B["1343 Medium<br/>compare sum with widened threshold"]
 B --> C["2461 Medium<br/>same width, add multiplicity state"]
 C --> D["239 Hard contrast<br/>scalar deletion is insufficient"]
 D --> E["Do not count a deque solution<br/>that is not implemented here"]
```

</details>

[Editable diagram](../diagrams/fixed-window-practice.mmd).
