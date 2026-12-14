# Recursive Complexity

## Central idea

Recursive complexity starts by counting the calls actually made and the work outside those calls. A recurrence is a model of the implementation, not a label attached to every recursive algorithm.

## Why this concept exists

Recursion can produce logarithmic, linear, linearithmic or exponential work. The difference comes from child counts, child sizes and local operations, not from recursion alone.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

### Recurrence Relations

The power method below saves one half-power. For a nonnegative exponent e, T(e)=T(floor(e/2))+Theta(1), with a constant base case at zero. Calling the half-power twice instead would change the recurrence to 2T(e/2)+Theta(1).

### Recursion Trees

Draw the calls and add their local work. A balanced sum has two half-size children and constant combining work, so its level counts 1,2,4,... sum to Theta(n). Merge sorting has linear work across each level and logarithmically many levels, giving Theta(n log n). Peak stack depth is a separate longest-path measurement.

### Master Theorem

For the classic form T(n)=aT(n/b)+f(n), require fixed a>=1 and b>1. Let d=log_b(a). If f(n)=O(n^(d-epsilon)) for some epsilon>0, the bound is Theta(n^d). If f(n)=Theta(n^d), it is Theta(n^d log n). If f(n)=Omega(n^(d+epsilon)), also require regularity a*f(n/b)<=c*f(n) for some c<1 eventually; then the bound is Theta(f(n)).

The classic statement does not cover subtractive children such as n-1, unequal child fractions or every borderline logarithmic factor. The dedicated guide states the extension used and explains when to switch to direct summation or substitution.

## Visual explanation

![Diagram: 12 recursive complexity](../diagrams/12-recursive-complexity.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["one child: e 13"] --> B["e 6, then 3, then 1"]
 B --> C["e 0 returns 1"]
 C --> D["unwind saved halves"]
 D --> E["do not recompute each half twice"]
```

</details>

[Editable source](../diagrams/12-recursive-complexity.mmd).

## Brute-force and improved approaches

For exponentiation, multiplying the base e times takes linear arithmetic steps in numeric e. Saving one computed half-power reduces the recurrence to logarithmic steps. This is a time improvement, not a guarantee of exact real-number arithmetic with double.

## Step-by-step working

For base 2 and exponent 13, descend through exponents 13,6,3,1,0. Unwinding returns 1,2,8,64,8192. At exponent 13 the saved 64 is squared once and multiplied by 2 for the odd exponent.

## Java implementation

```java
  public static double powerBySquaring(double base, int exponent) {
    if (exponent < 0) throw new IllegalArgumentException("negative exponent");
    if (exponent == 0) return 1.0;
    double half = powerBySquaring(base, exponent / 2);
    double square = half * half;
    return exponent % 2 == 0 ? square : square * base;
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/RecurrencePatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| exponent | returned half | returned result |
|---|---|---|
| 1 | 1 | 2 |
| 3 | 2 | 8 |
| 6 | 8 | 64 |
| 13 | 64 | 8192 |

## Complexity analysis

The shown method takes Theta(1+log(e+1)) fixed-width arithmetic steps and the same order of active stack depth. Numeric exponent and exponent bit length are different size measures. For arrays, the supplied divide-sum is Theta(n) time with O(log n) stack; copied merge sorting uses linear buffers in addition to stack.

## Problem-solving patterns

### Recurrence Relations

Recurrence Relations record child calls, size changes and nonrecursive work. [Detailed guide](../../patterns/recurrence-relations.md).

### Recursion Trees

Recursion Trees sum work over all nodes rather than reporting depth as runtime. [Detailed guide](../../patterns/recursion-tree-analysis.md).

### Master Theorem

Master Theorem applies only after its recurrence shape, polynomial separation and regularity conditions have been checked. [Detailed guide](../../patterns/master-theorem.md).

## Edge cases

Exponent zero returns 1, including 0^0 under this API convention. Negative exponents are rejected. Large exponents still have a short call chain, but floating-point overflow, NaN and rounding follow Java double rules.

## Common mistakes

Do not omit merge/copy work. Do not apply the balanced Master Theorem to subset branching by n-1. Do not infer exact numeric accuracy from a correct asymptotic proof.

## Practice problems

### Easy

- [Binary Search](https://leetcode.com/problems/binary-search/). Use the [increasing hints and original solution](../../problem-sets/binary-search.md) to connect this note's reasoning to a concrete input/output contract.

### Medium

- [Sort an Array](https://leetcode.com/problems/sort-an-array/). Use the [increasing hints and original solution](../../problem-sets/sort-an-array.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

Write the equation from the code. Check base cases. Solve only with an applicable method. Analyse stack and output separately.

## Interview questions

What recurrence results from computing the half twice? Why does balanced sum differ from merge sort? Why does case three need its regularity condition?

## Related concepts

[Factorial Complexity O(n!)](11-factorial-complexity-o-n.md) | [Amortised Complexity](13-amortised-complexity.md)

[Topic index](../README.md) | [Repository root](../../README.md)
