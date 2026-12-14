# Prefix zero counts and farthest-end search

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Replace repeated counting

Build prefix[0]=0 and let prefix[e] count zeros in [0,e). Then [s,e) costs prefix[e]-prefix[s]. Prefix values never decrease because each added cost is zero or one. For a fixed start s, affordability is true for an initial run of exclusive ends and false afterward.

The implementation searches the last affordable end in inclusive bounds [s,n]. End s represents the empty feasible base. At each step use the upper midpoint, computed as lo + distance/2 + distance%2 where distance=hi-lo. This guarantees mid > lo while lo < hi without overflowing lo+hi+1. If the cost is affordable, keep mid as the lower bound; otherwise every end at or after mid is too expensive, so set hi=mid-1. The bounds strictly narrow to the last affordable end.

Choose the candidate only if it improves positive length or the tie rule. An all-zero input with budget zero finds end=start at every start. These zero-length internal candidates do not create noncanonical empty results; best remains [0,0).

## Duplicates are expected

Ones produce equal adjacent prefix values. Exact-match binarySearch would not promise the last affordable end and can choose a shorter answer. Searching for prefix[start]+budget can overflow if budget is Integer.MAX_VALUE. Compare prefix[mid]-prefix[start] with budget instead. Every difference is between zero and n and fits int.

For [1,0,1,1,0,0,1,1,1,0], prefix is [0,0,1,1,1,2,3,3,3,3,4]. Start 2 has prefix 1. Budget 2 allows ends through 9, where the difference is 2. End 10 has difference 3 and is forbidden. The chosen [2,9) has length 7.

There are n searches of logarithmic depth after linear prefix construction, so worst-case time is O(n log(n+1)). Snapshot and prefix storage are O(n). Math.addExact checks n+1 before allocation; it does not promise enough heap for an arbitrarily large array.

A different binary search can ask whether any range of a chosen length is affordable. That predicate is downward closed because a shorter subrange cannot contain more zeros. It is a valid alternative, but the current source implements per-start end search. This contrast does not finish the later window-plus-binary-search source occurrence. The [zero-block method](flips-zero-position-blocks.md) removes the repeated search using the locations of forbidden bits instead.

## Visual reasoning

![Diagram: Prefix zero counts and farthest-end search](../diagrams/flips-prefix-boundaries.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
A["Fix start s"] --> B["Cost = prefix[end] - prefix[s]"]
B --> C["Affordable ends come before forbidden ends"]
C --> D["Search inclusive [s,n] with upper midpoint"]
D --> E["Affordable: lo = mid<br/>Otherwise: hi = mid - 1"]
E --> F["Repeat until lo = hi"]
F --> G["lo is the farthest affordable end"]
```

</details>

The [editable diagram](../diagrams/flips-prefix-boundaries.mmd) and [SVG export](../diagrams/flips-prefix-boundaries.svg) keep this argument separate from the other guides.
