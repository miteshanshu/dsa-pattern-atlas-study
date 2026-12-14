# Reverse Merge into a reserved tail

## Recognition and the storage promise

I choose backward output when the first input already occupies the beginning of the destination and enough unused capacity follows it. The next largest key belongs in the last remaining slot. This is a storage-safety argument, not a general rule that reverse loops are faster. The [source row](../04-arrays/notes/21-merge-sorted-arrays.md) maps this separately from general [ordered co-traversal](two-pointer-ordered-merge.md).

The destination has m live sorted values and at least n spare cells. Source has n live sorted values and is a distinct array. The checked implementation supports extra irrelevant tails, but source/destination aliasing is rejected even for empty prefixes. It validates live values before any writes. Spare values are ignored, whether zero, negative, sentinel or null in the tagged version.

This method comes from the complete [SortedArrayMerge class](../04-arrays/src/main/java/atlas/arrays/SortedArrayMerge.java), reproduced in the main note. It depends on that class's Work record, sorted validator and java.util.Objects. Work counts merge-loop comparisons and assignments, not prevalidation. This is a method excerpt, not a standalone judge submission.

## Template implementation

```java
  public static Work backward(int[] destination, int m, int[] source, int n) {
    Objects.requireNonNull(destination, "destination");
    Objects.requireNonNull(source, "source");
    if (m < 0 || m > destination.length || n < 0 || n > source.length || n > destination.length - m)
      throw new IllegalArgumentException("prefix/capacity");
    if (destination == source) throw new IllegalArgumentException("distinct source required");
    sorted(destination, m);
    sorted(source, n);
    int i = m - 1, j = n - 1, write = m + n - 1;
    long comparisons = 0, writes = 0;
    while (j >= 0) {
      boolean takeLeft = false;
      if (i >= 0) {
        comparisons++;
        takeLeft = destination[i] > source[j];
      }
      if (takeLeft) destination[write--] = destination[i--];
      else destination[write--] = source[j--];
      writes++;
    }
    return new Work(comparisons, writes);
  }
```

## Safety invariant and termination

Let i and j be last unread indices. The target suffix strictly after write is complete and sorted. Initially it is empty. We maintain write=i+j+1. While source remains, j>=0, so write>i. A write cannot touch the destination's unread prefix. Comparing tails chooses the maximum of all remaining values. The candidate comes from a safe read, then exactly one read index and write decrease. The number of unread values decreases, so the loop terminates.

If j becomes negative, write=i. Remaining first values are already correctly placed. If i becomes negative first, no first value is read again and all remaining source values must still be copied. Using while(i>=0) would miss them. The destination may have untouched cells after m+n; they are outside the result and remain unchanged.

## Why the tie goes the other way

![Diagram: reverse merge spare tail](diagrams/reverse-merge-spare-tail.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Left live: 2A, 2B; spare: one cell"] --> B["Right live: 2C"]
 B --> C["Last output slot is index 2"]
 C --> D["Equal keys: take right 2C first"]
 D --> E["Source exhausted: left prefix stays"]
 E --> F["Stable output: 2A, 2B, 2C"]
 F --> G["Left-first backward tie would be wrong"]
```

</details>

Left=[2A,2B], right=[2C]. We define stability against concatenation left then right. The latest slot belongs to 2C, then the original left prefix stays 2A,2B. Taking the left equal key for the last slot would place 2B after 2C, violating precedence. Each input is itself traversed backward, so taking its last unread record retains that input's order in the forward final result. Tagged randomized tests compare exact references against a stable reference sort, not merely equal record values.

## Dry run with overwritten spare cells

With destination=[1,3,77,77,918], m=2, source=[2,4,-999], n=2, start i=j=1 and write=3. Put 4 at 3, move 3 to 2, put 2 at 1. Source is exhausted and 1 stays at 0. Final destination is [1,2,3,4,918]. The meaningless 77 values were replaced, the destination 918 tail and source-999 tail were ignored. The source itself was not changed.

## Cost and alternatives

The core makes at most m+n writes, but not always exactly that many. It makes no writes when n=0. Its worst-case time is O(m+n) and auxiliary storage is O(1). The public checked API scans both live prefixes, so nonempty total takes Theta(m+n) including validation. Do not mix that claim with the unchecked loop's best case. Allocated destination capacity remains part of the caller's storage.

No spare tail means the overwrite proof fails. A fresh-output [forward merge](two-pointer-ordered-merge.md) is linear with output allocation. Shifting can avoid a big buffer but can take quadratic time. Advanced constant-space adjacent merging needs a different proof. Princeton's reverse-copy sentinel-style merge exercise is a different algorithm and can be unstable. The word reverse alone does not establish the same contract.

## Failure checks, practice and revision

Use [88](../problem-sets/merge-sorted-array-spare-tail.md) for the direct contract. Hint 1, find the first slot safe to overwrite. Hint 2, choose the maximum tail. Hint 3, prove write-i=j+1 and stop at source exhaustion. Then compare [2570](../problem-sets/merge-id-value-streams.md), where fresh output and equal-id aggregation make forward traversal natural.

A zero value is not an end marker. Avoid integer addition overflow when checking capacity. Reject aliasing rather than relying on lucky data. Check nulls and sortedness before mutation. Explain whether validation counts in measured work. Can I construct a case with zero core writes but linear validation? Return to the [comparison](../comparisons/forward-merge-vs-backward-merge.md), [Arrays](../04-arrays/README.md) or [root](../README.md).
