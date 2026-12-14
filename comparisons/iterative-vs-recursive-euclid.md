# Iterative and recursive Euclid

## Shared mathematics

Both versions replace(a, b) with (b, a%b). The common-divisor set is preserved because a=q*b+r makes divisibility of a, b equivalent to divisibility of b, r. Both stop when the second member is zero and return the first. Recursion changes the execution state, not that proof or the required answer.

## Input and result contract

Both public course methods accept signed int and return nonnegative long. They widen before taking absolute values, so Integer.MIN_VALUE has the valid magnitude 2147483648. One-zero cases return the other magnitude. Both-zero returns 0 by explicit library convention. These choices must stay the same when comparing the two implementations.

## Iterative state

The loop keeps a, b and one temporary remainder. It computes the remainder before overwriting the old dividend, then advances the pair. There are no suspended calls to resume. If only the GCD result is required, this is the straightforward choice when constant auxiliary space matters.

For 48,18, the states are(48,18),(18,12),(12,6),(6,0). The loop returns 6. Returning b would return the zero that ended the loop, not the GCD.

## Recursive state

The public method normalises signs once and calls a nonnegative helper. Each helper call either returns a immediately for b==0 or returns gcdPositive(b, a%b). Earlier frames wait for that result. At the base case, the answer passes back unchanged; there is no partial sum or multiplication on unwind.

The call is in tail position, but Java does not guarantee tail-call elimination. Short source code therefore does not justify a constant-stack claim. The bounded int domain keeps this particular depth small, but the general reduction still has a logarithmic frame-count analysis.

## Complexity

For positive magnitudes with m=min(a, b), both perform O(log(m+1)) fixed-width remainder steps. Zero cases take constant work. The iterative version uses O(1) auxiliary space. The recursive version uses O(log(m+1)) simultaneous frames in the positive-input worst case and constant frames for zero cases.

After at most one initial ordering-swap step, every two remainder steps at least halve the smaller positive bound or terminate. Consecutive Fibonacci inputs illustrate long quotient-one sequences. Neither source promises that arbitrary recursion has the same bound or that big-integer division is constant time.

## Worked call trace

For 1071 and 462, the recursive calls are(1071,462),(462,147),(147,21),(21,0). The base returns 21. Each waiting caller then returns 21. An iterative loop visits the same pairs while replacing its current variables instead of retaining the older ones.

## State diagram

![Diagram: iterative vs recursive euclid](diagrams/iterative-vs-recursive-euclid.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["same pairs<br/>48,18;18,12<br/>12,6;6,0"] --> B["loop<br/>1 pair"]
 A --> C["recursion<br/>old pairs"]
 B --> D["answer 6<br/>space differs"]
 C --> D
```

</details>

[Editable source](diagrams/iterative-vs-recursive-euclid.mmd).

## Strengths and failure cases

Iteration makes bounded state explicit and avoids frame overhead. Recursion mirrors the recurrence directly and is useful when studying base cases, termination and unwinding. No benchmark here claims one has a measured speed advantage; the documented difference is retained state.

Both can fail if b is used as a divisor before the zero check, if signs are normalised with int abs before widening, or if the update loses the old dividend. The recursive version also requires the helper when copied from its public wrapper. A long-input generalisation needs a new minimum-value policy; changing the parameter type alone is insufficient.

## Implementations and examples

[NumberTheoryPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPatterns.java) contains both complete methods and the private recursive helper. Independent BigInteger GCD oracles compare their results across signs, zero, boundaries and seeded values. Small direct-divisor baselines provide another visible route to the same result. Run `mvn -pl 03-basic-mathematics -am test`.

[Number of Common Factors, Easy](../problem-sets/number-of-common-factors.md) needs only the result and uses iterative Euclid before its divisor-pair count. Either correct form could supply the GCD under the same input contract; neither replaces the subsequent count.

## How I choose

When I need only a GCD, I keep the iterative form unless the surrounding explanation benefits from the recurrence. When demonstrating recursive state, I use the helper with its base case and state the stack cost. I do not change the sign, zero or result-width contract merely to make one implementation shorter.

[Iterative guide](../patterns/euclidean-algorithm.md) | [Recursive guide](../patterns/recursive-euclid.md) | [GCD note](../03-basic-mathematics/notes/07-gcd.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
