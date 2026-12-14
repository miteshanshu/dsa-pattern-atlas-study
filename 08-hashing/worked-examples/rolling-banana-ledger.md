# Rolling banana ledger

[Hashing](../README.md) | [Repository](../../README.md)

This trace uses the actual [compiled demo](../src/main/java/atlas/hashing/RollingHashDemo.java). Small base 3 and modulus 101 make the arithmetic visible. They are teaching parameters, not a claim that this is a strong filter for arbitrary text.

## Encode the units

For `banana`, char+1 gives b=99,a=98,n=111,a=98,n=111,a=98. Width is 3, so the polynomial uses powers 9,3,1 before reduction. Encoded units may exceed the modulus. Each step reduces its arithmetic result.

![Diagram: Rolling banana ledger](../diagrams/rolling-banana-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["ban: 84"] --> B["Remove b contribution: 83"]
 B --> C["1 * 3 + 98, modulo 101"]
 C --> D["ana: 0"]
 D --> E["nan: 91"]
 E --> F["ana: 0 again"]
 F --> G["Equal residue: verify actual units"]
```

</details>

[Editable source](../diagrams/rolling-banana-ledger.mmd).

## Build prefixes

At each step, multiply the previous residue by 3 and add the encoded incoming unit.

| Length | Added | Residue |
| --- | --- | --- |
| 0 | none | 0 |
| 1 | b=99 | 99 |
| 2 | a=98 | 92 |
| 3 | n=111 | 84 |
| 4 | a=98 | 47 |
| 5 | n=111 | 50 |
| 6 | a=98 | 46 |

The first step giving 92 is `(99*3+98) modulo101`. Powers at exponents 0 through 6 are 1,3,9,27,81,41,22. These values are residues, not lengths or frequency counts.

## Slide three times

| Start | Window | Hash |
| --- | --- | --- |
| 0 | ban | 84 |
| 1 | ana | 0 |
| 2 | nan | 91 |
| 3 | ana | 0 |

From start 0, remove `99 * 9 % 101 = 83`. The remainder is 1. Shift to 3 and add 98, giving 0 modulo 101. From start 1, remove `98 * 9 % 101 = 74` from 0. Normalize to 27, shift to 81 and add 111, giving 91. From start 2, remove `111 * 9 % 101 = 90`, leaving 1. Shift and add 98, giving 0.

Each result equals direct Horner recomputation of the new window. This checks the update arithmetic with concrete values. It does not prove arbitrary equal residues represent equal strings.

## Extract the same slices through prefixes

For [1,4), prefix[4]=47 and `99 * 27 % 101 = 47`. Their normalized difference is 0. For [3,6), prefix[6]=46 and `84 * 27 % 101 = 46`, also giving 0.

Both slices are actually `ana`. The exact equalRanges method therefore returns true. Computing fingerprints takes O(1), while the exact comparison can read all three units.

## Force a false candidate

Use base 1 and modulus 2. Encoded a=98 and c=100 are both even. The words `aa` and `cc` both hash to 0. In text `aacc`, pattern `cc` has fingerprint 0. Actual comparison rejects starts 0 and 1. Start 2 verifies and returns 2. Searching `aa` for `cc` returns-1 despite fingerprint agreement.

A test suite that never encounters collisions does not exercise the dangerous path. The [core checks](../src/test/java/atlas/hashing/RollingHashCoreChecks.java) also compare ranges and windows with an independent BigInteger polynomial oracle, including NUL and surrogate units.

## Actual compiled output

```text
text=banana, base=3, modulus=101
width-three fingerprints=[84, 0, 91, 0]
ana ranges=0,0
exact range equality=true
forced collision: hash(aa)=0, hash(cc)=0
verified cc in aacc=2
verified cc in aa=-1
```

This is captured output from the compiled final Java, not hand-written expected output. The [practice checks](../src/test/java/atlas/hashing/adapters/rolling/RollingHashPracticeChecks.java) compare duplicate lengths against brute substring enumeration and force collisions inside the hard predicate.

For revision, change width to 1 or 0 and derive the output length before running code. Explain what must agree when fingerprints are compared across positions. Return to the [main note](../notes/17-rolling-hash.md), [prefix proof](../patterns/polynomial-prefix-fingerprints.md) and [rolling proof](../patterns/remove-shift-add-hash.md).
