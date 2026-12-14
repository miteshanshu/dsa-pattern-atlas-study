# Add Digits: simulate first, then prove the shortcut

[Add Digits](https://leetcode.com/problems/add-digits/), LeetCode 258, Easy. Official statement and metadata verified on 22 November 2026.

## Recognition

The process repeatedly replaces a number with a smaller digit aggregate. Repeated reduction is the direct baseline. A mathematical shortcut needs an invariant that survives every replacement.

## Increasing hints

1. Extract digits with remainder by 10 and remove them with division by 10.
2. Continue until the current number is a single digit.
3. Compare a number and its digit sum modulo 9.

## Original solution

For 38, sum digits 8 and 3 to get 11. Sum 1 and 1 to get 2. The state is now a single digit, so stop. `digitalRootReduction` repeatedly calls the separate digit-sum helper, making the two levels of repetition visible.

The shortcut follows from 10 being congruent to 1 modulo 9. Each digit has the same contribution modulo 9 regardless of its decimal position. A positive number and its digit sum therefore share a residue modulo 9, and repeated replacement preserves it. The final positive digit is uniquely selected from 1 through 9. Residue zero corresponds to 9, not 0. Thus positive n maps to `1 + (n - 1) % 9`, while zero maps to zero.

## Implementation and limits

[AtlasPractice.java](../01-programming-fundamentals/src/main/java/atlas/basics/AtlasPractice.java) contains `digitalRootReduction` and `digitalRootFormula`. Both reject negative input. They do not extend the decimal proof to other bases without changing the modulus.

For d initial digits, direct reduction uses O(d) total digit work because later sums have far fewer digits. The fixed-width formula uses O(1) operations and O(1) auxiliary state. For an arbitrarily long input string, even reading and reducing its residue costs at least linear time in its length.

## Checks and failure conditions

Tests compare both approaches for all inputs from 0 through 9999 and include a large multiple of 9. Returning only n % 9 is wrong for positive multiples of 9. Applying the formula without a separate zero case gives the wrong interpretation of that boundary. The shortcut applies to this aggregate, not to arbitrary digit transformations.

[Repeated reduction](../patterns/repeated-reduction.md) | [Helper contracts](../patterns/method-contracts.md) | [Root](../README.md)
