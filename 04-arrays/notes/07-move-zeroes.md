# Move Zeroes, settle the kept prefix before clearing the tail

## What I need to preserve

Moving zeroes is not sorting the numbers. In [0,4,0,2,7,0], the result must be [4,2,7,0,0,0]. Four must stay before two, even though two is smaller. The useful order is the original nonzero subsequence. The array keeps its length. Every original zero is represented in the final suffix.

The source maps this row to **Two Pointers** and **Read-Write Pointers**. Here those two pointers move in the same direction. One reads each original item. The other marks the next output position. This is not reversal's opposite-end swap rule and not sorted pair search's inequality rule. I need a reason why an output write cannot destroy something that has not been read.

This is useful when caller-owned storage must be reused while keeping selected items in order. A logical deletion problem may stop after reporting a kept prefix. Move Zeroes asks for more. The remaining slots must actually become zero, not contain arbitrary leftovers. That extra postcondition determines the second phase.

## Prerequisites and contracts

Read [traversal](01-array-traversal.md), [mutation and shifting](02-insertion-and-deletion.md) and the [two-boundary guide](../../patterns/two-pointers-boundaries.md). The complete [read/write guide](../../patterns/read-write-pointers.md) develops this different invariant. [Reversal](05-reverse-an-array.md) and [rotation](06-array-rotation.md) preserve a specified permutation instead.

The course class below accepts a nonnull int array and a valid half-open [from,to) range. Empty ranges, including [length,length), are legal. All int payloads are legal. Only zero has special meaning. Negative numbers and both int extremes are ordinary kept values. No arithmetic on a payload is needed, so MIN_VALUE is not a hidden special case.

The three mutation methods keep the entire array object and every outside slot unchanged. They return the absolute index where the zero suffix starts. For range [1,7) with three nonzeros, that boundary is four, not three. Either endpoint can be returned when all or none of the selected items are nonzero. Aliases observe the mutation.

The copied method returns only the selected range, packed into a fresh length-(to-from) array. It does not change input. Even an empty or already-correct result is a separate object. Null fails with NullPointerException. Invalid ranges fail with IndexOutOfBoundsException before any write or result allocation. Objects.checkFromToIndex enforces this stricter course contract. Arrays.copyOfRange alone would permit an end beyond input and pad zeros, so it would not be an equivalent range check.

## Straightforward stable shifting

Start write at from. Read positions in order. On a nonzero item, save it and shift the processed zero gap one place right, from read down toward write. Put the saved item at write, then advance write. For [0,0,4,2], finding four changes the array through [0,0,0,2] to [4,0,0,2]. Finding two then yields [4,2,0,0]. The saved current item prevents the right shift from losing it.

The processed gap is all zero, so these shifts do not reorder kept values. But each nonzero may cross many earlier zeros. A first half of zeros followed by a second half of nonzeros forces about m-squared/4 shifts. Worst time is quadratic. If no item crosses a gap, only the scan and self assignments remain, giving linear time. Scalar workspace is constant. This is a valid in-place baseline, not a good large-input default.

A fresh output buffer is another simple baseline. Visit values in input order and append nonzeros; new int-array slots already start at zero. It is linear but uses m returned slots. Copying that buffer back can meet the final values but violates official 283's no-copy condition. Keep admissibility separate from output equality.

## Read before writing ahead

In the overwrite method, [from,write) is exactly the nonzeros of the already-read original interval, in order. The key inequality is write <= read. We can only keep as many values as we have seen. If the current value is nonzero, save it in a scalar, place it at write and advance write. Read advances on every iteration, including zero.

A write below read changes already-consumed storage. A write at read preserves the saved current value. Neither touches an unread position above read. That is the safety proof. Original nonzeros are appended in visitation order, so their relative order is preserved. The stale region between write and read is not necessarily zero in this method.

