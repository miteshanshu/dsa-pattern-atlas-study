# Digit iteration, formulas and strings

## Shared goal

All three approaches can inspect a decimal representation, but they retain different information. I first ask whether the input is a numeric value or already a string, and whether the output needs digits, a numeric transformation or only an aggregate.

## Fundamental differences

Division exposes positions from right to left. It is exact under the stated Java signed-division rules and can update a constant-size aggregate. A logarithmic formula estimates representation length, not digit contents. A string exposes both ends directly and preserves any leading zeroes only if those zeroes were present in the supplied string rather than discarded during parsing.

## Preconditions and resource contracts

- Division must state the sign and zero policy. The signed minimum prevents a whole-value abs shortcut, but does not prevent remainder/division processing.
- The real logarithmic identity requires a positive value. The Java implementation also needs exact threshold repair and a separate zero/minimum-value policy.
- A numeric-to-string palindrome implementation must charge O(d) for its new character representation. Comparing an existing validated string uses only the two indices as additional workspace.

For d decimal positions, division uses O(d) arithmetic operations. Extraction also returns O(d) output, while a count or numeric reversal retains O(1) state. The corrected-log implementation is bounded by the fixed long domain and nineteen exact thresholds; it is not a constant-time algorithm for reading an arbitrary-length number. String traversal costs O(d) and conversion allocates O(d) storage.

## Choosing from the required answer

A digit count is not a palindrome proof. A palindrome boolean does not require constructing a complete reversed number. An array of digits is unnecessary when only a power sum is needed. Do not compare algorithms after silently weakening one output contract.

![Diagram: digit iteration vs formulas and strings](diagrams/digit-iteration-vs-formulas-and-strings.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1. Is the input already text?<br/>keep meaningful leading zeroes"] --> B["2. What must the answer retain?<br/>digits, aggregate or symmetry"]
 B --> C["3. For a numeric aggregate<br/>division can avoid storing digits"]
 C --> D["4. For a symmetry decision<br/>compare halves or string pairs"]
 D --> E["5. For a count formula<br/>prove exact threshold handling"]
 E --> F["6. Check width and overflow rules<br/>before choosing an implementation"]
```

</details>

[Editable decision diagram](diagrams/digit-iteration-vs-formulas-and-strings.mmd).

## Worked choice examples

For [Find Numbers with Even Number of Digits](../problem-sets/find-numbers-with-even-number-of-digits.md), each entry needs only a count. Exact division avoids both allocation and floating boundary handling. A fixed threshold classification could also work for the judge's narrow input domain, but must be changed if that domain changes.

For [Palindrome Number](../problem-sets/palindrome-number.md), string pointers are a clear baseline. Half reversal improves auxiliary storage without promising a full reversed output. If conversion is explicitly forbidden, the string approach is not an eligible choice.

For [Armstrong Numbers](../problem-sets/armstrong-numbers.md), count once, prepare ten digit powers and aggregate while extracting. Allocating all digits is correct but unnecessary. Always cubing is not an alternative approach; it answers a different question.

For [Reverse Integer](../problem-sets/reverse-integer.md), the no-64-bit rule decides the arithmetic model. A long accumulator would be convenient but invalid. The accepted int-only method checks the next append before it happens.

## Failure witnesses

The long 10^18 - 1 exposes unchecked logarithmic rounding. The value 10 exposes a missing palindrome trailing-zero guard. The value 1634 exposes a fixed-cube Armstrong implementation. The text 00100 exposes the difference between a supplied representation and a parsed integer. Zero exposes a loop that counts no positions.

## How I choose

Start from the exact input/output contract, write the invariant, then count work and retained state. For primitive numbers, a loop with at most nineteen positions is often the clearest correct choice. That is a simplicity judgment, not a claimed benchmark result.

[Mathematics topic](../03-basic-mathematics/README.md) | [Root](../README.md)
