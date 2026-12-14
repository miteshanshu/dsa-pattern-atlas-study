# Duplicate Zeros, reverse the writer when output expands

## A nearby problem with the opposite storage danger

[LeetCode 1089, Easy](https://leetcode.com/problems/duplicate-zeros/) duplicates each zero in a fixed-length digit array. Items pushed beyond the original length disappear. This is not Move Zeroes. For [1,0,2,3,0,4,5,0], the result is [1,0,0,2,3,0,0,4]. The output still has eight cells, but conceptually more values were emitted before truncation.

Forward compaction relies on output no longer than consumed input. Here a zero emits two cells. Writing them immediately from the front can overwrite the next unread value. Saving just the current item does not protect the next item. This is why [the main restoration pattern](../../patterns/read-write-restoration.md) needs a direction check before reuse.

## Baselines and safe reverse construction

A buffer baseline appends each input value and an extra zero when needed, then copies its first n values back. It is linear time but uses linear space. A correct in-place baseline scans the original positions while shifting the remaining suffix right on zero, and advances past the inserted duplicate. That can be quadratic; re-reading the newly inserted zero would duplicate it again by mistake. Neither is the optimized native implementation below.

Count z zeros first. The full virtual output length is n+z. Start read at n-1 and write at n+z-1, using long for virtual positions. Travel from right to left. Emit each saved current item at write only if that position fits below the n-cell boundary, then decrement write. For a zero, emit a second zero at the next virtual position and decrement again. Never write a position at or beyond n. Discarding that virtual suffix is exactly the specified truncation, not lost required data.

![Diagram: Duplicate Zeros, reverse the writer when output expands](../diagrams/duplicate-zero-1089.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 1,0,2,3<br/>One zero,virtual length 5"] --> B["Read 3,virtual write 4<br/>Discard outside output"]
 B --> C["Read 2,write 3<br/>Keep value 2"]
 C --> D["Read zero<br/>Write zero at 2 and 1"]
 D --> E["Read 1,write 0<br/>Result 1,0,0,2"]
```

</details>

[Editable source](../diagrams/duplicate-zero-1089.mmd).

## Why unread input survives

Before processing original index read, the virtual writer is at read plus the number of original zeros in [0, read]. Therefore write >= read. If the current item is nonzero, the first write is at or to the right of read. If it is zero, there is at least one remaining zero, so the first write is strictly to the right and the second is at or to the right. Positions below read are untouched. The current item is saved before either assignment. Decrementing read preserves the relation. After processing index 0, the entire retained virtual prefix is correct.

The code checks only write < n, not write >= 0, because the invariant proves every emitted position is nonnegative. For current zero, write before the first emission is at least read+1; the second is at least read. The final decrement may produce-1 only after the last required write. Do not cargo-cult this guard into a different expansion where that proof is absent.

## Complete native Java

```java
class Solution {
    public void duplicateZeros(int[] arr) {
        long zeros = 0;
        for (int value : arr) if (value == 0) zeros++;
        long write = arr.length + zeros - 1;
        for (int read = arr.length - 1; read >= 0; read--) {
            int item = arr[read];
            if (write < arr.length) arr[(int) write] = item;
            write--;
            if (item == 0) {
                if (write < arr.length) arr[(int) write] = 0;
                write--;
            }
        }
    }
}
```

The platform supplies no extra node type. Compile this Solution separately from other judge classes. [Exact packaged adapter](../src/main/java/atlas/twopointers/adapters/restoration/Duplicate1089.java) participates in JUnit. Native code trusts the official nonnull digit-array contract. Empty/full-int cases are possible local extensions, not falsely listed as official inputs.

## Trace where one duplicate is clipped

For [1,0,2,3], z is 1 and virtual write is 4. read 3 saves 3 and emits at 4, which is discarded. read 2 saves 2 and writes index 3. read 1 saves zero, writes zero at 2 then 1. read 0 saves 1 and writes 0. Result [1,0,0,2]. The 3 was truncated because its virtual position was outside the fixed output, not because the algorithm lost unread storage.

For [1,0], virtual write is 2. The first copy of the last zero is outside; the second copy fits at 1. Then 1 fits at 0. A boundary zero may contribute only one retained copy. All-zero input stays all zero. No-zero input is unchanged in value, although the native code performs backward self-assignments. Length 1 and maximum n 10000 need no special branch. Long virtual arithmetic also avoids int addition overflow in an extended library domain.

## Costs, verification and revision

One scan counts zeros. Another visits each original cell once and emits at most twice. Time Theta(n+1), constant auxiliary storage. The virtual suffix is a number, not an allocated array. Native independent checks cover 118576 official-domain cases, exhaustive ternary arrays through 10, 30000 random digit arrays, both official examples and maximum lengths. JUnit compares the exact adapter with an independent expanded buffer. These are local results, not online judge acceptance.

Why does backward direction solve the hazard? Emission never targets an unread lower index. Why is output length fixed while virtual length grows? Truncation is part of the problem. Why is sorting zeros invalid? It changes the original emission order. [Practice and hints](../problem-sets/zero-restoration-practice.md) | [Chapter](../README.md) | [Root](../../README.md)
