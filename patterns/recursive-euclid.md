# Recursive Euclid and its call stack

## Central idea

Express Euclid's pair reduction as a recursive call. The base case returns the first nonnegative value when the second is zero. Every waiting call simply returns that answer.

## Why it works

The equality gcd(a, b)=gcd(b, a%b) follows from preserving the common-divisor set. The recursive argument b becomes the next dividend and the remainder becomes the next divisor. For positive b, the remainder is strictly smaller, so there cannot be an infinite descending chain of nonnegative second arguments.

## Recognition clues

The mathematical rule naturally refers to a smaller instance and its base case is clear. Recursive Euclid makes the recurrence readable, but the input/output rule is the same as iterative Euclid. Choose it knowingly rather than assuming a short method implies constant execution memory.

## Preconditions

The public entry point accepts signed int, normalises in long, and calls a private nonnegative helper. Zero-zero returns 0 by convention. The helper's nonnegative precondition comes from the entry point; it is not a public permission to bypass sign handling.

## Typical problem types

GCD demonstrations, recurrence reasoning and common-divisor reductions in small bounded numeric domains. The same result supports fraction reduction, LCM and common-factor counts. An iterative form is preferable if avoiding stack growth matters.

## Template implementation

```java
  public static long gcdRecursive(int first, int second) {
    return gcdPositive(Math.abs((long) first), Math.abs((long) second));
  }

  private static long gcdPositive(long a, long b) {
    return b == 0 ? a : gcdPositive(b, a % b);
  }
```

These contiguous exact methods are from [NumberTheoryPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPatterns.java). Keep both the public method and private helper in the class. Run `mvn -pl 03-basic-mathematics -am test`. Copying only the public wrapper would leave an unresolved helper call.

## Worked example

For 1071 and 462, the first remainder is 147. The next is 21, then 0. The base call gcdPositive(21,0) returns 21. Earlier calls return the same value; there is no multiplication, addition or reconstructed factor list on unwind.

## Step-by-step dry run

The pending frames hold(1071,462),(462,147),(147,21), then the base frame(21,0). After the base returns 21, the third frame returns 21, then the second, then the first. This distinguishes a recursive computation from merely writing a loop with the same successive pairs.

## Pattern-specific diagram

![Diagram: recursive euclid](diagrams/recursive-euclid.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["gcd 1071,462"] --> B["gcd 462,147"]
 B --> C["gcd 147,21"]
 C --> D["gcd 21,0<br/>base case returns 21"]
 D --> E["waiting calls return 21<br/>no partial sums to combine"]
```

</details>

[Editable source](diagrams/recursive-euclid.mmd).

## Complexity

For positive magnitudes with m=min(a, b), there are O(log(m+1)) remainder steps and O(log(m+1)) simultaneous frames in the worst case. Zero cases need only constant work/frames. Java does not guarantee tail-call elimination, so do not erase the stack cost because the recursive call is in return position.

## Common variants

An iterative loop stores only the current pair and uses constant auxiliary space. Extended Euclid must also propagate coefficient information; its unwind work differs from returning one unchanged GCD. Binary GCD is another algorithm with different primitive operations, not this template.

## Common mistakes

Missing the b==0 base case, recursing on(a, b%a) without adjusting the contract, or evaluating a%b when b is zero. Normalising with int abs still fails on the minimum signed input. Calling the recursive form constant-space confuses short source code with runtime state.

## Failure conditions

The decrease proof relies on the normalised nonnegative helper state. Broadening to long inputs needs a new signed-minimum policy. For other recursive algorithms, logarithmic depth is not automatic: it follows here from Euclid's remainder reduction, not from the use of recursion itself.

## Alternative patterns

Use iterative Euclid for the same answer without pending calls. Use a tiny descending-divisor oracle for independent tests. Use factor exponents only when factorisations are already available. None of these alternatives changes the requested nonnegative GCD or its explicit zero convention.

## Practice problems

[Number of Common Factors, Easy](../problem-sets/number-of-common-factors.md) can use either GCD form before its pair count. Its tested adapter chooses the iterative form; the library tests compare both with independent BigInteger GCD results.

## Related patterns

[Euclidean algorithm](euclidean-algorithm.md) | [Recursion stack analysis](recursion-stack-analysis.md) | [GCD note](../03-basic-mathematics/notes/07-gcd.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
