# Sorted search space is the permission to skip

[Repository](../README.md) · [Searching](../06-searching-algorithms/README.md) · [Binary search](../06-searching-algorithms/notes/02-binary-search.md)

A comparison is useful only when it orders more than the one value I read. In a nondecreasing array, comparing target with the middle also orders target against every value on one side. That makes those unread positions safe to skip.

## Read the order before choosing the algorithm

For every i<j, nondecreasing means values[i]<=values[j]. Negative numbers and repeated values do not break it. Ascending distinct order is a stricter condition required by practice 704, not by the generic library. Reverse order needs reversed direction rules. A rotated array may have a local rise around the middle but is not globally nondecreasing.

A sorted-space clue can come from the statement, a maintained data invariant or explicit preprocessing. A few sampled comparisons do not certify global order. The [checked wrapper](../06-searching-algorithms/src/main/java/atlas/searching/BinarySearch.java) visits every adjacent pair and rejects descending ones before search. It is intentionally O(n) time. The unchecked logarithmic method trusts its documented precondition.

![Diagram: binary search sorted space](diagrams/binary-search-sorted-space.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original data 9,1,4<br/>Find target 9 at original index 0"] --> B["No sorted order<br/>Scan is valid; midpoint discard is not"]
 B --> C["Explicitly sort a copy<br/>New ordering is 1,4,9"]
 C --> D["Binary search now returns index 2"]
 D --> E["That is a sorted coordinate<br/>Not the requested original index 0"]
 E --> F["Keep original-index mapping<br/>or keep the scan"]
```

</details>

## The elimination proof

Suppose values[middle]<target. For every i<=middle, order gives values[i]<=values[middle]. Combining the inequalities proves values[i]<target. None of those positions matches. For values[middle]>target, the symmetric suffix argument rules out middle..high. Equality needs no further work when any index is acceptable.

This proof does not subtract values to compare them. `Integer.MAX_VALUE-Integer.MIN_VALUE` overflows an int. Direct relational comparisons remain correct. Safe midpoint arithmetic solves a different problem, keeping the chosen index inside the candidate interval.

On [-7,-2,0,4,4,9,15],target 3, index 3 holds 4. Every index 3..6 is too large. After retaining 0..2, middle 1 holds -2. Both 0 and 1 are too small. The remaining index 2 holds 0 and fails too. The interval becomes empty and absence is proven. Duplicates do not weaken these strict failed-comparison arguments.

## Template implementation

```java
    private static int search(int[] values, int target, List<Probe> probes) {
        int low = 0, high = values.length - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            int value = values[middle];
            if (probes != null) probes.add(new Probe(low, high, middle, value));
            if (value == target) return middle;
            if (value < target) low = middle + 1;
            else high = middle - 1;
        }
        return -1;
    }
```

This is the exact interval-search helper in the compiled library. The public methods reject null first and pass either a probe list or null. Passing null records nothing. The full class and imports are linked above. This helper is not a standalone judge submission.

## Template, data model and costs

The runnable template is `BinarySearch.anyIndex(values,target)` in [the library](../06-searching-algorithms/src/main/java/atlas/searching/BinarySearch.java). The caller supplies nondecreasing stable int values. Null throws NullPointerException, empty returns -1, no mutation occurs, and duplicate matches may return any position. This is an array-specific random-access model.

One lookup costs O(log(n+1)) time and O(1) auxiliary space. If order is checked anew for every query, O(n) validation dominates each lookup. If values change, a past validation is no longer proof of the new order. Copying and sorting once costs O(n) storage and O(n log n) time before the queries. Sorting in place changes caller data and should never be hidden inside an index-returning method.

## Coordinate loss is a correctness issue

For unsorted [9,1,4],target 9, the original answer is index 0. A sorted copy [1,4,9] returns 2. Both refer to 9, but only one satisfies an original-index question. To preserve original positions while sorting, pairs must retain them, adding implementation and memory costs. If only one query is needed, scanning may be simpler and faster overall.

A general monotone predicate need not store numbers, but it needs its own true/false direction and boundary contract. Do not claim any arbitrary predicate or answer-space search is already implemented by this equality template. [The comparison guide](../comparisons/binary-search-order-preprocessing-and-answer.md) explains that boundary without completing later source rows.

## Common failures and practice

An all-equal array is sorted, even though it is not strictly ascending. An almost-sorted array can still discard the one out-of-place answer. An ordering comparator that changes between calls breaks the proof. A linked-list midpoint is not necessarily O(1) to access. Numeric ranges also need a guaranteed in-domain answer or an absence rule.

[704](https://leetcode.com/problems/binary-search/) supplies distinct ascending values. [374](https://leetcode.com/problems/guess-number-higher-or-lower/) supplies stable direction responses over 1..n. The [practice explanations](../problem-sets/binary-search-practice.md) map those exact promises to the same safe-elimination idea. If I cannot state the promise and show the discarded inequalities, I do not yet have permission to use binary search.
