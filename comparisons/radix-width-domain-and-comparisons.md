# Radix Width, Full Domain and Comparison Order

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## Ask what is affordable, not which name sounds faster

Counting, radix and comparison sorting all preserve occurrences while changing order. They inspect different information. Counting directly addresses a full key range. Radix addresses one bounded digit repeatedly. Comparison sorting asks how two keys relate under an ordering rule. Their preconditions and costs are not interchangeable.

![Diagram: radix-width-domain-and-comparisons](../07-sorting-algorithms/diagrams/radix-width-domain-and-comparisons.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Required order and output first"] --- B["Option: small full range allows one stable count"]
 B --- C["Option: positional keys allow stable digit passes"]
 C --- D["Option: general comparator suggests comparison sort"]
 D --- E["These are alternatives, not sequential stages"]
 E --- F["Original-index constraints need separate state"]
```

</details>

## Full domain is not digit alphabet

For n keys in an inclusive range of width U, counting uses O(n+U) time and storage for stable distribution. Two keys may be far apart, so U can dwarf n. For d digits from an alphabet R, radix uses O(d(n+R)) time and O(n+R) live storage. U might be 2^32 while R is only 256, but then four passes are needed. Neither bound is simply the number of distinct values observed.

A one-pass count is usually the clearer choice for heights 1..100. Four byte passes are still valid as an exercise, but the smaller problem does not need a sign transform or repeated index distribution. Conversely, a sparse full signed-int domain cannot be handled by allocating a histogram for every possible full value.

## Fixed width is part of the linear claim

Four byte passes over Java ints give O(4(n+256)). Sorted input does not reduce that work in the current code. An adaptive comparison sort can exploit runs; a simple fixed-pass radix loop does not. For very small n, counter initialization and extra arrays may dominate. No benchmark is supplied, so this lesson makes no universal speed claim.

For arbitrary-width keys, d grows with representation length. A larger digit width lowers d but increases R exponentially in that width. Clearing and prefixing 65536 counters can cost more than another pass of 256 counters on a small input. The best radix depends on memory, key width and workload, not just an algebraic count of passes.

Comparison lower bounds apply to algorithms that learn order through comparisons alone. Digit indexing provides more than a binary comparison outcome, so radix does not contradict that model. It also does not solve every comparator in linear time. A rule based on several fields may need a precise key encoding or a stable sequence of field sorts from lower to higher priority.

## Stability concerns records

Two plain equal integer outputs cannot reveal which occurrence came first. Keep original positions or tagged records. Stable digit sorting must preserve the current order among equal selected digits on every pass, and therefore original order among equal complete keys at the end.

The 2191 mapped-number problem makes this visible. 338 and 38 can map to the same numeric key 7, but the output must retain 338 before 38 if that was their input order. Sorting only mapped keys and losing the attached original numbers is incorrect, even if those keys are perfectly sorted.

## Sorted keys may not be the final answer

Height Checker asks for mismatched positions against sorted heights, not a swap count. Maximum Gap asks for the largest adjacent difference, not the sorted array itself. Reverse Pairs asks about original index order as well as values, so globally sorting the input destroys a condition the algorithm must preserve separately.

Our 493 extension radix-orders a coordinate copy and then scans original arrivals with prefix counts. Its total O(n log n) time includes binary searches and tree updates. Calling that solution linear because its preprocessing uses radix would hide the dominant work. A merge-count alternative is also valid and is explained in the earlier merge lesson; this lesson uses a different complete route without completing the later Count Inversions source row.

## Decision checklist

Choose stable full counting when the entire range is small and the storage fits. Choose LSD radix when digit extraction and a finite alphabet are clear, buffer storage is allowed and stability can be maintained. Choose comparison sorting when the order is general or a specialized digit representation adds more complexity than it removes. Keep the actual requested output in view before choosing any sorter.

The [main note](../07-sorting-algorithms/notes/08-radix-sort.md), [source pattern](../patterns/stable-digit-composition.md) and [practice route](../problem-sets/radix-stable-digits-practice.md) supply code and examples. Revision means giving one input where each approach fits and one where its assumptions become a poor match, without claiming another source row complete.
