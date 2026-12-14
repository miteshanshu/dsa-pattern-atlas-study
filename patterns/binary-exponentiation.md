# Binary exponentiation consumes exponent bits

## Central idea

Replace e repeated factors with powers whose exponents are 1, 2, 4 and later powers of two. The bits of e select which of those factors enter the result. Preparing the next factor means squaring, not multiplying by the original base once more.

## Why it works

At loop entry, result times factor^remaining represents the original power, modulo m in this implementation. For an odd remaining exponent, moving one factor into result leaves an even exponent. Squaring factor and halving that even contribution preserves the class. When remaining reaches zero, its contribution is the identity and result is the answer.

## Recognition clues

The exponent is enormous, the same operation repeats, and combining equal-sized powers is possible. A required remainder keeps the retained state bounded. Count Good Numbers has length up to 10^15, but only two powers of small bases are needed after the independent choices are identified.

## Preconditions

This template accepts a signed-long base, nonnegative long exponent and positive int modulus. It uses the tested canonical residue multiplication helper. The exponent-zero value is 1 modulo m; modulus one therefore returns zero. No negative-exponent or arbitrary long-modulus promise is made.

## Typical problem types

Large modular powers, independent-choice counts and repeated associative transformations. Matrix and permutation powers can share the algebra, but their combine operations and costs are different implementations. A scalar code sample is not automatically a matrix-power solution.

## Template implementation

```java
  public static int modIterative(long base, long exponent, int modulus) {
    if (exponent < 0) throw new IllegalArgumentException("nonnegative exponent required");
    int factor = ModularArithmetic.normalize(base, modulus);
    int result = 1 % modulus;
    long remaining = exponent;
    while (remaining != 0) {
      if ((remaining & 1) != 0) result = ModularArithmetic.multiply(result, factor, modulus);
      remaining /= 2;
      if (remaining != 0) factor = ModularArithmetic.multiply(factor, factor, modulus);
    }
    return result;
  }
```

Exact method: [PowerPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/PowerPatterns.java). Keep the owning class and [ModularArithmetic.java](../03-basic-mathematics/src/main/java/atlas/math/ModularArithmetic.java). Run `mvn -pl 03-basic-mathematics -am test`.

## Worked example

Thirteen is binary 1101. Starting with base three modulo 17, the selected factors correspond to exponents one, four and eight. Their residues are 3, 13 and 16. Multiplying and reducing gives 12. The factor for exponent two is prepared but not included because that bit is zero.

## Step-by-step dry run

At remaining 13, include three. Square to nine and halve to six. Skip the even low bit, square nine to residue 13, and halve to three. Include 13 to change result from three to five. Square to 16, halve to one, then include 16 to get 12. The unused final square is skipped.

## Pattern-specific diagram

![Diagram: binary exponentiation](diagrams/binary-exponentiation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3^13 mod 17<br/>result 1"] --> B["e=13; factor 3<br/>take bit: result 3"]
 B --> C["e=6; factor 9<br/>skip bit: result 3"]
 C --> D["e=3; factor 13<br/>take bit: result 5"]
 D --> E["e=1; factor 16<br/>take bit: result 12"]
```

</details>

[Editable source](diagrams/binary-exponentiation.mmd).

## Complexity

There is one pass per binary position, O(log(e+1)) fixed-width work and O(1) auxiliary space. A long nonnegative exponent has at most 63 positions. Each modular product is safe because normalized residues under a positive int modulus have a product below 2^62. Arbitrary-precision output would require a different cost model.

## Common variants

One-half recursion uses the same identities but retains a stack. A floating version first handles a negative int exponent through a widened magnitude and reciprocal, with rounding caveats. A generic associative-operation version needs its own identity, representation and combine-cost proof.

## Common mistakes

Multiplying result on an even bit, shifting before reading the low bit, forgetting the identity, or squaring an unchecked original long. Modulus one is not a reason to return one for exponent zero. A compact loop is not evidence that all operations inside it are safe.

## Failure conditions

A negative modular exponent needs an inverse and its existence conditions, not this loop. A non-associative operation cannot be regrouped freely. Keeping only a residue fails when later decisions need the exact magnitude or quotient. Floating multiplication is not generally associative. Rounding, overflow and underflow can change regrouped results, so an exact modular proof is not a bitwise floating guarantee.

## Alternative patterns

Use a repeated product for tiny exponents or as an independent small-input baseline. Use one-half recursion when its state is easier to reason about and the stack is counted. Keep exact wider values when the required output is the full integer power rather than a class.

## Practice problems

[Count Good Numbers, Medium](../problem-sets/count-good-numbers.md) supplies two large exponents after counting independent position choices. [Pow(x, n), Medium](../problem-sets/powx-n.md) uses a related floating contract with negative exponents; it must not borrow the modular inverse policy.

## Related patterns

[Divide and conquer](divide-and-conquer-analysis.md) | [Modular multiplication](modular-multiplication.md) | [Iterative versus recursive powers](../comparisons/iterative-vs-recursive-binary-power.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
