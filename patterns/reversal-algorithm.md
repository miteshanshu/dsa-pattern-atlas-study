# Reversal Algorithm

The central idea is to express a rearrangement as a small number of reversals whose combined effect is the required permutation. For a right rotation, I split A|B and want B|A. Reversing each block and then the whole range changes block order while undoing each block's internal reversal.

## Recognition and preconditions

Look for two adjacent blocks whose order must exchange while each block keeps its original internal order. Rotation is a concrete example. The storage must permit caller-visible writes if this is the intended in-place method. The complete range and split must be legal before the first reversal. Empty, zero-shift and singleton cases belong to the API rather than to an accidental index exception.

This pattern is not an instruction to reverse arbitrary input until it looks right. Start with the desired index or block relation. Reversal of a word, reversal of visit order and rotation have different postconditions. Read [safe swaps](in-place-swapping.md), [the mirror invariant](../04-arrays/notes/05-reverse-an-array.md) and [range contracts](method-contracts.md) first.

## Why the block identity works

Reading A followed by B backward gives reversed B followed by reversed A. Applying that property to reversed A followed by reversed B gives B followed by A. No payload comparison or sortedness is involved. Duplicate and negative values do not change the identity.

The actual range implementation uses split=to-shift. A occupies [from,split) and B occupies [split,to). After reverse A, only A is backward. After reverse B, both are backward. The final full reversal exchanges them and restores their order. Each helper's mirror invariant proves its own step; composing those postconditions proves the rotation. The loop guards and finite inward movement prove termination.

![Diagram: reversal algorithm](diagrams/reversal-algorithm.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Right shift of 1,2,3,4,5 by 2<br/>A=1,2,3 and B=4,5"] --> B["Reverse A then B<br/>3,2,1,5,4"]
 B --> C["Reverse the full concatenation<br/>4,5,1,2,3"]
 C --> D["Block order changes<br/>Each block reverses twice<br/>Its original internal order returns"]
 D --> E["A single full reversal gives 5,4,3,2,1<br/>That is not the requested rotation"]
```

</details>

[Editable source](diagrams/reversal-algorithm.mmd).


These are exact methods from the tested RangeRotations class, not a standalone class. Its checkedLength and step helpers perform complete validation and signed normalization before writes. The [complete compiled source](../04-arrays/src/main/java/atlas/arrays/RangeRotations.java) and [source note](../04-arrays/notes/06-array-rotation.md) include those helpers and their contracts.

## Template implementation

```java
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
```

## Worked trace and costs

For [90,1,2,3,4,5,80], choose range [1,6), right shift two. The selected five slots first become [3,2,1,4,5], then [3,2,1,5,4], then [4,5,1,2,3]. The two outside sentinels stay ninety and eighty. A shift of -3 normalizes to the same right shift two for this five-slot range; it must not be interpreted as a negative array index.

For nonzero normalized shift s and range length m, the helpers perform exactly floor((m-s)/2)+floor(s/2)+floor(m/2) swaps. Each uses a saved scalar and two writes. This is linear time and constant auxiliary space in the array-word model. Zero shift is a constant-work no-op in the mutator. Cloning input first changes the whole workflow's storage and does not become free because the inner method is in place.

A second valid order reverses the whole range first, then its first s positions and remaining positions. The standalone 189 practice implements that equivalent order. It is not the order used by this template. Always derive the split for the chosen sequence of operations instead of mixing halves from the two variants.

## Mistakes, failures and alternatives

One full reversal leaves each requested block backward. A wrong split rotates by the wrong amount or direction. Inclusive versus exclusive endpoints can touch an outside slot. Do not call a core reversal on an unchecked interval and hope to notice an error before partial writes. Do not negate the minimum signed distance to change direction.

This pattern needs a proved reversal composition. It does not choose an optimum subarray or detect whether a sequence is already a rotation of sorted input. Those questions need different state. A fresh [Modular Indexing](modular-indexing.md) result is simpler when original storage must stay unchanged. [Cyclic Replacement](cyclic-replacement.md) follows direct destinations with one placement per slot instead of reversing blocks. Both preserve the same occurrences but have different overwrite and storage reasoning.

## Practice and revision

[Rotate Array](../problem-sets/rotate-array.md), Medium 189, is the direct mutation practice. [Sorted/rotated recognition](../problem-sets/check-if-array-is-sorted-and-rotated.md), Easy 1752, is a deliberate contrast: performing reversals is unnecessary for its boolean answer. Its decision depends on circular order breaks, not on constructing an output array.

Why does each block keep its order in the answer? It is reversed twice. Must values be distinct? No. Why can a linear fresh baseline and this method both be linear? This method removes result storage, not every baseline's time factor. What proof should come before implementation? A clear A|B to B|A postcondition with the correct split.

[Comparison](../comparisons/rotation-mapping-vs-reversal-vs-cycles.md) | [Source note](../04-arrays/notes/06-array-rotation.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Root](../README.md)
