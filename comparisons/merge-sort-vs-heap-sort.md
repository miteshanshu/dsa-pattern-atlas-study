# Copied merge sort versus in-place heap sort

Both provided methods have O(n log n) worst-case sorting time. They differ in storage, mutation and how equal values are handled.

## Shared contract

Both order primitive int values ascending without using a built-in sorting function. Both handle negatives, duplicates and extreme values by direct comparisons rather than subtraction. Seeded tests compare their results with the JDK sort as an independent oracle; the JDK call appears only in tests.

## Copied merge sort

The method returns an independent sorted clone. A shared merge buffer is also linear in input length, and balanced recursion adds O(log n) active frames. Required output and auxiliary buffer are separate allocations even though both are O(n).

Choosing the left item on equal front values preserves relative order during merging. With a record-aware adaptation, that tie rule supports stability. Primitive int arrays alone cannot expose the identities of equal values, so output-value tests do not independently prove identity stability.

## Iterative in-place heap sort

The method builds a max heap in the caller's array. It repeatedly fixes the greatest remaining value at the end of the unsorted prefix. Iterative sift-down uses constant local workspace and no growing recursive stack.

The input is mutated, and every alias observes the new order. Swaps do not provide stability as a general record-sorting guarantee. Equal values can also make this exact sift implementation stop early on particular inputs; its worst-case bound is not an exact duration for every input.

## Worked example

On [3,1,2], merge sorting produces a separate [1,2,3] and leaves the original unchanged. Heap sorting moves 3 into the last position, then fixes 2 behind 1, changing the same input to [1,2,3]. The value result agrees while object identity and mutation differ.

## Choosing between them

If preserving input is mandatory, the copied merge method already satisfies that contract. Cloning before heap sorting is another valid option, but its complete workflow now allocates O(n) extra storage.

If constant auxiliary workspace and mutation are acceptable, iterative heap sort fits. If stable record order matters, use a properly adapted stable merge routine and budget its buffer. If only a rank or a small number of extremes is needed, consider selection instead of sorting everything.

The [Sort an Array practice](../problem-sets/sort-an-array.md) specifically discusses the minimal-extra-space aim and therefore uses the heap-based adapter as its main solution.

[Complete sorting source](../02-time-and-space-complexity/src/main/java/atlas/complexity/SearchAndSortPatterns.java) | [Divide and conquer](../patterns/divide-and-conquer-analysis.md) | [Efficient sorting](../patterns/efficient-sorting.md) | [Repository root](../README.md)
