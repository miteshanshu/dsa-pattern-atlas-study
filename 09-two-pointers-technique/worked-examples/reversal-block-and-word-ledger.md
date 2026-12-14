# Reversal ledgers, select a block and preserve each word

## Whole reversal is not the default answer

Take [9,2,7,4,5] and k 3. The first selected block is [0,3). Its local mirror maps zero to two, one to itself and two to zero. Save nine, copy seven into zero, put saved nine into two. Result [7,2,9,4,5]. Then skip min(3,2)=2 positions. The next block starts at five, which is the array length, so stop.

The copy baseline returns that sequence in a different array and leaves [9,2,7,4,5] unchanged. The mutator changes the original object to [7,2,9,4,5]. Aliases distinguish these contracts even when printed values agree. See [ReversalSelection](../src/main/java/atlas/twopointers/ReversalSelection.java) and the [compiled demo](../src/main/java/atlas/twopointers/ReversalSelectionDemo.java).

## Trace both kinds of final block

For abcdefg,k 2, select [0,2): ba. Skip [2,4): cd. Select [4,6): fe. Skip [6,7): g. Result bacdfeg. The last reverse/skip pair is shorter than four, but it still reverses its first two units. For abcde,k 3, select abc to cba and skip de; result cbade. For cd,k 4, only two units remain, so reverse both to dc. Requiring a complete k-size block before reversing would incorrectly leave cd unchanged.

With k=Integer.MAX_VALUE and abcd, count=min(k,4)=4. The only selected block reverses to dcba. from becomes four; the skip count is zero. There is no 2*k multiplication, no negative wrapped stride and no from+k overflow. This is a deliberate reusable extension. Official 541 bounds k at 10000.

![Diagram: Reversal ledgers, select a block and preserve each word](../diagrams/reversal-block-and-word-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["abcdefg with k 2"] --> B["Reverse ab to ba<br/>Skip cd"]
 B --> C["Reverse ef to fe<br/>Skip final g"]
 C --> D["Result bacdfeg<br/>Selected blocks are disjoint"]

```

</details>

[Editable source](../diagrams/reversal-block-and-word-ledger.mmd).

## Word order uses two different reversals

Input has literal units for two outer spaces, red, three spaces, blue, one trailing space. Whole-buffer reversal produces one leading space, eulb, three spaces, der, two trailing spaces. Words are now in desired relative order, but each word is backwards.

Read skips the first space and identifies [1,5) as eulb. Reverse that interval to blue. write starts 0; copy blue from 1..4 into 0..3. Now write 4 and read 5. The next scan skips three spaces and finds [8,11) as der. Reverse to red. Put one separator at index 4, then copy red into 5..7. Return length 8. The meaningful prefix is blue red. The rest of the physical buffer is unspecified and must not be included in the returned String.

Before restoring the next word, no earlier output has reached its source interval. Before copying it, write is no farther right than its start, even after inserting the single separator. At each word-copy step the destination is at or behind the current source. Thus compaction never destroys a future unread unit. The pointer proof is about storage ownership, not merely whether write is less than read at the final return.

## Compare an output scan with mutation

The backward word baseline scans from the right. It skips outer spaces, finds blue, appends its units forward, then finds red and appends one separator plus red. It does not reverse individual words. Both methods return blue red through their String wrappers. The baseline needs output storage; the reversal wrapper needs a working char array and returned String. Only the method operating on an already caller-owned buffer has constant auxiliary state.

Tabs and line breaks stay inside words. A word containing a supplementary pair keeps its original units after whole-buffer and within-word reversal, since each word is restored twice. That does not make selected raw block reversal surrogate-aware. A combining sequence split by raw selected-block boundaries can change display. No grapheme claim is made.

## Checks that distinguish a wrong implementation

A no-op method passes double-reversal identity but fails the independent destination mapping. A full-array reverse fails k 3 on five items. A first-block-only implementation fails abcdefg,k 2. A complete-block-only guard fails cd,k 4. Returning the full word buffer leaks stale suffix units. Splitting on all regex whitespace changes the literal-space contract for tabs. Sorting words gives an unrelated order.

Core checks use an independent long-arithmetic index map for alternating blocks and token-list reversal for words. All valid short half-open intervals are compared with direct original-position expectations. Long input tests check iterative execution. These are local correctness checks, not online acceptance or timing claims.

[Main note](../notes/08-reverse-array-string.md) | [Comparison](../comparisons/reversal-placement-versus-elimination.md) | [Chapter](../README.md) | [Root](../../README.md)
