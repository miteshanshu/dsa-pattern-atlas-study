# Input & Output

An input format is a grammar. Parsing must follow that grammar exactly before the problem-solving pattern can use the values.

## Why this concept exists

Input parsing recognises tokens. Fast I/O reduces overhead while preserving the same token rules. Multiple-test-case handling resets per-case state and prevents one answer from leaking into the next.

## Prerequisites

Understand method contracts, counted loops and integer bounds. The parser uses negative accumulation to admit Integer.MIN_VALUE safely.

## Mapped techniques and recognition

### Input Parsing

Skip only the declared ASCII whitespace, accept an optional sign, require at least one digit, and reject malformed or out-of-range integers. EOF before a token differs from a token containing zero. See the [input parsing guide](../../patterns/input-parsing.md).

### Fast I/O

Read bytes into an 8192-byte buffer instead of requesting each byte from the underlying stream individually. Buffering changes delivery cost, not the accepted language. This implementation does not claim measured speed superiority for every workload. See the [fast i/o guide](../../patterns/buffered-input.md).

### Multiple Test Cases

Read the case count, then each case's length and values. Initialise the sum inside the case loop. Store or print each completed answer before starting the next independent case. See the [multiple test cases guide](../../patterns/independent-cases.md).

## Visual explanation

![Diagram: 07 input and output](../diagrams/07-input-and-output.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read T = 3"] --> B["Case 1: n = 3; sum reset to 0"]
 B --> C["Read 1, 2, 3; answer 6"]
 C --> D["Case 2: n = 0; new sum 0"]
 D --> E["Case 3: n = 2; new sum 0"]
 E --> F["Read -1, -2; answer -3"]
 F --> G["Return [6, 0, -3]"]
```

</details>

[Editable diagram](../diagrams/07-input-and-output.mmd).

## Step-by-step dry run

Input `3 3 1 2 3 0 2 -1 -2` describes three cases. Case 1 has three values summing to 6. Case 2 has zero values and sums to 0. Case 3 has two values summing to -3. The output array is `[6, 0, -3]`, not `[6, 6, 3]` from a leaked accumulator.

## Baseline, optimisation and alternatives

Scanner is a clear baseline for introductory input. A buffered byte parser gives explicit control over whitespace and range validation at the cost of more code. Use it only when the input is compatible with its ASCII token contract. For full Unicode text or line-preserving input, it is the wrong tool without changes.

## Why it works

The integer parser accumulates a nonpositive result because the minimum int has no positive int counterpart. Before multiplying by 10 or subtracting a digit, it checks that the next state stays above its negative bound. Case processing consumes exactly the declared number of values and resets the sum per case.

## Java implementation

[FastInput.java](../src/main/java/atlas/basics/FastInput.java) is the complete tested implementation. `nextInt` returns null only for EOF before a token. `requiredInt` rejects that case. `caseSums` rejects negative counts and incomplete cases.

Build and test from the repository root with `mvn -pl 01-programming-fundamentals test`. The classes are independent of the notes; JUnit examples provide executable input and expected output.

## Complexity

For C consumed bytes and T cases, parsing and summing take O(C + T) time on this fixed-width token grammar. The 8192-byte buffer is constant-sized. The answer array uses O(T) output storage. This implementation never builds a string for every token.

## Edge cases

Check both int limits, plus and minus signs, whitespace-only input, a sign without digits, an invalid character and tokens crossing the buffer boundary. Empty overall input is invalid for caseSums because the case count is required. Zero cases is valid.

## Common mistakes and failure conditions

Do not treat EOF as numeric zero. Do not compute abs(Integer.MIN_VALUE). Do not retain the previous case's total. The parser borrows its stream and leaves closure to its owner. Extra trailing tokens after all cases are deliberately ignored by this utility.

## Practice

[Running Sum of 1d Array](../../problem-sets/running-sum.md) separates a platform-provided array from text parsing. [Fizz Buzz](../../problem-sets/fizz-buzz.md) makes exact returned output part of the contract.

Each linked problem has increasing hints and a separate original solution explanation. The topic README groups the verified references by difficulty.

## Revision notes

Token grammar, buffer refills and per-case state are separate responsibilities. EOF is not zero, and a buffer boundary is not EOF.

## Interview questions

1. Why accumulate negatively when parsing signed ints?
2. Which state belongs inside the test-case loop, and which can be shared?

## Related concepts

[Functions](06-functions.md) | [Arrays & Basic Collections](08-arrays-and-basic-collections.md)

[Parent topic](../README.md) | [Repository root](../../README.md)
