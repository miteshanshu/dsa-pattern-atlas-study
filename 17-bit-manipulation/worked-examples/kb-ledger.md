[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked Example: Thirteen Over Five Bits

## The value and its bits

Thirteen over five bits is `01101`. The width is five, so the positions run from zero to four, and the value fits because its highest set bit is position three.

## The questions

```
bit  mask  and  answer
0      1    1   set
1      2    0   clear
2      4    4   set
3      8    8   set
4     16    0   clear
```

The counters after each question, in the same order, run `1 1 0 0`, `2 1 1 0`, `3 2 1 2`, `4 3 1 3` and `5 3 2 3`, read as checks, set, clear and the highest set position.

## What each question shows

- Bit zero: the mask is one, the and is one, so the lowest bit is set and the highest set position so far is zero.
- Bit one: the mask is two and the and is zero, so the bit is clear and the highest set position is unchanged.
- Bit two: the mask is four and the and is four, so the bit is set and the highest set position becomes two.
- Bit three: the mask is eight and the and is eight, so the bit is set and the highest set position becomes three.
- Bit four: the mask is sixteen and the and is zero, so the top bit of the width is clear.

## What the counters read

Five checks, three set, two clear, and three as the highest position that answered set. The counters count questions rather than positions, which is why asking the same position twice reads two checks.

## What the oracle reads

The oracle writes the value out as five characters, `01101`, and reads the character for each position. It answers set, clear, set, set, clear, which is the same five answers, and the two agree on five hundred random values.

## What the row's code answers

The demo prints one line per question and then the counters, and the same numbers appear in the tests:

```
bit 0 set
bit 1 clear
bit 2 set
bit 3 set
bit 4 clear
counters checks 5 ones 3 zeros 2 highest 3
```

![Diagram: thirteen, each bit asked, three set](../diagrams/kb-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Thirteen over five bits"]
 A --> B["Ask each bit in turn"]
 B --> C["Set, clear, set, set, clear"]
 C --> D["Three set, two clear"]
```

</details>
