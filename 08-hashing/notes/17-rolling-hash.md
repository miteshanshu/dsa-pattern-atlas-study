# Rolling Hash

[Hashing](../README.md) | [Repository](../../README.md)

A rolling hash keeps a small fingerprint for a moving sequence. Instead of reading the whole next window again, I remove the outgoing unit's contribution, shift the remaining contribution and add the incoming unit. The useful part is the update rule. The dangerous part is treating a fingerprint as proof of equality.

The source maps this row to Polynomial Hashing and Incremental Updates. They have separate [polynomial-prefix](../patterns/polynomial-prefix-fingerprints.md) and [remove-shift-add](../patterns/remove-shift-add-hash.md) guides. This note connects them without claiming that a hash table, a cryptographic hash or every sliding window uses the same invariant.

## Why keep a fingerprint

A pattern has m units and a text has n units. Directly comparing every possible text window can reread almost m units at each start. A fingerprint rejects many windows using constant arithmetic per shift. Actual comparison is still needed for an exact answer when fingerprints agree.

For repeated substring queries, save a hash for every prefix. A query subtracts the shifted earlier prefix from the later prefix. Both approaches evaluate the same polynomial. Rolling retains constant working state. Prefix hashing retains O(n) arrays.

## Prerequisites and contract

Read [hash-map basics](01-hashmap-basics.md), [collisions](16-hash-collisions.md) and [strings](../../05-strings/README.md). The [mathematics chapter](../../03-basic-mathematics/README.md) supplies modular arithmetic context. The required formulas are derived below.

The library works in UTF-16 code units, the units returned by Java charAt. A unit c is encoded as c+1, from 1 through 65536. An emoji can occupy two units. A range can split a surrogate pair. There is no normalization, code-point or user-visible-character promise.

Inputs are immutable Strings. Null is rejected. Prefix queries use half-open [from,to) ranges and reject invalid endpoints. Empty ranges hash to zero. Equal-range queries compare two same-length ranges within one stored string. Width-zero windows return n+1 zero fingerprints. Widths outside [0,n] are rejected. Search accepts an empty pattern and returns 0. A longer or absent pattern returns -1. These library extensions are distinct from problem 28's nonempty lowercase domain.

## Choose one polynomial convention

For encoded units v 0 through v(m-1), high-power-first order means:

```text
H = v0 * B^(m-1) + v1 * B^(m-2) + ... + v(m-1), modulo M
```

Horner evaluation starts at zero and repeats `hash = (hash * B + value) % M`. Appending a unit raises every old exponent by one and adds the new constant term. This preserves positional contributions modulo M. It does not uniquely encode every possible sequence.

For prefixes, set P[0]=0 and P[i+1]=(P[i]\*B+v[i]) modulo M. Store powers[0]=1 and powers[k+1]=powers[k]\*B modulo M. Then:

```text
hash(from,to) = P[to] - P[from] * powers[to-from], modulo M
```

The earlier prefix has been shifted by exactly the requested slice length. Subtracting it leaves that slice's high-power-first polynomial. No modular inverse is needed. The same slice has the same fingerprint at different positions.

Some references put the first unit at the lowest power. Their extraction may need alignment or inverses. Both conventions work. Mixing a low-power prefix with this high-power extraction formula does not.

## Visual explanation

