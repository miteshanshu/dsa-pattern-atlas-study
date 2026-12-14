# Reverse an array by settling mirror positions

Reversal changes position, not value. For an array of length n, the value originally at index i belongs at n-1-i. I start with that mapping because it tells me what a correct result means before choosing a loop. Reversing [9,2,7,4,5] gives [5,4,7,2,9]. It does not sort the values, remove duplicates or compute a suffix summary.

The exact source mappings are [Two Pointers](../../patterns/two-pointers-boundaries.md) and [In-place Swapping](../../patterns/in-place-swapping.md). The first chooses which unresolved positions to handle. The second preserves both payloads while changing caller-owned storage. They work together. The [comparison](../../comparisons/mirror-placement-vs-endpoint-elimination.md) separates them from sorted pair elimination and from a fresh-output alternative.

## Why the output and ownership contract come first

A fresh reversed array and a reversed original can contain the same values while doing different jobs. If another reference still needs the original order, changing it is wrong. If a method must change the supplied object, assigning a local variable to a new reversed array is also wrong. Decide which object owns the result before comparing workspace.

Reversal is useful for changing sequence direction and as a building block when a larger algorithm has proved that reversing a selected region is valid. A reverse scan alone only changes visit order. Its output might be a sum, a summary or no new array at all. Continue with the separately reviewed [Array Rotation](06-array-rotation.md) note. It combines a block-reversal identity with modular destination and all-cycle reasoning; reversal examples alone do not complete those additional techniques.

Start with [array basics](../../01-programming-fundamentals/notes/08-arrays-and-basic-collections.md), [for loops](../../01-programming-fundamentals/notes/04-for-loops.md), [linear complexity](../../02-time-and-space-complexity/notes/07-linear-complexity-o-n.md) and [method contracts](../../patterns/method-contracts.md).

## Explicit APIs, including a bounded range

ArrayReversal accepts every int payload. Null rejects. Whole-array methods also accept empty and singleton arrays. reversedCopy returns a fresh whole-array result and leaves every input slot alone. Even empty input gets a different array object.

copyReversedRange(values,from,to) returns only the reversed contents of the half-open interval [from,to). Its result length is to-from, not the original array length. reverseRangeInPlace changes exactly that interval in the original object. Positions before from and at/after to remain unchanged. reverseInPlace is its whole-array wrapper.

The complete range is checked before allocation or any write. Valid endpoints satisfy 0<=from<=to<=length. Empty ranges are legal at both zero and length. An invalid interval throws IndexOutOfBoundsException without partially rearranging the input. This is a useful difference from finding an illegal endpoint halfway through a mutation.

## Direct construction, with no overwrite dependency

The straightforward fresh method allocates k slots for a selected range of length k. For output offset zero, read original position to-1. For offset one, read to-2, and continue. Output offset p receives values[to-1-p]. Each assignment reads unchanged input because the destination is another object.

Before an iteration, every earlier result offset has its required mirrored value and the input is unchanged. The next assignment establishes exactly one more correct output slot. The increasing offset eventually reaches k. This proves the complete returned range, including an empty result where there are no assignments.

This method is already linear. The in-place version removes input-sized result allocation only when mutation is the intended contract. It does not turn a quadratic baseline into a linear algorithm. Calling it faster without naming the cost being removed would hide the real choice.

## Endpoint placement and the saved value

Set left=from and right=to-1. While left<right, save the old left payload. Put the old right payload at left, then put the saved old left payload at right. Only after both writes, increment left and decrement right. The temporary is necessary because the first array write destroys one old slot value.

