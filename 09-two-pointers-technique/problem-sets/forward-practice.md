# Practice the state before reusing the loop

[Two pointers chapter](../README.md) | [Repository](../../README.md)

Work through Easy 27, Medium 443, then Hard 76. The first commits selected values, the second emits a consumed run, and the third maintains a valid candidate window. The [main note](../notes/02-same-direction-two-pointers.md) and two dedicated patterns explain why slow-fast orbit detection is another state entirely. All references, full official statements, difficulties and Java signatures were checked. No personal solved claim or online acceptance is made.

## Easy: 27 Remove Element

[Official statement](https://leetcode.com/problems/remove-element/). Concepts: array mutation, logical length, stable subsequence, read-write commit. Recognize that the answer cannot be longer than the processed input and each keep decision depends only on the current value. Order may change in the statement; our stronger stable output is deliberate. [Separate solution](../solutions/remove-27.md).

<details><summary>Hint 1: what does the caller inspect?</summary>

Only the first returned k cells matter. The physical array keeps its original size.

</details>
<details><summary>Hint 2: give each cursor one meaning</summary>

read visits original input; write names the next final output slot. Rejection must not advance write.

</details>
<details><summary>Hint 3: prove the copy cannot destroy input</summary>

Before processing read, write<=read. A kept value copies into an already-consumed position or its own source cell. Append it and preserve order.

</details>

## Medium: 443 String Compression

[Official statement](https://leetcode.com/problems/string-compression/). Concepts: maximal runs, nonexpanding rewrite, decimal digits, constant-space emission. The return is a prefix length, not an allocated compressed String. [Separate solution](../solutions/compress-443.md).

<details><summary>Hint 1: where is it safe to write?</summary>

Consume the complete run and save its character before writing its encoding.

</details>
<details><summary>Hint 2: how many cells can one run emit?</summary>

One for its character; for count>1, add the decimal digit count. Show this total does not exceed the consumed run length.

</details>
<details><summary>Hint 3: avoid a count string</summary>

Repeated remainder/division emits digits backward. Reverse only that emitted digit segment. Omit the count for a singleton run.

</details>

## Hard: 76 Minimum Window Substring

[Official statement](https://leetcode.com/problems/minimum-window-substring/). Concepts: contiguous candidates, multiplicity, deficit counts, amortized boundary movement. This is a contrast/transfer to the forward-window state, not compaction and not an extra completed source row. [Separate solution](../solutions/window-76.md).

<details><summary>Hint 1: counts or just membership?</summary>

Target aa needs two occurrences. A set cannot distinguish one a from two.

</details>
<details><summary>Hint 2: when should the left boundary move?</summary>

After a candidate covers all required occurrences, record it and try removing left characters while coverage remains valid.

</details>
<details><summary>Hint 3: count missing occurrences</summary>

Maintain required-present deficits and total positive deficit. Adding decrements a deficit; removing increments it. An addition reduces missing by one when the old deficit is positive. A removal increases missing by one when the new deficit is positive. This includes changes from two missing copies to one, not only changes across zero.

</details>

## Local validation and revision

All three native Solution classes compile separately under Java 17. Each passes 30000 independent queries, plus every official example: two for 27, three for 443, three for 76. Exact packaged adapters run under JUnit. Two standalone pattern templates each pass 30000 queries. The complete repository passes 1444 tests 189 suites in two clean validations, with zero failures, errors or skips. These are local checks only.

Before looking at a solution, write one brute-force approach, one loop invariant, a real trace, the mutation/return contract, and the total cost including output. Predict a failure for a tempting wrong rule. Afterward explain why 27 permits order changes, why 443 writes only consumed input, and why 76 shrinks while valid. For the mapped orbit technique, trace the separate [slow-fast pattern](../patterns/slow-fast-orbits.md) and explain its positive-step meeting and reset. Later duplicate-removal, zero-moving, linked-cycle and window rows remain on the source inventory.

## Visual contract

![Diagram: forward-practice](../diagrams/forward-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph E[Easy27]
 E1[Choose retained values] --> E2[Commit stable prefix]
 end
 subgraph M[Medium443]
 M1[Consume whole run] --> M2[Emit nonexpanding encoding]
 end
 subgraph H[Hard76, transfer state]
 H1[Track candidate coverage] --> H2[Record then shrink while valid]
 end
 E2 ~~~ M1
 M2 ~~~ H1
```

</details>

[Editable diagram file](../diagrams/forward-practice.mmd)
