# Integer Parsing Practice

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

## Verified Medium tasks with different overflow results

The two official problem records were read on 2026-11-24, including full statements, constraints, Java signatures and all examples. Both are Medium and free. There is no invented Easy or Hard task to fill a heading. The explanations and implementations are original. Local judge checks are not an online submission or acceptance claim.

![Diagram: parse a prefix or reverse an existing integer](../05-strings/diagrams/integer-parsing-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Read the requested result"] --> B{"Text prefix or numeric reversal?"}
    B -->|Text prefix| C["Problem 8: explicit ASCII grammar"]
    C --> D["Clamp on overflow"]
    B -->|Numeric reversal| E["Problem 7: signed decimal digits"]
    E --> F["Return zero on overflow and use no long"]
    D --> G["Check before each unsafe update"]
    F --> G
```

</details>

## Medium: String to Integer (atoi)

[Official problem 8](https://leetcode.com/problems/string-to-integer-atoi/). Java signature `int myAtoi(String s)`. Length 0 through 200. The official alphabet contains English letters, decimal ASCII digits, space, plus, minus and period. Skip leading spaces, consume at most one sign and read digits until the first nondigit. Return zero with no digits and clamp outside signed 32-bit range. The current statement expressly prohibits built-in string-to-number conversion.

The five official examples give `"42"` as 42, `"   -042"` as -42, `"1337c0d3"` as 1337, `"0-1"` as zero and `"words and 987"` as zero. These examples distinguish stopping at a suffix from extracting all digits. They do not by themselves prove safe boundary arithmetic.

Recognition: a single left-to-right prefix scan with syntax permission changes and a bounded decimal accumulator. Parsing chooses the prefix; state tracking prevents a second sign or resumed whitespace; overflow handling protects each append.

Hints in increasing detail:

1. Write down where leading spaces and a sign are permitted. What happens to a space after a sign?
2. Keep the cursor moving forward and stop permanently at the first nondigit in the number phase.
3. The negative int range has one extra magnitude. Accumulating negatively avoids needing positive 2147483648.
4. Check multiplication against `limit / 10`, then digit subtraction against `limit + digit`, before doing either unsafe operation.

### Original solution

The [state-machine guide](../patterns/integer-parser-state-tracking.md) contains the exact compiled int-only method. The [independent ordinary judge class](../05-strings/judge/string-to-integer-atoi/Solution.java) has the official signature and no project dependency. The [indexed baseline](../patterns/decimal-prefix-parsing.md) solves the same contract with a capped long magnitude; it is not a built-in conversion.

The state invariant permits spaces only in LEADING and digits only after the sign opportunity is used. The numeric invariant keeps the negative value of the consumed digits between limit and zero. A safe append preserves it. A failing guard proves the mathematical prefix is already outside the sign-specific range, so the clamp is correct. A later digit cannot reduce that magnitude. A nondigit ends the maximal permitted prefix.

Worst-case time is O(n) for n code units and auxiliary space is O(1). The checked adapter's full alphabet validation also takes O(n). Test empty input, only spaces, a bare sign, two signs, space after a sign, leading zeros, trailing text and both limit neighbours. The main library throws on null and treats non-ASCII characters as prefix terminators. The checked adapter enforces the narrower official input domain.

## Medium: Reverse Integer

[Official problem 7](https://leetcode.com/problems/reverse-integer/). Java signature `int reverse(int x)`. Input is every signed 32-bit int. Return the integer with decimal digits reversed, or zero if the result is outside int. The environment does not allow storing 64-bit integers. Official examples are 123 giving 321, -123 giving -321 and 120 giving 21.

Recognition: repeatedly remove one signed decimal digit and append it to the reversed prefix. This task shares overflow prechecks with parsing but has no text grammar. Do not use atoi's clamp policy here.

Hints in increasing detail:

1. Java remainder keeps the dividend's sign. What digits does -123 produce under remainder 10 and division 10?
2. Avoid abs of the signed minimum and keep the number signed throughout.
3. Compare the reversed prefix with MAX_VALUE/10 and MIN_VALUE/10 before multiplying.
4. At equality, the final permitted signed digit is 7 or -8. Reject the update before computing an out-of-range value.

### Original solution

The [Overflow Handling guide](../patterns/decimal-overflow-handling.md) gives the exact int-only method. The [independent ordinary judge class](../05-strings/judge/reverse-integer/Solution.java) contains no long or external dependency. Each loop iteration removes the last digit by remainder, truncates the remaining input toward zero, checks the new output against both signed bounds and appends only when safe.

The output invariant is the reversal of the digits removed so far, with the original sign preserved. The guards ensure each update is representable. The remaining input loses one decimal digit per iteration, so the loop ends at zero. Overflow returns zero as required. Time is O(d) for d decimal digits and auxiliary space is O(1). Since Java int has at most ten decimal digits, the loop is bounded in this fixed-width model.

## What was actually checked

Two clean full-project Java 17 builds passed 1067 tests in 91 suites with zero failures, errors or skips. Ten new JUnit methods cover all 137257 strings over seven symbols through length six, 5000 seeded strings, 10000 rendered-int round trips, runs of 10000 digits or zeros and signed-boundary neighbourhoods. The independent prefix oracle uses a regex for syntax and BigInteger for the mathematical value, only in tests. Unicode whitespace/digits and null follow the stated educational contract.

Reverse was compared with an independent long-valued test oracle across 200001 small signed values, 10000 seeded signed ints and explicit overflow boundaries. Production reversal never stores a 64-bit value. Both ordinary judges were separately compiled under Java 17 and passed all eight official examples. The [demo](../05-strings/src/main/java/atlas/strings/IntegerParsingDemo.java) prints -42, 2147483647, 0 and -321 on separate lines.

Use the [main note](../05-strings/notes/18-string-to-integer-conversion.md), [boundary traces](../worked-examples/integer-parser-boundaries.md) and [contract comparison](../comparisons/prefix-parser-vs-java-integer.md) to explain a failed case before changing code.
