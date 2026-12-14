[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked Example: Three Flips of Thirteen

## The value and its bits

Thirteen over five bits is `01101`. The width is five, so the positions run from zero to four, and the value fits because its highest set bit is position three.

## The flips

```
step  toggle     mask  value  answer  direction
0     start         -     13      13  none yet
1     toggle bit 1  2     15      15  clear to set
2     toggle bit 4 16     31      31  clear to set
3     toggle bit 3  8     31      23  set to clear
```

The mask column is one shifted to the position, the answer column is the value XOR the mask, and the direction column is what the bit did.

## What each flip shows

- Bit one: the mask is two, the bit was clear, so the XOR sets it and the value becomes fifteen.
- Bit four: the mask is sixteen, the bit was clear, so the XOR sets it and the value becomes thirty-one.
- Bit three: the mask is eight, the bit was set, so the XOR clears it and the value becomes twenty-three.
- Every other bit keeps what it had, which is why the value never gains or loses a bit nobody asked about.

## What the counters read

Three steps, one set to clear and two clear to set. The two counters add up to the steps, which is a check on the pass: every flip goes exactly one way.

## What the oracle reads

The oracle takes the mask away when the bit is set and adds it when the bit is clear, and it answers the same four values. The two agree on five hundred random values, which is the check that the XOR and the pair of arithmetic operations are the same flip.

## What the row's code answers

The demo prints one line per flip and then the counters, and the same numbers appear in the tests:

```
toggle bit 1 -> 15 clear to set
toggle bit 4 -> 31 clear to set
toggle bit 3 -> 23 set to clear
counters steps 3 setToClear 1 clearToSet 2
```

![Diagram: thirteen, three flips, two up and one down](../diagrams/tg-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Thirteen over five bits"]
 A --> B["Toggle one, four, three"]
 B --> C["Fifteen, thirty-one, twenty-three"]
 C --> D["Two up, one down"]
```

</details>
