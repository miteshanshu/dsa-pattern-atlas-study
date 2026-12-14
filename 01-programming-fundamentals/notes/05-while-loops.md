# While Loops

A while loop expresses progress toward a stopping condition. The recognition clue is not the word while. It is a state that changes until a useful measure is exhausted.

## Why this concept exists

Two pointers reduce an index interval. Repeated reduction shrinks a numeric state. Simulation consumes actions or changes a state until a terminal condition. Each needs its own argument that progress cannot stall.

## Prerequisites

Understand array indexing and signed arithmetic. Sorted pair search below requires nondecreasing input.

## Mapped techniques and recognition

### Two-Pointer Movement

For a pair sum in a sorted array, compare the endpoints. A total too small rules out every pair using the current left value with any remaining right position. Move left. A total too large rules out the current right value, so move right. See the [two-pointer movement guide](../../patterns/two-pointers.md).

### Repeated Reduction

For a nonnegative integer, divide by 10 after consuming its last digit. The quotient is smaller whenever it is positive, giving a decreasing measure. Digit sum zero needs no loop iterations. See the [repeated reduction guide](../../patterns/repeated-reduction.md).

### Simulation

A loop can process one action at a time. The state must include everything needed by the next action. Consuming a command index guarantees progress even when the command does not change position. See the [simulation guide](../../patterns/state-simulation.md).

## Visual explanation

![Diagram: 05 while loops](../diagrams/05-while-loops.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted [1, 2, 4, 6], target 8"] --> B["left 0, right 3: 1 + 6 = 7"]
 B --> C["Too small: eliminate left value 1"]
 C --> D["left 1, right 3: 2 + 6 = 8"]
 D --> E["Return true using distinct indices"]
```

</details>

[Editable diagram](../diagrams/05-while-loops.mmd).

## Step-by-step dry run

For sorted `[1, 2, 4, 6]` and target 8: endpoints 1 and 6 total 7, so move left. Endpoints 2 and 6 total 8, so return true. For digit sum of 38, consume 8 leaving 3, then consume 3 leaving 0; total is 11.

## Baseline, optimisation and alternatives

Pair enumeration tries every i < j and works on unsorted input in O(n²) time. Sorted two pointers need O(n) time but depend on ordering. Sorting first costs O(n log n), may change indices and may mutate input unless a copy is made. Hashing is another choice when original indices matter.

## Why it works

For the sorted pair search, each rejected endpoint is eliminated by an inequality valid for all remaining partners. A valid pair cannot be discarded by that move. For digit reduction, the total contains exactly the digits already removed and the quotient contains the rest.

## Java implementation

Use `sortedPairExists` in [TraversalPatterns.java](../src/main/java/atlas/basics/TraversalPatterns.java) and `digitSum` in [NumericPatterns.java](../src/main/java/atlas/basics/NumericPatterns.java). The pair sum is widened before adding.

Build and test from the repository root with `mvn -pl 01-programming-fundamentals test`. The classes are independent of the notes; JUnit examples provide executable input and expected output.

## Complexity

Each pointer moves inward at most n - 1 times in total, so sorted pair existence is O(n) time and O(1) auxiliary space. Repeated division by 10 takes O(d) iterations for d decimal digits, or O(log n) for a positive numeric value n. Zero is handled separately.

## Edge cases

Test empty and single-element arrays, repeated values, negative values, no match and a valid pair at the ends. One element cannot pair with itself because the loop requires left < right. The utility assumes sorted input rather than spending an extra pass validating it.

## Common mistakes and failure conditions

Do not move pointers merely because two variables exist. On unsorted data, the elimination inequalities do not hold. Do not forget to change the state inside a while loop. Do not apply positive digit-reduction logic to negative values without stating the sign policy.

## Practice

[Two Sum](../../problem-sets/two-sum.md) compares all three major approaches while preserving original indices. [Add Digits](../../problem-sets/add-digits.md) uses repeated reduction and then removes it with a proof.

Each linked problem has increasing hints and a separate original solution explanation. The topic README groups the verified references by difficulty.

## Revision notes

Write the inequality that eliminates a pointer endpoint and the measure that makes the loop stop. Without ordering, use another pair-search approach.

## Interview questions

1. Which inequality justifies moving the left pointer?
2. What measure strictly decreases in your while loop?

## Related concepts

[For Loops](04-for-loops.md) | [Functions](06-functions.md)

[Parent topic](../README.md) | [Repository root](../../README.md)
