# Array rotation as a destination permutation

Rotation moves every occurrence by the same distance and wraps at a boundary. Right-rotating [1,2,3,4,5] by two gives [4,5,1,2,3]. Values are neither sorted nor deleted. Their cyclic order stays the same.

The exact source mappings are [Reversal Algorithm](../../patterns/reversal-algorithm.md), [Modular Indexing](../../patterns/modular-indexing.md) and [Cyclic Replacement](../../patterns/cyclic-replacement.md). Each has a separate guide. The [comparison](../../comparisons/rotation-mapping-vs-reversal-vs-cycles.md) starts with ownership and the required output, not an unexplained choice of loops.

## Why there are several approaches

A one-position shift is easy to trace but repeats almost the same movement for every requested step. A fresh destination array removes the overwrite dependency at the cost of result storage. Reversals exchange two contiguous blocks while restoring their internal order. Cyclic replacement instead follows the destination of each original payload, saving whatever its write would destroy.

These approaches answer the same positional question under different object and storage contracts. Changing a local reference to a fresh result does not mutate a caller's original array. A logical view with an offset also does not perform required physical writes.

Read [reversal](05-reverse-an-array.md), [array traversal](01-array-traversal.md), [modular arithmetic](../../03-basic-mathematics/README.md) and [method contracts](../../patterns/method-contracts.md) first. Range [from,to) includes from and excludes to. Its length m is to-from.

## Explicit range and distance contract

RangeRotations accepts every int payload and a signed long right distance. Negative distance means a left movement. Null throws NullPointerException. The entire half-open range is checked before allocation or any mutation; invalid endpoints throw IndexOutOfBoundsException. All outside positions remain unchanged. Empty and singleton ranges are legal.

copiedRange returns only the selected range in a fresh object, including an empty result. It does not return a full original-length copy. bySteps, byReversals and byCycles change caller-owned storage. Aliases see those writes. Zero normalized distance makes all three mutators return without movement, while the fresh API still produces an independent selected result.

step(distance,m) returns zero for an empty range and otherwise uses Math.floorMod(distance,(long)m). For positive m, the answer is between zero and m-1. Empty is handled before any division. The helper rejects a negative supplied length. No code negates Long.MIN_VALUE or takes its overflowing absolute value.

## Baseline: repeat one right step

Save the range's final payload. Move each earlier slot one position right, scanning from the end toward from. Then place the saved payload at from. Backward movement preserves each source until its last use. Forward movement would duplicate an overwritten value.

For [1,2,3,4,5], one step gives [5,1,2,3,4]; the next gives [4,5,1,2,3]. Repeating this operation s times is correct because each round adds one right movement. Each round moves m payloads, so work is Theta(1+m*s), including normalization/setup. With s near m, this is quadratic. When s is zero, it is constant work. Auxiliary storage is one saved payload and scalar indices.

## Modular indexing and a fresh destination

For local original index i, the required destination is (i+s) modulo m. Addition is widened to long before it can overflow an int. Each destination is unique: equal destination residues imply that two legal original indices differ by a multiple of m, so they are the same index. Every result slot is therefore filled exactly once.

The loop invariant says that every earlier original index has been placed at its required output position while input remains unchanged. The increasing original index eventually reaches m. Empty input performs no remainder operation inside the loop. The result takes m slots; scalar auxiliary state is constant when returned storage is reported separately. Time is Theta(m+1), even for a zero distance because an independent copy still needs its payloads.

## Reversal Algorithm: exchange two blocks

For a right shift s, split the selected range into A of length m-s and B of length s. The requested answer is B followed by A. Reverse A, reverse B, then reverse their concatenation. Reversing a concatenation reverses block order and the order within each block. The second reversal of each block restores its internal order.

