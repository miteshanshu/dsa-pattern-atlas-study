# Robot Bounded In Circle: prove how many blocks are enough

[Robot Bounded In Circle](https://leetcode.com/problems/robot-bounded-in-circle/), LeetCode 1041, Medium. Official statement and metadata verified on 22 November 2026.

## Recognition

The instruction block repeats forever, but the block has only four possible final orientation changes. That finite rotation structure can replace an arbitrary long simulation.

## Increasing hints

1. Position and direction are both necessary state.
2. A block that ends facing north repeats its displacement without rotating it.
3. A nonzero quarter-turn rotation cancels rotated displacements within at most four blocks.

## Original solution

Simulate the instruction block four times, keeping x, y and direction across block boundaries. Return true if the final position is the origin. This is sufficient for a reason, not because four is a convenient trial count.

If one block has zero displacement, repeating it cannot drift. If it has nonzero displacement and no net rotation, every block adds the same vector, so motion is unbounded. If it ends rotated by 180 degrees, the next block's displacement is the opposite vector and the pair cancels. For a 90- or 270-degree rotation, four successive rotated displacement vectors sum to zero. After four blocks, orientation is also restored. The finite motion inside those blocks lies within some bounded circle.

For `GL`, the final positions after consecutive blocks are (0,1), (-1,1), (-1,0), and (0,0). For `GG`, they move steadily north and do not return.

## Implementation

Use `AtlasPractice.boundedByFourBlocks` in [the compiled source](../01-programming-fundamentals/src/main/java/atlas/basics/AtlasPractice.java). The loops repeat commands without allocating a four-times-repeated string. Position updates use checked int arithmetic. The original instruction length is at most 100, so these coordinates easily fit. Empty input is a bounded stationary utility extension; null and invalid commands are rejected.

## Complexity and alternative

Four passes over n characters are O(n) time, not O(4^n). State is O(1). A one-block criterion can reduce the constant: bounded iff the block returns to the origin or ends facing a direction other than north. The same rotation proof supports both methods. Neither should be generalised to obstacles or changed movement rules without a new proof.

Tests check the official behaviours, stationary input and invalid commands. The separate one-block `walk` utility returns a state and deliberately makes no infinite-motion claim.

[Direction simulation](../patterns/direction-simulation.md) | [State simulation](../patterns/state-simulation.md) | [Root](../README.md)
