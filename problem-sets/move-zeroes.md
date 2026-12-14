# Move Zeroes

## Verified task and the output that matters

[LeetCode 283, Move Zeroes](https://leetcode.com/problems/move-zeroes/) is Easy. The full current official statement asks to move every literal zero to the end, keep the nonzero relative order and change the supplied array in place without making a copy. The Java entry is `public void moveZeroes(int[] nums)`. Official length is 1..10000 and every signed 32-bit int payload is legal. The follow-up asks whether the total number of operations can be minimized.

For [0,1,0,3,12], the required result is [1,3,12,0,0]. For [0], it is [0]. The full physical array matters. Returning a smaller logical length or merely rebinding a local parameter is not enough. The implementations extend the course contract to empty arrays, reject null and retain the caller's object. Negative nonzeros are kept, not treated as unwanted values.

I start by naming what has to stay ordered. One must precede three, and three must precede twelve. Their numeric order is irrelevant. This is stable nonzero compaction, not a numeric sort and not an arbitrary two-way partition.

## Concepts and increasing hints

Read [the source note](../04-arrays/notes/07-move-zeroes.md), [read/write pointers](../patterns/read-write-pointers.md) and the [output-contract comparison](../comparisons/stable-compaction-vs-permutation.md). The key concepts are caller-visible mutation, retained subsequences, an output-prefix invariant and a fully specified suffix.

**Hint 1.** Write the nonzeros in their original order. How many final zero slots are then forced by the unchanged array length?

**Hint 2.** One index can visit every original item. Another can count how many items were kept. The second cannot run ahead of the first.

**Hint 3.** Copy a nonzero to the next kept slot. Do not clear future slots while they still contain unread input. After the scan, clear the remaining tail.

**Hint 4.** An already-correct destination need not be assigned. This can save writes when retained values repeat. It does not imply the fewest comparisons or the fewest operations under every cost model.

## Stable shifting baseline

Maintain a kept prefix and a zero gap. When read finds a nonzero, save it, shift the intervening zeros right and put the saved item at the next kept position. For [0,0,5,7], five moves across two zeros and seven later crosses the same two-slot gap. Result [5,7,0,0] is correct and stable.

For n/2 zeros followed by n/2 nonzeros, about n-squared/4 slot moves occur. This gives quadratic worst time. With no gap, it is a linear scan with self assignments. It uses only scalar workspace and is admissible for the official in-place condition. It is a teaching baseline, not the default at maximum length.

## Buffer baseline and its explicit limitation

A fresh zero-initialized length-n array can collect nonzeros in order. Copy it back to the original object. This gets the right values in linear time, but consumes n auxiliary slots and violates the official no-copy requirement. Passing official examples does not make this variant an admissible official solution. It remains in the class to make the storage tradeoff concrete.

## Optimized overwrite and final fill

At scan-loop entry, [0,write) contains the original nonzero subsequence from [0,read), in the same order, and write<=read. Save nums[read]. If nonzero, compare it with nums[write], assign only if different and advance write. Read always advances. This only writes consumed storage or the current saved slot, never a future original value.

Initially the kept prefix is empty. On a zero it stays unchanged. On a nonzero it gains exactly that next original value. At scan termination, every nonzero is in its required position. The rest must be zero because length is fixed and exactly that many original zeros were skipped. Clearing [write,n) now cannot destroy unread input. The decreasing unread length proves termination.

For [0,1,0,3,12], read 0 skips zero. Read 1 writes one at slot 0, write 1. Read 2 skips zero. Read 3 writes three at slot 1, write 2. Read 4 writes twelve at slot 2, write 3. Temporary storage is [1,3,12,3,12]. Clear slots 3 and 4 to get [1,3,12,0,0]. The tail is part of the algorithm, not cosmetic cleanup.

## Swap frontier has a different invariant

The alternative keeps [write,read) all zero at each loop entry. A nonzero swaps into the start of that processed zero gap. When write==read, no swap is needed. Read then advances. All processed items after the kept prefix are already zero, so this variant needs no fill phase.

![Diagram: move zeroes zero gap](diagrams/move-zeroes-zero-gap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Official input 0,1,0,3,12<br/>read=0, write=0"] --> B["Skip read 0<br/>read 1 sees 1, write 0 is known zero<br/>Swap: 1,0,0,3,12; write=1"]
 B --> C["Skip read 2<br/>read 3 sees 3, write 1 is known zero<br/>Swap: 1,3,0,0,12; write=2"]
 C --> D["read 4 sees 12, write 2 is known zero<br/>Swap: 1,3,12,0,0; write=3"]
 D --> E["Processed gap stays zero at each entry<br/>Nonzeros are appended in encounter order<br/>No final fill is needed"]
```

</details>

[Editable diagram source](diagrams/move-zeroes-zero-gap.mmd).

The stronger gap condition is what makes the replacement with zero safe. It is not true in the overwrite method. Arbitrary swapping from the right is unsafe. On [0,1,2], moving the last nonzero into the first zero gives [2,1,0], not [1,2,0]. Nonzero encounter order controls the write frontier.

## What minimizing writes really means

![Diagram: move zeroes](diagrams/move-zeroes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 0,1,1<br/>Required result 1,1,0"] --> B["Only slots 0 and 2 differ<br/>Any array-slot solution needs at least 2 writes"]
 B --> C["Overwrite: slot 0 becomes 1<br/>Slot 1 already equals 1, skip it<br/>Suffix slot 2 becomes 0"]
 C --> D["Exactly 2 changed-slot writes<br/>Every destination is visited once"]
 D -. "Different cost" .-> E["Swap frontier does 2 swaps<br/>4 slot writes, including an intermediate zero<br/>Still linear and stable for nonzeros"]
 E --> F["More comparisons can save writes<br/>No claim of globally fewest operations<br/>Literal zero labels have no identity"]
```

</details>

[Editable diagram source](diagrams/move-zeroes.mmd).

Let the final required array be fixed. Every slot whose original value differs from its final value needs at least one write. In guarded overwrite, each prefix output slot is visited once as a destination. Tail slots are a disjoint set visited once in the fill. A slot has not been changed before its own destination check, because all earlier destination indices are smaller. The method assigns exactly the differing slots, once each. That meets this array-slot-write lower bound.

On [0,1,1], the second output one already matches slot 1. Guarded overwrite changes slot 0 to one and slot 2 to zero, two writes. Swap first exchanges positions 0/1, giving [1,0,1], then 1/2, giving [1,1,0], four slot writes. Swap remains linear and may avoid a second suffix scan. Extra comparisons in overwrite can cost more than saved writes on another machine. The narrower write theorem is supported; a globally minimum total-operation claim is not.

## Complete original Java

```java
package atlas.arrays;

import java.util.Objects;

/** Standalone official283 approaches. All preserve the caller's full array and nonzero order. */
public final class MoveZeroesPractice {
  private MoveZeroesPractice() {}

  public static void byShifting(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    int next = 0;
    for (int read = 0; read < nums.length; read++) {
      if (nums[read] != 0) {
        int item = nums[read];
        for (int at = read; at > next; at--) nums[at] = nums[at - 1];
        nums[next++] = item;
      }
    }
  }

  /** A linear buffer baseline, but NOT admissible for the official no-copy condition. */
  public static void byBuffer(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    int[] packed = new int[nums.length];
    int kept = 0;
    for (int item : nums) if (item != 0) packed[kept++] = item;
    for (int i = 0; i < nums.length; i++) nums[i] = packed[i];
  }

  public static void bySwapping(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    int write = 0;
    for (int read = 0; read < nums.length; read++) {
      if (nums[read] != 0) {
        if (write != read) {
          nums[write] = nums[read];
          nums[read] = 0;
        }
        write++;
      }
    }
  }

  /** Minimizes changed array-slot writes, not every possible operation or comparison. */
  public static void moveZeroes(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    int write = 0;
    for (int read = 0; read < nums.length; read++) {
      int item = nums[read];
      if (item != 0) {
        if (nums[write] != item) nums[write] = item;
        write++;
      }
    }
    for (int at = write; at < nums.length; at++) {
      if (nums[at] != 0) nums[at] = 0;
    }
  }
}
```

These are independent approaches, not calls into another solution or repository. To adapt one for the official judge, use ordinary class Solution and its exact nonstatic void entry, retaining needed imports. The local adapters instantiated `new Solution()` for all four alternatives and ran both official examples. The buffer adapter is explicitly marked as failing the no-copy condition despite matching output. No online accepted submission is claimed.

Run `mvn -pl 04-arrays -am test` from the root. The source class is [MoveZeroesPractice](../04-arrays/src/main/java/atlas/arrays/MoveZeroesPractice.java).

## Complexity and edge cases

Overwrite scans n positions and then at most n tail positions. Total time is Theta(n+1), with constant scalar workspace and zero auxiliary arrays. Swap scans n positions with at most two writes per displaced nonzero and constant scalar state. Shifting is quadratic worst case, linear without shifts. Buffer has linear time and n auxiliary slots.

All-zero, no-zero, singleton, repeated nonzero, negative, int-extreme and already-compacted inputs are valid. The guarded linear methods do no writes to an already-compacted input, but still scan it. Running the default twice is idempotent. A selected-range extension lives in the core class and returns an absolute boundary; this official entry remains whole-array and void.

Tests compare full arrays with an independent List-based retained-subsequence oracle. They exhaust 29524 ternary arrays through length 9, add 2000 seeded full-int arrays, check both official examples and exercise 10000 and 200000 length linear cases. The quadratic baseline is deliberately excluded from huge fixtures. These counts describe fixtures, not a proof by enumeration of all int arrays.

## Common mistakes and answered questions

**Why does write move only on nonzero?** It counts the output already kept. Advancing on zero reserves an unwanted hole and breaks the prefix invariant.

**Why not sort?** Numeric sort can reorder nonzeros. Even sorting by zero membership needs stability and adds machinery that the direct prefix proof avoids.

**Is the entire processed interval always zero after write?** Only for the swap variant. The overwrite variant can leave duplicates until final fill.

**Does the buffer solve official 283?** It demonstrates output construction, but it violates the explicit no-copy condition. Match both values and constraints.

**Does minimum writes settle the official follow-up completely?** It settles one precise metric. It does not establish a machine-independent minimum total operation count.

[Next practice, sequential operations before compaction](apply-operations-to-an-array.md) | [Source note](../04-arrays/notes/07-move-zeroes.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
