# Iterative squaring or one-half recursion?

## Shared mathematics

Both use an exponent's parity and halve its remaining magnitude. For exponent 2k, square the half-power. For 2k+1, include another base factor. Under a positive int modulus the bounded multiplication is exact as a congruence operation. Floating implementations instead approximate the real power and can round differently because their multiplication orders differ.

## Main difference

Iteration keeps a running result, a current factor and an exponent. Recursion waits for the half-power, stores it in the active frame and combines on return. Neither must solve two different half-problems. A second call for the identical half would duplicate work rather than reveal another part of the answer.

## Preconditions

Compare the same output contract. The modular methods accept a signed-long base, nonnegative long exponent and positive int modulus. Exponent zero returns 1 modulo m, including zero when m is one. The double methods accept finite bases and signed int exponents; zero requires a positive exponent. They widen before negating a minimum int and use a floating reciprocal for negative exponents.

The private recursive helper below assumes its public wrapper has checked the exponent and normalized the base. Calling it directly with an invalid domain is not a supported alternative API.

## Recursive combine implementation

```java
  private static int modNonnegative(int base, long exponent, int modulus) {
    if (exponent == 0) return 1 % modulus;
    int half = modNonnegative(base, exponent / 2, modulus);
    int square = ModularArithmetic.multiply(half, half, modulus);
    return (exponent & 1) == 0 ? square : ModularArithmetic.multiply(square, base, modulus);
  }
```

Exact source: [PowerPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/PowerPatterns.java). Keep the wrapper, class and modular helper. The [binary guide](../patterns/binary-exponentiation.md) provides the actual iterative template. Run `mvn -pl 03-basic-mathematics -am test`.

## Worked states

For 3^13 modulo 17, iteration visits remaining exponents 13, 6, 3 and 1. Its entry factors are 3, 9, 13 and 16, while its accumulated answers after the bit decisions are 3, 3, 5 and 12.

Recursion descends through 13, 6, 3, 1 and zero. Returning helper answers are 1, 3, 10, 15 and 12. These are powers for subproblem exponents, not the same variables as the iterative factors. Comparing intermediate lists as though they had identical meanings would falsely suggest a bug.

## Time and retained state

Both fast routes take O(log(e+1)) fixed-width operations, with a constant base case at zero. The loop uses O(1) auxiliary state. Recursion uses O(log(e+1)) active frames. For e=13 that is four loop passes versus five private helper calls including the zero base case; public wrappers add only fixed overhead.

A nonnegative long has at most 63 binary positions, so the helper chain has at most 64 calls. That bounded API fact does not justify calling recursion constant-stack in a growing-exponent model. If the operation is an arbitrary-precision product or matrix multiply, its own cost also belongs in the time bound.

## Retained-state diagram

![Diagram: iterative vs recursive binary power](diagrams/iterative-vs-recursive-binary-power.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph LOOP["Iterative state, e=13"]
 A["remaining 13,6,3,1"] --> B["4 bit updates<br/>constant auxiliary state"]
 end
 subgraph CALLS["Recursive state, e=13"]
 C["calls 13,6,3,1,0"] --> D["5 helper frames<br/>reuse each half once"]
 end
 B ~~~ C
```

</details>

[Editable source](diagrams/iterative-vs-recursive-binary-power.mmd).

## Strengths and limitations

Iteration avoids recursive frames and makes the unprocessed-bit invariant visible. Recursion follows the even/odd identity directly and can be easier to derive. Neither choice removes the modulus-width proof, signed-minimum conversion, domain checks or floating rounding. No benchmark speed ranking is claimed.

Repeated multiplication is a useful tiny-input baseline but costs O(e) operations. Writing two identical recursive half-calls also gives T(e)=2T(floor(e/2))+O(1), linear in e. For e=13 it creates 31 helper calls instead of five, despite still having a logarithmic maximum depth. Store half once.

## Suitable practice

[Pow(x, n), Medium](../problem-sets/powx-n.md) compares both floating routes, signed exponents and approximate results. [Count Good Numbers, Medium](../problem-sets/count-good-numbers.md) uses modular iteration for large independent-choice counts. Tests compare both exact modular routes with BigInteger.modPow across seeded and extreme domains, and use explicit floating tolerances rather than bitwise equality.

## How I choose

I use the loop when I want a small retained state and a visible bit invariant. I use the recursive derivation to check what the half-answer means, then count its frames. Before comparing either with a baseline, I keep the numeric domain and output contract fixed. The same word power does not make real, floating, exact-integer and modular results interchangeable.

[Divide and conquer](../patterns/divide-and-conquer-analysis.md) | [Fast Exponentiation](../03-basic-mathematics/notes/12-fast-exponentiation.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
