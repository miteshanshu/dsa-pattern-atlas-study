# Constant Complexity O(1)

## Central idea

Constant complexity means a bounded amount of work with respect to the selected growing input-size parameter. It does not mean zero work, instant execution or constant-sized output for every possible numeric model.

## Why this concept exists

Direct access and proven formulas can avoid traversing a whole candidate set. The important check is whether the required answer really can be obtained from a known index or a small arithmetic summary.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

### Direct Access

Given a valid index i in an int array, reading values[i] takes constant work in the random-access model. Finding the index of a supplied value is a different problem. If a lookup table must be built first, charge that construction separately from the query.

### Mathematical Formulas

The sum 1+...+n equals n(n+1)/2. Pair the first and last terms: each pair sums to n+1. The same identity works for odd n because the middle term accounts for the unpaired half. For n=0 the empty sum is zero.

The Java method below accepts a nonnegative int and returns long. Writing n+1L and promoting before multiplication matters. Casting only after an overflowing int multiplication would preserve the wrong result. Even Integer.MAX_VALUE produces a product within long for this specific int-domain formula.

This does not make arbitrary-precision mathematics constant-time. If n were a BigInteger with a growing number of bits, adding and multiplying it would have costs depending on bit length. The stated bound belongs to the fixed-width method and its domain.

## Visual explanation

![Diagram: 05 constant complexity o 1](../diagrams/05-constant-complexity-o-1.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["need sum 1..5, not the list"] --> B["promote before arithmetic"]
 B --> C["5 times 6 = 30"]
 C --> D["divide by 2; return 15"]
```

</details>

[Editable source](../diagrams/05-constant-complexity-o-1.mmd).

## Brute-force and improved approaches

A direct loop adds n terms and uses O(1) workspace. The formula computes the same aggregate in O(1) fixed-width operations. It cannot replace an API that must return every term or inspect arbitrary input values.

## Step-by-step working

For n=5, the loop would accumulate 1,3,6,10,15. The formula multiplies 5 by 6 and divides 30 by 2, returning 15. An array-index query can likewise read a known position without enumerating preceding positions.

## Java implementation

```java
  public static long consecutiveSum(int n) {
    requireNonnegative(n);
    return (long) n * (n + 1L) / 2;
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/BoundPatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| stage | value | reason |
|---|---|---|
| validate | n=5 | nonnegative domain |
| widen and multiply | 5L*6L=30 | avoid int overflow |
| divide | 30/2=15 | consecutive product is even |

## Complexity analysis

The formula uses Theta(1) time and O(1) workspace in the fixed-width model. Its result grows with n, but the number of long operations does not. Direct array access is also Theta(1), while a loop of n such accesses is Theta(n).

## Problem-solving patterns

### Direct Access

Direct Access applies only after the required position is known and valid. [Detailed guide](../../patterns/direct-access.md).

### Mathematical Formulas

Mathematical Formulas remove repeated work only after the identity and its numeric domain are proved. [Detailed guide](../../patterns/mathematical-formulas.md).

## Edge cases

n=0 returns zero. Negative n is rejected. Large positive int values require long intermediates. A direct-access helper rejects null and lets Java report invalid indices.

## Common mistakes

Do not cast after multiplication. Do not count table construction as free. A formula for a count is not a solution for listing every object counted.

## Practice problems

### Easy

- [Add Digits](https://leetcode.com/problems/add-digits/). Use the [increasing hints and original solution](../../problem-sets/add-digits.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

State the model and size variable. Separate obtaining an index from reading it. Check intermediate arithmetic, not only the final return type.

## Interview questions

Why can a large returned number still be computed in constant work here? What changes with BigInteger? Why does a known index differ from a searched-for value?

## Related concepts

[Best, Average & Worst Case](04-best-average-and-worst-case.md) | [Logarithmic Complexity O(log n)](06-logarithmic-complexity-o-log-n.md)

[Topic index](../README.md) | [Repository root](../../README.md)
