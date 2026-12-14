# Duplicate Zeros

[Official problem 1089](https://leetcode.com/problems/duplicate-zeros/), Easy. Duplicate every original zero, shift later values right, and retain only the first original-length output positions. Modify the supplied array and return nothing. Values that would go beyond the original length are discarded.

Official length is one through ten thousand; values are digits zero through nine. The actual Java judge method is `public void duplicateZeros(int[] arr)`. The course methods also accept empty arrays and arbitrary int values, treating only zero specially. Those are deliberate extensions, not official bounds.

## Required concepts and recognition

This looks like insertion, but the output object never grows. It is the prefix of a conceptually expanded sequence. A zero at the final position may have its duplicate discarded. A nonzero suffix may disappear entirely. Neither a returned logical size nor an extra physical slot is part of this contract.

I first write the expanded sequence on paper and cut it at the old length. Then I ask how to create that prefix without destroying source components that still need reading. See [Insertion & Deletion](../04-arrays/notes/02-insertion-and-deletion.md) and [Element Shifting](../patterns/element-shifting.md).

## Hints in increasing detail

1. Does duplicating an original zero mean the newly inserted zero must be duplicated again?
2. A direct insertion can shift the remaining physical suffix right, discarding its last component.
3. A separate result of the original length makes forward writing safe, then it must be copied back to satisfy mutation.
4. Count original zeroes, imagine enough virtual output slots for all duplicates, and place that expanded sequence from right to left. Skip virtual destinations beyond physical capacity.

## Approach 1, shift after each zero

Visit the current active physical sequence from the front. For a zero that has room after it, move the suffix right by one, from high source positions down to the zero. The copy of the zero appears immediately after it. Skip that inserted copy so it is not processed again. A final-position zero needs no write and ends the loop.

```java
  public static void duplicateZerosByShifting(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int i = 0; i < values.length; i++) {
      if (values[i] == 0) {
        if (i == values.length - 1) break;
        for (int read = values.length - 2; read >= i; read--) values[read + 1] = values[read];
        i++;
      }
    }
  }
```

The final-position guard also prevents a double increment from running past the signed index range in the generalized array-length argument. Ordinary loop progress alone would not justify an unchecked extra increment at that last zero.

## Approach 2, separate output and copy back

Allocate exactly the old length. Read unchanged originals from the front. Emit each value once and emit an additional zero when it fits. Stop when the result is full. Copy every result component back to the supplied object before returning.

```java
  public static void duplicateZerosWithCopy(int[] values) {
    Objects.requireNonNull(values, "values");
    int[] result = new int[values.length];
    int write = 0;
    for (int value : values) {
      if (write == result.length) break;
      result[write++] = value;
      if (value == 0 && write < result.length) result[write++] = 0;
    }
    System.arraycopy(result, 0, values, 0, values.length);
  }
```

This is linear and preserves the required caller-visible mutation. It is not constant-space just because the final result occupies the original object. The temporary array has n slots. A fresh array returned instead, without copying back, would not satisfy the official void mutation contract.

## Approach 3, backwards virtual expansion

Count all original zeroes. The conceptual expanded length is n plus that count. Start write at expanded length minus one and read at the final original position. Save the original component before any write. Emit it at write only if write is below physical length, then decrease write. If it is zero, emit its duplicate similarly and decrease write again.

```java
  public static void duplicateZerosBackward(int[] values) {
    Objects.requireNonNull(values, "values");
    int zeroes = 0;
    for (int value : values) if (value == 0) zeroes++;
    long write = (long) values.length + zeroes - 1;
    for (int read = values.length - 1; read >= 0; read--) {
      int original = values[read];
      if (write < values.length) values[(int) write] = original;
      write--;
      if (original == 0) {
        if (write < values.length) values[(int) write] = 0;
        write--;
      }
    }
  }
```

The count can fit int because it never exceeds array length, but n plus the count might not. Computing the virtual coordinate in long avoids that overflow. A destination is cast to int only after its upper bound is established. The invariant below establishes its lower bound at every emission.

All three methods are compiled in [ArrayMutationPractice](../04-arrays/src/main/java/atlas/arrays/ArrayMutationPractice.java). Keep its Objects import and owning class when using excerpts. There are no hidden structural-helper calls in these three zero methods. Run `mvn -pl 04-arrays -am test` from the root. Null is rejected before a write, and no concurrent external mutation is permitted.

## Correctness and termination

For repeated shifting, the prefix already passed is exactly the required expanded output prefix. Every encountered zero is still an original occurrence because inserted duplicates are skipped. A backwards shift opens the next position without losing an earlier original. The final physical component is intentionally discarded. When a final-position zero is reached, its one visible occurrence is already correct and its duplicate lies outside capacity. Each iteration settles at least one position, so the loop terminates with the required fixed-length prefix.

For separate output, the first write components equal the visible prefix of the expansion of originals processed so far. Emitting a value and an optional zero extends it according to the definition. Reads use the unchanged original array until construction finishes. If the result fills early, all remaining expanded components lie outside the required prefix. If source processing finishes, there are at least n conceptual components, so all result slots are filled. Copy-back preserves the exact output and modifies the required object.

For reverse expansion, before source r, write equals r plus the number of zeroes in original positions [0,r]. Thus write is at least r. If the current original is zero, that count is at least one, so even its second emission has destination at least r. Every physical write is therefore at or to the right of the current source, never in an earlier unread position. Saving the current value also protects it when its own slot is written. The expanded suffix already handled is final; skipped destinations are outside the retained prefix. Processing the next original places exactly its one or two conceptual components and preserves the coordinate relation. read decreases to minus one and write ends at minus one. The visible output is exactly the required expansion prefix.

## Detailed official dry run

![Diagram: duplicate zeros backfill](diagrams/duplicate-zeros-backfill.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original: 1,0,2,3,0,4,5,0<br/>n 8, original zeroes 3<br/>Virtual length 11, write 10"] --> B["read 7: original zero<br/>Virtual outputs 10 and 9<br/>Skip both, outside capacity"]
 B --> C["read 6: original 5<br/>Skip virtual output 8<br/>read 5: write original 4 at 7"]
 C --> D["read 4: original zero<br/>Write zero at 6 and 5<br/>read 3: write original 3 at 4"]
 D --> E["read 2: write original 2 at 3<br/>read 1: write zero at 2 and 1"]
 E --> F["read 0: write original 1 at 0<br/>Final: 1,0,0,2,3,0,0,4<br/>Physical length remains 8"]
```

</details>

[Editable backfill trace](diagrams/duplicate-zeros-backfill.mmd). Counting zeroes that ultimately disappear is still correct because virtual output coordinates include them before truncation. Original five at index six is discarded along with the final zero's two conceptual positions. Original four lands at the final visible position.

The second official example `[1,2,3]` has zero extra conceptual positions and remains unchanged. For `[1,0]`, only one zero fits, so the output is still `[1,0]`. For `[0,1]`, the output is `[0,0]` and original one is discarded.

## Why naive forward in-place expansion fails

![Diagram: duplicate zeros forward overwrite](diagrams/duplicate-zeros-forward-overwrite.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Unsafe forward expansion<br/>Original: 0,1,2,3<br/>read 0 holds zero"] --> B["Write zero at output 0<br/>Then duplicate it at output 1<br/>Original 1 is destroyed"]
 B --> C["Next source read is index 1<br/>It now looks like another zero<br/>The original sequence is lost"]
 C --> D["Required prefix: 0,0,1,2<br/>Use a separate output<br/>or settle expanded positions backwards"]
```

</details>

[Editable lost-original trace](diagrams/duplicate-zeros-forward-overwrite.mmd). Saving only the current zero does not preserve the next unread one. The separate-output method can write forwards because its destination is independent. The repeated-shift method can start forwards because each local overlapping move itself runs backwards. Direction must be reasoned about at the actual write, not chosen as a slogan.

## Complexity and tradeoffs

Repeated shifting has Theta(n squared) worst-case work, exposed by many early zeroes. With no zeroes it scans once, Theta(n). It uses O(1) auxiliary state and no output allocation. Skipping inserted zeroes prevents an infinite expansion but does not remove repeated suffix work.

Separate output is Theta(n) time, including initialization and copy-back, and O(n) auxiliary slots. The reverse method counts first and then backfills, so it is two passes, Theta(n), with O(1) auxiliary state. Its virtual length does not allocate virtual slots. Every method keeps the original physical length and updates the supplied object. Empty course input takes constant work.

The reverse method improves both worst-case repeated movement and the fresh method's temporary storage, but its coordinate proof is more demanding. Do not describe it as one pass or exclude the preliminary count.

## Edge cases and common mistakes

Check zero-only input, no zeroes, singleton zero, trailing zero, consecutive zeroes and a zero whose duplicate falls just outside capacity. Course signed values are ordinary nonzero data. Do not duplicate inserted zeroes again, return a larger array instead of mutating, write beyond capacity, seed an imaginary extra physical slot or compute n plus zero count in unchecked int arithmetic.

## Verification and judge mapping

All methods are checked on both official examples, boundary cases, all 9841 arrays of lengths zero through eight over `{-1,0,1}`, five thousand seeded full-int arrays and maximum official length fixtures with zero-only, zero-free and mixed digit inputs. An independent List-based expansion oracle constructs the conceptual sequence and retains exactly the first n components. Whole fixed-length output equality is appropriate here, unlike prefix-only removal problems.

For the Java judge, place one algorithm under duplicateZeros and retain the required Objects import if keeping the null check. Preserve the input-object mutation and void return. The course owner/class name is not an unchanged judge submission.

[Source note](../04-arrays/notes/02-insertion-and-deletion.md) | [Sorted unique-prefix practice](remove-duplicates-from-sorted-array.md) | [Arrays](../04-arrays/README.md) | [Repository root](../README.md)
