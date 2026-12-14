# Fizz Buzz: compose overlapping conditions deliberately

[Fizz Buzz](https://leetcode.com/problems/fizz-buzz/), LeetCode 412, Easy. Official statement and metadata verified on 22 November 2026.

## Recognition

A value may satisfy more than one output rule. This is a chance to decide whether cases should be exclusive or whether their results should be composed.

## Increasing hints

1. A multiple of 15 satisfies both divisibility tests.
2. Do not emit two separate list entries for that one number.
3. Build one word by conditionally appending each matching part.

## Original solution

For each number from 1 to n, begin with an empty string. Append `Fizz` if divisible by 3, and append `Buzz` if divisible by 5. If the string remains empty, use the decimal number. Append exactly one final string to the output list.

At 3, only the first condition contributes, giving `Fizz`. At 5, only the second contributes. At 15, the first appends `Fizz` and the second extends the same word to `FizzBuzz`. This is intentionally different from an exclusive else-if chain. Both are valid when their branch or composition rule matches the specification.

The invariant is one completed output entry per processed integer. Independent predicates are safe here because they contribute parts to the same entry rather than each adding an entry.

## Implementation and complexity

Use `AtlasPractice.fizzBuzz` in [the compiled source](../01-programming-fundamentals/src/main/java/atlas/basics/AtlasPractice.java). The utility accepts zero as an empty-output extension and caps n at 10000, matching the original upper bound. Negative values are rejected.

With the fixed input bound and fixed-width numbers, n iterations take O(n) time and O(n) returned storage. If output integers were unbounded, the number of printed characters would also belong in the analysis. A streaming interface could avoid storing the whole list, but would change the contract.

## Checks and alternatives

Tests include n = 0, n = 3 and the fifteenth entry. An else-if implementation must test the combined case first. A composition implementation must add the final word once. Mixing the two designs carelessly can hide a combined case or produce too many entries.

[Case analysis](../patterns/case-analysis.md) | [Coordinate-driven output](../patterns/coordinate-patterns.md) | [Root](../README.md)
