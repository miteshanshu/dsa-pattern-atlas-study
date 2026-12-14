# Collision-Verified Rabin-Karp

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Recognition and contract

For a fixed-width pattern, a rolling hash can discard many candidate windows with constant arithmetic per shift. This fits an existing hashing workflow or a comparison of exact-search strategies. Hash equality is only a filter. I still verify actual units before returning, so collisions affect time, not correctness.

Encode a UTF-16 unit as char+1. For width m, the polynomial places the first encoded unit at base^(m-1). Base is 65537 and the public modulus is 1000000007. The implementation has a package-private modulus parameter only to make collision tests deterministic. It is not a randomized algorithm and carries no adversarial probability guarantee.

![Diagram: Collision-Verified Rabin-Karp](../05-strings/diagrams/substring-hash-filter.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Compute pattern and window polynomial hashes] --> B[Unequal hashes rule out this start]
 B --> C[Equal hashes require actual unit comparison]
 C --> D[Reject a collision and continue]
 D --> E[Accept only a fully verified candidate]
 E --> F[Otherwise roll to the next fixed width window]

```

</details>

[Editable source](../05-strings/diagrams/substring-hash-filter.mmd).

## Rolling relation

Precompute power=base^(m-1) modulo modulus. Remove encodedOutgoing*power from the current hash, normalize the subtraction, multiply the remainder by base and add the encoded incoming unit. This produces the same polynomial as recomputing the next full window. Normalization adds the modulus before remainder because Java remainder can stay negative after a negative operand.

## Template implementation

```java
    static int rabinKarpWithModulus(String text, String pattern, long modulus) {
        validate(text, pattern);
        if (modulus < 2 || modulus > 1_000_000_007L)
            throw new IllegalArgumentException("unsupported modulus");
        int m = pattern.length(), n = text.length();
        if (m == 0) return 0;
        if (m > n) return -1;
        long base = 65_537L, power = 1, target = 0, window = 0;
        for (int i = 1; i < m; i++) power = power * base % modulus;
        for (int i = 0; i < m; i++) {
            target = (target * base + pattern.charAt(i) + 1L) % modulus;
            window = (window * base + text.charAt(i) + 1L) % modulus;
        }
        for (int start = 0; start <= n - m; start++) {
            if (target == window && equalAt(text, pattern, start)) return start;
            if (start < n - m) {
                long outgoing = (text.charAt(start) + 1L) * power % modulus;
                window = (window - outgoing + modulus) % modulus;
                window = (window * base + text.charAt(start + m) + 1L) % modulus;
            }
        }
        return -1;
    }
```

The public method fixes the production modulus. The [library](../05-strings/src/main/java/atlas/strings/SubstringSearch.java) contains `equalAt`, which checks every pattern unit before accepting a candidate. Testing only hash equality would make the method probabilistic and wrong on some legal inputs.

## Concrete collision and proof

With modulus two, base 65537 is congruent to one. Both `aa` and `cc` have even encoded-unit sums, so they hash equally. In text `aacc` against pattern `cc`, start zero is a hash candidate but direct comparison rejects it. Start one is rejected and start two verifies both c units, so the result is 2. In text `aa` against `cc`, the answer remains minus one.

If strings truly match, their polynomials match, so the filter never removes a real occurrence. Every accepted occurrence then passes exact comparison. Candidates are visited in increasing start order, proving earliest return. This establishes exactness without assuming hash uniqueness.

## Arithmetic and complexity

The supported modulus is between two and 1000000007. Each stored hash or power is below it. Multiplying one by base or an encoded unit, at most 65537 or 65536, is below roughly 6.6e13, safely below signed long capacity. Input lengths do not get multiplied into the hash. The loop uses n-m and skips rolling after the last candidate. Long intermediates are intentional, int multiplication would overflow.

Power, target hash and first window cost O(m). The scan costs O(n), plus up to m exact comparisons per equal-hash candidate. With c candidates actually inspected, time is O(n+m+cm). Worst case is O(nm), even though the rolling arithmetic itself is linear. Exact verification at the first true match can also cost m, already included. Auxiliary state is O(1); no prefix-hash array or powers array is stored. Empty and longer patterns return before hashing.

## Alternatives, mistakes and practice

A prefix-hash array helps many substring-hash queries but changes memory to O(n). Double hashing reduces accidental collisions but still does not prove equality. Randomized bases need a stated probability model; none is claimed here. Cryptographic integrity is unrelated to this small polynomial hash.

Do not forget the outgoing highest power, use negative Java remainder as a normalized residue, or return on hash equality alone. Fixed-width anagram windows also remove and add units, but their counters lose order, unlike the polynomial filter followed by exact comparison.

Use Easy 28 on the [practice page](../problem-sets/substring-search-practice.md) and explicitly test the modulo-two collision. Prefer [KMP](kmp-border-search.md) or [Z](z-box-substring-search.md) for a deterministic linear worst-case guarantee. The [comparison](../comparisons/substring-search-choices.md) keeps exactness separate from runtime.
