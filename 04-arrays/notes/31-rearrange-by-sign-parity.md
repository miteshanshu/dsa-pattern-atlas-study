# Rearrange by Sign / Parity

[Arrays](../README.md) | [Root](../../README.md)

## Topic introduction

Grouping evens before odds sounds close to alternating positive and negative numbers. The output rules are different. A partition puts one category together before the other. Alternation reserves every other output position for each category. Stability adds another rule: numbers from the same category must keep their encounter order.

The source row 04.31 names **Two Pointers** and **Partitioning**. Both apply to grouping. I use the existing [Two Pointers guide](../../patterns/two-pointers-boundaries.md) for movement proofs and the separate [Partitioning guide](../../patterns/partitioning.md) for the group invariant. Neither term by itself promises stability, sorted groups or alternating positions.

## Why this concept exists

Sorting can bring categories together, but it also orders values that may not need ordering. If the only question is whether an item satisfies a predicate, grouping can settle each item once. The important first step is reading the output contract. Saving memory is not useful if the swaps destroy an order that the question requires.

## Prerequisites and terms

Read [array traversal](01-array-traversal.md), [reversal](05-reverse-an-array.md), [Move Zeroes](07-move-zeroes.md) and [complexity](../../02-time-and-space-complexity/README.md). A predicate is a yes/no test on one value. A partition boundary is the first index in the false group. A half-open range includes its start and excludes its end.

Here even means `(value & 1) == 0`, including negative even numbers and zero. Negative means `value < 0`; zero belongs to the nonnegative group. The alternation helper instead rejects zero. These are explicit API choices, not interchangeable definitions of sign.

## Visual explanation

![Diagram: 31-rearrange-by-sign-parity](../diagrams/31-rearrange-by-sign-parity.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 3, 1, 2, 4<br/>Unknown region is indices 0 through 3"] --> B["Odd at left: exchange with last unknown<br/>4, 1, 2, 3; right becomes 3"]
 B --> C["Recheck left: 4 is even<br/>left becomes 1"]
 C --> D["Odd at left: exchange with index 2<br/>4, 2, 1, 3; right becomes 2"]
 D --> E["Recheck 2: even<br/>left and right meet at boundary 2"]
 E --> F["Evens before boundary; odds after<br/>Not sorted and not stable"]
```

</details>

[Editable source](../diagrams/31-rearrange-by-sign-parity.mmd).

## Straightforward approaches

A simple stable grouping solution collects the true group and false group in separate lists, then concatenates them. Every item appears once in exactly one group, so it is correct. It needs O(n) additional entries, and Java Integer lists also box primitive values. A direct output array avoids that boxing.

Another baseline repeatedly finds a later item that belongs earlier and rotates it into position. Moving the intervening block preserves relative order, but can move a linear number of items for each placement. Alternating categories in the wrong order can therefore take quadratic time. It is a valid small-input choice, not our linear implementation.

Numeric sorting is not a general grouping solution. Sorted `[-3,-2,-1,0,1,2]` still interleaves odd and even values. A comparator must compare the category if grouping is the goal. Sorting adds an order the contract may not need. Do not assume all Java sorting routes have the same storage cost.

## Two Pointers, shrink the unknown interval

For even-first grouping, keep `[0,left)` even, `[left,right)` unknown and `[right,n)` odd. Initially the first and last regions are empty. If the left value is even, extending the left region is safe. If it is odd, reduce right and swap that odd value into the suffix. The incoming left value was unknown. Inspect it again rather than moving past it.

Every iteration reduces `right-left` by one. Swaps preserve the multiset, and no settled region is disturbed. When both boundaries meet, the unknown region is empty. The returned index is the number of evens and the first odd index. Empty or all-even arrays can return n. There need not be an element at the boundary.

## Partitioning, scan and write

For negative-first grouping, keep `[0,write)` negative and `[write,read)` nonnegative. Everything from read onward is unprocessed. When read sees a negative, exchange it with write and advance write. Read advances on every iteration. Since write never exceeds read, this does not destroy unread input.

The negative items reach the prefix in encounter order. That is only one-sided order preservation. The displaced nonnegative items can change order. For `[1,-1,2,-2]`, the result is `[-1,-2,2,1]`. Calling this a stable partition would be wrong because one of the groups was reversed.

## Stable grouping with an output buffer

Count evens first. This count is the beginning of the odd output region. Scan again, writing each even to the next even slot and each odd to the next odd slot. Each region receives values in the order read, so both groups are stable. The ranges do not overlap, and every input item is written once. The result is a fresh array; the input stays unchanged.

The two in-place methods need a constant number of scalar variables. The stable copy uses an output array of n ints. If output storage is excluded by a convention, scalar workspace is constant, but the new array still exists and costs O(n). State both facts. This simple choice does not prove stable linear constant-workspace partitioning impossible. Advanced algorithms exist under stated computation models; they are outside this implementation.

## Java implementation and ownership

Null input throws NullPointerException. All int payloads are supported, including both endpoints. The two in-place methods mutate the caller's array. No extra array is returned. The stable copy is detached, even for empty input. None is a concurrent-mutation-safe API.

```java
package atlas.arrays;

import java.util.Objects;

/** Binary partitioning is a grouping contract, not sorting or alternation. */
public final class BinaryPartitions {
  private BinaryPartitions() {}

  /** Mutates values, returns first odd index. Order within either group is not promised. */
  public static int evensFirstInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    int left = 0;
    int right = values.length;
    while (left < right) {
      if ((values[left] & 1) == 0) {
        left++;
      } else {
        int saved = values[left];
        values[left] = values[--right];
        values[right] = saved;
        // The new left value is still unclassified. Do not advance left here.
      }
    }
    return left;
  }

  /** Same-direction partition. Zero belongs to the nonnegative group. */
  public static int negativesFirstInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    int write = 0;
    for (int read = 0; read < values.length; read++) {
      if (values[read] < 0) {
        int saved = values[write];
        values[write++] = values[read];
        values[read] = saved;
      }
    }
    return write;
  }

  /** Fresh output, even group and odd group each keep input encounter order. */
  public static int[] stableEvensFirstCopy(int[] values) {
    Objects.requireNonNull(values, "values");
    int evens = 0;
    for (int value : values) if ((value & 1) == 0) evens++;
    int[] output = new int[values.length];
    int evenWrite = 0;
    int oddWrite = evens;
    for (int value : values) {
      if ((value & 1) == 0) output[evenWrite++] = value;
      else output[oddWrite++] = value;
    }
    return output;
  }
}
```

## Stable sign alternation is a separate contract

For balanced nonzero signs, reserve indices 0, 2, 4,... for positives and 1, 3, 5,... for negatives. Keep separate counts. The kth positive goes to 2*k and the kth negative to 2*k+1. Read order provides stability. Equal counts ensure all assigned positions exist, and every slot is assigned exactly once.

The reusable helper first validates even length, no zero and equal counts. It throws IllegalArgumentException before output allocation if these conditions fail. Input is never changed. Empty input is supported by this helper although the official practice starts at length 2. No absolute value or negation is used, so Integer.MIN_VALUE is safe. A position is derived only when writing, avoiding a theoretical overflowing final one-past odd pointer on extremely large arrays. Allocation can still fail.

```java
package atlas.arrays;

