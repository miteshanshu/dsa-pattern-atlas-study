# Merge Sorted Arrays by following the next safe value

## Central idea and recognition

I already know the order inside each input. I do not need to sort everything again. I only need to decide which exposed candidate comes next. Two sorted runs suggest [Two Pointers](../../patterns/two-pointer-ordered-merge.md). If the result must share the first array and its spare room is at the end, [Reverse Merge](../../patterns/reverse-merge-spare-tail.md) changes the direction so writes cannot destroy unread values.

These are exactly the two techniques mapped to source row 04.21. Merging keeps every occurrence, including duplicates. It is not the same as [removing duplicates](08-remove-duplicates.md), finding a pair sum or concatenating two already globally ordered runs. Prerequisites are [traversal](01-array-traversal.md), [insertion and deletion](02-insertion-and-deletion.md) and [complexity](../../02-time-and-space-complexity/README.md).

## Storage and ownership come before pointer choice

With a fresh output, read both heads and append the smaller. Neither source is changed. With destination prefix length m and source prefix length n, require at least m+n destination cells. Ignore spare contents, not every cell holding zero. Real zero and negative values are data. Our checked backward API allows extra tails but touches only destination [0..m+n). It rejects source/destination aliasing and checks both meaningful prefixes before any mutation. Forward output may read the same source object twice because it writes elsewhere.

Without spare capacity, this backward algorithm does not solve adjacent-run merging inside a full array. Buffering, shifts or more complicated in-place algorithms are different choices. A merge-sort reference can call its operation abstract in-place while still allocating linear auxiliary memory. Always inspect its storage contract.

## Baseline and what gets better

A straightforward baseline copies both inputs and sorts the concatenation. It is correct because sorting preserves the multiset, but costs O((m+n) log(m+n)) worst-case comparison sorting and linear output storage. Repeatedly inserting a source head into the first array can shift a long block each time, giving quadratic work. A forward merge into fresh output uses only linear work, but needs the output allocation. A backward merge reuses the reserved destination cells and needs constant auxiliary words.

This is not a claim that fresh output is wrong. It is often the clearest ownership choice. Nor does constant auxiliary storage erase the m+n cells already supplied by the caller.

## Actual backward state trace

