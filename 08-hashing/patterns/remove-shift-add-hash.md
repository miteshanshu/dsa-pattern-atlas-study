# Remove, shift and add

[Hashing](../README.md) | [Repository](../../README.md)

A fixed-width window shares all but one unit with its successor. I keep a polynomial invariant for the current window and update only what changes. This is the Incremental Updates technique mapped to Rolling Hash in the source.

## Recognition and conditions

The next query removes the leftmost unit and appends one unit on the right. Width stays fixed and positive, and retained units keep their order. Pattern search and fixed-length substring scans have this shape. Arbitrary range jumps fit [prefix fingerprints](polynomial-prefix-fingerprints.md) better.

A running sum also removes and adds, but loses order. Polynomial powers retain positional contributions modulo M. They still compress a large space, so collisions remain possible.

## Derive the update

At width 3, write the old polynomial as `x*B^2 + y*B + z`. Removing `x*B^2` leaves `y*B+z`. Multiplying by B gives `y*B^2+z*B`. Adding w creates the next window `y*B^2+z*B+w`.

At general width m, save B^(m-1) modulo M for the outgoing contribution. Congruence is preserved by subtraction, multiplication and addition. Therefore each update yields the same fingerprint as recomputing the new window directly.

![Diagram: Remove, shift and add](../diagrams/remove-shift-add-hash.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Old: x*B^2 + y*B + z"] --> B["Remove x*B^2"]
 B --> C["y*B + z"]
 C --> D["Shift: y*B^2 + z*B"]
 D --> E["Append w"]
 E --> F["New: y*B^2 + z*B + w"]
```

</details>

[Editable source](../diagrams/remove-shift-add-hash.mmd).

## Template implementation

This exact method comes from [PolynomialHash](../src/main/java/atlas/hashing/PolynomialHash.java). The enclosing class supplies direct, parameters and the Objects import. Its returned array is output memory. The rolling variables use constant working state.

```java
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
```

## Concrete dry run

For `banana`, width 3, B=3 and M=101, `ban` has fingerprint 84. Outgoing b encodes 99 and its saved power is 9. Its contribution 99\*9 modulo 101 is 83. Removing it leaves 1. Multiply by 3 and add encoded a=98, giving 0 modulo 101 for `ana`.

Next remove 98\*9 modulo 101=74 from 0. Normalize the result to 27. Multiply by 3 and add encoded n=111, giving 91 for `nan`. The final shift produces 0 for `ana`. The [ledger](../worked-examples/rolling-banana-ledger.md) contains all prefixes and actual compiled output.

## Normalization and overflow

Both the current residue and removed contribution lie in [0,M). Their difference is in (-M,M), so one addition of M suffices before remainder. This does not depend on Java making negative remainders positive, which it does not always do.

Use long operands before multiplication. Reducing modulo M after overflowing an int cannot recover the lost information. The [main note](../notes/17-rolling-hash.md) bounds every product under the supported modulus ceiling.

## Complexity and boundaries

The first hash and highest power need O(m) work. There are n-m later shifts. Total arithmetic is O(n), with O(1) working state and O(n-m+1) output. Width 0 returns a fingerprint 0 at each of n+1 gaps, including the ends. Width outside [0,n] is rejected.

A search can stream hashes rather than retain the whole array. With c hash candidates needing up to m unit comparisons, exact search takes O(n+m+c\*m), not unconditional O(n). Bad parameters or adversarial input may make c large. [28](../solutions/rolling-first-28.md) teaches this distinction.

## Variants and mistakes

A fixed ten-letter DNA encoding is injective in 20 bits because it retains every digit of a bounded domain. [187](../solutions/rolling-dna-187.md) shows why this is a different correctness contract from a compressed general string fingerprint.

Do not use exponent m instead of m-1, append before shifting, or roll once after the last window. The incoming index is start+m. Variable width changes the highest power and requires another invariant. Edits in the middle need another structure.

For revision, compare returning all fingerprints with streaming an exact match. Then compare [prefix extraction](polynomial-prefix-fingerprints.md), direct recomputation and KMP. The [exactness guide](../comparisons/fingerprints-versus-exact-encoding.md) makes the decision boundaries explicit.
