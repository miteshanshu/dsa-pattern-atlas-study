# Kadane's Algorithm

## Central idea

Keep the strongest nonempty range that ends at the current position. A new item can start a fresh range or extend the strongest range ending one position earlier. Every possible answer ends somewhere, so the greatest of these ending-here results is the overall maximum.

The state is not the best result anywhere so far. After reading `[4,-1,2]`, both sums happen to agree at five. After another -8, the best ending-here sum is -3 while the best earlier answer is still five. These states need separate names and updates.

## Recognition and preconditions

This pattern fits a greatest-sum contiguous range with signed values when each endpoint has an optimal extension summary. It is useful for maximum subarrays, minimum subarrays after reversing the comparison, and circular maximum sums after a separate complement proof. It does not follow merely from the word maximum, nor from wanting any arbitrary subsequence.

The tested method accepts a nonempty int array, rejects null and empty arrays, and leaves all positions unchanged. It returns a long sum and a half-open range. Ties choose earlier start, then earlier end. It needs one forward pass and no sorting. The long arithmetic bound follows from an int array's finite number of int-valued entries.

Do not apply the same recurrence unchanged to a maximum product, a required exact length, or a required target sum. Multiplying by a negative can make a former minimum become a maximum. Length restrictions make some earlier states ineligible. Those questions need different state and proofs.

## Template implementation

```java
  public static Segment byKadane(int[] values) {
    requireNonempty(values);
    long ending = values[0];
    int start = 0;
    Segment best = new Segment(ending, 0, 1);
    for (int i = 1; i < values.length; i++) {
      // Extending a zero sum preserves the earlier start on a tie.
      if (ending < 0) {
        ending = values[i];
        start = i;
      } else {
        ending += values[i];
      }
      best = better(best, ending, start, i + 1);
    }
    return best;
  }
```

This is the exact method from the compiled MaximumSegments class. It depends on requireNonempty, better and the Segment record in that class. The complete source is linked below. It is a method template with explicit dependencies, not a standalone submission.

## Invariant and proof

Immediately before processing i, ending is the largest sum of any nonempty range ending at i-1. Among equal sums, start is the earliest start. Best is the strongest complete tuple among every range ending before i, using the same sum/start/end order.

A range ending at i is either the singleton i or an extension of a range ending at i-1. Any smaller prior ending sum stays smaller after adding the same current value, so retaining only the greatest loses no winning extension. If ending is negative, the singleton wins strictly. If ending is positive, extension wins strictly. If ending is zero, both sums agree and extension keeps the earlier start. This proves the next ending state and its tie rule.

Compare that state with best. A range ending earlier was already represented by best; a range ending here is represented by ending. Their better tuple is therefore the strongest range in the larger processed prefix. Initialization from position zero establishes both states without admitting an empty range. Each loop advances i, so the scan terminates after n items with every possible ending position covered.

## Worked example and dry run

Take `[-2,1,-3,4,-1,2,1,-5,4]`. Position zero starts with ending and best both -2. At position one the negative previous sum is discarded, so a new range begins at one with sum one. Adding -3 gives ending -2, but best remains one. At position three the scan restarts with value four. It then carries -1, two and one, producing ending sums three, five and six. Best becomes six on `[3,7)`.

The -5 at position seven reduces ending to one rather than forcing a restart immediately. This is still the best sum ending at seven. The next four gives five. Neither beats six, so the earlier range remains the answer.

