# Two Pointers for ordered streams

## Idea, clues and preconditions

Two sorted inputs give me two local candidates for the next output value. I keep one unread index per input. Unlike opposite-end pair search, both read indices move forward through different streams. Unlike a sliding window, there is no contiguous active range whose validity must be repaired. The [main note](../04-arrays/notes/21-merge-sorted-arrays.md) covers storage choices and complete Java dependencies.

The inputs must be ordered by the key used in the comparison. Sorted by timestamp does not justify merging by account id. A fresh output cannot overlap either unread input. Duplicates are valid and must be retained unless the problem explicitly asks for aggregation or deduplication. An exhausted stream has no candidate. Test exhaustion before reading its index.

This exact method is part of [SortedArrayMerge](../04-arrays/src/main/java/atlas/arrays/SortedArrayMerge.java). Its private sorted helper checks ascending order and Objects is java.util.Objects. The full compiled class is reproduced in the main note. Null is rejected, empty runs work, length addition is checked, and input arrays are not changed.

## Template implementation

```java
  public static int[] forward(int[] left, int[] right) {
    Objects.requireNonNull(left, "left");
    Objects.requireNonNull(right, "right");
    sorted(left, left.length);
    sorted(right, right.length);
    int total = Math.addExact(left.length, right.length);
    int[] result = new int[total];
    int i = 0, j = 0, write = 0;
    while (i < left.length && j < right.length) {
      result[write++] = left[i] <= right[j] ? left[i++] : right[j++];
    }
    while (i < left.length) result[write++] = left[i++];
    while (j < right.length) result[write++] = right[j++];
    return result;
  }
```

## State trace and invariant

![Diagram: two pointer ordered merge](diagrams/two-pointer-ordered-merge.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Left: 1, 4A, 4B; right: 2, 4C"] --> B["Heads 1 and 2: emit 1"]
 B --> C["Heads 4A and 2: emit 2"]
 C --> D["Equal keys: emit left 4A"]
 D --> E["Equal keys: emit left 4B"]
 E --> F["Left empty: append right 4C"]
 F --> G["Stable result: 1, 2, 4A, 4B, 4C"]
```

</details>

For left=[1,4,4] and right=[2,4], compare 1 with 2 and emit 1. Compare 4 with 2 and emit 2. On equality emit the left 4. Emit the next left 4 before the right 4. Then copy the remaining right 4. The output is [1,2,4,4,4]. Each pointer moved only when its own element was consumed.

Before each comparison, the output is the stable sorted merge of exactly the consumed prefixes. Every unread element in a stream is at least its head. Therefore the smaller head is globally safe to emit. On equality, choosing the left head preserves conceptual left-then-right tie order. Appending the remaining suffix preserves that invariant when one stream empties. The number of remaining elements decreases by one per append, proving termination and accounting for every occurrence.

## Cost, variants and alternatives

Every output cell is written once, so time and output storage are Theta(m+n). Beyond returned output and primitive counters the merge core uses constant words. The checked API first scans inputs, still linear. If there are many runs, a min-heap avoids comparing all heads repeatedly. If one input is much shorter, binary-search placement can reduce comparisons but not required output writes. Unsorted inputs may be sorted first; include that cost. A hash map aggregates keys but does not inherently return key order.

To combine equal ids, emit one new row and advance both indices. This differs from stable multiset merging, which emits two occurrences. To count equal keys, define the required multiplicity. Union, intersection and multiset merge do not share one universal equality branch.

## Mistakes and limits

Writing this loop directly at the front of the first unread array can destroy data. Use [backward spare-tail merge](reverse-merge-spare-tail.md) or a buffer. Do not sort the caller inputs without disclosing mutation. Do not use subtraction as a comparator for extreme ints. Do not assume sorted output proves preserved multiplicities or stable identities.

## Practice, hints and revision

Easy [2570](../problem-sets/merge-id-value-streams.md) changes equality to aggregation. First expose both ids. Then ask whether the smaller id could appear later in the other stream. Finally consume both for equality and copy one-sided suffixes. Easy [88](../problem-sets/merge-sorted-array-spare-tail.md) changes output ownership and therefore direction. Its first hint is to locate writable space, not add more pointer variables.

Can I name the consumed-prefix invariant? Which equality branch belongs to this output contract? Can the output alias an unread input? Why is one-sided copying safe? Return to [Arrays](../04-arrays/README.md) or the [root](../README.md).
