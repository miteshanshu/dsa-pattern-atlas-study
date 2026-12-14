# Stable Digit Composition

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## Recognition starts with the representation

This pattern fits when keys have a finite positional representation, each digit belongs to an affordable alphabet and stable distribution is available. Repeated small-alphabet passes can avoid an enormous full-domain histogram. Fixed-width integer keys are a direct example. A comparator based on external state, locale-sensitive text or an arbitrary object relation is not automatically a digit representation.

The source mapping calls for Digit-Wise Stable Sorting. The stable part is not cosmetic. A lower-digit pass establishes useful order that must survive ties in the next higher digit. [Counting Sort](../07-sorting-algorithms/notes/07-counting-sort.md) explains how counts and prefix destinations produce that stable pass. [The main radix note](../07-sorting-algorithms/notes/08-radix-sort.md) connects it to signed Java keys.

![Diagram: stable-digit-composition](../07-sorting-algorithms/diagrams/stable-digit-composition.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Current order: lowest k digits sorted"] --> B["Count digit k and reserve intervals"]
 B --> C["Scatter current occurrences forward"]
 C --> D["Different digit k groups now ordered"]
 D --> E["Inside equal digit k: old low-digit order survives"]
 E --> F["Lowest k plus 1 digits now sorted"]
```

</details>

## Carry an invariant across passes

Represent the input as occurrences, not just values. After k passes, the occurrence sequence is ordered by its k lowest digits, with original order retained for equal processed suffixes. The base case has no processed digits. The next pass groups by the next digit, then preserves the old suffix order within each equal group. That proves one more processed digit. Every scatter is a permutation, so composition is also a permutation.

For 21A, 12B, 11C, 22D, units create 21A, 11C, 12B, 22D. Tens then create 11C, 12B, 21A, 22D. A later more-important digit must dominate lower-digit differences. Equal higher digits must preserve those differences instead of re-randomizing them. Restarting from original order on each pass produces only the order of the last digit, not the full number.

## Template implementation, independently compiled

This template returns values rather than original indices. It flips the sign bit and treats the result as an unsigned digit sequence. The production library exposes original-index order too, which is easier to test for tagged-record stability.

```java
package atlas.sorting;
import java.util.Arrays;
import java.util.Objects;
/** Minimal signed-int variant, without trace or occurrence-index output. */
public final class DigitRadixTemplates {
    private DigitRadixTemplates() { }
    public static int[] sortedCopy(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] values = input.clone(), output = new int[input.length], cursor = new int[256];
        for (int shift = 0; shift < 32; shift += 8) {
            Arrays.fill(cursor, 0);
            for (int value : values) cursor[((value ^ Integer.MIN_VALUE) >>> shift) & 255]++;
            int start = 0;
            for (int d = 0; d < 256; d++) { int count = cursor[d]; cursor[d] = start; start += count; }
            for (int value : values) output[cursor[((value ^ Integer.MIN_VALUE) >>> shift) & 255]++] = value;
            int[] swap = values; values = output; output = swap;
        }
        return values;
    }
}
```

Each pass replaces frequencies with exclusive starts, so the forward scan takes output slots in current occurrence order. The prefix total never exceeds n, and every cursor stays within the interval reserved for its digit. No comparison between whole keys occurs. Two arrays alternate roles; the method returns the current one rather than assuming the caller's array now holds the result.

## Complexity and choices

For d digits from an alphabet of R possibilities, the three main steps cost n, R, n on every pass. Time is O(d(n+R)), live workspace O(n+R). The fixed Java template uses d=4, R=256. It preserves input by cloning and does not claim in-place storage. If d changes, the number of buffer swaps changes too; returning the current reference is safer than relying on even parity.

A single bounded-range count is better when the whole-key range is already small. A comparison sort handles general orderings without encoding digits. Most-significant-digit partitioning needs recursive subgroup boundaries; applying a global low-digit pass after it discards those boundaries. Variable-length strings also need an end-of-key ordering rule. These are alternatives, not this template with a loop direction changed.

## Failure conditions and practice

An unstable pass breaks the induction. A missing sign rule sorts signed ints as unsigned words. A huge radix makes clearing counters expensive even for few keys. An accidental shift 32 repeats the units byte in Java. Returning digit values instead of original records loses payload identity.

Practice [2191](https://leetcode.com/problems/sort-the-jumbled-numbers/) because different original numbers can map to the same key. The stable output requirement exposes a defect that plain equal integer sorting would hide. For [493](https://leetcode.com/problems/reverse-pairs/), radix only supplies coordinate order; counting valid original-index pairs needs additional state. Follow the [practice hints](../problem-sets/radix-stable-digits-practice.md) before reading solutions.

Revision: state the suffix invariant before coding, specify the representation and tie contract, derive each pass's work, then prove the output remains a permutation. A sorted-looking example alone is not enough.