import java.util.Objects;

/** Balanced nonzero signs, stable within each sign, fresh positive-first output. */
public final class StableSignAlternation {
  private StableSignAlternation() {}

  public static int[] positiveFirstCopy(int[] values) {
    Objects.requireNonNull(values, "values");
    if ((values.length & 1) != 0) throw new IllegalArgumentException("even length required");
    int positives = 0;
    for (int value : values) {
      if (value == 0) throw new IllegalArgumentException("zero has no allowed sign");
      if (value > 0) positives++;
    }
    if (positives != values.length / 2)
      throw new IllegalArgumentException("equal positive and negative counts required");
    int[] output = new int[values.length];
    // Counts are bounded by n/2. Derive an index only when an element is written,
    // so no final one-past odd pointer can overflow for a theoretical huge array.
    int positiveCount = 0;
    int negativeCount = 0;
    for (int value : values) {
      if (value > 0) output[2 * positiveCount++] = value;
      else output[2 * negativeCount++ + 1] = value;
    }
    return output;
  }
}
```

## Detailed dry run

For parity `[3,1,2,4]`, begin left 0/right 4. Swap index 0 with 3: `[4,1,2,3]`, right 3. Inspect 4 and advance left 1. Swap index 1 with 2: `[4,2,1,3]`, right 2. Inspect 2 and advance left 2. Return 2. The evens are 4, 2 rather than 2, 4, which proves instability with distinct values.

For stable parity on the same input, evenCount 2 starts the odd writer at 2. Read 3 into output 2, 1 into output 3, 2 into output 0 and 4 into output 1. The result is `[2,4,3,1]`.

For `[3,1,-2,-5,2,-4]`, the stable alternation writes 3 to 0, 1 to 2,-2 to 1,-5 to 3, 2 to 4 and-4 to 5. The result is `[3,-2,1,-5,2,-4]`. Positive and negative order both match their own input subsequences. A normal negative-first partition cannot promise this arrangement.

The [worked traces](../../worked-examples/partition-boundaries-and-stable-slots.md) include every boundary state and a failure case. Run `java -cp 04-arrays/target/classes atlas.arrays.PartitionDemo` after compilation.

```java
package atlas.arrays;

import java.util.Arrays;

public final class PartitionDemo {
  private PartitionDemo() {}

