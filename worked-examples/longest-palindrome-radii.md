# Longest palindrome radii and boundaries

[Lesson](../05-strings/notes/04-longest-palindromic-substring.md) | [Root](../README.md)

## Odd trace on abacaba

The text positions are 0 through 6. Odd radii are `[1,2,1,4,1,2,1]`; all even radii are 0. Radius 4 at centre 3 includes the middle `c` and three matching pairs. Its result starts at `3-4+1=0` and ends at `3+4=7`.

![Diagram: longest-palindrome-radii](../05-strings/diagrams/longest-palindrome-radii.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Text a b a c a b a"] --> B["Odd radii 1 2 1 4 1 2 1"]
 B --> C["Centre 3 radius 4 covers positions 0 through 6"]
 C --> D["Centre 5 mirrors centre 1"]
 D --> E["Known boundary allows radius 2"]
 E --> F["Outside comparison stops at text end"]
 F --> G["Range 0 through 7 is the whole answer"]
```

</details>

[Editable source](../05-strings/diagrams/longest-palindrome-radii.mmd).

At centre 0 the empty prior boundary permits radius 1; it records boundary [0,0]. Centre 1 begins outside and expands through positions 0 and 2, giving radius 2 and boundary [0,2]. Centre 2 reuses radius 1 at mirror 0, clipped to 1. Comparing positions 1 and 3 gives `b` versus `c`, so it stops.

Centre 3 starts outside, reaches radius 4 and boundary [0,6]. Centre 4 mirrors 2 and starts at 1. Its next values are `c` and `b`, so it stops. Centre 5 mirrors 1 and starts at 2, already covering positions 4 through 6. Text end prevents another pair. Centre 6 mirrors 0 with radius 1. The best range remains [0,7).

## Even trace on cbbd

Odd radii are `[1,1,1,1]`. Even radii are `[0,0,1,0]`. At centre 2, radius 0 tests positions 1 and 2, both `b`, then radius 1 tests positions 0 and 3, `c` versus `d`. That mismatch leaves radius 1, inclusive boundary [1,2] and half-open answer [1,3).

An even radius 0 describes an empty range at its gap. It is not a one-character palindrome. The odd pass supplies singleton answers when there are no equal adjacent units.

## Clipping is not optional

For an interior centre, a mirrored radius can extend past the mirror-side edge of the known palindrome. Only the part mapping inside both known boundaries is certified. The limit `right-i+1` prevents an untested exterior pair from being treated as equal. After clipping, an explicit comparison can extend the boundary, or a mismatch can stop it. These are separate facts, not an assumption that symmetry continues forever.

The regression tests compare every radius against independent direct expansion for every short ternary input and seeded arbitrary UTF-16 input. Long equal and alternating inputs also exercise long right-boundary growth without a fragile wall-clock assertion.
