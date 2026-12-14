# Maximum Subarray Sum

## The question before the pattern

The original row maps this question to Kadane's Algorithm and Prefix Sum. Both are useful, but the words maximum and subarray are not enough to choose an implementation. First settle whether the range must contain an element, whether values can be negative, whether the answer includes positions, and what happens when several ranges tie.

Here the general helper takes a nonempty int array and returns a long sum with a zero-based start and exclusive end. It never changes the input. Null is rejected; an empty array is rejected because no legal range exists. Equal sums choose the earlier start, then the earlier exclusive end. That tie policy is part of this helper, not a promise from the PDF or the official practices.

A subarray keeps consecutive positions. In `[5,4,-1,7,8]`, the best sum is 23 from all five positions. Removing the negative value would join positions that are not adjacent in the input and answer a different question. The original order matters. Sorting is not a harmless preparation step.

## Recognizing what needs to be remembered

For a fixed right endpoint, the best start has structure. The ending-here view keeps the best range that ends exactly at the current item. The prefix view keeps the least total before the current exclusive endpoint. These are two descriptions of the same optimization, with different state meanings and different update-order traps.

![Diagram: 12 maximum subarray sum](../diagrams/12-maximum-subarray-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Greatest sum of a nonempty contiguous range"] --> B["First keep original order; signed values may stay inside a winner"]
 B --> C["One best range in one scan: Kadane stores best ending here"]
 C --> D["Alternative linear view: current prefix minus smallest eligible earlier prefix"]
 D --> E["Many specified static range queries instead: store a prefix table"]
 E --> F["Circular and at most once per position: ordinary maximum versus valid complement"]
```

</details>

[Editable diagram source](../diagrams/12-maximum-subarray-sum.mmd).

The dedicated [Kadane guide](../../patterns/kadane.md) proves the extension/restart recurrence. The [Prefix Sum guide](../../patterns/prefix-sum.md) derives range differences, quadratic endpoint enumeration and the streaming minimum. The [comparison](../../comparisons/kadane-vs-prefix-minimum.md) works through their shared boundary and tie rules. Read both guides rather than treating one as a renamed loop.

A plain sliding window does not follow just from contiguity. With signed values, extending can decrease a sum and removing the left value can increase or decrease it. A shrink-on-excess rule needs a separate monotone validity argument. Exact target sums and longest qualifying ranges are later source rows; a maximum-sum scan does not finish them.

## Baseline and the repeated work

The direct method enumerates every start and end, then walks the chosen range again to calculate its sum. Every legal nonempty range appears once. Choosing the better tuple among all of them is correct because the winning tuple cannot be missing from the enumeration. There are n(n+1)/2 ranges, but their lengths vary. Summing all those lengths gives n(n+1)(n+2)/6 element additions, so this baseline is Theta(n cubed), not quadratic merely because there are two endpoint loops. It needs constant peak auxiliary space.

The first improvement keeps a running sum while the end advances for one fixed start. Extending `[start,end)` by one item only needs one addition. Moving to another start resets the accumulator. This still checks every pair of endpoints, taking Theta(n squared) time and constant peak auxiliary space, but no longer rereads an entire candidate for every end.

The prefix-table method stores the total through each position. A range from start through end has sum `prefixThrough[end]` minus the total before start, or zero before position zero. Building the table takes Theta(n) time and Theta(n) extra long slots. Every endpoint pair then needs constant arithmetic, so the complete search is still Theta(n squared). Prefix sums make one range query cheap; they do not automatically reduce the number of candidate ranges.

The implementation uses a table of length n rather than blindly allocating n+1 slots. That avoids an overflowing int length expression at the abstract largest int-indexed length. It does not promise that such a large allocation will succeed on a real machine.

## Kadane as an ending-here decision

Any nonempty range ending at i either starts at i or extends a range ending at i-1. Among extensions, only the previous largest ending sum matters. A smaller previous sum receives the same new value and cannot beat the larger one. Keep the new largest ending sum, then compare it with the best range anywhere in the processed prefix.

If the previous ending sum is negative, starting at i is strictly better than carrying it. If it is positive, extend. If it is zero, sums tie; extending preserves the earlier start required by this helper. The global comparison then chooses an earlier end when both start and sum tie. Initializing from the first actual element keeps all ranges nonempty, including an all-negative input.

For `[-2,1,-3,4,-1,2,1,-5,4]`, the ending sums are `-2,1,-2,4,3,5,6,1,5`. The best sum is six from positions three through six, represented by `[3,7)`. The final ending sum five is not the global answer. A single variable called maximum cannot silently stand for both states.

## Prefix minimum as a legal earlier boundary

Let P[b] be the sum of positions before b. Then `[a,b)` sums to P[b]-P[a], with a strictly less than b. At one b, maximizing that difference means subtracting the least eligible earlier prefix. Keep its value and earliest boundary. Compare the candidate first, then let P[b] become eligible for the next endpoint.

For `[4,-9,7,-1,7]`, the boundary totals are `0,4,-5,2,1,8`. At end five, subtract the earlier minimum -5 at boundary two, giving thirteen for `[2,5)`. A lower earlier total creates a better future difference even if the input value that created it was negative.

Equal prefix minima keep the first boundary. Replacing it with a later equal minimum would lose the earlier-start tie. Updating before candidate evaluation would allow the current endpoint to subtract itself and manufacture an empty zero-sum range on `[-7]`.

## Costs and numeric contract

Both streaming scans read every item once and use constant peak auxiliary space. Returning a bounded immutable Segment record adds constant output storage. The implementation may allocate improving result records during a scan; that is allocation traffic, not a table of retained candidates. The cubic and quadratic methods can also allocate new best records repeatedly. Count peak live algorithm state separately from total objects created over time.

A sum is accumulated in long from the first addition. Casting an already-overflowed int sum afterward cannot repair it. An int-indexed Java array contains at most Integer.MAX_VALUE int-valued positions. The magnitude of any contiguous sum is below 2^62, so long is sufficient for this input model. A difference of two prefix totals here equals one actual contiguous sum, not an arbitrary difference of unrelated long values. The helper does not claim the same bound for a stream of unbounded length or long-valued inputs.

The recomputing method takes Theta(n cubed) time and O(1) peak auxiliary storage. Rolling per-start sums take Theta(n squared) time and O(1) peak storage. A stored-prefix all-pairs search takes Theta(n squared) time and O(n) extra storage. Both streaming minimum prefix and Kadane take Theta(n) time and O(1) peak storage. The distinction is whether state saves repeated additions, endpoint choices, or both.

All versions are read-only and preserve the same deterministic range policy. A different tie rule may need different zero-sum restart or equal-minimum updates even if the maximum value remains correct.

## Complete Java

```java
package atlas.arrays;

import java.util.Objects;

/** Nonempty contiguous ranges. Equal sums prefer the earlier start, then earlier end. */
public final class MaximumSegments {
  private MaximumSegments() {}

  public record Segment(long sum, int startInclusive, int endExclusive) {}

  static void requireNonempty(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) throw new IllegalArgumentException("a nonempty array is required");
  }

  private static Segment better(Segment best, long sum, int start, int end) {
    if (sum > best.sum()
        || (sum == best.sum()
            && (start < best.startInclusive()
                || (start == best.startInclusive() && end < best.endExclusive())))) {
      return new Segment(sum, start, end);
    }
    return best;
  }

  public static Segment byRecomputation(int[] values) {
    requireNonempty(values);
    Segment best = new Segment(values[0], 0, 1);
    for (int start = 0; start < values.length; start++) {
      for (int end = start; end < values.length; end++) {
        long sum = 0;
        for (int i = start; i <= end; i++) sum += values[i];
        best = better(best, sum, start, end + 1);
      }
    }
    return best;
  }

  public static Segment byRunningSums(int[] values) {
    requireNonempty(values);
    Segment best = new Segment(values[0], 0, 1);
    for (int start = 0; start < values.length; start++) {
      long sum = 0;
      for (int end = start; end < values.length; end++) {
        sum += values[end];
        best = better(best, sum, start, end + 1);
      }
    }
    return best;
  }

  public static Segment byPrefixTable(int[] values) {
    requireNonempty(values);
    long[] prefixThrough = new long[values.length];
    long total = 0;
    for (int i = 0; i < values.length; i++) {
      total += values[i];
      prefixThrough[i] = total;
    }
    Segment best = new Segment(values[0], 0, 1);
    for (int start = 0; start < values.length; start++) {
      long before = start == 0 ? 0 : prefixThrough[start - 1];
      for (int end = start; end < values.length; end++) {
        best = better(best, prefixThrough[end] - before, start, end + 1);
      }
    }
    return best;
  }

  public static Segment byMinimumPrefix(int[] values) {
    requireNonempty(values);
    Segment best = new Segment(values[0], 0, 1);
    long prefix = 0;
    long minimum = 0;
    int minimumBoundary = 0;
    for (int i = 0; i < values.length; i++) {
      prefix += values[i];
      // Only boundaries before i + 1 are eligible for this nonempty candidate.
      best = better(best, prefix - minimum, minimumBoundary, i + 1);
      if (prefix < minimum) {
        minimum = prefix;
        minimumBoundary = i + 1;
      }
    }
    return best;
  }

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
}
```

[Compiled source](../src/main/java/atlas/arrays/MaximumSegments.java). The Segment record is immutable. Its public constructor is a plain carrier; the algorithms produce the documented valid range. Constructing a record by hand is not a range-validation service.

## Checks, practice and revision

An independent oracle copies every candidate range and reduces it using BigInteger, then selects by an explicit tuple rule. It checks all 21,844 nonempty four-value arrays through length seven and 1,200 seeded full-int arrays against all five approaches. Tests cover signed extremes, zero ties, all negatives, original input preservation, null/empty rejection and official 100,000-position shapes for the linear methods. The direct cubic method is intentionally not run on the largest shape.

Try [Maximum Subarray](../../problem-sets/maximum-subarray.md), verified Medium 53, first. Its divide-and-conquer follow-up adds a third decomposition without replacing the source mappings. Then try [Maximum Sum Circular Subarray](../../problem-sets/maximum-sum-circular-subarray.md), verified Medium 918. It uses both a maximum and minimum ending-here state, plus a nonempty complement guard. Neither local practice is claimed as an online accepted submission.

For revision, explain why the end must be strictly after the chosen prefix boundary. Trace a zero ending sum under the stated tie rule. Show why a negative item can stay inside the answer. Then explain why storing all prefix totals does not by itself make an all-pairs search linear.

**Does an all-negative input return zero?** Not under this nonempty contract. It returns the largest individual element and its earliest position.

**Are subarray and subsequence interchangeable?** No. A subsequence may skip positions; a subarray may not.

**Why retain positions if the judge asks only for a sum?** They make the helper's contract and tie handling inspectable. The practice wrappers return the official sum shape and use checked narrowing.

[Chapter](../README.md) | [Recognition guide](../../PATTERN-RECOGNITION.md) | Source coverage

## Sources

- https://leetcode.com/problems/maximum-subarray/description/
- https://ics.uci.edu/~goodrich/teach/cs161/notes/MaxSubarray.pdf
- https://dl.acm.org/doi/pdf/10.1145/358234.381162
- https://docs.oracle.com/javase/specs/jls/se17/html/jls-4.html

The academic examples allow an empty zero result. That differs from the explicit nonempty helper and official practices here. Their recurrence ideas are adapted to the stated contract, not copied with a changed label.