![Diagram: 06 array rotation](../diagrams/06-array-rotation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Range 1,2,3,4,5<br/>Right shift 2: split A=1,2,3 and B=4,5"] --> B["Reverse A only<br/>3,2,1,4,5"]
 B --> C["Reverse B only<br/>3,2,1,5,4"]
 C --> D["Reverse the whole range<br/>4,5,1,2,3"]
 D --> E["Order inside both blocks is restored<br/>Outside range positions were never touched"]
 style E fill:#e5f2ed,stroke:#347568
```

</details>

[Editable source](../diagrams/06-array-rotation.mmd).


For [90,1,2,3,4,5,80] and [1,6), right shift two uses only [1,2,3,4,5]. The three states are [3,2,1,4,5], [3,2,1,5,4] and [4,5,1,2,3]. The full caller array ends [90,4,5,1,2,3,80]. Ninety and eighty are not members of any reversed interval.

The validated split to-s lies within [from,to]. Each reversal settles two known mirror partners, preserving the remaining originals in a smaller live interval. The prior reversal note proves that helper. Together with the block identity, this proves rotation and termination. For a nonzero shift, the exact swap count is floor((m-s)/2)+floor(s/2)+floor(m/2), giving linear time and constant scalar space. Zero shift returns before any reversals.

## Cyclic Replacement: save the overwritten original

Start with one original payload in carried. Compute its required destination, save that slot's displaced payload, write carried there, then continue with displaced. Every write settles the saved original in its final position. Reading the overwritten slot after the write would be too late.

![Diagram: 06 rotation disjoint cycles](../diagrams/06-rotation-disjoint-cycles.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Six positions, right shift 2<br/>Start with 0,1,2,3,4,5"] --> B["Cycle from 0: destinations 2,4,0<br/>Carry old 0, then old 2, then old 4"]
 B --> C["After first cycle: 4,1,0,3,2,5<br/>Odd positions are still unfinished"]
 C --> D["Cycle from 1: destinations 3,5,1<br/>Carry old 1, then old 3, then old 5"]
 D --> E["Final: 4,5,0,1,2,3<br/>gcd of 6 and 2 is 2<br/>Two cycles of three placements"]
 style C fill:#fff4df,stroke:#ad8239
```

</details>

[Editable source](../diagrams/06-rotation-disjoint-cycles.mmd).


For six positions and shift two, the first route is 0,2,4,0. It settles only even positions. The second is 1,3,5,1. Stopping after one cycle is wrong whenever the shift and length have a common divisor greater than one.

Let g=gcd(m,s), with s nonzero. A cycle closes after the least positive t satisfying m divides t*s. Dividing both by g leaves coprime integers, so that least t is m/g. Every route stays in one residue class modulo g. Starting at 0 through g-1 covers all those classes, once each. There are g cycles of m/g placements, exactly m destination writes. Euclid's gcd calculation adds logarithmic work bounded by the linear placements. Total time is linear for a nonzero shift and auxiliary state is constant; no visited array is hidden.

## Complete compiled Java

```java
package atlas.arrays;

import java.util.Objects;

/** Signed right rotations of checked half-open ranges; payloads may be any int. */
public final class RangeRotations {
  private RangeRotations() {}

  public static int step(long distance, int length) {
    if (length < 0) throw new IllegalArgumentException("negative length");
    return length == 0 ? 0 : (int) Math.floorMod(distance, (long) length);
  }

  /** Returns only the rotated range in a fresh object, including an empty result. */
  public static int[] copiedRange(int[] values, int from, int to, long distance) {
    int length = checkedLength(values, from, to);
    int[] result = new int[length];
    int shift = step(distance, length);
    for (int old = 0; old < length; old++) {
      int destination = (int) (((long) old + shift) % length);
      result[destination] = values[from + old];
    }
    return result;
  }

  public static void bySteps(int[] values, int from, int to, long distance) {
    int length = checkedLength(values, from, to);
    int shift = step(distance, length);
    for (int round = 0; round < shift; round++) {
      int savedLast = values[to - 1];
      for (int at = to - 1; at > from; at--) values[at] = values[at - 1];
      values[from] = savedLast;
    }
  }

  public static void byReversals(int[] values, int from, int to, long distance) {
    int length = checkedLength(values, from, to);
    int shift = step(distance, length);
    if (shift == 0) return;
    int split = to - shift;
    reverse(values, from, split);
    reverse(values, split, to);
    reverse(values, from, to);
  }

  private static void reverse(int[] values, int from, int to) {
    for (int left = from, right = to - 1; left < right; left++, right--) {
      int saved = values[left];
      values[left] = values[right];
      values[right] = saved;
    }
  }

  public static void byCycles(int[] values, int from, int to, long distance) {
    int length = checkedLength(values, from, to);
    int shift = step(distance, length);
    if (shift == 0) return;
    int cycles = gcd(length, shift);
    for (int start = 0; start < cycles; start++) {
      int position = start;
      int carried = values[from + start];
      do {
        int destination = (int) (((long) position + shift) % length);
        int displaced = values[from + destination];
        values[from + destination] = carried;
        carried = displaced;
        position = destination;
      } while (position != start);
    }
  }

  private static int gcd(int a, int b) {
    while (b != 0) {
      int remainder = a % b;
      a = b;
      b = remainder;
    }
    return a;
  }

  private static int checkedLength(int[] values, int from, int to) {
    Objects.requireNonNull(values, "values");
    Objects.checkFromToIndex(from, to, values.length);
    return to - from;
  }
}
```

[Source](../src/main/java/atlas/arrays/RangeRotations.java) | [Independent tests](../src/test/java/atlas/arrays/RangeRotationsTest.java). Run `mvn -pl 04-arrays -am test`, then `java -cp 04-arrays/target/classes atlas.arrays.RotationPatternsDemo` after compilation. The chapter will carry the complete actual output when this checkpoint is reviewed.

## Index safety, edge cases and mistakes

Absolute from+destination never exceeds to-1, so its int addition is safe after validation. The local position plus normalized shift can exceed int, so that different addition is explicitly widened. A remainder cannot repair an overflow that already happened. Adding m once does not normalize an arbitrary negative long; floorMod handles the full signed domain.

Check empty ranges at both ends, singleton ranges, zero/multiple distances, negative distances, Long.MIN_VALUE, duplicate and extreme payloads, one cycle and several cycles. Do not use payload values as visited markers. Every int is legal. Do not sort, reverse just once, process only the first cycle, confuse source and destination directions or mutate positions outside the requested range.

Tests compare every valid range of all 3280 ternary arrays through length seven with an independent List-rotation oracle using BigInteger normalization. Three thousand seeded full-int/full-long cases, 5000 allocation-free normalization cases, 200000-position ranges, composition without distance overflow, inverse handling without negating the minimum long, alias/fresh-result identity and invalid-before-write checks cover the contracts. Inverse/composition laws supplement an independent expected result rather than replacing it.

## Practice, recognition and revision

[Rotate Array](../../problem-sets/rotate-array.md), verified Medium 189, requires rightward caller-visible mutation and compares four approaches. [Check if Array Is Sorted and Rotated](../../problem-sets/check-if-array-is-sorted-and-rotated.md), verified Easy 1752, asks a read-only recognition question. Its official formula uses positive left rotation, unlike 189. Existence of some rotation is direction-independent, but a particular requested distance is not.

What tells me to use modular indexing? Every original position has a wraparound destination. What tells me copying is legal? The output/ownership contract, not a preference for shorter code. Why do three reversals work? They exchange blocks and restore each block's order. Why are several cycles necessary? One route covers only one gcd residue class. What must be saved before a cyclic write? The displaced original payload.

For revision, state direction, range, normalization and ownership first. Prove destination uniqueness before following cycles. Count repeated movement, returned slots and any visited storage separately. Choosing a rotation implementation does not solve cyclic sorting with duplicates or arbitrary modular maps.

## Related concepts and sources

[In-place Swapping](../../patterns/in-place-swapping.md) preserves two selected payloads; cyclic replacement may carry one through many positions. [Reversal](05-reverse-an-array.md) is a mirror permutation, not a rotation. The next source note, [Move Zeroes](07-move-zeroes.md), constructs a stable kept prefix and required zero suffix instead of following a permutation destination. Its read/write proof is separate from rotation. Later matrix rotation and cyclic-sort rows are not completed by these examples.

[CMU's scoped rotation slides](http://www.cs.cmu.edu/~sutner/pdf/60-modari.pdf) explain the block/cycle alternatives and gcd route count. [Furia's paper](https://arxiv.org/html/1406.5453v3) supplies sequence and reversal reasoning, not a copied implementation or modern timing claim. The source ledger records actual reads and source limits.

[Arrays](../README.md) | [Pattern recognition](../../PATTERN-RECOGNITION.md) | [Root](../../README.md)
