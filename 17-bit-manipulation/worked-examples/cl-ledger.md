[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked Example: Three Clears From Thirteen

## The value and its bits

Thirteen over five bits is `01101`. The width is five, so the positions run from zero to four, and the value fits because its highest set bit is position three.

## The clears

```
step  clear      clear mask  value  answer
0     start               -     13      13
1     clear bit 1        29     13      13
2     clear bit 2        27      9       9
3     clear bit 3        23      1       1
```

The clear mask column is thirty-one with the named bit taken out, and the answer column is the value and that mask. Step one answers the value it started from, which is the one clear that changed nothing.

## What each clear shows

- Bit one: the clear mask is twenty-nine, the bit was already zero, so the value stays at thirteen.
- Bit two: the clear mask is twenty-seven, the bit was one, so the value becomes nine.
- Bit three: the clear mask is twenty-three, the bit was one, so the value becomes one.
- Every other bit keeps what it had, which is why the value never gains a bit it did not have.

## What the counters read

Three steps, two changes and one unchanged. The counters count clears rather than positions, which is why clearing the same position twice reads two steps and one change.

## What the oracle reads

The oracle takes the mask away when the bit is set and takes nothing away otherwise, and it answers the same four values. The two agree on five hundred random values, which is the check that the and and the subtraction are the same clear.

## What the row's code answers

The demo prints one line per clear and then the counters, and the same numbers appear in the tests:

```
clear bit 1 -> 13 unchanged
clear bit 2 -> 9 changed
clear bit 3 -> 1 changed
counters steps 3 changed 2 unchanged 1
```

![Diagram: thirteen, three clears, two changes](../diagrams/cl-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Thirteen over five bits"]
 A --> B["Clear one, two, three"]
 B --> C["Thirteen, nine, one"]
 C --> D["Two changes, one already clear"]
```

</details>
