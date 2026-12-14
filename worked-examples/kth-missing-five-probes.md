# Three probes select the fifth missing positive

[Searching](../06-searching-algorithms/README.md) | [Repository](../README.md)

![Diagram: Three probes select the fifth missing positive](diagrams/kth-missing-five-probes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Interval 0 to 5
Middle 2 value 4 count 1"] --> B["Interval 3 to 5
Middle 4 value 11 count 6"]
 B --> C["Interval 3 to 4
Middle 3 value 7 count 3"]
 C --> D["Boundary 4
Answer 9 is absent"]
```

</details>

The [demo](../06-searching-algorithms/src/main/java/atlas/searching/MissingPositiveSearchDemo.java) copies [2,3,4,7,11] and asks for rank 5. Missing counts at real indices 0..4 are 1,1,1,3,6. The missing values start 1,5,6,8,9,10,12. Read the [boundary proof](../patterns/searching-missing-count-boundary.md) before treating this ledger as a memorized template.

## Actual half-open probes

1. Start with interval [0,5). Middle index 2 stores value 4. Its missing count is 1, below rank 5, so move low to 3.
2. The interval is now [3,5). Middle index 4 stores value 11. Its missing count is 6, at least rank 5, so move high to 4.
3. The interval is now [3,4). Middle index 3 stores value 7. Its missing count is 3, below rank 5, so move low to 4.

Now [4,4) is empty, so b=4. Return k+b=9. The four stored values 2,3,4,7 are below 9; 9 itself is absent. Exactly 9-4=5 positives through 9 are missing. Returning a[b]=11 would return a present value and miss the requested rank.

## The linear gap ledger reaches the same result

Start previous=0, remaining=5. Before 2 the gap has size 1, leaving remaining 4. Values 3 and 4 have zero-sized gaps, so remaining stays 4. Before 7 the gap 5,6 has size 2, leaving remaining 2. Before 11 the gap 8,9,10 has size 3. The second member is 7+2=9. Whole gaps are skipped; no set or repeated binary membership search is needed.

## Boundaries are meaningful answers

For [5,6,7], k=3, every count is 4. The boundary is 0 and answer 3. For [1,2,3,4], k=2, every count is 0. The boundary is 4 and answer 6. With an empty array there are no probes and the answer is k. [1], k=Integer.MAX_VALUE returns 2147483648 as long. None of these cases accesses a[-1] or a[n].

## Trace ownership

Probe records store primitive values, not references to mutable array cells. The trace list is immutable. Editing the caller's original array after snapshot construction leaves the owned query and earlier trace unchanged. Mutation during a trusted query is outside its stable-input contract. The [tests](../06-searching-algorithms/src/test/java/atlas/searching/MissingPositiveSearchTest.java) replay every recorded interval and check absent-result rank certificates. The [practice](../problem-sets/kth-missing-positive.md) and [separate solution](../solutions/kth-missing-positive-1539.md) use official input constraints.
