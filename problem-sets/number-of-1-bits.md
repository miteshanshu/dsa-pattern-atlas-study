# Number of 1 Bits: clear one set bit per step

[Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/), LeetCode 191, Easy. Official statement and metadata verified on 22 November 2026.

## Recognition

The answer concerns a bit pattern rather than decimal digits. A mask operation can remove one counted feature at a time.

## Increasing hints

1. Inspect what subtracting one does to the rightmost set bit and the zeros after it.
2. AND the original number with that decremented value.
3. Repeat until no set bits remain, counting the removals.

## Original solution

If the least significant set bit is followed by k zeros, subtracting one clears that set bit and makes those k lower positions ones. Higher positions remain unchanged. AND with the original preserves the higher bits, clears that lowest set bit and leaves the lower zeros zero. Exactly one set bit disappears.

For binary 1011, the states are 1011, 1010, 1000 and 0000. Three removals give answer 3. The invariant is that the count equals the number of removed set bits and the current state contains precisely the remaining ones.

## Implementation and variants

Use `AtlasPractice.setBitCount` in [the compiled source](../01-programming-fundamentals/src/main/java/atlas/basics/AtlasPractice.java). It uses `value &= value - 1` until value is zero. The original problem accepts positive ints. The utility also treats negative ints as 32-bit patterns, so -1 has 32 set bits. Wraparound in the bit-pattern subtraction is intentional here, unlike an exact arithmetic total.

A direct scan tests all 32 bit positions. A built-in popcount is a practical alternative when the task is not asking for the underlying algorithm. The mask invariant is useful even when the library operation is chosen later.

## Complexity and checks

With b set bits, the loop takes O(b) steps. For fixed Java int, b <= 32, so the absolute bound is constant. Auxiliary space is O(1). Tests compare with Integer.bitCount on 10000 deterministic random bit patterns and include zero and -1.

Do not confuse clearing with toggling an arbitrary bit. Do not apply the positive-number digit-reduction argument to signed shifts without checking termination.

[Bit flags](../patterns/bit-flags.md) | [Repeated reduction](../patterns/repeated-reduction.md) | [Root](../README.md)