![Diagram: 07 compaction regions](../diagrams/07-compaction-regions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["At scan-loop entry<br/>from <= write <= read <= to"] --> B["from through write, exclusive<br/>Exact original nonzeros already seen<br/>Same relative order"]
 B --> C["write through read, exclusive<br/>Overwrite method leaves stale data<br/>Swap method keeps only zeros"]
 C --> D["read through to, exclusive<br/>Original values not examined yet<br/>No earlier output write passed read"]
 D --> E["If current value is nonzero<br/>Place it at write, then advance write<br/>Always advance read"]
 E --> F["to minus read drops by one<br/>At termination every original value was read<br/>Fill suffix for the overwrite method"]
```

</details>

[Editable diagram source](../diagrams/07-compaction-regions.mmd).

At scan termination read equals to, so every selected original item has been considered. If k items were kept, write equals from+k. The input contained m-k zeros. Fill exactly [write,to) with zero only after reading is finished. This establishes the full output and preserves the kept prefix. Clearing that suffix during the scan could erase unread nonzeros.

The loop starts with an empty correct prefix. Each iteration either appends one nonzero or preserves the prefix on zero, and always reduces to-read by one. This proves initialization, maintenance, termination and the required postcondition. Empty input needs no special payload access.

## Actual values and the absolute boundary

![Diagram: 07 move zeroes](../diagrams/07-move-zeroes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Selected range 0,4,0,2,7,0<br/>from=1, to=7 in a larger array"] --> B["read=1 sees 0<br/>write=1 stays<br/>No kept value yet"]
 B --> C["read=2 sees 4<br/>Write slot 1, then write=2<br/>Kept prefix is 4"]
 C --> D["read=3 sees 0<br/>write stays 2<br/>Unread values still safe"]
 D --> E["read=4 sees 2<br/>Write slot 2, then write=3<br/>read=5 writes 7 at slot 3"]
 E --> F["read reaches to=7<br/>Kept prefix 4,2,7<br/>Absolute boundary is 4"]
 F --> G["Only now clear slots 4,5,6<br/>Result 4,2,7,0,0,0<br/>Outside sentinels 90 and 80 stay"]
 style G fill:#e5f2ed,stroke:#347568
```

</details>

[Editable diagram source](../diagrams/07-move-zeroes.mmd).

In [90,0,4,0,2,7,0,80], select [1,7). Start read=write=1. Skip the first zero. Reading four writes slot one and moves write to two. Skip the next zero. Reading two writes slot two and moves write to three. Reading seven writes slot three and moves write to four. The final zero is skipped. Before clearing, the selected storage is [4,2,7,2,7,0], which is not a valid final answer. Clearing absolute slots four and five produces [4,2,7,0,0,0]; slot six was already zero. Ninety and eighty never move.

## Swap only with a known zero gap

The swap version maintains a stronger invariant. [write,read) is all zero. On a nonzero at read, move it to write and put zero back at read. When write equals read, skip the self-swap. Advance write only for nonzeros and read for every item. The gap stays zero after each iteration, so no final fill is needed.

This is safe because the destination is a known processed zero, not an arbitrary item from the other end. Swapping the first zero with the last nonzero in [0,1,2] produces [2,1,0], breaking required order. The same-direction zero-gap method instead produces [1,2,0]. This special stability argument concerns literal zeros and the nonzero subsequence. It does not preserve identities of arbitrary discarded records.

## Complete independent Java

```java
package atlas.arrays;

import java.util.Objects;

/** Stable nonzero order in checked ranges, with a completely specified zero suffix. */
public final class ZeroCompaction {
  private ZeroCompaction() {}

  /** Only the selected range is returned; input is unchanged and even empty output is fresh. */
  public static int[] copiedRange(int[] values, int from, int to) {
    check(values, from, to);
    int[] result = new int[to - from];
    int write = 0;
    for (int read = from; read < to; read++) {
      if (values[read] != 0) result[write++] = values[read];
    }
    return result;
  }

  /** Stable adjacent shifts: quadratic worst case, linear scan when no shift is needed. */
  public static int byShifting(int[] values, int from, int to) {
    check(values, from, to);
    int write = from;
    for (int read = from; read < to; read++) {
      if (values[read] != 0) {
        int saved = values[read];
        for (int at = read; at > write; at--) values[at] = values[at - 1];
        values[write++] = saved;
      }
    }
    return write;
  }

  /** Writes each finally different slot once, skipping already-correct values. */
  public static int byOverwrite(int[] values, int from, int to) {
    check(values, from, to);
    int write = from;
    for (int read = from; read < to; read++) {
      int item = values[read];
      if (item != 0) {
        if (values[write] != item) values[write] = item;
        write++;
      }
    }
    for (int at = write; at < to; at++) {
      if (values[at] != 0) values[at] = 0;
    }
    return write;
  }

  /** The processed gap [write,read) stays zero; swaps never read an unread destination. */
  public static int bySwapping(int[] values, int from, int to) {
    check(values, from, to);
    int write = from;
    for (int read = from; read < to; read++) {
      int item = values[read];
      if (item != 0) {
        if (write != read) {
          values[write] = item;
          values[read] = 0;
        }
        write++;
      }
    }
    return write;
  }

  private static void check(int[] values, int from, int to) {
    Objects.requireNonNull(values, "values");
    Objects.checkFromToIndex(from, to, values.length);
  }
}
```

Run `mvn -pl 04-arrays -am test` from the [repository root](../../README.md). Run the [ZeroCompactionDemo](../src/main/java/atlas/arrays/ZeroCompactionDemo.java) with the chapter command. The implementation does not call the test oracle or another repository.

## Time, space and actual writes

Let m=to-from. Copying, overwriting and swapping each inspect m original items. Overwrite adds at most m suffix checks. Their total time is Theta(m+1), including an empty range's constant validation. Their loop counts do not become quadratic because there are two loops. Shifting can repeatedly traverse the same gap and is quadratic in the worst case. The in-place methods use constant scalar workspace. The fresh version needs m returned slots plus constant scalar state.

The overwrite implementation skips a destination when its value is already correct, and skips a suffix slot already zero. Prefix destinations increase strictly and never enter the final suffix, so no slot is written twice. Before a slot's possible write, that slot has not previously been an output destination. Thus it is changed exactly when its original value differs from the unique required output. Any algorithm must write each differing slot at least once. Under this precise array-slot-write metric, the method reaches that lower bound.

This does not prove a globally minimum number of operations. Extra equality tests also cost work. The official follow-up asks to minimize operations without defining a full machine cost model. The [practice](../../problem-sets/move-zeroes.md) makes the narrower claim and compares [0,1,1], where swap does four writes but overwrite needs only two. Both remain linear. Already-compacted arrays need no writes in either guarded linear method, but still require a full scan to know they are complete.

## Edge cases and failure modes

An all-zero selected range returns from; an all-nonzero range returns to. Repeated nonzeros remain repeated and ordered. A second call leaves the result unchanged. Empty output is fresh only in the copied method, while mutation retains original storage. A caller expecting a returned whole-array copy should not use a selected-range copy without accounting for its offset.

Do not increment write on zero. Do not return a retained count while documenting an absolute boundary. Do not claim the overwrite gap is zero during scanning. Do not clear the tail before the unread interval is empty. Do not apply a sorted-pair inequality to unsorted compaction. Sorting zero/nonzero classes would also need stability, and sorting primitive numeric values is the wrong output entirely.

## Practice by difficulty

Both verified practices here are Easy. [Move Zeroes, 283](../../problem-sets/move-zeroes.md) is the exact stable in-place task and includes the operations follow-up. [Apply Operations to an Array, 2460](../../problem-sets/apply-operations-to-an-array.md) first finalizes sequential adjacent operations and only then compacts. There is no invented Medium or Hard label to fill a tier. Later duplicate-removal, parity and partition source rows keep their separate requirements and are not completed by this note.

## Revision and interview questions

**Why can write not pass read?** Each read adds at most one kept item. Starting equal, write can only catch read after keeping every processed value. The output never consumes more positions than the processed input.

**Why is the overwrite gap not part of the answer?** Only the kept prefix has been established. Consumed positions can retain copies of earlier values. The suffix fill is a separate part of the full-array proof.

**Is the swap method stable?** It preserves the original nonzero subsequence because each current nonzero is appended in order to a known zero gap. It is not a generic stable swap partition for arbitrary objects.

**Does one pass always mean fewer writes?** No. [0,1,1] can take two swaps and four writes, while guarded overwrite changes only two final slots. Specify the cost being optimized.

**Can I compact before applying 2460's operations?** No. [2,0,2] must become [2,2,0], not [4,0,0]. Moving zeros early changes which original neighbors are compared.

## Related concepts and sources

[Read/write pointers](../../patterns/read-write-pointers.md), [two boundary roles](../../patterns/two-pointers-boundaries.md) and the [contract comparison](../../comparisons/stable-compaction-vs-permutation.md) separate this reasoning from permutation and unspecified-tail filtering. Current official identities, exact bounds, Java range behavior and academic proof-method limits are recorded in the source ledger. [Arrays](../README.md) | [Recognition](../../PATTERN-RECOGNITION.md) | [Root](../../README.md)