  public static void main(String[] args) {
    int[] parity = {3, 1, 2, 4};
    int boundary = BinaryPartitions.evensFirstInPlace(parity);
    System.out.println("even boundary=" + boundary + ", values=" + Arrays.toString(parity));
    int[] signs = {4, -1, 0, -3, 2};
    boundary = BinaryPartitions.negativesFirstInPlace(signs);
    System.out.println("negative boundary=" + boundary + ", values=" + Arrays.toString(signs));
    System.out.println(
        "stable parity="
            + Arrays.toString(BinaryPartitions.stableEvensFirstCopy(new int[] {3, 1, 2, 4})));
    System.out.println(
        "stable alternating="
            + Arrays.toString(
                StableSignAlternation.positiveFirstCopy(new int[] {3, 1, -2, -5, 2, -4})));
  }
}
```

Actual output from the compiled demo follows.

```text
even boundary=2, values=[4, 2, 1, 3]
negative boundary=2, values=[-1, -3, 0, 4, 2]
stable parity=[2, 4, 3, 1]
stable alternating=[3, -2, 1, -5, 2, -4]
```

## Complexity and its causes

Each in-place partition has Theta(n+1) time, including empty-call overhead, and O(1) auxiliary storage. Inward partition reduces the unknown interval once per iteration; scan/write examines each index once. Already grouped input does not cause an early exit. Self-swaps are allowed.

Stable parity takes two passes plus n output writes and allocation, so Theta(n+1) time and O(n) output storage. Stable alternation validates once, then fills once, with the same bounds for valid input. Rejected input can stop earlier and no output is returned. The array is not free just because it is the answer.

## Pattern recognition and selection

A yes/no grouping request with mutation allowed and no stability requirement fits an in-place partition. A required original order in both groups fits a buffered stable partition when extra storage is allowed. A required alternating result fits separate destination positions, not a contiguous boundary. A three-way classification such as zero/one/two needs another invariant; see [three-value sorting](20-sort-0s-1s-and-2s.md).

The [comparison](../../comparisons/partition-stability-vs-alternation.md) separates these output contracts. The source's two named techniques stay intact; this lesson does not complete later quicksort or selection rows just because they also use partitioning.

## Edge cases and common mistakes

Empty and singleton grouping inputs are valid. All-true returns n, all-false returns 0. Duplicate values do not remove the permutation requirement. A test that checks only category order can accidentally accept lost or duplicated values.

Do not increment left after an odd swap: `[1,2,3]` exposes the skipped incoming item. Do not call a stable positive prefix a stable full partition. Do not put zero into the alternating sign helper without defining a third policy. Do not test Java oddness using `value % 2 == 1`; negative odd remainders are -1. `value % 2 != 0` or a low-bit test works. There is no measured speed claim for one here.

Unequal sign counts may make a fully alternating output impossible. A generalized task must decide whether to reject, append leftovers, or relax alternation. The helper rejects rather than silently inventing a policy. Values near int limits do not require summing them or taking absolute values.

## Practice problems

[Easy 905 Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/description/) accepts any valid even-before-odd permutation. It does not require stability or in-place mutation. [Medium 2149 Rearrange Array Elements by Sign](https://leetcode.com/problems/rearrange-array-elements-by-sign/description/) requires positive-first alternation and encounter order within each sign. Both current statements are free. There is no forced Hard entry. See [increasing hints and original independent adapters](../../problem-sets/parity-partition-and-sign-alternation.md). Local tests are not online acceptance.

## Revision notes

Write the predicate, order rule, mutation rule and returned boundary before choosing a loop. Prove the unknown region shrinks. Reinspect incoming unknown values. Test permutation separately from category layout. Stability concerns both groups. Alternation reserves positions instead of a single contiguous prefix.

## Interview questions

**Why does right exclude its own index?** It makes the unknown region `[left,right)` and permits n as a boundary without reading index n.

**Can both pointers move after every swap?** Not in the taught inward partition. The incoming left item is not classified yet.

**Why is negative-first scan/write not stable?** Selected values retain order, but the displaced nonnegative values can overtake each other.

**Does a stable output need sorted input?** No. Stability keeps encounter order rather than numeric order.

**Why count before stable grouping?** The false-group start depends on the true count. Alternation knows each category's slots in advance under the balanced contract.

## Related concepts and checks

Return to [Two Pointers](../../patterns/two-pointers-boundaries.md), [Partitioning](../../patterns/partitioning.md), [Move Zeroes](07-move-zeroes.md) and [three-value sorting](20-sort-0s-1s-and-2s.md). Sources distinguish Java semantics, official practice contracts and secondary variants. Exhaustive small signed inputs, independent filter/multiset checks, seeded full-int arrays, extreme values, aliasing and invalid sign inputs are covered in the tests. Later source rows remain separate.
