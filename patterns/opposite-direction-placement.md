# Opposite-direction placement, finalize two known destinations

## Central idea and recognition

The output rule already tells me which two positions exchange their original items. left and right select those mirror partners. A saved scalar protects the first value while the second moves. After the swap both destinations are final, so both pointers move inward. This is placement, not finding a pair with a target sum.

Recognition starts from the postcondition. Whole reversal maps i to n-1-i. A selected half-open [from,to) interval maps its offset j to to-1-j. Alternating block reversal applies that local mapping to selected blocks and identity to skipped blocks. No comparison of payload magnitudes enters those rules. Sorting is neither needed nor an acceptable replacement.

[The source note](../09-two-pointers-technique/notes/08-reverse-array-string.md) teaches the full implementation and contracts. Earlier [array reversal](../04-arrays/notes/05-reverse-an-array.md) and [string units](../05-strings/notes/02-string-reversal.md) remain prerequisites. This guide does not promote their other source rows anew.

## Template implementation and preconditions

The storage supports indexed reads and writes. The caller permits mutation of exactly the chosen range. The unit is explicit: an int payload, UTF-16 code unit, or some other agreed item. Check the complete half-open interval before the first write. A raw char swap is not Unicode grapheme reversal.

This complete template is the exact compiled range method from ReversalSelection, including its validation. It does not allocate an input-sized snapshot merely because the proof refers to original values.

```java
public static void reverseUnits(char[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        Objects.checkFromToIndex(from, to, values.length);
        for (int left = from, right = to - 1; left < right; left++, right--) {
            char saved = values[left];
            values[left] = values[right];
            values[right] = saved;
        }
    }
```

Import java.util.Objects when using it outside its [compiled class](../09-two-pointers-technique/src/main/java/atlas/twopointers/ReversalSelection.java). Arrays accept empty intervals, including [length,length). The initial right=-1 for [0,0) causes no access because the guard is false. Invalid ranges throw before mutation.

![Diagram: Opposite-direction placement, finalize two known destinations](diagrams/opposite-direction-placement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Checked selected interval<br/>Outside region untouched"] --> B["Settled left | live | settled right<br/>Live values still original"]
 B --> C["Save left payload<br/>Move both mirror partners"]
 C --> D["Two new destinations final<br/>Shrink live interval"]
 D --> E["Zero or one live item<br/>Center maps to itself"]
```

</details>

[Editable source](diagrams/opposite-direction-placement.mmd).

## Invariant, progress and dry run

At entry to a loop body, the settled left and right parts contain their required original mirror values. The live interval retains the originals needed for the remaining swaps. Everything outside [from,to) is unchanged. Initially both settled parts are empty. The current endpoints are mirror partners, so saving left then writing both places them correctly without changing an interior source. Moving inward grows both settled parts.

The nonnegative number of unresolved mirror pairs falls by one per body. At exit an even interval has no interior item. An odd interval has one center whose mirror is itself. Together with the settled ends this proves the whole postcondition, not merely a relationship such as left+right=constant.

For buffer abcde and range[1,4), swap b and d to get adcbe. The center c stays. Outer a/e stay because they are outside the selected interval. This takes one swap; reversing the entire buffer would give edcba and fail the range contract. [The ledger](../09-two-pointers-technique/worked-examples/reversal-block-and-word-ledger.md) extends the reasoning to scheduled blocks and words.

## Costs, variants and failure conditions

For m selected units, exactly floor(m/2) swaps use O(m+1) time and O(1) auxiliary state. No early exit is promised for equal items. A fresh reversed copy is also linear time, but retains m output slots and preserves the original owner. Recursive swapping adds a growing call stack unless a runtime proves elimination; these Java loops are iterative.

For 541, clamp each selected and skipped block to remaining length. For 151, first reverse the whole unit buffer, then each word so word order changes but internal word order returns. The words are disjoint; total restoration work is linear. Space compaction is a separate read/write invariant. The immutable String wrapper still allocates a working array and output.

Do not run the swap at every i through n-1, because each pair would be undone. Do not use sorting to create mirror order. Do not choose both-pointer movement for sorted target-pair elimination: one inequality generally eliminates only one endpoint. Do not claim half as many swaps means logarithmic time. floor(n/2) still grows linearly.

## Practice and alternatives

[Existing Easy 344](../09-two-pointers-technique/solutions/reverse-344.md) tests mutable-array ownership. [New Easy 541](../09-two-pointers-technique/solutions/block-reversal-541.md) tests interval scheduling. [New Medium 151](../09-two-pointers-technique/solutions/word-order-151.md) tests composition plus space normalization. [The practice hints](../09-two-pointers-technique/problem-sets/reversal-selection-practice.md) separate their obligations.

A backward output scan is often clearer when allocation is allowed. A stack reverses removal order but retains input-sized state. A sliding window maintains a condition over a range; it does not by itself specify a reversal permutation. [The comparison](../09-two-pointers-technique/comparisons/reversal-placement-versus-elimination.md) separates those choices.

[Pattern recognition](../PATTERN-RECOGNITION.md) | [Chapter](../09-two-pointers-technique/README.md) | [Root](../README.md)
