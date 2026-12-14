# GCD

## Central idea

The greatest common divisor is the largest positive divisor shared by two nonzero magnitudes. Euclid's useful observation is that replacing (a, b) with (b, a%b) preserves every common divisor. Repeating that replacement eventually leaves one value and zero; the nonzero value is the answer.

## Why this concept exists

A direct common-divisor search repeats many failed tests. Euclid removes most of the numeric range with one remainder operation. GCD then becomes a building block for fraction reduction, common-factor counts, coprimality checks and safe LCM computation.

## Prerequisites

Read [Factors & Divisors](06-factors-and-divisors.md) and the Java integer rules from fundamentals. For the recursive form, remember that each unfinished call occupies a stack frame. A mathematical recurrence does not automatically have constant-memory execution in Java.

## Core explanation

### Euclidean Algorithm

Write a=q*b+r, where 0<=r<b after normalising to nonnegative magnitudes. If d divides both a and b, it divides a-q*b=r. Conversely, if d divides b and r, it divides q*b+r=a. The common-divisor sets are identical, so their greatest members are identical. This proves gcd(a, b)=gcd(b, r), rather than merely showing that the formula happens to work on examples.

When b reaches zero, every positive divisor of a also divides zero, so gcd(a,0)=a for a>0. This library uses gcd(0,0)=0 as an explicit programming convention; there is no greatest positive divisor of zero and zero in the usual divisor definition.

The iterative implementation keeps only a, b and the new remainder. Normalize with Math.abs((long)input), not (long)Math.abs(input). The latter performs the overflowing int absolute-value operation before the cast. The correct widening allows the magnitude 2147483648 for Integer.MIN_VALUE and therefore returns long.

### Recursive Euclid

The recursive function represents exactly the same state transition as a call to itself on(b, a%b). Its base case returns a when b==0. The public method widens and normalises signs once, then a private nonnegative helper performs the recursion. Remainders strictly decrease whenever the second argument is positive, so the process terminates. Java does not promise tail-call elimination; each pending call still costs stack space.

For positive inputs, the remainder sequence has logarithmic length. If the initial pair is reversed, one remainder step first orders it. After that, every two steps at least halve the smaller positive bound or terminate. Consecutive Fibonacci values produce long sequences of small quotients and explain the familiar worst case. The source reference discusses that bound; the code does not rely on recognising Fibonacci numbers.

## Visual explanation

![Diagram: 07 gcd](../diagrams/07-gcd.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["gcd 48, 18"] --> B["48 = 2 * 18 + 12<br/>keep 18, 12"]
 B --> C["18 = 1 * 12 + 6<br/>keep 12, 6"]
 C --> D["12 = 2 * 6 + 0<br/>keep 6, 0"]
 D --> E["zero remainder<br/>answer 6"]
```

</details>

[Editable source](../diagrams/07-gcd.mmd).

## Step-by-step working

For 48 and 18, the remainder 12 changes the state to 18,12. The next remainder 6 changes it to 12,6. The next remainder 0 changes it to 6,0. Return 6. A negative sign on either original input does not change the normalised sequence. For 0,18, the first step yields 18,0 and returns 18.

## Brute-force approach

For positive inputs, scan candidate divisors down from min(a, b) and return the first that divides both. The worst case uses O(min(a, b)) remainder tests and O(1) extra space. It is simple enough for an independent small-domain test oracle, but unsuitable when the numeric magnitudes are large.

The complete tested straight-scan baseline is [NumberTheoryBaselines.java](../src/main/java/atlas/math/NumberTheoryBaselines.java). It is for small-input comparison, not large-range performance. Its methods keep the documented sign/zero domain of the corresponding operation; positive-only divisor and factorisation methods need the class's requirePositive helper.

```java
  public static long gcd(int first, int second) {
    long a = Math.abs((long) first), b = Math.abs((long) second);
    if (a == 0) return b;
    if (b == 0) return a;
    for (long divisor = Math.min(a, b); divisor >= 2; divisor--)
      if (a % divisor == 0 && b % divisor == 0) return divisor;
    return 1;
  }
```

## Improved approach

Use common-divisor preservation to jump from one pair to the next with a remainder. The iterative version avoids recursive stack frames. The recursive version makes the recurrence and base case easy to see. Neither is a different mathematical answer; choose between them based on execution constraints and clarity.

## Java implementation

```java
  public static long gcdEuclid(int first, int second) {
    long a = Math.abs((long) first), b = Math.abs((long) second);
    while (b != 0) {
      long remainder = a % b;
      a = b;
      b = remainder;
    }
    return a;
  }
```

```java
  public static long gcdRecursive(int first, int second) {
    return gcdPositive(Math.abs((long) first), Math.abs((long) second));
  }
```

The recursive entry point needs the private gcdPositive helper in [NumberTheoryPatterns.java](../src/main/java/atlas/math/NumberTheoryPatterns.java). Its exact implementation and call-stack trace are in the [Recursive Euclid guide](../../patterns/recursive-euclid.md). Keep the complete class and run `mvn -pl 03-basic-mathematics -am test`. The snippets are method excerpts, not separate standalone classes.

## Detailed dry run

| a | b | a % b |
|---|---|---|
|48|18|12|
|18|12|6|
|12|6|0|

The loop then sees b=0 and does not evaluate a remainder by zero. The final a=6 is returned. The recursive helper reaches the same base state; its waiting frames all return that same 6 rather than combining partial sums.

## Complexity analysis

For positive magnitudes with m=min(a, b), Euclid uses O(log(m+1)) remainder steps under fixed-width arithmetic. Zero cases need constant work. The iterative version uses O(1) auxiliary space. The recursive version uses O(log(m+1)) stack space for positive inputs and constant space for the zero base cases. These are arithmetic-operation bounds; large arbitrary-precision operands would need a separate division-cost model.

## Problem-solving patterns

### Euclidean Algorithm

Recognise a question about common divisibility and preserve that property while shrinking the pair. [Detailed guide](../../patterns/euclidean-algorithm.md).

### Recursive Euclid

Express the same reduction as a terminating recurrence and account for pending calls. [Detailed guide](../../patterns/recursive-euclid.md).

## Edge cases

Both zero, one zero, equal values, coprimes, negative signs and signed minima are explicit tests. gcd(Integer.MIN_VALUE,0) is 2147483648, which does not fit int. In the common-factor practice, both inputs are positive int, so their GCD does fit int; that narrower adapter can safely convert after checking its domain.

## Common mistakes

Do not take int abs before widening, return the last zero instead of a, perform a%b before testing b==0, or call recursive Euclid constant-space Java. Subtraction-based GCD can take many more steps for imbalanced inputs; replacing remainder with one subtraction per iteration changes the performance argument.

## Practice problems

### Easy

- [Number of Common Factors](../../problem-sets/number-of-common-factors.md), LeetCode 2427. A value divides both inputs exactly when it divides their GCD. Compute that GCD, then count its divisor pairs rather than scanning both original ranges.

## Revision notes

Normalize safely, preserve the shared-divisor set, reduce until the second value is zero, and return the first. Separate the long result contract from the int input type and the recursive stack cost from the iterative cost.

## Interview questions

Why do the two common-divisor sets agree? What makes the recursion terminate? Why do consecutive Fibonacci inputs take many steps? Why does the result need long for signed-int inputs? Which adapter assumptions make a later int conversion safe?

## Related concepts

[Factors & Divisors](06-factors-and-divisors.md) | [LCM](08-lcm.md) | [Recursion stack cost](../../patterns/recursion-stack-analysis.md)

Checked references | [Topic index](../README.md) | [Repository root](../../README.md)
