# Restarting cover search exposes the repeated work

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Enumerate the shortest cover for every start

For each source start, create an empty have map. Extend the end one token at a time. After each addition, scan all target requirements. A range covers the target only when every required multiplicity is met. Stop at the first cover for this start and compare it with the best.

This baseline does not maintain formed or missing. Its coverage test directly states the specification. That makes it useful when testing threshold logic in the faster methods. The [core quadratic method](../src/main/java/atlas/window/MinimumCoverWindow.java) implements it. The independent test oracle is different again: it sorts each candidate's tokens and checks target multiset inclusion.

## Why the first valid end is enough

Once [left,end) covers the target, every later end with that same left has greater length. The later range cannot beat this start's first cover. Trying every start therefore includes an equal or shorter candidate for every possible valid answer. If a start never covers the target, it contributes no candidate.

For AAABBC/AABC, start zero first covers at end six and gives length six. Start one covers at end six with length five. Start two never has two A copies. The optimum is [1,6). There is no sorting of the source; sorting in the oracle is only a separate way to test each fixed candidate.

## Repeated work and precise cost

Let m and n be source and target code-point lengths, and k be distinct target tokens. There can be O(m squared) extensions across all starts. Each direct coverage check scans up to k required keys. Worst-case expected time for this implementation is O(m squared times k + m + n). A missing target type can force repeated checks without an early cover. Hash costs remain expected, not unconditional.

have stores at most k entries. Input decoding and source offsets cost O(m+n) memory, so calling the whole API O(k) space would omit real allocations. The [optimized counter](cover-validity-counter.md) removes repeated scans and restarts, not the specification's multiplicity condition.

## Edge cases and transfer

An empty target has the empty optimum at zero and returns before enumeration. A nonempty target with an empty source has no result. Missing required types and targets longer in token count cannot be covered. The implementation need not short-circuit the latter to remain correct. Ties update only on strict shortening, preserving the earliest start.

Use the [ledger](../worked-examples/cover-threshold-ledger.md) to compare the two valid candidates at the same end. For revision, explain why enumerating source permutations answers the wrong problem. Then use source ABC and target AABC to show why a set of target types loses multiplicity. ABC contains every required type, but not the second A.

## Visual explanation

![Diagram: Restarting cover search exposes the repeated work](../diagrams/cover-restarting-baseline.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Choose a start] --> B[Reset required counts]
 B --> C[Extend one token]
 C --> D[Check every required multiplicity]
 D --> E{Covered}
 E -->|no| C
 E -->|yes| F[Keep first cover for this start]
 F --> G[Try next start]
```

</details>

[Diagram source](../diagrams/cover-restarting-baseline.mmd) | [Sliding Window](../README.md) | [Repository root](../../README.md)
