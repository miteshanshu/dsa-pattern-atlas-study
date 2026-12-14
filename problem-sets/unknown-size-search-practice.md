# Practise discovery and boundary search separately

[Lesson](../06-searching-algorithms/notes/12-search-in-infinite-sorted-array.md) · [Repository](../README.md)

![Diagram: Practise discovery and boundary search separately](diagrams/unknown-size-search-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
A["Local reader: full exponential-plus-binary pattern"] --> B["704 Easy: exact match after boundary"]
 B --> C["35 Easy: insertion point including length"]
 C --> D["702 Medium: paid reference, metadata verified"]
 D --> E["Mirror details labeled; no official-body claim"]
 E --> F["No purchase and no online acceptance claim"]
```

</details>

## Local complete-pattern exercise

Implement the tagged hidden reader in the [lesson](../06-searching-algorithms/notes/12-search-in-infinite-sorted-array.md). Find the first occurrence or insertion position without reading length. Support duplicates, empty input, full int values and a virtual billion-index reader. Hint 1: define END before choosing comparisons. Hint 2: keep every known-small index below low. Hint 3: after bracketing, binary-search the first true position. Explain why an infinite zero sequence searched for 1 cannot prove absence.

## Easy: 704 Binary Search

[Official problem](https://leetcode.com/problems/binary-search/). Current official statement and Java signature verified. Free Easy. Sorted unique nums has length 1..10000, values and target strictly between -10000 and 10000. Return index or -1 in logarithmic time.

It practises the exact-match check after binary boundary search, not unknown-size discovery. Hint 1: preserve the insertion boundary. Hint 2: exclude mid only when its value is below target. Hint 3: after convergence require index<length and equality. The [standalone solution](../solutions/unknown-size-search-704-and-35.md) uses the known length supplied by this contract.

## Easy: 35 Search Insert Position

[Official problem](https://leetcode.com/problems/search-insert-position/). Current official statement and Java signature verified. Free Easy. Sorted distinct nums has length 1..10000; values and target are within -10000..10000 inclusive. Return the index of target or its sorted insertion position in logarithmic time.

It practises lower bound, including insertion at length. Hint 1: the answer can be after the final element. Hint 2: use a half-open interval 0..length. Hint 3: equality narrows high, not an early return. This exercise deliberately isolates the second phase.

## Medium reference: 702 Search in a Sorted Array of Unknown Size

[Official page](https://leetcode.com/problems/search-in-a-sorted-array-of-unknown-size/). Current native metadata verifies 702, this title, Medium and paid-only access. The official body and Java snippet are not available in this session. The [independent statement mirror](https://leetcode.doocs.org/en/lc/702/) describes ArrayReader.get with an out-of-range maximum-int sentinel and a restricted data/target range. Treat those detailed parameters as mirror-sourced, not fully reverified official statement text. No submission-ready 702 adapter or verified-official-statement claim is made here.

This is the directly related hidden-size problem if the reader has access. Do the local tagged-reader exercise when it is unavailable. Hint 1: find a bracket by doubling. Hint 2: prove the sentinel exceeds every valid target before using it as END. Hint 3: retain the lower-bound invariant and guard machine-index growth. Do not purchase access for this repository.

No unrelated Hard problem is added to fill a difficulty label. These tasks and the local exercise cover distinct interface obligations. Local tests do not imply online acceptance.