![Diagram: Rolling Hash](../diagrams/17-rolling-hash.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Current width-m polynomial"] --> B["Remove outgoing times B^(m-1)"]
 B --> C["Normalize residue"]
 C --> D["Multiply remaining terms by B"]
 D --> E["Add incoming encoded unit"]
 E --> F["Next fingerprint"]
 F --> G["Equal target? Verify actual units"]
```

</details>

[Editable source](../diagrams/17-rolling-hash.mmd).

These are arithmetic stages of one shift. They are not permission to skip equality checking. The [ledger](../worked-examples/rolling-banana-ledger.md) follows the compiled demo and forces a collision.

## Straightforward baseline

The direct method reads a slice and applies Horner's rule. Length k costs O(k) time and O(1) working state. Recomputing all width-m fingerprints costs O((n-m+1)\*m) for positive m no greater than n. No prefix array is needed.

Direct substring search compares text and pattern units at each possible start. It is exact, uses O(1) working space and can take O(nm) time. Rolling arithmetic removes repeated hash recomputation, not every possible repeated character comparison.

## Remove, shift, add

Save q=B^(m-1) modulo M. Subtract outgoing\*q from the current hash. Multiply the remainder by B and add the incoming encoded unit:

```text
withoutFirst = (window - outgoing * q) modulo M
next = (withoutFirst * B + incoming) modulo M
```

The retained units move from powers m-2 through 0 to powers m-1 through 1. The incoming unit occupies power 0. This is exactly the next window's polynomial. Computing q costs O(m); each shift uses constant arithmetic.

In Java, a negative dividend can leave a negative remainder. Stored residues are in [0,M), so subtracting two of them gives a value greater than -M. Adding M once normalizes this subtraction. That argument would not justify adding M once to an arbitrary large negative quantity.

## Runnable Java 17 implementation

The complete [library](../src/main/java/atlas/hashing/PolynomialHash.java) is the compiled source, not a shortened sketch. The [demo](../src/main/java/atlas/hashing/RollingHashDemo.java) prints the checked ledger.

```java
package atlas.hashing;

import java.util.Objects;

/** High-power-first polynomial fingerprints over Java UTF-16 code units. */
public final class PolynomialHash {
    public static final long BASE = 65_537L;
    public static final long MODULUS = 1_000_000_007L;
    private PolynomialHash() { }

    /** Immutable prefix fingerprints. Equality of hashes alone never proves text equality. */
    public static final class Prefix {
        private final String text;
        private final long modulus;
        private final long[] prefix, powers;
        public Prefix(String text) { this(text, BASE, MODULUS); }
        public Prefix(String text, long base, long modulus) {
            this.text = Objects.requireNonNull(text, "text");
            parameters(base, modulus);
            this.modulus = modulus;
            prefix = new long[text.length() + 1];
            powers = new long[text.length() + 1];
            powers[0] = 1;
            for (int i = 0; i < text.length(); i++) {
                prefix[i + 1] = (prefix[i] * base + text.charAt(i) + 1L) % modulus;
                powers[i + 1] = powers[i] * base % modulus;
            }
        }
        public int length() { return text.length(); }
        /** O(1), half-open [from,to); empty ranges hash to zero. */
        public long hash(int from, int to) {
            Objects.checkFromToIndex(from, to, text.length());
            long removed = prefix[from] * powers[to - from] % modulus;
            return (prefix[to] - removed + modulus) % modulus;
        }
        /** Exact equality, with a fingerprint filter. O(length) worst case. */
        public boolean equalRanges(int a, int b, int length) {
            if (length < 0 || a < 0 || b < 0 || a > text.length() - length
                    || b > text.length() - length) throw new IndexOutOfBoundsException();
            if (hash(a, a + length) != hash(b, b + length)) return false;
            for (int i = 0; i < length; i++) {
                if (text.charAt(a + i) != text.charAt(b + i)) return false;
            }
            return true;
        }
    }

    /** Independent O(length) Horner baseline, without prefix arrays. */
    public static long direct(String text, int from, int to, long base, long modulus) {
        Objects.requireNonNull(text, "text"); parameters(base, modulus);
        Objects.checkFromToIndex(from, to, text.length());
        long hash = 0;
        for (int i = from; i < to; i++) hash = (hash * base + text.charAt(i) + 1L) % modulus;
        return hash;
    }

    /** O(n) arithmetic, O(1) temporary state plus O(n-width+1) returned hashes. */
    public static long[] windows(String text, int width, long base, long modulus) {
        Objects.requireNonNull(text, "text"); parameters(base, modulus);
        if (width < 0 || width > text.length()) throw new IllegalArgumentException("width");
        long[] result = new long[text.length() - width + 1];
        if (width == 0) return result;
        long power = 1;
        for (int i = 1; i < width; i++) power = power * base % modulus;
        long value = direct(text, 0, width, base, modulus);
        for (int start = 0; start < result.length; start++) {
            result[start] = value;
            if (start + width < text.length()) {
                long outgoing = (text.charAt(start) + 1L) * power % modulus;
                value = (value - outgoing + modulus) % modulus;
                value = (value * base + text.charAt(start + width) + 1L) % modulus;
            }
        }
        return result;
    }

    public static int firstIndex(String text, String pattern) {
        return firstIndex(text, pattern, BASE, MODULUS);
    }
    /** Exact collision-verified search. O(n+m+c*m) time, O(1) working space. */
    public static int firstIndex(String text, String pattern, long base, long modulus) {
        Objects.requireNonNull(text, "text"); Objects.requireNonNull(pattern, "pattern");
        parameters(base, modulus);
        int n = text.length(), m = pattern.length();
        if (m == 0) return 0;
        if (m > n) return -1;
        long power = 1;
        for (int i = 1; i < m; i++) power = power * base % modulus;
        long target = direct(pattern, 0, m, base, modulus);
        long window = direct(text, 0, m, base, modulus);
        for (int start = 0; start <= n - m; start++) {
            if (window == target && matches(text, pattern, start)) return start;
            if (start < n - m) {
                long outgoing = (text.charAt(start) + 1L) * power % modulus;
                window = (window - outgoing + modulus) % modulus;
                window = (window * base + text.charAt(start + m) + 1L) % modulus;
            }
        }
        return -1;
    }
    private static boolean matches(String text, String pattern, int start) {
        for (int j = 0; j < pattern.length(); j++) {
            if (text.charAt(start + j) != pattern.charAt(j)) return false;
        }
        return true;
    }
    private static void parameters(long base, long modulus) {
        if (modulus < 2 || modulus > 1_000_000_009L || base < 1 || base >= modulus) {
            throw new IllegalArgumentException("require 1 <= base < modulus <= 1000000009");
        }
    }
}
```

Run `mvn -pl 08-hashing -am clean verify` with Java 17. Then run `java -cp 08-hashing/target/classes atlas.hashing.RollingHashDemo`.

## Correctness, without assuming uniqueness

Horner's invariant follows by induction on processed units. Prefix extraction subtracts exactly the shifted earlier prefix. Rolling removes the outgoing highest-power term and builds the next polynomial. These algebraic claims hold without assuming injectivity.

Actually equal same-length slices have equal terms and equal fingerprints. Unequal fingerprints therefore safely reject equality. The reverse implication is false. equalRanges and firstIndex accept only after comparing actual units. Collisions cannot create false positives. Search checks starts in increasing order and never filters out a real match, so it returns the earliest actual occurrence.

The [comparison](../comparisons/fingerprints-versus-exact-encoding.md) explains why two fixed hashes still do not prove equality. A random-base theorem needs a stated random choice, a prime-field setting and input independent of that choice. This code has fixed public parameters and makes no random failure-probability claim.

## Arithmetic bounds

The parameterized methods require 1 <= B < M <= 1000000009. Primality is not required for the algebra or verified answers. A small or composite modulus can make the filter poor without making exact verification incorrect.

The largest prefix product is at most (1000000008)^2, about 1.000000016 times 10^18. Horner multiplication plus the encoded unit also fits signed long, whose maximum exceeds 9 times 10^18. These products do not fit int. Converting after an int multiplication overflows would be too late. The proof concerns every intermediate product, not only the final residue.

## Time and storage

Prefix construction reads n units and retains two O(n) long arrays plus a reference to the immutable input String. A fingerprint query takes O(1). Exact equality of length k takes O(k) worst case and allocates no substrings. Bounds checking avoids unchecked endpoint addition.

windows uses O(n) arithmetic for valid widths and O(1) working state, plus O(n-width+1) returned storage. Width zero still allocates and initializes n+1 results. firstIndex takes O(n+m+c\*m) time for c equal-hash candidates inspected, O(nm) worst case, and O(1) working state. Early return can be faster. Fingerprint arithmetic is linear, but verified search is not unconditionally linear.

## Recognition and alternatives

Use prefix fingerprints for many ordered slice queries on unchanged text. Use rolling state for adjacent fixed-width windows and low working memory. Frequency windows test multisets rather than order. Prefix sums have no positional powers.

For exact search with a linear worst-case requirement, compare [KMP](../../patterns/kmp-border-search.md) and [Z](../../patterns/z-box-substring-search.md). A small fixed domain may permit injective encoding, as [DNA 187](../solutions/rolling-dna-187.md) does. [1044](../solutions/rolling-duplicate-1044.md) combines a verified duplicate predicate with binary search, keeping candidate work explicit.

## Edge cases and mistakes

A nonempty slice can hash to zero. Never use zero as a missing-value sentinel. Fingerprints of different lengths need a length-aware key if they are grouped together. Do not change encoding between preprocessing and queries, remove the outgoing term with exponent m instead of m-1, or roll after the last candidate.

An immutable Prefix does not support edits. UTF-16 indices are not code-point counts. Fixed constants are not random trials. Fingerprint agreement is not proven equality. A modular string filter is not a security digest.

## Practice, revision and interview questions

The [practice ladder](../problem-sets/rolling-hash-practice.md) has nine progressive hints and original solutions. Easy 28 teaches earliest verified matching. Medium 187 uses exact finite-domain rolling state. Hard 1044 teaches monotonicity and collision buckets retaining every candidate. Official statements and Java starters were checked. Local tests do not claim online acceptance.

Derive both formulas without code. Explain the time cost of exact verification, why a discarded colliding representative can hide a true duplicate, and what changes for code points, mutable text or a larger modulus. Distinguish O(1) fingerprint comparison from O(1) proven string equality.