![Diagram: 05 reverse an array](../diagrams/05-reverse-an-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original 9,2,7,4,5<br/>left 0, right 4"] --> B["Save 9; place 5 then 9<br/>5,2,7,4,9<br/>left 1, right 3"]
 B --> C["Save 2; place 4 then 2<br/>5,4,7,2,9<br/>left 2, right 2"]
 C --> D["Center 7 maps to itself<br/>Stop before crossing<br/>Two swaps, no sorting"]
 style D fill:#e5f2ed,stroke:#347568
```

</details>

[Editable source](../diagrams/05-reverse-an-array.mmd).

For [9,2,7,4,5], the first swap settles indices zero/four and gives [5,2,7,4,9]. The next settles one/three and gives [5,4,7,2,9]. Both boundaries then equal two. The center seven is its own mirror and needs no swap. Equal endpoint values do not invalidate the mapping; the positions still form a pair.

## Why the loop is correct and terminates

At the start, no endpoint has been settled, so the entire selected range is still original. Maintain two facts. Positions already removed from the live interval contain their required original mirror values. Positions still inside it retain the originals needed by the next swaps. Outside the selected range, nothing changes.

The current endpoints are mirror partners. Saving left preserves its original value while right moves into left. Restoring saved into right places the other original in its final position. No earlier settled position is touched. Moving both boundaries inward therefore preserves the invariant for a smaller live interval.

Each iteration removes two positions from that interval. A nonnegative count of unresolved mirror pairs decreases by one, so the loop cannot continue forever. At exit an even-length range has no middle positions left. An odd-length range has one center, whose mirror is itself and whose original value remains. Together with the settled outside pairs, that is the full required reversal.

## Range dry run and index safety

For [9,2,7,4,5] and [1,4), the eligible original sequence is [2,7,4]. One swap changes the caller's object to [9,4,7,2,5]. The nine/five outside stay in their slots. The copy API instead returns a new [4,7,2] and leaves the five-position original unchanged.

![Diagram: 05 reversal range and outside](../diagrams/05-reversal-range-and-outside.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original 9,2,7,4,5<br/>Requested half-open range 1 to 4<br/>Only 2,7,4 belongs to it"] --> B["left 1, right 3<br/>Save 2; move 4 then restore 2<br/>9,4,7,2,5"]
 B --> C["Outside 9 and 5 stays unchanged<br/>Center 7 stays in its slot<br/>Caller aliases see these writes"]
 C -. "Different result contract" .-> D["copyReversedRange returns 4,7,2<br/>A fresh three-slot array<br/>Original remains 9,2,7,4,5"]
```

</details>

[Editable source](../diagrams/05-reversal-range-and-outside.mmd).

Checked endpoints make k=to-from nonnegative and representable as int. The copy expression to-1-offset stays between from and to-1 whenever an assignment runs. It does not add from+to, which could overflow even when each endpoint is legal. In the mutator, right may initially be -1 only for an empty range at zero. The guard prevents any access in that case.

While left<right, both endpoints are valid and distinct. Incrementing left or decrementing right cannot run past an int boundary: left is below a valid right before it increments, and right is above a nonnegative left before it decrements. There is no doubled-index guard, payload addition or arithmetic-swap overflow.

## Complete compiled Java

```java
package atlas.arrays;

import java.util.Objects;

/** Reversal preserves occurrences, not sortedness or the caller's old order. */
public final class ArrayReversal {
  private ArrayReversal() {}

  /** A fresh whole-array result; even empty input gets a separate object. */
  public static int[] reversedCopy(int[] values) {
    Objects.requireNonNull(values, "values");
    return copyReversedRange(values, 0, values.length);
  }

  /** Copies only [from,to), in reverse order, without changing any input slot. */
  public static int[] copyReversedRange(int[] values, int from, int to) {
    Objects.requireNonNull(values, "values");
    Objects.checkFromToIndex(from, to, values.length);
    int[] result = new int[to - from];
    for (int offset = 0; offset < result.length; offset++) {
      result[offset] = values[to - 1 - offset];
    }
    return result;
  }

  /** Changes caller-owned storage with constant auxiliary workspace. */
  public static void reverseInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    reverseRangeInPlace(values, 0, values.length);
  }

  /** Validates the complete half-open range before the first write. */
  public static void reverseRangeInPlace(int[] values, int from, int to) {
    Objects.requireNonNull(values, "values");
    Objects.checkFromToIndex(from, to, values.length);
    int left = from;
    int right = to - 1;
    while (left < right) {
      int saved = values[left];
      values[left] = values[right];
      values[right] = saved;
      left++;
      right--;
    }
  }
}
```

[Compiled source](../src/main/java/atlas/arrays/ArrayReversal.java) | [Tests](../src/test/java/atlas/arrays/ArrayReversalTest.java). From the root run `mvn -pl 04-arrays -am test`, then `java -cp 04-arrays/target/classes atlas.arrays.ReversalDemo` after compilation. The [chapter](../README.md) records actual output, including both object contracts.

## Time, workspace and what is not being promised

The range mutator performs exactly floor(k/2) swaps. Each has constant scalar work and two array writes, giving Theta(k+1) work including setup and O(1) auxiliary space. It behaves the same way on sorted, descending, repeated and already-palindromic payloads. It does not inspect values to skip equal pairs.

The fresh range method performs k assignments and allocates k result slots, with Theta(k+1) work in the ordinary array-word model. Its scalar auxiliary state is constant when returned storage is reported separately. Its new retained output is Theta(k), not free space. A caller that clones first and then calls the mutator has added a linear allocation to the whole workflow.

Recursive endpoint swapping could use a growing call stack even without a second array. That is not the implementation here. A view with a reversed indexing rule is another API and lifetime contract, not a substitute for required physical writes or a promised independent result.

## Recognition, mistakes and tests

A required mirror permutation is the clue. No sortedness or numeric inequality is needed. In contrast, sorted target-pair search moves one boundary only after proving that all partners for the discarded endpoint are impossible. Applying that rule to unsorted [4,1,3] with target four discards three and misses one plus three. Merely seeing two indices is not enough.

Do not iterate over every index and swap its mirror: each pair would be swapped twice and the input would return to its original order. Do not overwrite left before preserving its value. Do not change [from,to) into an inclusive right=to. Do not sort to implement reversal. Sorting [2,1,3] gives [1,2,3], not its reversed [3,1,2].

Tests check all 3280 ternary arrays through length seven and every valid subrange, against an independent List reversal oracle. Two thousand seeded full-int cases, min/max payloads, alias/fresh-result checks, invalid-before-write fixtures and length 200000 whole/interior cases exercise the actual contracts. Reversing twice is checked alongside an independent expected result, so an identity/no-op method cannot pass just by satisfying involution.

## Practice by difficulty

### Easy

[Reverse String](../../problem-sets/reverse-string.md), official 344, requires caller-visible char[] mutation with constant extra memory. [Reverse Prefix of Word](../../problem-sets/reverse-prefix-of-word.md), official 2000, first finds the correct boundary and returns immutable String content. Both have verified statements, increasing hints, independent explanations, complete code, traces and tests. No artificial harder exercise is added merely to fill a tier.

## Revision and interview answers

Why can both boundaries move? The swap settles two known mirror partners; neither is needed as an unresolved source again. Why stop at equality? The remaining center maps to itself. Why does a saved scalar matter? An array write replaces the old payload, while an index only remembers a location.

Can reversal be linear without sorting? Yes. Partners depend only on position. Is a fresh result constant-space? Only its scalar working state is constant; the result has k new slots. Does reversing twice prove reversal by itself? No. Doing nothing twice also preserves input. What does an empty half-open range mean? It contains zero positions, including when both endpoints equal length.

## Related concepts and sources

[Array Rotation](06-array-rotation.md) and its [contract comparison](../../comparisons/rotation-mapping-vs-reversal-vs-cycles.md) explain why three reversals can perform a different permutation while restoring block order. Its source row still needs its own reviewed promotion.


[Reverse Traversal](../../patterns/reverse-traversal.md) changes dependency order, not necessarily array order. [In-place Modification](../../patterns/in-place-modification.md) states ownership; [In-place Swapping](../../patterns/in-place-swapping.md) explains a specific safe update. The existing [sorted pair guide](../../patterns/two-pointers.md) retains its own preconditions. [Cornell](https://www.cs.cornell.edu/courses/cs1110/2009fa/handouts/lectures/19-09nov05ArrayAlgs.pdf) motivates pre/postconditions and progress; [Waterloo](https://cs.uwaterloo.ca/~cbruni/CS245Resources/lectures/2018_Fall/21_Array_Reversing_Example_post.pdf) proves a one-based reversal and its odd center. This zero-based range implementation and proof are independently derived. Objects 17 specifies the range-check semantics.

[Arrays](../README.md) | [Pattern recognition](../../PATTERN-RECOGNITION.md) | [Root](../../README.md)
