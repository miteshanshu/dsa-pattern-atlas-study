# Maximum Sum Circular Subarray

[Official problem](https://leetcode.com/problems/maximum-sum-circular-subarray/), Medium, public 918 and internal 954. The full statement, all examples, constraints and Java signature were checked in the official response. The ordinary instance entry is `int maxSubarraySumCircular(int[] nums)`.

## What changes when the array is circular

Choose a nonempty consecutive run around the circle. The last physical position can be followed by the first, but each physical position may appear at most once. Legal lengths are one through n, never more. This is not an indefinitely repeatable cycle, and it is not an arbitrary subset.

Official n is one through 30,000 and each value is between -30,000 and 30,000. Every legal sum fits int under those bounds. General helpers use long for arbitrary int values. The official examples give three for `[1,-2,3,-2]`, ten for `[5,-3,5]`, and -2 for `[-3,-2,-3]`.

## Recognition and increasing hints

A legal range either stays within the usual linear order or crosses the array boundary. That split suggests ordinary maximum subarrays for the first case. The second case needs a proof about what is omitted, not a license to duplicate the whole array and run an unrestricted maximum search.

1. Enumerate every physical start and every length from one through n. Advance around the circle, adding one item at a time. Stop before any physical position repeats.
2. A wrapping range keeps a suffix and a prefix. What ordinary contiguous middle does it leave out? Relate the kept sum to the whole-array total.
3. Maximizing the kept complement means minimizing the omitted middle. Run both maximum and minimum ending-here scans, plus the total. Keep the best ordinary maximum as a separate candidate.
4. If the minimum omitted range is the entire array, its complement is empty and illegal. Handle that case with the ordinary nonempty maximum rather than accepting an invented zero. Explain why this guard is safe even when zero-valued ties exist.

## Bounded circular enumeration

For each physical start, begin with sum zero and a cursor at that position. For used counts zero through n-1, consume the cursor value, compare the new nonempty sum with best and advance to the next position, wrapping only at the end. Every legal start/length pair occurs, and none repeats a position because length never exceeds n.

For `[5,-3,5]`, start zero gives sums five, two and seven. Start one gives -3, two and seven. Start two gives five, ten and seven. The greatest legal sum is ten at start two, length two. Length four would revisit start two and must not be considered.

![Diagram: circular enumeration](diagrams/circular-enumeration.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Circle: 5, -3, 5"] --> B["Start 0, lengths 1..3: sums 5,2,7"]
 B --> C["Start 1, lengths 1..3: sums -3,2,7"]
 C --> D["Start 2, lengths 1..3: sums 5,10,7"]
 D --> E["Stop at length 3: length 4 would repeat a position"]
 E --> F["Largest valid sum 10 is start 2, length 2"]
```

</details>

[Editable diagram source](diagrams/circular-enumeration.mmd).

There are n starts and n legal lengths, with constant work per extension, Theta(n squared) time and O(1) auxiliary state. This is a transparent bounded-input baseline, not a suitable method for the official maximum length. The production cursor uses a branch at the last index instead of adding start and length as int, avoiding a possible index-addition overflow for a general large int array.

## Complement method

Any legal nonwrapping range is covered by the ordinary maximum subarray. A wrapping range takes a suffix and a prefix, leaving one ordinary contiguous middle. Its sum is total minus the omitted middle sum. Therefore a smallest omitted middle gives the largest such complement, provided the kept range is nonempty.

Run maximum and minimum nonempty ending-here recurrences together. At each position, maximumEnding chooses the larger of the singleton and the previous maximumEnding plus the value. MinimumEnding chooses the smaller corresponding candidate. Keep the greatest maximumEnding, the least minimumEnding and the running total. Each recurrence has the same extension/singleton proof with its own comparison direction.

On `[5,-3,5]`, total is seven. The ordinary maximum is seven from the entire array. The minimum ordinary range is the singleton -3. Its complement keeps the final five followed by the first five, yielding total seven minus -3, or ten. It uses two different physical positions once each.

![Diagram: circular complement](diagrams/circular-complement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Circle 5, -3, 5 has total 7"] --> B["Ordinary maximum uses all three, sum 7"]
 B --> C["Minimum ordinary middle is the single -3"]
 C --> D["Its complement keeps last 5 then first 5"]
 D --> E["Total 7 minus -3 equals 10; two positions, each used once"]
 E --> F["Choose maximum of ordinary 7 and complement 10"]
```

</details>

[Editable diagram source](diagrams/circular-complement.mmd).

Taking the maximum of the ordinary result and this legal complement covers the nonwrapping and wrapping cases. A minimum touching an endpoint can produce a nonwrapping complement; including it is harmless because that complement is still legal and the ordinary maximum already competes. We need coverage of every possible winner, not mutually exclusive candidate sets.

## Why the empty-complement guard works

On `[-3,-2,-3]`, the minimum ordinary sum is the whole total -8. Subtracting it yields zero by removing every position. That zero is not a valid range. The method returns the ordinary nonempty maximum -2 instead.

More generally, when minimum equals total, the minimum value could be attained by the full array. Any ordinary range with sum less than total would contradict that equality. In particular, removing a positive prefix or suffix from the full array would make a smaller ordinary range, so no wrapping complement can have a positive sum that beats the ordinary maximum. The full-array complement is illegal, and the ordinary maximum supplies the correct nonempty result.

A simpler value argument also separates the cases. Every valid complement has sum at most total-minus-minimum, which is zero. If an element is nonnegative, the ordinary maximum is already at least zero and dominates those complements. If every element is negative, the best legal range is the largest singleton, already found ordinarily. Thus returning the ordinary maximum when minimum equals total is safe without assuming that the equality uniquely identifies all-negative input.

![Diagram: circular empty complement](diagrams/circular-empty-complement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Circle: -3, -2, -3; total -8"] --> B["Minimum ordinary range is the full array, sum -8"]
 B --> C["Subtracting gives 0 but leaves no positions"]
 C --> D["Minimum equals total: use best nonempty ordinary range"]
 D --> E["Single -2 wins; answer -2, never 0"]
```

</details>

[Editable diagram source](diagrams/circular-empty-complement.mmd).

This includes zero ties. On `[0,-2,0]`, a zero ordinary range exists, and ignoring an empty zero complement loses nothing. On `[0]`, the answer is the actual singleton zero. The guard must not be described as an exact test that every element is negative; it tests a complement boundary condition.

## Complete Java and numeric limits

```java
package atlas.arrays;

/** Each circular range is nonempty and visits each physical position at most once. */
public final class CircularMaximums {
  private CircularMaximums() {}

  public static long byEnumeration(int[] values) {
    MaximumSegments.requireNonempty(values);
    long best = values[0];
    for (int start = 0; start < values.length; start++) {
      long sum = 0;
      int at = start;
      for (int used = 0; used < values.length; used++) {
        sum += values[at];
        best = Math.max(best, sum);
        at = at == values.length - 1 ? 0 : at + 1;
      }
    }
    return best;
  }

  public static long byComplement(int[] values) {
    MaximumSegments.requireNonempty(values);
    long total = values[0];
    long maxEnding = total;
    long minEnding = total;
    long maximum = total;
    long minimum = total;
    for (int i = 1; i < values.length; i++) {
      long value = values[i];
      maxEnding = Math.max(value, maxEnding + value);
      minEnding = Math.min(value, minEnding + value);
      maximum = Math.max(maximum, maxEnding);
      minimum = Math.min(minimum, minEnding);
      total += value;
    }
    // Removing the full array would leave the forbidden empty range.
    if (minimum == total) return maximum;
    return Math.max(maximum, total - minimum);
  }

  public static int forOfficialPractice(int[] nums) {
    return Math.toIntExact(byComplement(nums));
  }
}
```

This whole compiled class calls [MaximumSegments.requireNonempty](../04-arrays/src/main/java/atlas/arrays/MaximumSegments.java). Keep that original helper dependency with the class. The ordinary-instance local Solution wrappers retain compiled dependencies explicitly; they are not claimed to be standalone pasted submissions.

The general methods return long and reject null/empty arrays. The int-result wrapper uses Math.toIntExact after the long calculation. Actual official answers fit int, but a general helper call such as two Integer.MAX_VALUE values has sum 4,294,967,294 and throws if narrowed through the official-result wrapper. It never silently wraps. Inputs are read-only.

The total and ending states are long before addition. Every legal circular candidate uses at most n int values, so its magnitude stays below 2^62 in the int-array model. Total minus the selected minimum equals the sum of the complement's positions, even when that complement has two pieces, so it obeys the same bound. The bound would need revisiting for long-valued input or an unbounded sequence.

## Costs, edge cases and failure modes

The complement scan is Theta(n) time and O(1) auxiliary space. No copied doubled array is needed in production. The separate test oracle materializes two copies only on small bounded cases, then reduces copied legal-length ranges with BigInteger. Its storage and cost are test evidence, not the production complexity.

One item is legal. All-negative inputs return the largest single value. All-positive inputs can use the complete array once. A best range may wrap, stay ordinary or use the full array. Zero-valued ties do not permit the empty range. The at-most-once condition is independent of the sum sign.

Do not return total-minus-minimum unconditionally, forget the ordinary maximum, allow length greater than n, run an unrestricted doubled-array Kadane scan, or negate an int minimum value to reuse a maximum helper without considering Integer.MIN_VALUE. This implementation computes the minimum recurrence directly in long and never negates the input array.

## Checks and revision

Two dependency-explicit ordinary-instance local adapters pass all three official examples, six example checks. Both general methods and the checked wrapper match the independent doubled/copy/BigInteger oracle over 3,279 exhaustive nonempty three-value arrays through length seven. Another 1,500 seeded full-int arrays compare the long helpers. Tests cover full signed extremes, nonempty complement boundaries, null/empty rejection, narrowing overflow and official 30,000-position all-positive, all-negative and wrap-winning shapes. No online submission or acceptance is claimed.

Explain the start/length enumeration before using the complement formula. Prove that a wrapping winner leaves one ordinary middle. Then explain the equality guard on both an all-negative input and an input containing zeros. Finally distinguish a bounded test oracle that doubles a small array from an unrestricted production scan that can accidentally revisit positions.

**Why keep the ordinary maximum?** A winning range need not wrap, and the complement of the full minimum may be empty.

**Does minimum equal total mean all entries are negative?** No. Zeros can tie. The proof needs a valid nonempty fallback, not an exact all-negative classifier.

[Ordinary practice](maximum-subarray.md) | [Source note](../04-arrays/notes/12-maximum-subarray-sum.md) | [Kadane](../patterns/kadane.md) | [Prefix Sum](../patterns/prefix-sum.md)

## Sources

- https://leetcode.com/problems/maximum-sum-circular-subarray/
- https://leetcode.com/problems/maximum-subarray/description/
- https://docs.oracle.com/javase/specs/jls/se17/html/jls-4.html
