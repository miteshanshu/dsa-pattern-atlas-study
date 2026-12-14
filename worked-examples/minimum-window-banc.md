# Finding the BANC Window

[Minimum Window Substring](../05-strings/notes/20-minimum-window-substring.md) | [Deficit pattern](../patterns/minimum-cover-deficit-window.md) | [Repository root](../README.md)

## Fix the units and boundaries

The source indices are A0 D1 O2 B3 E4 C5 O6 D7 E8 B9 A10 N11 C12. The target ABC needs one copy of each. Ranges below are half-open. The map entries are written in A,B,C order and missing starts at three.

![Diagram: The improving valid ranges in the BANC example](../05-strings/diagrams/minimum-window-banc-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Right = 5
[0,6) ADOBEC
Length 6 recorded"] --> B["Remove A at 0
Missing A again"]
 B --> C["Right = 10 adds A
Shrink irrelevant D O"]
 C --> D["Remove surplus B at 3
Still covered"]
 D --> E["Remove C at 5
Missing C again"]
 E --> F["Right = 12 adds C
[8,13) EBANC: length 5"]
 F --> G["Remove E
[9,13) BANC: length 4"]
 G --> H["Remove B at 9
Invalid; keep BANC"]
```

</details>

## First coverage

1. Right 0 inserts A. Deficits become [0,1,1], missing two. D at 1 and O at 2 are irrelevant.
2. Right 3 inserts B. Deficits become [0,0,1], missing one. E at 4 is irrelevant.
3. Right 5 inserts C. Deficits become [0,0,0], missing zero. Record [0,6), ADOBEC, length six.
4. Remove A at left 0. Its old deficit is zero, so its new deficit is one and missing becomes one. Left is now 1. Stop shrinking.

## Surplus is not a second fulfilled requirement

Right 6 through 8 insert O,D,E without changing requirements. Right 9 inserts another B. Deficits become [1,-1,0], still missing one A. That surplus B cannot stand in for the missing A.

Right 10 inserts A. Deficits become [0,-1,0], missing zero. Shrinking visits [1,11), [2,11) and [3,11), none shorter than six. Removing D1 and O2 changes no requirement. Removing B3 changes its deficit from -1 to zero, so coverage remains true. Left becomes 4.

The current [4,11) has length seven. Removing E4 leaves [5,11), CODEBA, length six. It ties the current best, so the earlier ADOBEC stays. Removing C5 changes its deficit from zero to one, missing becomes one, and left becomes 6. The next right value N11 does not fix that missing C.

## Last coverage and the actual minimum

Right 12 inserts C. Deficits are [0,0,0]. The shrink loop visits [6,13), ODEBANC, length seven; then [7,13), DEBANC, length six; then [8,13), EBANC, length five. Record the five-length improvement before removing E8.

Now [9,13), BANC, length four is valid. Record it before removing B9. Removing B changes its deficit from zero to one, so shrinking stops with left 10. The source is exhausted. The saved answer is [9,13), not the final invalid live range [10,13).

There were thirteen expansions and ten removals. That count comes from this example, not a general formula forcing left to move ten times. In general each boundary moves at most the source length.

## Duplicate requirements expose the wrong set-based idea

For AAABBC and AABC, target frequencies are A2,B1,C1. After the final C arrives, all requirements are covered. The first A is surplus. Removing it leaves AABBC at [1,6), still valid. Removing the next A loses a necessary copy. Thus the minimum is length five. A membership-only set would wrongly treat ABC as enough.

For a and aa, even the complete source lacks one required copy. For abxba and ab, the two length-two covers are ab and ba. The library keeps [0,2) because updates require a strict improvement. None of these examples assumes target order in the returned range.
