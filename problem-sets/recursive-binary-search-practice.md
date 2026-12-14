# Practice exact matching without hiding the call stack

[Main guide](../06-searching-algorithms/notes/04-recursive-binary-search.md)

[LeetCode 704, Binary Search](https://leetcode.com/problems/binary-search/) is the directly relevant free Easy task. It asks for an index or -1 in O(log n) search time on a strictly increasing array. Length is 1..10000, with values and target strictly between -10000 and 10000. Its examples search nine and two in `[-1,0,3,5,9,12]`, returning four and -1. The full official statement, metadata and Java signature were checked on 24 November 2026.


![Diagram: Practice exact matching without hiding the call stack](diagrams/recursive-binary-search-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["State the official 704 contract"]
    N1["Name interval and empty base"]
    N2["Prove midpoint side elimination"]
    N3["Return the smaller child result"]
    N4["Trace singleton hit and miss"]
    N5["Count probes and helper calls separately"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
    N4 --> N5
```

</details>

## Hints in increasing detail

First name the interval your helper owns. Write an empty base that prevents invalid reads. Next decide what equality returns. Finally show why an unequal midpoint can be excluded from the only child. The parent must return the child's result.

Use original array coordinates throughout. A recursive implementation does not require copying halves. The task promises sorted distinct input, so an ordinary submission need not spend linear time revalidating that promise. The separate checked library wrapper deliberately does validate it and therefore has a different total cost.

## Trace before submitting

Trace a singleton miss below and above the value. Count the empty call. Trace a maximum-domain successful lookup and verify that no local slice offset is added to the returned index. Explain the extra stack cost honestly even if the prompt emphasizes time rather than memory.

[Separate solution](../solutions/recursive-binary-search-704.md) contains the ordinary submission. The generic library additionally allows duplicates, empty selected ranges and arbitrary int values. Those extensions do not change the official practice statement. Using 704 to practice this row does not mark lower-bound, first/last occurrence or rotated-search rows complete.

The new six JUnit methods include 528980 short selected-range/target cases against a linear oracle, transition and depth checks, exact call counts, empty bases, range isolation, immutability, extrema and official wrapper violations. The ordinary judge has 557039 isolated distinct-array/target cases, both official examples and maximum-domain checks. Local testing is not a claimed online acceptance.
