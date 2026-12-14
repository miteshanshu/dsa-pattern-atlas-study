# Choose between a valid suffix, an exact band and holes

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/19-count-subarrays-under-valid-constraints.md)

## Draw the possible starts before choosing the loop

The same right endpoint can have different shapes of valid starting positions. One boundary describes a suffix. Two boundaries can describe a band. A scattered set of starts needs different information. The shape comes from the predicate and input domain, not from the fact that the task mentions subarrays.

These are alternatives, not steps to run one after another. First identify the required answer and its domain. Then choose a state and proof that match them. The diagram below keeps the alternatives separate for that reason.

## One suffix: nonnegative sum at most a budget

Use [1,0,2] and budget 2 at right 2. Starts 0,1,2 give sums 3,2,2. The valid starts are 1 and 2, a suffix. Removing a nonnegative value cannot increase the sum. An earlier start discarded for being too large stays too large when more nonnegative values arrive. The [contribution pattern](../patterns/valid-suffix-contribution.md) therefore counts two at this endpoint with one left boundary.

The same geometry applies to at most k distinct values, including when the payloads are negative. A frequency map tracks how many copies of each live value remain. Removing the last copy reduces the distinct count; removing one of several copies does not. The unchanged [hashing lesson](../../08-hashing/README.md) owns that earlier implementation and its original source coverage.

## An exact band: equality is not suffix-closed

Use [1,0,1] and exact sum 1 at right 2. Starts 0,1,2 give sums 2,1,1, so starts 1 and 2 qualify. That example happens to end at right, but equality does not always do so. For [1,0,0] and exact sum 1 at right 2, only start 0 qualifies. Its later suffixes have sum zero. Adding the complete current window length would count false answers.

AtMost(1) has one boundary and atMost(0) has a later boundary. Their difference counts the start positions between them. Because sums are integer-valued, sum<=1 but not sum<=0 means sum==1. Two separate scans are usually simpler to explain. A fused version runs both boundaries and states together and adds their boundary difference at each right. Both are linear under the same nonnegative domain, with different constant factors and state organization.

The integer step matters. For a real-valued statistic, atMost(k)-atMost(k-1) counts the interval of values (k-1,k], not necessarily equality at k. Even for integer sums, a signed-input atMost count cannot be evaluated with the same forward sum window merely because the algebraic identity remains true.

## Holes and returning starts: signed sums

For [-3,4] and budget 2 at right 1, start 0 gives sum 1 and is valid, while start 1 gives sum 4 and is invalid. The valid starts are not a suffix ending at right. The contribution formula from a retained range would wrongly count [4].

For [4,-3] and budget 2, start 0 is invalid at right 0 but valid at right 1. A left boundary advanced past 0 cannot return to recover it. This is the invalid-extension failure. It is distinct from the suffix-closure failure above. Checking only whether the last while loop stopped does not repair either problem.

General signed exact sums can use prefix sums with frequency counts. General signed upper-sum counts require comparing prefix sums in order, for example with an order-aware counting structure. Those methods do not discard a prefix merely because one current window is invalid. Their data structures, costs and source lessons are separate. A shortest signed-sum threshold problem may use a monotonic deque, but that is a different objective, not a substitute count for this task.

## A product is not just another sum

For positive integer factors, every factor is at least one, so extending cannot reduce the product and shrinking cannot increase it. Division exactly removes an outgoing factor because the stored product is exact and nonzero. This supports [713](../solutions/positive-product-713.md).

For [10,0,5] and strict threshold 3, the complete product window after the zero may have product zero. Counting all of its suffixes would include [5], whose product is 5 and is invalid. The zero makes suffix closure fail. Resetting product at the zero alone is not a complete solution because later ranges containing that zero can still be valid. A zero-aware algorithm must count those ranges separately or track enough extra state. This lesson's positive-only core rejects zero instead.

Positive fractions also matter. With factors [4,0.25] and threshold 2, start 0 becomes valid after extension even though [4] was invalid. The positive-integer contract is stronger than just all values greater than zero. Negatives add sign flips and create further failures. Do not relax a data type or input promise without rebuilding the proof.

## Count, longest and shortest have different contributions

A longest-valid-window problem takes a maximum of current lengths. A count adds the number of valid starts. A shortest-at-least-threshold problem may deliberately shrink while valid and record candidates before invalidating them. Copying its loop and adding a length afterward does not automatically count upper-bounded ranges. Even when all these methods have two cursors, the answer partition and stopping condition differ.

Sorting is not a fix for negative values. It changes adjacency and the meaning of contiguous ranges. Opposite-direction two pointers on a sorted copy are useful for pair questions, not a general replacement for original-order subarray counts.

## Decision checks

Ask whether every shorter left suffix qualifies, whether an invalid start can return after right extension, whether the tracked state is exactly removable, and whether the comparison is arithmetically safe. If the answer to either monotonicity question is no, stop before using right-left+1. Compare a small counterexample by enumerating all starts. A correct total on one familiar positive example is weak evidence.

The [practice route](../problem-sets/valid-suffix-practice.md) applies the suffix choice to product and score. The [contract page](../explanations/valid-suffix-contract.md) separates official bounded arithmetic from reusable full-long thresholds. Neither this comparison nor a cross-link marks later pattern-atlas rows complete.


## Visual reasoning

![Diagram: Choose between a valid suffix, an exact band and holes](../diagrams/suffix-band-and-holes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Choose by the shape of valid starts]
 A --- B[Alternative 1: one suffix
Nonnegative upper sum or positive integer product
Use the first-valid boundary]
 B ~~~ C[Alternative 2: exact band
Nonnegative integer sum equality
Subtract two at-most counts]
 C ~~~ D[Alternative 3: holes or returning starts
Signed sums or zero-product failures
Do not use the one-boundary formula]
```

</details>
