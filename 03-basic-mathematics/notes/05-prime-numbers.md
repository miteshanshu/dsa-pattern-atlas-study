# Prime Numbers

## Central idea

A prime is an integer greater than one with exactly two positive divisors: one and itself. A composite has an extra divisor. To reject a candidate, one divisor is enough. To accept it, we need a reason that every possible witness has been ruled out.

## Why this concept exists

Prime testing turns an unstructured question about all possible factors into a bounded search. The same search primitive later extracts prime factors. It also appears inside other questions where the original input is not itself the value being tested, such as checking whether a bit count is prime.

## Prerequisites

Use integer division, remainder, loops and boolean returns from programming fundamentals. [Digit manipulation](01-digit-manipulation.md) already showed how quotient and remainder reveal useful structure. Here division identifies factor pairs rather than decimal positions.

## Core explanation

### Trial Division

A divisor d satisfies n % d == 0. Testing d from 2 through n-1 gives a correct starting point for n>=2. A hit proves compositeness. No hit means no extra positive divisor exists. Values below 2 need their own false branch: the empty candidate loop must not accidentally make one prime.

The compiled version first handles even inputs. Two is prime; every larger even value is composite. Remaining candidates are odd, so the loop checks 3,5,7 and so on. Checking composite candidate divisors is harmless. They simply add redundant work; a prime-only candidate list would require extra preparation.

Trial division also supports factorisation, but the state and result differ. Primality stops at the first witness. Factorisation repeatedly divides out a factor, records its multiplicity and continues on a changing residual. The [shared guide](../../patterns/trial-division.md) explains both contracts rather than pretending their loops are interchangeable.

### Square Root Optimisation

If a*b=n and both positive factors exceeded sqrt(n), their product would exceed n. Therefore every composite n has a nontrivial divisor at or below sqrt(n). Once all those candidates fail, checking the larger side of every pair cannot discover a new witness.

The endpoint is inclusive. For 49, its only nontrivial factor pair is 7*7. Stopping before 7 would accept a composite. The code writes candidate <= value / candidate. For positive candidate, this is exactly equivalent to candidate*candidate <= value, without overflowing the multiplication. It also avoids needing a floating square root and a rounding argument.

## Visual explanation

![Diagram: 05 prime numbers](../diagrams/05-prime-numbers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["49 is at least 2<br/>and odd"] --> B["candidate 3<br/>49 % 3 is 1"]
 B --> C["candidate 5<br/>49 % 5 is 4"]
 C --> D["candidate 7<br/>7 <= 49 / 7"]
 D --> E["49 % 7 is 0<br/>return false"]
```

</details>

[Editable source](../diagrams/05-prime-numbers.mmd).

## Step-by-step working

Take 97. It is at least 2 and is not even. Test 3,5,7 and 9; none divides 97. The next candidate is 11, but 97/11 is 8, so the guard fails. Every possible smaller witness has been checked, and the factor-pair proof rules out an unseen larger-only witness. Return true. For 49, candidate 7 divides exactly, so return false immediately.

## Brute-force approach

After rejecting values below 2, inspect every integer from 2 to n-1. This needs O(n) remainder operations in the prime case and O(1) auxiliary space. Counting every divisor from 1 through n is another correct baseline, but it does unnecessary work after finding a witness.

The complete tested straight-scan baseline is [NumberTheoryBaselines.java](../src/main/java/atlas/math/NumberTheoryBaselines.java). It is for small-input comparison, not large-range performance. Its methods keep the documented sign/zero domain of the corresponding operation; positive-only divisor and factorisation methods need the class's requirePositive helper.

```java
  public static boolean isPrime(int value) {
    if (value < 2) return false;
    for (int divisor = 2; divisor < value; divisor++) if (value % divisor == 0) return false;
    return true;
  }
```

## Improved approach

Limit candidates to the small side of the factor pairs. Handle 2 separately, reject other even values, then inspect odd candidates only. The square-root bound changes the worst-case growth to O(sqrt(n)); skipping even candidates improves a constant factor. A sieve is a different tradeoff for many queries inside a known range, not free speed for one isolated large input.

## Java implementation

```java
  public static boolean isPrimeTrial(int value) {
    if (value < 2) return false;
    if ((value & 1) == 0) return value == 2;
    for (int candidate = 3; candidate <= value / candidate; candidate += 2)
      if (value % candidate == 0) return false;
    return true;
  }
```

This exact method belongs to [NumberTheoryPatterns.java](../src/main/java/atlas/math/NumberTheoryPatterns.java). Keep the owning class. Run `mvn -pl 03-basic-mathematics -am test` from the repository root. It accepts every signed int and returns false below 2. It does not perform a probable-prime test or promise arbitrary-precision input support.

## Detailed dry run

| d | n / d | n % d |
|---|---|---|
|3|16|1|
|5|9|4|
|7|7|0|

Here n=49 and d is the candidate. The equality in the final guard admits 7. The zero remainder gives an actual compositeness witness. There is no need to inspect 9 or larger values afterward.

## Complexity analysis

For positive n, trial primality uses O(sqrt(n)) fixed-width remainder operations in the worst case and O(1) extra space. Inputs below 2 and even inputs return in constant time. Prime and near-square composite inputs help expose worst-case work; stopping early on a small factor does not change that bound. In terms of the input's bit length b, sqrt(n) can grow like 2^(b/2), so this is not a polynomial-bit-time algorithm for huge integers.

## Problem-solving patterns

### Trial Division

Ask whether a candidate divides the tested value. State whether the output is a boolean witness decision or a full factor list. [Detailed guide](../../patterns/trial-division.md).

### Square Root Optimisation

Prove the paired-witness property before shortening the range. Use an inclusive division-based guard for positive integers. [Detailed guide](../../patterns/square-root-optimisation.md).

## Edge cases

Negative integers, zero and one return false. Two returns true. Odd squares need their root tested. Integer.MAX_VALUE is handled without a squared-int overflow. Tests compare a dense small domain with independent divisor enumeration and include large prime/composite boundaries. A loop that is correct for int does not automatically support long merely by changing the parameter type.

## Common mistakes

Do not call one prime, skip the square-root endpoint, or compute candidate*candidate in int. Do not return true after only one failed division. Checking whether n is prime is different from checking whether its digit sum or bit count is prime. The practice below tests the latter distinction directly.

## Practice problems

### Easy

- [Prime Number of Set Bits in Binary Representation](../../problem-sets/prime-number-of-set-bits-in-binary-representation.md), LeetCode 762. Count the one bits first, then test that count. The checked inclusive range is small enough to visit every input.

## Revision notes

Reject values below 2. Handle 2 and larger evens. Check odd divisors through the square-root boundary. One witness rejects; exhausting a justified candidate range accepts.

## Interview questions

Why must the boundary include equality? Why does division avoid overflow here? Why is skipping evens a constant-factor improvement? How would many bounded queries change the algorithm choice? Why is trial division expensive in terms of bit length?

## Related concepts

[Mathematical formulas](../../patterns/mathematical-formulas.md) | [Linear traversal](../../patterns/linear-traversal.md)

Checked references | [Topic index](../README.md) | [Repository root](../../README.md)