![Diagram: 21 merge sorted arrays](../diagrams/21-merge-sorted-arrays.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["First: 1, 2, 3 and three spare cells"] --> B["Second: 2, 5, 6"]
 B --> C["i=2, j=2, write=5: place 6"]
 C --> D["Place 5 at index 4"]
 D --> E["Move first-input 3 to index 3"]
 E --> F["Tie 2 and 2: source 2 at index 2"]
 F --> G["Source exhausted: prefix 1, 2 stays"]
 G --> H["Result: 1, 2, 2, 3, 5, 6"]
```

</details>

Use destination=[1,2,3,_,_,_] and source=[2,5,6]. The underscores mean capacity, not missing numeric values. Start i=2, j=2, write=5. Put 6 at 5, then 5 at 4. Compare 3 with 2 and move 3 to 3. On the tie 2 and 2, put the source 2 at 2. Now j=-1. The original 1 and 2 are already in their correct prefix slots.

The result is [1,2,2,3,5,6]. Only four assignments and four merge-loop key comparisons were needed. Requiring six assignments would confuse result length with performed work. The separate prevalidation comparisons are not included in the Work record.

## Why it works and why it cannot overwrite a needed value

The forward invariant says output [0..write) is the stable sorted merge of consumed prefixes. Both unconsumed heads are the smallest candidates in their own runs. Choosing the smaller preserves global order and accounts for exactly one occurrence.

Backward, destination [write+1..m+n) is already the stable sorted suffix of consumed tails. Each remaining tail is the largest remaining key in its run, so the larger belongs at write. At every loop entry, write=i+j+1. While j>=0, write-i=j+1>0. The write is strictly beyond every unread first-input position, so it cannot overwrite them. Source is distinct, so writing destination cannot damage source either.

Each iteration decreases j or i and also write. Their finite unconsumed count decreases. When source is exhausted, write=i. The remaining first prefix is already positioned, so stop. If the first prefix empties earlier, copy all remaining source cells backward without reading destination [-1]. Empty source requires no core writes.

## Stability changes the tie rule with direction

Define stable order relative to conceptual left-then-right concatenation. Forward merge takes the left input on equality. Backward merge fills the latest slot, so it takes the right input on equality. With left=[2A,2B] and right=[2C], the final order must be 2A,2B,2C. Taking 2B first for the last slot would reverse cross-input precedence. [The pattern guide](../../patterns/reverse-merge-spare-tail.md) makes this visible with identities. Equal ints alone cannot prove stability.

## Complete runnable Java

The [compiled class](../src/main/java/atlas/arrays/SortedArrayMerge.java) contains the checked fresh-output and spare-tail routes and tagged versions. The tagged methods retain the same record references, not recreated records. Null live records are rejected; null spare cells are allowed.

```java
package atlas.arrays;

import java.util.Arrays;
import java.util.Objects;

/** Original checked merging helpers. Inputs are non-decreasing meaningful prefixes. */
public final class SortedArrayMerge {
  private SortedArrayMerge() {}

  public record Work(long comparisons, long writes) {}

  public record Item(int key, String label) {}

  /** Copy-and-sort baseline. Does not exploit the ordered-input promise. */
  public static int[] copyAndSort(int[] left, int[] right) {
    Objects.requireNonNull(left, "left");
    Objects.requireNonNull(right, "right");
    int[] result = Arrays.copyOf(left, Math.addExact(left.length, right.length));
    System.arraycopy(right, 0, result, left.length, right.length);
    Arrays.sort(result);
    return result;
  }

  /** Fresh output, caller inputs untouched. Linear time and output storage. */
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

  /**
   * Uses the spare tail of destination, preserving cells after m+n. Source must be distinct.
   * Validation completes before writing. Counts merge-loop key comparisons and assignments only.
   */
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

  /** Stable relative to conceptual left-then-right concatenation. Keeps record identities. */
  public static Item[] forwardItems(Item[] left, Item[] right) {
    Objects.requireNonNull(left, "left");
    Objects.requireNonNull(right, "right");
    items(left, left.length);
    items(right, right.length);
    Item[] result = new Item[Math.addExact(left.length, right.length)];
    int i = 0, j = 0, write = 0;
    while (i < left.length && j < right.length) {
      result[write++] = left[i].key() <= right[j].key() ? left[i++] : right[j++];
    }
    while (i < left.length) result[write++] = left[i++];
    while (j < right.length) result[write++] = right[j++];
    return result;
  }

  /** Fill ties from the right input first because output is being filled backward. */
  public static void backwardItems(Item[] destination, int m, Item[] source, int n) {
    Objects.requireNonNull(destination, "destination");
    Objects.requireNonNull(source, "source");
    if (m < 0 || m > destination.length || n < 0 || n > source.length || n > destination.length - m)
      throw new IllegalArgumentException("prefix/capacity");
    if (destination == source) throw new IllegalArgumentException("distinct source required");
    items(destination, m);
    items(source, n);
    int i = m - 1, j = n - 1, write = m + n - 1;
    while (j >= 0) {
      if (i >= 0 && destination[i].key() > source[j].key()) destination[write--] = destination[i--];
      else destination[write--] = source[j--];
    }
  }

  private static void sorted(int[] values, int size) {
    for (int i = 1; i < size; i++) {
      if (values[i - 1] > values[i]) throw new IllegalArgumentException("non-decreasing required");
    }
  }

  private static void items(Item[] values, int size) {
    Objects.requireNonNull(values, "values");
    for (int i = 0; i < size; i++) Objects.requireNonNull(values[i], "item");
    for (int i = 1; i < size; i++) {
      if (values[i - 1].key() > values[i].key()) throw new IllegalArgumentException("ordered keys");
    }
  }
}
```

## Complexity and validation costs

Fresh-output merge writes exactly m+n cells and takes Theta(m+n) time and output space. The unchecked backward core does at most m+n assignments, at least n assignments, and at most m+n-1 key comparisons when the total is positive. Its worst case is linear. It can do zero writes and constant core work when n=0, regardless of m. Our public checked method still validates the m meaningful first values, so its overall time is Theta(m+n) for nonempty total, even when the merge core does nothing. Empty total costs constant time.

Backward uses O(1) auxiliary words, including the small Work result. Caller-reserved capacity is not an auxiliary copy. Tagged prevalidation also scans live references. Output allocation failure remains possible for large fresh results; checked length addition prevents integer wrap, not memory exhaustion. Never compare keys by subtraction across full signed ints.

## Variants and failure conditions

Already ordered runs can sometimes be copied in blocks, but a boundary test does not remove copying into fresh output. If only the smaller input is short, binary-search-based merging can reduce key comparisons while still writing the required output. Multiple runs suggest a heap or divide-and-conquer merge. Unsorted inputs need sorting or a different data structure first. Combining equal ids requires a semantic change, advancing both on equality rather than retaining two rows. [The comparison](../../comparisons/forward-merge-vs-backward-merge.md) separates these contracts.

## Edge cases and common mistakes

Lengths identify live data, not zero values. Validate capacity using n<=destination.length-m after checking m, avoiding overflow in an unchecked m+n comparison. Do not validate irrelevant spare cells as sorted data. Do not write from the front into an unread first prefix. Do not forget remaining source values when i becomes negative. Do not copy the unchanged first prefix unnecessarily. Treat aliasing as a contract, not an accidental success on one example.

The source reference from Cornell has a printed leftover-copy assignment reading the wrong array. The source ledger records its pixel-verified counterexample. Our implementation follows buffer ownership and independent tests, not that line. There is no corresponding error in the user's source PDF.

## Verified practice and increasing hints

Easy, [88 Merge Sorted Array](../../problem-sets/merge-sorted-array-spare-tail.md), directly practises the shared-destination contract. Hint 1, locate the safe unwritten region. Hint 2, choose the next largest rather than the next smallest. Hint 3, stop after source exhaustion and prove why the first prefix needs no copy.

Easy, [2570 Merge Two 2D Arrays by Summing Values](../../problem-sets/merge-id-value-streams.md), practises forward co-traversal with equal-id aggregation. Hint 1, expose the smallest remaining ids. Hint 2, an id smaller than the other head cannot appear later in that other stream. Hint 3, equality emits one sum and consumes both. No Medium or Hard task is invented just to fill a category. Each practice has its own original explanation, code and official examples. No online acceptance is claimed.

## Revision and interview checks

Can I prove write>i while source remains? Why does the backward tie choose the right input? Which bytes or cells may change? Does n=0 make the checked method constant time? What if both inputs are the same object? How would the contract change for adjacent full runs without a spare tail? Why is a zero-sum id still present in a record merge? Answer from the invariant and ownership, not the loop shape.

Return to [Arrays](../README.md), [pattern recognition](../../PATTERN-RECOGNITION.md) or the [repository root](../../README.md).

## Run the example

After `mvn -B verify`, run `java -cp 04-arrays/target/classes atlas.arrays.SortedMergeDemo` from the repository root. The complete [demo source](../src/main/java/atlas/arrays/SortedMergeDemo.java) uses nonzero spare cells and an untouched final tail. Its output is:

```text
forward [1, 2, 2, 3, 5, 6]
backward Work[comparisons=4, writes=4]
destination [1, 2, 2, 3, 5, 6, 99]
source [2, 5, 6]
stable [Item[key=2, label=A], Item[key=2, label=B], Item[key=2, label=C]]
rows [[1, 6], [2, 3], [3, 2], [4, 6]]
```

The work record counts only core comparisons and writes. The four backward writes leave the original first two values in place. Record labels show stable order across both inputs.