![Diagram: kadane ending trace](diagrams/kadane-ending-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values: -2, 1, -3, 4, -1, 2, 1, -5, 4"] --> B["i 0: ending -2, best -2, start 0"]
 B --> C["i 1: restart at 1, ending 1, best 1"]
 C --> D["i 2: extend, ending -2, best 1"]
 D --> E["i 3: restart at 3, ending 4, best 4"]
 E --> F["i 4: extend, ending 3, best 4"]
 F --> G["i 5: extend, ending 5, best 5"]
 G --> H["i 6: extend, ending 6, best 6, range 3..7"]
 H --> I["i 7: ending 1; i 8: ending 5; best remains 6"]
```

</details>

[Editable diagram source](diagrams/kadane-ending-trace.mmd).

The restart condition concerns the previous ending sum, not whether the current item is negative. An internal -1 may be worth keeping between strong positive parts. Restarting on every negative would solve neither this contract nor a contiguous maximum-sum problem.

## Tie cases and nonempty behavior

On `[0,2]`, extending the zero prefix yields `[0,2)` with sum two. Restarting at the second position would return the right sum but violate the earlier-start tie rule. On `[0,0]`, the first singleton remains best because its start ties and its end is earlier. On `[-5,-2,-2]`, the first -2 wins, not zero and not the later identical value.

The mathematical recurrence `max(value, ending+value)` describes the sum, but alone does not encode which range to choose when the quantities tie. The branch in the template carries that extra policy. A judge that asks only for a sum may not care, but a reusable range helper must.

## Complexity and storage

Each of n input positions is read a constant number of times, so time is Theta(n). Peak auxiliary state is a fixed number of indices, sums and bounded Segment records, O(1), excluding the caller-owned input. The return object also has constant size. Improving best results may allocate several records over the whole scan; O(1) peak algorithm storage is not a claim of only one total allocation.

All sums are long before addition. For this int-array model, the absolute sum of any range is below 2^62. If inputs become long values or an unbounded stream, the same implementation needs a new overflow policy. A cast after int addition would be too late.

## Variants

Minimum sum uses the same ending-here split with minimum rather than maximum. The circular practice computes both extrema and the total, but only uses total-minus-minimum when it does not leave an empty answer. That complement argument is separate from the ordinary ending-here invariant.

A sum-only method can drop range indices. A range-returning method needs the start of its live ending state. Allowing the empty range changes initialization and all-negative results; it is a different contract. Historical descriptions by Bentley and the cited academic chapter use a zero-permitting formulation. The nonempty version here intentionally starts at the first actual item instead.

The official 53 divide-and-conquer follow-up is also implemented in its practice class. It compares the best left result, best right result and greatest suffix-plus-prefix crossing result. It takes O(n log n) time and O(log n) stack, so it is a different decomposition, not a faster Kadane implementation.

## Mistakes, failure conditions and alternatives

Do not reset the global best when ending becomes negative. Do not replace the invariant with a sum of all positive values. Do not initialize best to zero unless an empty answer is legal. Do not let equality silently choose a new start when the public tie policy says keep the earlier one.

A required fixed length can be handled by a fixed window under its own contract. A general range-sum query table fits [Prefix Sum](prefix-sum.md). A signed maximum-sum search can also use its minimum-earlier-prefix scan. A sorted two-pointer search changes order and does not preserve this problem. A maximum product needs both running extremes and is a later source row.

## Practice and revision

[Maximum Subarray](../problem-sets/maximum-subarray.md), verified Medium 53, is the direct use and includes the divide-and-conquer follow-up. [Maximum Sum Circular Subarray](../problem-sets/maximum-sum-circular-subarray.md), verified Medium 918, adds the at-most-once circular condition. Six dependency-explicit ordinary-instance local adapters check eighteen official examples across the two pages; no online acceptance is claimed.

Explain the two possible forms of a range ending at i. Then show why a smaller ending sum can be discarded for every next value. Trace both a negative ending sum and a zero ending sum. Finally give a problem where this one-state recurrence fails and explain which missing condition or state causes the failure.

**Why not keep every ending range?** Adding the next value preserves the ordering of their sums. Only the greatest, with its tie-selected start, can produce the best extension.

**Is best ending always the answer?** No. The overall maximum may end before the last position.

[Complete compiled class](../04-arrays/src/main/java/atlas/arrays/MaximumSegments.java) | [Source note](../04-arrays/notes/12-maximum-subarray-sum.md) | [Comparison](../comparisons/kadane-vs-prefix-minimum.md) | [Recognition](../PATTERN-RECOGNITION.md)

## Sources

- https://leetcode.com/problems/maximum-subarray/description/
- https://dl.acm.org/doi/pdf/10.1145/358234.381162
- https://ics.uci.edu/~goodrich/teach/cs161/notes/MaxSubarray.pdf
- https://docs.oracle.com/javase/specs/jls/se17/html/jls-4.html
