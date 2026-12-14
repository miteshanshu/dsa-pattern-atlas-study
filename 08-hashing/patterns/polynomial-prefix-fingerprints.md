# Polynomial prefix fingerprints

[Hashing](../README.md) | [Repository](../../README.md)

I use this pattern when many queries ask about ordered slices of one unchanged sequence. Preprocessing saves a polynomial for every prefix. A query removes a shifted prefix rather than scanning the slice.

## Recognition and preconditions

All queries must use the same unit encoding, base, modulus and polynomial direction. The input must remain unchanged. This profile retains an immutable Java String and uses UTF-16 char indices. It does not update after edits.

Typical uses include substring candidate filters, grouping equal-length slices and the fixed-length predicate inside [1044](../solutions/rolling-duplicate-1044.md). A different fingerprint rejects equality exactly. Accepting equality still needs verification unless a probabilistic contract was deliberately selected.

## Invariant and proof

Before index i, prefix[i] is the polynomial of the first i units. Multiplying by B shifts every existing exponent up once. Adding charAt(i)+1 supplies the new constant term. Starting with prefix[0]=0 proves the construction by induction.

Expand prefix[r] into two parts. The first l units have every exponent raised by r-l compared with prefix[l]. Their contribution is prefix[l]\*B^(r-l). The remaining terms are exactly the polynomial of [l,r). Subtracting proves the extraction formula. Reducing modulo M preserves the algebra.

![Diagram: Polynomial prefix fingerprints](../diagrams/polynomial-prefix-fingerprints.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["P[r]: prefix ending at r"] --> C["Subtract earlier contribution"]
 B["P[l] times B^(r-l)"] --> C
 C --> D["Normalize modulo M"]
 D --> E["Fingerprint of slice [l,r)"]
 E --> F["Position-independent slice value"]
```

</details>

[Editable source](../diagrams/polynomial-prefix-fingerprints.mmd).

## Template implementation

This complete nested class is extracted exactly from [PolynomialHash](../src/main/java/atlas/hashing/PolynomialHash.java). Its enclosing class supplies BASE, MODULUS, Objects import and parameter validation. It is a template within that library, not a standalone compilation unit.

```java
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
```

## Worked example

Use `banana`, B=3, M=101 and char+1 encoding. Encoded a is 98, b is 99 and n is 111. Prefix residues for lengths 0 through 6 are `0,99,92,84,47,50,46`. Powers are `1,3,9,27,81,41,22`.

For [1,4), compute `99 * 27 % 101 = 47` and subtract it from prefix[4]=47, giving 0. For [3,6), compute `84 * 27 % 101 = 46` and subtract it from prefix[6]=46, also giving 0. Both slices are actually `ana`. Zero is a valid nonempty fingerprint. The [compiled ledger](../worked-examples/rolling-banana-ledger.md) checks the arithmetic and exact equality.

## Costs and failure conditions

Preprocessing reads n units and initializes two n+1 arrays, so it takes O(n) time and retained space. A hash query performs bounded long arithmetic and constant array access, hence O(1). An exact length-k equalRanges call can read k units, so its worst case is O(k), without substring allocation.

The profile retains the original String by reference. That is safe because String is immutable, but it keeps that input reachable. Query allocation of zero does not mean total storage is O(1).

Changing base or modulus invalidates previous fingerprints. Mixing char and char+1 encodings or low-power and high-power conventions breaks compatibility. Compare the same lengths under the same parameters. Double hashes are a filter variant, not a proof that collisions cannot happen.

## Alternatives, variants and practice

Direct Horner evaluation needs no arrays and can be simpler for a few queries. [Rolling windows](remove-shift-add-hash.md) need constant working state when every query advances by one fixed-width step. A mutable string needs maintained weighted aggregates, outside this template. KMP and Z solve exact search without treating fingerprints as equality.

For practice, derive the prefix filter for [28](../solutions/rolling-first-28.md). Then explain why [1044](../solutions/rolling-duplicate-1044.md) can share one profile across all tested lengths, while rebuilding its per-length candidate buckets. The [main note](../notes/17-rolling-hash.md) states arithmetic bounds. The [comparison](../comparisons/fingerprints-versus-exact-encoding.md) separates correctness contracts.
