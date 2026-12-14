# Quadruple output identity and original order

The word quadruplet does not specify an algorithm. I first write what distinguishes two answers and which reorderings are legal. Only then can I decide whether duplicate skipping or sorting preserves the question.

![Diagram: Quadruple output identity and original order](../diagrams/quadruple-output-and-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Five zero occurrences"] --> B["Choose four; target zero"]
 B --> C["Unique values: one answer"]
 B --> D["Position subsets: five answers"]
 C --> E["Skip used equal values"]
 D --> F["Retain equal anchor positions"]
```

</details>

[Editable source](../diagrams/quadruple-output-and-order.mmd).

## Unique values

Medium 18 returns every nondecreasing value quadruplet once, using four different positions. Five zeros give one answer. The retained [Arrays Four Sum](../../04-arrays/notes/17-four-sum.md) skips equal first values, then equal second values relative to the current first, then used endpoint values after a match. The second guard is second>first+1, not second>0. Four equal values must remain legal.

The output can have many records. A count method that only returns one BigInteger cannot replace enumeration. Likewise a method that finds any one original-index witness cannot claim to return every distinct answer.

## Occurrence subsets

The new [library](../src/main/java/atlas/twopointers/TwoAnchorQuadruples.java) counts every set of four positions once. Equal anchors are not skipped. Equality credits run products or choose counts. Its result on five zeros is 5. Sorting preserves the total but not original offset provenance. Strict and inclusive sum boundaries credit whole occurrence rows, not unique value outputs.

## Independent roles

Medium 454 chooses one index from each of four input arrays. The indices may all equal 0 because they belong to different roles. Two zeros per role give 16 tuples. The [existing solution](../../08-hashing/solutions/four-sum-count-454.md) retains pair-frequency counting. An in-one-array index-overlap filter would remove valid role tuples. Conversely importing the role method into a single array can reuse one position several times.

## Original order is part of validity

Easy 1995 requires a<b<c<d and nums [a]+nums [b]+nums [c]=nums [d]. Sorting may change which value stands on the right side. For [6,1,2,3], the answer is 0; sorting creates [1,2,3,6] with answer 1. A temporal difference-frequency boundary preserves the original ordering.

Hard 2552 requires i<j<k<l and nums [i]<nums [k]<nums [j]<nums [l]. Sorting a permutation makes the crossing middle inequality impossible. The correct transfer is to retain certified three-position states and close them with a later value, not to sort and converge endpoints. It is a state-counting contrast, not a Four Sum variant.

## Numeric and complexity checks

Widen sums before addition. Complete four-int sums fit long, but total occurrence counts may not. Unique output uses list storage proportional to its size. Prefix counting can use quadratic map space. A domain-specific fixed 201-cell table in 1995 is constant only because official values lie 1..100; it is not a general-int library.

Before selecting a method, ask whether values or positions identify an answer, whether roles are independent, whether original order matters, whether all answers or just a count are required, and what output size must be stored. The [practice route](../problem-sets/two-anchor-quadruples-practice.md) deliberately changes these contracts.

[Chapter](../README.md) | [Repository](../../README.md)
