# Apply Operations to an Array

## Verified task and why operation order comes first

[LeetCode 2460, Apply Operations to an Array](https://leetcode.com/problems/apply-operations-to-an-array/) is Easy. Its visible number is 2460 and internal question identity is 2551. Official input is a non-negative int array of length 2..2000 with initial values 0..1000. For i=0 through n-2, compare the current nums[i] and nums[i+1]. If equal, double nums[i] and set nums[i+1] to zero. Otherwise do nothing. Apply these operations sequentially, then shift zeros to the end and return the resulting array. The Java entry is `public int[] applyOperations(int[] nums)`.

The word sequential matters more than the final zero movement. [2,2,2] first becomes [4,0,2]. The next comparison is zero/two, not the original two/two. Final output is [4,2,0], not [4,4,0]. This is not repeated 2048-style merging. [2,2,4] becomes [4,0,4], then [4,4,0]. Do not merge those two fours after compaction.

The course retains the official 0..1000 initial value domain and validates it before mutation. Empty/singleton and larger lengths are explicit extensions. Negative or above 1000 initial values reject with IllegalArgumentException, null with NullPointerException. The buffer method keeps input unchanged and returns fresh storage. Two-phase and fused methods return the exact supplied object and aliases see their writes. The official output does not require the course's read-only buffer ownership choice.

## Concepts, recognition and increasing hints

This combines [state simulation](../patterns/state-simulation.md) with [read/write compaction](../patterns/read-write-pointers.md). Read [Move Zeroes](move-zeroes.md) first. A final output item may be appended only after it is known no future prescribed operation can change it.

**Hint 1.** Follow the original adjacent positions in increasing order. Later comparisons must see earlier changes.

**Hint 2.** First simulate every adjacent operation, then independently remove the zeros. This gives a simple correct baseline to test against.

**Hint 3.** After handling pair i/i+1, can any later operation change the item at i? That tells you when it is safe to send that item to the output prefix.

**Hint 4.** A write index never exceeds the current read index. Prove that this cannot change the next pair's unread right neighbor before fusing the two phases.

## Straightforward buffer baseline

Clone the input so operation state is separate from caller storage. Simulate all adjacent pairs left to right in that work array. Then allocate a zero-filled result array and append every nonzero from the completed state. This has two length-sized arrays, one work array plus the returned result. Time is linear and input is unchanged. It is a meaningful baseline because 2460 does not impose 283's no-copy condition.

The oracle in tests is separate again. It stores long values in a List, updates adjacent list entries according to the statement and collects the retained result into another List. Production code uses int arrays and does not call that oracle.

## Two explicit mutation phases

After validating every original payload, process all adjacent pairs in the original object. Once the operation state is complete, scan it with read/write compaction, then fill the suffix with zero. It returns the original array. The no-overwrite proof is exactly the prefix proof from Move Zeroes, but applied to the fully transformed intermediate array.

This is already linear and constant-workspace. Fusion does not improve the asymptotic time or space class. It removes a separate complete-state scan and requires a stronger reasoning step, so the two-phase version can be the clearer choice.

## Full official example

![Diagram: apply operations to an array](diagrams/apply-operations-to-an-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 1,2,2,1,1,0<br/>Process original adjacent positions once"] --> B["i=0 compares 1 and 2<br/>No merge"]
 B --> C["i=1 merges 2 and 2<br/>1,4,0,1,1,0"]
 C --> D["i=2 sees 0 and 1<br/>No merge<br/>i=3 merges 1 and 1"]
 D --> E["After all adjacent operations<br/>1,4,0,2,0,0"]
 E --> F["Stable nonzero compaction<br/>1,4,2,0,0,0<br/>Never merge the compacted result again"]
```

</details>

[Editable diagram source](diagrams/apply-operations-to-an-array.mmd).

For [1,2,2,1,1,0], pair 0 is unequal. Pair 1 merges the twos, yielding [1,4,0,1,1,0]. Pair 2 compares zero/one and does nothing. Pair 3 merges the ones, yielding [1,4,0,2,0,0]. Pair 4 compares zero/zero; doubling zero still leaves zero. After all operations, retained order is one,four,two. Result [1,4,2,0,0,0] matches the first official example. The second [0,1] has no equal pair and compacts to [1,0].

## When fusion is safe

At loop entry for read=r, every operation before r has already happened. Pair r/r+1, if present, is the next prescribed operation. Handle it now. The value at r is then final because later operations begin strictly to its right. It may be appended to the compacted output prefix.

Write<=r. Writing the finalized value at write cannot change r+1 or anything beyond it. If write==r, that is only the current finalized slot. If write<r, it is consumed storage that no future pair will inspect. Only after the entire finalization scan ends may the rest be filled with zeros. The next read always advances, so n-read decreases by one and the process terminates.

![Diagram: apply operations finalization](diagrams/apply-operations-finalization.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before read r<br/>All pairs before r are processed<br/>write <= r"] --> B["Compare current r and r+1 if present<br/>Apply exactly this one pair operation"]
 B --> C["Current value at r is now final<br/>Future pair operations start to its right"]
 C --> D["If final current value is nonzero<br/>Copy it to write, then advance write"]
 D --> E["Destination never exceeds r<br/>It cannot change r+1 or any unread pair<br/>Advance r exactly once"]
 E --> F["After finalization scan<br/>Fill remaining output slots with zeros<br/>Separate validation still ran first"]
```

</details>

[Editable diagram source](diagrams/apply-operations-finalization.mmd).

The validation pass remains separate, and the final fill remains separate. Calling the whole wrapper one-pass would be false. The fused claim concerns one scan that combines pair finalization and stable output construction.

## Why int doubling is safe here

The original values are at most 1000. Before processing pair r, current r is either its original value or zero written by the previous pair. A previous merge stores its doubled result at r-1, not r. The untouched right neighbor is at most 1000. Thus every doubled payload is at most 2000, far inside int range. A doubled item is finalized and cannot be merged again later. Fused compaction only writes at or behind r, so it preserves this argument.

This bound depends on the input domain and one left-to-right operation per original boundary. It is not a license to multiply arbitrary ints by two. Validation rejects out-of-domain input before the first write, even if a bad value is near the tail after an otherwise mergeable pair.

## Complete original Java

```java
package atlas.arrays;

import java.util.Objects;

/** Official2460: process adjacent pairs once in left-to-right order, then compact. */
public final class ApplyOperationsPractice {
  private ApplyOperationsPractice() {}

  /** Read-only baseline with two length-sized arrays, including the returned result. */
  public static int[] byBuffer(int[] nums) {
    validate(nums);
    int[] work = nums.clone();
    for (int i = 0; i < work.length - 1; i++) {
      if (work[i] == work[i + 1]) {
        work[i] *= 2;
        work[i + 1] = 0;
      }
    }
    int[] result = new int[work.length];
    int write = 0;
    for (int item : work) if (item != 0) result[write++] = item;
    return result;
  }

  /** Two mutation phases after domain validation; returns exactly the supplied object. */
  public static int[] byTwoPhases(int[] nums) {
    validate(nums);
    for (int i = 0; i < nums.length - 1; i++) {
      if (nums[i] == nums[i + 1]) {
        nums[i] *= 2;
        nums[i + 1] = 0;
      }
    }
    int write = 0;
    for (int read = 0; read < nums.length; read++) {
      if (nums[read] != 0) nums[write++] = nums[read];
    }
    for (int i = write; i < nums.length; i++) nums[i] = 0;
    return nums;
  }

  /** Fuse finalization and compaction, not the validation or final zero-fill passes. */
  public static int[] applyOperations(int[] nums) {
    validate(nums);
    int write = 0;
    for (int read = 0; read < nums.length; read++) {
      if (read < nums.length - 1 && nums[read] == nums[read + 1]) {
        nums[read] *= 2;
        nums[read + 1] = 0;
      }
      int finalItem = nums[read];
      if (finalItem != 0) nums[write++] = finalItem;
    }
    for (int at = write; at < nums.length; at++) nums[at] = 0;
    return nums;
  }

  /** Official value domain retained; empty/singleton and larger lengths are course extensions. */
  private static void validate(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    for (int item : nums) {
      if (item < 0 || item > 1000) throw new IllegalArgumentException("value outside 0..1000");
    }
  }
}
```

Use the exact nonstatic ordinary-instance judge entry in class Solution when adapting. All three alternatives were compiled that way and executed through `new Solution()` on both official examples, six local example checks. No online submission or accepted status is claimed. The complete source is [ApplyOperationsPractice](../04-arrays/src/main/java/atlas/arrays/ApplyOperationsPractice.java). Run `mvn -pl 04-arrays -am test` at the root.

## Time and space

All methods validate n incoming values and do a bounded number of linear scans, so time is Theta(n+1). Buffer uses n work slots and n returned slots plus constant scalar state. The two in-place methods use constant auxiliary workspace and return an existing reference, not an allocated length-n result. Fusion changes the number of scans, not the linear bound. Suffix zero-fill can still examine up to n slots.

Empty and singleton extensions execute no adjacent-pair operations. All-zero input stays all zero. Equal chains are not simultaneous merges. A second call is not generally idempotent. The output [4,4,0] from [2,2,4] becomes [8,0,0] on a new call, because that is a new sequence of prescribed operations.

Tests exhaust 97656 five-payload arrays through length 7 against the independent long/List oracle, add 3000 seeded initial-domain cases and check 2000 and 200000 length inputs. They check full output, nonnegative values bounded by 2000, long total-sum preservation, null/domain rejection, buffer independence and exact same-object mutation returns. A length extension does not change the payload bound because the operation order still finalizes each doubled item once.

## Common mistakes and answered questions

**Can zeros move before the pair operations?** No. [2,0,2] must first compare two/zero and zero/two, giving [2,2,0] only after compaction. Compacting early produces adjacent twos and the wrong [4,0,0].

**Can every original equal pair merge simultaneously?** No. [2,2,2] would reuse the middle item. The second operation must read zero left by the first.

**Does fused output corrupt future operations?** Not when write<=read and current read has been finalized first. It never writes the next unread right neighbor. Changing this order would need a new proof.

**Why not accept arbitrary ints and use ordinary multiplication?** The verified official bound makes multiplication safe. The course retains it and rejects other values; it does not silently wrap overflow.

**Is fusion faster by a whole complexity class?** No. Both in-place methods are linear with constant workspace. Fusion removes an intermediate scan but adds a proof obligation and keeps validation/fill.

[Move Zeroes](move-zeroes.md) | [Source note](../04-arrays/notes/07-move-zeroes.md) | [Read/write pointers](../patterns/read-write-pointers.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
