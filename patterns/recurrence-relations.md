# Write the recurrence from the code

## Central idea

A recurrence describes one call in terms of the recursive calls it actually makes plus its own nonrecursive work. I write that equation before choosing a solution method.

## Why it works

powerBySquaring computes the half-power once, saves it, then multiplies it by itself. Its exponent shrinks to floor(e/2), giving T(e)=T(floor(e/2))+Theta(1), with a constant base case.

## Recognition clues

The implementation calls itself on smaller inputs and a loop-only count no longer describes all work.

## Preconditions

Identify the size parameter, base cases, number of child calls, child sizes and local work. Here e is a nonnegative numeric exponent, not the number of array elements.

## Typical problem types

Binary exponentiation, divide-and-conquer sorting, recursive reductions and detecting accidental recomputation.

## Template implementation

```java
  public static double powerBySquaring(double base, int exponent) {
    if (exponent < 0) throw new IllegalArgumentException("negative exponent");
    if (exponent == 0) return 1.0;
    double half = powerBySquaring(base, exponent / 2);
    double square = half * half;
    return exponent % 2 == 0 ? square : square * base;
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/RecurrencePatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

For 2^13 the exponent chain is 13,6,3,1,0. Returning upward gives 1,2,8,64,8192. Saving each half-result is what avoids recomputing the same half twice.

## Step-by-step dry run

At exponent 3, the returned half is 2, so square=4 and the odd adjustment returns 8. At exponent 6, half=8 and the even case returns 64. At exponent 13, square 64 then multiply by 2.

## Pattern-specific diagram

![Diagram: recurrence relations](diagrams/recurrence-relations.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["e 13"] --> B["e 6"]
 B --> C["e 3"]
 C --> D["e 1"]
 D --> E["e 0 returns 1"]
 E --> F["unwind results: 2, 8, 64, 8192"]
```

</details>

[Editable source](diagrams/recurrence-relations.mmd).

## Complexity

Theta(1+log(e+1)) arithmetic steps and O(1+log(e+1)) active frames in the fixed-width double model. For a binary-encoded arbitrary-size exponent, distinguish its bit length from numeric value. This code does not promise exact real arithmetic.

## Common variants

Computing power(base,e/2) twice changes the recurrence to 2T(e/2)+Theta(1), hence linear in numeric e. Different local work also changes the answer.

## Common mistakes

Guessing the recurrence from the algorithm name, omitting copy or merge work, or charging both children when the code takes only one branch.

## Failure conditions

Negative exponents are rejected. IEEE-754 rounding, overflow to infinity and NaN behaviour remain part of double arithmetic; the asymptotic proof is not a numerical-error bound.

## Alternative patterns

Expand the recurrence or draw its tree. Apply the Master Theorem only when fixed multiplicative child sizes and the other conditions match.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/sort-an-array.md).

## Related patterns

[Related reasoning guide](master-theorem.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
