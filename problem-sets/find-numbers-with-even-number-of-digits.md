# Find Numbers with Even Number of Digits

Easy. LeetCode 1295. [Verified problem](https://leetcode.com/problems/find-numbers-with-even-number-of-digits/).

## Contract

Count array entries whose decimal digit count is even. The official bounds are 1 <= length <= 500 and 1 <= value <= 10^5. The library also accepts an empty array and zero, supports larger nonnegative ints, rejects negative entries and rejects null. These are explicit extensions, not changes to the judge constraints.

## Pattern recognition

There are two independent loops: visit every array entry, then count every decimal position of that entry. Count parity only after a complete digit count. No pair search, sort or numeric reversal is needed.

## Straightforward baseline

Convert each positive input to text and check length parity. It is easy to verify but allocates digit strings. A logarithmic formula avoids that allocation only if its numerical boundaries are handled correctly. Exact division is simpler under these small bounds.

## Hints in increasing detail

1. Do not count only nonzero digits: 1000 has four positions.
2. Divide a local copy by ten and count each removal.
3. For each original array entry, increment the answer when the final count is even. The input array itself never needs to change.

## Original solution and correctness

DigitPatterns.countByDivision returns the exact number of positions, with zero defined as one digit. The outer-loop invariant says matches equals the number of even-width entries already visited. Inspecting the next entry and adding either zero or one preserves it. Once all entries are visited, it counts precisely the required set. The bit parity check is applied to the count, not to the number itself.

## Runnable Java implementation

```java
  public static int findNumbers(int[] values) {
    Objects.requireNonNull(values, "values");
    int matches = 0;
    for (int value : values) {
      if (value < 0) throw new IllegalArgumentException("negative array element");
      if ((DigitPatterns.countByDivision(value) & 1) == 0) matches++;
    }
    return matches;
  }
```

Use [DigitPractice.java](../03-basic-mathematics/src/main/java/atlas/math/DigitPractice.java) and the complete [DigitPatterns.java helper](../03-basic-mathematics/src/main/java/atlas/math/DigitPatterns.java). The course class is a compiled library, not a pasted judge class. For a judge submission, keep the required Solution class and method signature and include the helper logic. No submission or personal solve claim is made.

## Detailed dry run

For [12,345,2,6,7896], digit counts are [2,3,1,1,4]. The running answer becomes [1,1,1,1,2], so the result is 2. For [555,901,482,1771], only 1771 has an even count, giving 1.

## Decision diagram

![Diagram: find numbers with even number of digits](diagrams/find-numbers-with-even-number-of-digits.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["12, 345, 2, 6, 7896"] --> B["exact digit counts<br/>2, 3, 1, 1, 4"]
 B --> C["test count parity<br/>even, odd, odd, odd, even"]
 C --> D["two matching entries<br/>return 2"]
```

</details>

[Editable source](diagrams/find-numbers-with-even-number-of-digits.mmd).

## Complexity and tradeoffs

For m inputs with digit counts d_i, time is O(m + sum d_i), auxiliary space O(1). The positive-int problem bounds make each d_i bounded, so O(m) is also a valid simplified bound. The implementation does not allocate an output collection or modify the array.

## Boundary checks and mistakes

Tests cover both official examples, 100000, zero, the int maximum, an empty array, null, negative input rejection and unchanged input contents. The fetched Markdown dropped the exponent in 10^5, so the raw official HTML was independently checked before recording that boundary.

## Related material

[Counting note](../03-basic-mathematics/notes/02-count-digits.md) | [Iterative counting](../patterns/iterative-digit-counting.md) | [Log estimate repair](../patterns/logarithmic-digit-count.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
