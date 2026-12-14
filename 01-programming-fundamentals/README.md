# Programming fundamentals through problem-solving patterns

This topic starts with a small question. What information must I keep, and which update is justified? I use the first source chapter to connect Java fundamentals with that reasoning, rather than repeating a language reference.

## Purpose and prerequisites

The examples assume a JDK 17 or newer, Maven, and basic arithmetic. The notes explain their state and preconditions before using them. Source order is preserved even when a later note is linked for a supporting detail.

Fundamentals appear inside every later pattern. Numeric representation controls whether an update is exact. Loop bounds define the candidate space. Method contracts control ownership. Input grammar decides whether the algorithm receives the intended data.

## Fundamental terms

A state is the information needed for the next decision. An invariant states what remains true after each step. A precondition makes an operation valid. A candidate space contains the possible answers being explored. Elimination removes candidates only when a proof says they cannot be required. See terminology.

## Complete subtopic index

1. [Variables & Data Types](notes/01-variables-and-data-types.md)
2. [Operators](notes/02-operators.md)
3. [Conditional Statements](notes/03-conditional-statements.md)
4. [For Loops](notes/04-for-loops.md)
5. [While Loops](notes/05-while-loops.md)
6. [Functions](notes/06-functions.md)
7. [Input & Output](notes/07-input-and-output.md)
8. [Arrays & Basic Collections](notes/08-arrays-and-basic-collections.md)
9. [Nested Loops](notes/09-nested-loops.md)
10. [Basic Simulation](notes/10-basic-simulation.md)

## Important algorithms and mapped patterns

The source's 30 technique labels are explained separately in those notes and linked to 17 reasoning guides. Related labels share a guide only where the relationship is explicit. Index access, iteration and element updates, for example, remain different operations even though one traversal guide connects them.

The worked algorithms include widened and checked arithmetic, guarded cases, array aggregation, pair enumeration, sorted pair elimination, digit reduction, explicit token parsing, independent-case processing, direction updates and timestamped events.

Technique-to-guide mapping preserves every first-topic label. [Pattern recognition](../PATTERN-RECOGNITION.md) explains why a clue is a starting question rather than an automatic answer.

## Implementations and tests

- [NumericPatterns](src/main/java/atlas/basics/NumericPatterns.java) implements arithmetic policies, bit flags, comparisons, digit reduction and helper contracts.
- [TraversalPatterns](src/main/java/atlas/basics/TraversalPatterns.java) implements scans, coordinate output, pairs and rectangular matrix traversal.
- [FastInput](src/main/java/atlas/basics/FastInput.java) implements ASCII integer parsing, buffering and independent cases.
- [SimulationPatterns](src/main/java/atlas/basics/SimulationPatterns.java) implements one-block movement, energy transitions and stable timestamp ordering.
- [AtlasPractice](src/main/java/atlas/basics/AtlasPractice.java) implements the separately explained practice approaches.

Run `mvn -pl 01-programming-fundamentals test` from the repository root. The JUnit examples under [tests](src/test/java/atlas/basics) provide executable inputs and expected outputs. No external algorithm library is required.

## Diagrams

Every source note has its own embedded diagram and editable source under [diagrams](diagrams). The dedicated guides have separate pattern-specific diagrams under [patterns/diagrams](../patterns/diagrams). A note's worked values are not interchangeable with a related pattern's separate example.

## Practice by difficulty

### Easy

- [Two Sum](../problem-sets/two-sum.md), enumeration, complement lookup and sorted elimination while preserving original indices.
- [Running Sum of 1d Array](../problem-sets/running-sum.md), prefix reuse and an explicit in-place contract.
- [Fizz Buzz](../problem-sets/fizz-buzz.md), composing overlapping conditions.
- [Add Digits](../problem-sets/add-digits.md), reduction and a modular invariant.
- [Number of 1 Bits](../problem-sets/number-of-1-bits.md), removing one set bit per iteration.
- [Richest Customer Wealth](../problem-sets/richest-customer-wealth.md), matrix traversal and per-row state reset.
- [Find the Highest Altitude](../problem-sets/highest-altitude.md), ordered changes and a running maximum.

### Medium

- [Robot Bounded In Circle](../problem-sets/robot-bounded.md), finite rotation structure and a proven four-block simulation.

### Hard

No hard exercise is added merely to fill a category. Later specialised source topics have their own relevant advanced problems.

## Recommended order and common mistakes

Follow the subtopic index. For each entry, identify the state, trace its changes, justify the update, run the tests, then compare the alternatives. Using a while loop does not prove two pointers are appropriate. Two nested loops do not prove both dimensions are n. A copied reference is not a copied array. A finite simulation does not prove an infinite claim without a cycle or transformation argument.

## Related topics

Time and space complexity follows next in the source inventory. Arrays, hashing and two pointers revisit the first pair-search comparison with broader cases. Their later placement is preserved; this topic's practice explanations provide the local reasoning needed to use the examples independently.

## Revision checklist

- [ ] I can state why each arithmetic operation fits its type or fails explicitly.
- [ ] I can give an input where an unjustified pointer move loses a solution.
- [ ] I can count the candidate space rather than just count loop keywords.
- [ ] I can distinguish scalar reassignment, object mutation and a fresh result.
- [ ] I can parse a signed boundary value and explain the negative accumulator.
- [ ] I can reset case-specific state without resetting shared input machinery.
- [ ] I can explain why a direction change is not a position change.
- [ ] I can compare approaches from their preconditions and output contract.

[Repository root](../README.md) | Full source coverage
