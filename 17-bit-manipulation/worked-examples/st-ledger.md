[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked Example: Three Writes Into Thirteen

## The value and its bits

Thirteen over five bits is `01101`. The width is five, so the positions run from zero to four, and the value fits because its highest set bit is position three.

## The writes

```
step  write      mask  value  answer
0     start         -     13      13
1     set bit 1     2     15      15
2     set bit 4    16     31      31
3     set bit 3     8     31      31
```

The mask column is one shifted to the position, and the answer column is the value or the mask. Step three answers the same value it started from, which is the one write that changed nothing.

## What each write shows

- Bit one: the mask is two, the bit was clear, so the or turns it on and the value becomes fifteen.
- Bit four: the mask is sixteen, the bit was clear, so the or turns it on and the value becomes thirty-one.
- Bit three: the mask is eight, the bit was already one, so the or leaves the value at thirty-one.
- Every other bit keeps what it had, which is why the value never loses a bit it had before.

## What the counters read

Three steps, two changes and one unchanged. The counters count writes rather than positions, which is why writing the same position twice reads two steps and one change.

## What the oracle reads

The oracle adds the mask when the bit is clear and adds nothing otherwise, and it answers the same four values. The two agree on five hundred random values, which is the check that the or and the addition are the same write.

## What the row's code answers

The demo prints one line per write and then the counters, and the same numbers appear in the tests:

```
set bit 1 -> 15 changed
set bit 4 -> 31 changed
set bit 3 -> 31 unchanged
counters steps 3 changed 2 unchanged 1
```

![Diagram: thirteen, three writes, two changes](../diagrams/st-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Thirteen over five bits"]
 A --> B["Set one, four, three"]
 B --> C["Fifteen, thirty-one, thirty-one"]
 C --> D["Two changes, one already set"]
```

</details>
