# Euclidean algorithm by preserved common divisors

## Central idea

Replace a pair (a, b) with (b, a%b) until the second member is zero. The pair changes, but its set of common divisors does not. The first member in the final pair is the GCD.

## Why it works

If a=q*b+r, a common divisor of a, b divides r=a-q*b. Conversely, a common divisor of b, r divides a=q*b+r. The two sets therefore agree. For positive b, the remainder lies in [0, b), so the second quantity strictly decreases until the zero base case is reached.

## Recognition clues

The task asks about greatest shared divisibility, coprimality, reducing a fraction, or counting factors common to two values. A GCD reduction may turn a two-input problem into one smaller divisor problem. It is not itself the answer when the task instead asks for a least common multiple.

## Preconditions

Inputs are signed int and the result is nonnegative long. Widen before abs so Integer.MIN_VALUE becomes the representable long magnitude 2147483648. The library defines gcd(0,0)=0; one-zero cases return the other magnitude. That programming convention is stated separately from the positive-divisor definition.

## Typical problem types

Common-factor counts, fraction reduction, LCM computation, periodicity reductions and coprimality checks. Repeated aggregation over an array can use the previous GCD as the next input state, but a broader value type still requires a separately valid API.

## Template implementation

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

This exact method belongs to [NumberTheoryPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPatterns.java). Keep the class and run `mvn -pl 03-basic-mathematics -am test`. The long return type is part of its signed-int contract, not an optional cosmetic cast.

## Worked example

For 50 and 35, the successive states are(50,35),(35,15),(15,5),(5,0). Return 5. Their common positive divisors are unchanged throughout. A negative sign on either input is removed safely before the first remainder.

## Step-by-step dry run

For 48 and 18, the first remainder is 12, then 6, then 0. Save the remainder before overwriting a with b; otherwise the old dividend is lost. At(6,0), return 6 without taking a remainder by zero. For (0,18), one iteration reaches(18,0).

## Pattern-specific diagram

![Diagram: euclidean algorithm](diagrams/euclidean-algorithm.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["50 = 1 * 35 + 15"] --> B["d divides 50 and 35<br/>so d divides 15"]
 B --> C["d divides 35 and 15<br/>so d divides 50"]
 C --> D["same common divisors<br/>gcd 50,35 = gcd 35,15"]
 D --> E["repeat to 5,0<br/>answer 5"]
```

</details>

[Editable source](diagrams/euclidean-algorithm.mmd).

## Complexity

For positive magnitudes with m=min(a, b), the number of remainder steps is O(log(m+1)). After at most one initial ordering-swap step, every two remainder steps at least halve the smaller positive bound or terminate. Zero cases take constant work. The iterative implementation uses O(1) auxiliary space. These are fixed-width arithmetic bounds, not arbitrary-precision bit costs.

## Common variants

Recursive Euclid uses the same reduction but retains stack frames. A subtraction-only implementation can take many iterations on imbalanced inputs. Extended Euclid also returns coefficients for a linear combination and is not supplied by this simple result-only method.

## Common mistakes

Taking abs in int before widening, returning b after it becomes zero, or updating a before computing the old a%b. A single failed divisor test is unrelated to the common-divisor-preservation proof. Iterative and recursive versions share the answer but not the stack-space bound.

## Failure conditions

A long-input generalisation cannot simply use Math.abs on Long.MIN_VALUE. It needs a wider representation or a different magnitude policy. The zero-zero convention must also match the caller's problem; do not claim a greatest positive divisor exists there under the ordinary definition.

## Alternative patterns

A descending common-divisor scan is an easy tiny-domain oracle but can take linear numeric work. Factorisation can combine minimum prime exponents when decompositions already exist, but building those decompositions just for a GCD usually wastes work. Use the direct remainder reduction otherwise.

## Practice problems

[Number of Common Factors, Easy](../problem-sets/number-of-common-factors.md) counts divisor pairs of the GCD. [Smallest Even Multiple, Easy](../problem-sets/smallest-even-multiple.md) uses the GCD inside the LCM identity.

## Related patterns

[Recursive Euclid](recursive-euclid.md) | [GCD-based LCM](gcd-based-lcm.md) | [GCD note](../03-basic-mathematics/notes/07-gcd.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
