# Fixed width and distinct budget are different constraints

[Hashing](../README.md) | [Repository root](../../README.md)

## Same ledger, different reason to move left

Both approaches can maintain positive frequencies for a contiguous interval. That shared data structure does not determine the boundary rule. A fixed width limits the number of positions. A distinct budget limits the number of different values. A long run of one repeated value is huge by width and tiny by distinct count.

![Diagram: Fixed width and distinct budget are different constraints](../diagrams/fixed-width-and-distinct-budget.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 subgraph F["Fixed width: k counts positions"]
 f["Expire one old position<br/>Add one new position<br/>Emit distinct key count"]
 end
 subgraph V["Distinct budget: k counts values"]
 v["Shrink while over budget<br/>Count all valid suffix starts"]
 end
 subgraph E["Exactly k different values"]
 e["Count atMost k<br/>Subtract atMost k-1"]
 end
 F ~~~ V
 V ~~~ E
```

</details>

[Editable source](../diagrams/fixed-width-and-distinct-budget.mmd).

| Question | What k means | Why left moves | What is emitted |
| --- | --- | --- | --- |
| Distinct count in every length-k block | positions | one position per slide after warmup | number of live keys |
| Maximum distinct sum of length k | positions | expire one old position | sum only if key count equals k |
| Nearby equal values within distance k | maximum gap | retain at most k prior positions before querying | boolean existence |
| At most k distinct values | value classes | while key count exceeds k | number of valid starts or longest length |
| Exactly k distinct values | value classes | use two at-most counts, each with its own repair | difference of total counts |

## A single example separates the rules

Take `[1,1,1,2]`. Width 2 examines `[1,1]`, `[1,1]`, `[1,2]` and emits 1,1,2. At most 2 distinct values allows the entire length 4 range. There is no reason to expire the first 1 merely because right reached 2. The same input and same numeric k produce different windows because k names a different constraint.

For exactly 2 distinct, all valid ranges ending at the final 2 are `[1,1,1,2]`, `[1,1,2]`, `[1,2]`. One current window is not one result. The number of eligible starts matters. [992's explanation](../solutions/exact-distinct-992.md) proves the at-most subtraction.

## Expected hash time and deterministic ordered time

For a fixed width, HashMap offers expected O(n) processing with O(k) auxiliary state. TreeMap offers O(n log(k+1)) deterministic processing. Both share the same expiry proof; changing the map does not change the constraint. Rebuilding a set per fixed window takes expected O((n-k+1)k), but may be simpler for very small widths and is a useful independent check.

For at-most counting, each pointer moves at most n times, giving O(n) map updates. Live state can grow to O(min(n,k+1)) keys during repair and O(min(n,k)) at the observation point. A long total counts O(n²) possible ranges without enumerating them. This time bound depends on the monotone validity rule: deleting a prefix cannot increase distinct count, and extending right cannot rescue a range already over budget.

## When a set is enough and when it is not

A rebuilt set is enough to count distinct values in one fully scanned window. A maintained set alone is not enough for an arbitrary fixed window with duplicates. In `[1,1,2]`, expiring one 1 must leave 1 present. The frequency map records that fact.

A nearby-duplicate existence scan can return immediately when a repeated value enters its allowed previous interval. Until that return, the retained interval is unique, so a set solution is possible. Our count-based implementation keeps the state explicit and shows the distance boundary. Do not transplant this early-return argument into a program that must keep reporting every window.

## Failure boundaries and how to choose

Use the [fixed ledger](../patterns/fixed-window-frequency-ledger.md) for every exact-width output. Use a variable unique-range repair when duplicates make the range invalid. Use at-most counting when the number of value classes is a budget. Use a cover/deficit model for a minimum window containing required multiplicities. A sum threshold with arbitrary negative values has a different monotonicity question and is not justified by this distinct-count proof.

For arbitrary range queries, adjacency may be absent. For subsequences, removing one left endpoint does not describe all choices. For a time-based event window, one new event may expire many old events, so retain timestamps and expire until the time constraint holds. The key choice is the live interval, not the container name.

The [practice ladder](../problem-sets/window-distinct-practice.md) asks for all of these distinctions in increasing difficulty. The source row remains the fixed-width distinct-count lesson. It does not silently advance the later sliding-window chapter.
