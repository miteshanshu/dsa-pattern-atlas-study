# Fixed width, prefix sums and variable validity

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/01-fixed-size-sliding-window.md)

## Decide what chooses the boundaries

The word subarray does not settle the algorithm. I first ask whether the length is fixed, whether arbitrary ranges will be queried, or whether a condition chooses the length. Those are different reasons for moving a boundary.

In an exact-width scan, both boundaries move together after initialization. In a static arbitrary-range problem, prefix sums keep enough information to answer ranges in any order. In a variable-width problem, left moves because a proved validity condition requires it. Similar-looking loops can rely on different correctness arguments.

## Exact width and rolling state

When all candidates have length k, enumerate starts 0 through n-k. A sum supports constant-time removal and insertion, so the complete scan takes Theta(n) time and constant working numeric state. Returning every answer adds O(n-k+1) storage. This works on signed arrays because no candidate is discarded based on a sum comparison.

A frequency table uses the same fixed boundaries but retains more state. It needs O(min(k,d)) live-key space for d distinct input values. Expected linear time assumes ordinary HashMap behavior. The meaning of the answer still matters: distinct values, exactly-once values and multiset equality are not interchangeable.

## Static arbitrary ranges and prefix sums

If the task repeatedly asks for ranges [left,right) that do not slide in order, store cumulative totals P[0]=0 and P[i+1]=P[i]+a[i]. Then sum(left,right)=P[right]-P[left]. Build time and extra storage are O(n), and each static query is O(1).

For [2,-5,7,1], the conceptual prefix sequence is [0,2,-3,4,5]. The sum of [1,3) is P[3]-P[1]=4-2=2, matching -5+7. Prefix queries do not need nonnegative values. They also do not magically maintain distinct counts, which are not obtained by subtracting two scalar prefix sums.

The current checkpoint implements rolling sums, not a new prefix API. [The existing prefix guide](../../patterns/prefix-sum.md) gives that alternative. If input values change between queries, the old prefix totals become stale; this static comparison is not an update-supporting data structure.

## Variable width and a validity proof

For longest substring without repeating characters, the left boundary moves until no duplicate remains. For a nonnegative shortest-subarray sum threshold, expanding cannot lower the sum and shrinking cannot raise it. That directional behavior helps justify which starts can be discarded.

With signed values, that particular sum argument can fail. For [1,-1,3] and target 3, a simple expand-then-shrink-while-sum-at-least-target loop reaches sum 3 at the end. It removes the leading 1, drops to 2 and stops, missing the shorter [3]. This does not invalidate fixed-width enumeration. It invalidates the unproved variable-width discard rule for this signed objective.

The [existing monotone-validity guide](../../patterns/monotone-valid-window.md) explains the needed proof shape. A phrase such as at most k distinct is a budget, not a literal width k. Its valid block can have many more than k positions if values repeat.

## Fixed geometry does not solve every aggregate

For [9,8,1] moving from [9,8] to [8,1], the maximum changes 9 to 8. A scalar that remembers only 9 has forgotten the replacement. Another input [9,2,1] starts with the same old maximum and the same outgoing and incoming values, but its new maximum is 2. Identical scalar information requires different answers, so that information is insufficient.

A monotonic deque retains undominated candidates with indices and expiry. A balanced multiset retains occurrences and supports logarithmic insertion, deletion and extrema queries. A two-stack aggregate queue is another option for suitable associative aggregates. Each carries state beyond one scalar. Their invariants and storage costs must be explained separately. Hard 239 is a contrast here, not an implemented deque lesson.

## Arrays and streams have different storage

An array supplies a[right-k] without saving a second copy of the window. A one-pass stream does not allow that lookup. To subtract the expired value later, it normally retains the last k values in order. A HashMap retains multiplicity, not expiry order, so it does not replace the queue.

If a service gives both entering and outgoing events, that outside contract may supply the missing order. That is an additional input guarantee, not something the algorithm should silently assume. Similarly, keeping all output rows changes space use even when working state is small.

## Choosing among the approaches

| Need | State | Scan or query cost |
| --- | --- | --- |
| Adjacent exact-width sums | One long | Theta(n) scan |
| Exact-width counts | Frequencies | Expected O(n) scan |
| Arbitrary static sums | Prefix totals | O(n) build, O(1) query |
| Validity chooses length | Proved live state | Depends on safe movement |
| Exact-width extrema | Candidate structure | Structure-dependent |

This table describes conditions, not automatic completion of later source rows. The [main lesson](../notes/01-fixed-size-sliding-window.md), [running-sum pattern](../patterns/fixed-running-sum.md) and [frequency pattern](../patterns/fixed-frequency-updates.md) are the implemented mechanisms here.

## Mistakes and interview checks

Do not sort values and then call a new consecutive block an original subarray. Do not ban negatives from every window problem. Do not claim logarithmic updates give a linear scan, or hide prefix/queue/output storage in a constant-space claim. Do not reuse a sum's invertibility argument for maximum.

For revision, ask what makes a left boundary safe to forget. Fixed width answers through enumeration, variable validity through a discard proof, and prefix sums avoid discarding query information by storing it. That distinction is more useful than memorizing one template under the shared word window.

## Visual reasoning

![Diagram: Fixed width, prefix sums and variable validity](../diagrams/fixed-width-prefix-and-validity.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Ask what fixes<br/>the boundaries"] --> B["Exact length k?<br/>move both edges together"]
 B --> C["Arbitrary static sum ranges?<br/>consider stored prefixes"]
 C --> D["Validity chooses length?<br/>prove safe left movement"]
 D --> E["Next choose live state<br/>sum, counts or candidates"]
 E --> F["Fixed geometry alone<br/>does not solve deletion"]
```

</details>

[Editable diagram](../diagrams/fixed-width-prefix-and-validity.mmd).
