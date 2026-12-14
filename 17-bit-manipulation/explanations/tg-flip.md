[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# What a Toggle Changes

## One bit over, and nothing else

A toggle turns the asked bit over and leaves every other bit where it was. Because the XOR with a mask of one bit touches nothing else, a toggle can be made on a value that is being built or taken apart one bit at a time, and the order of the toggles does not matter.

## Why a toggle is its own inverse

- Flipping a bit twice applies the same mask twice, and two XORs with the same mask cancel.
- So the value after an even number of flips of the same position is the value before them.
- That is a stronger promise than a set or a clear makes, because those two do nothing on a repeat rather than undoing.
- It is also why a toggle is never counted as unchanged: its bit always moves.

## What the counters show

- One step per flip made.
- One set-to-clear per flip that found the bit set, and one clear-to-set per flip that found it clear.
- The two counters always add up to the steps, which is a check on the pass itself.

## What the numbers say

On the lesson thirteen is `01101`. Flipping bit one gives `01111`, fifteen, and flipping bit four gives `11111`, thirty-one, both of them clear to set. Flipping bit three gives `10111`, twenty-three, which is set to clear.

The oracle reaches the same four values by taking the mask away when the bit is set and adding it when the bit is clear, which is the arithmetic way of saying the same thing.

## Where it goes wrong

- Reporting a flip without saying which way it went, so a reader cannot tell what the value was.
- Assuming a toggle only sets, which is what or does, or only clears, which is what and with a complement does.
- Toggling a position outside the width, which the width check refuses rather than silently ignoring.
- Expecting a toggle to leave the value alone when it is applied twice, when it returns the value instead.

![Diagram: a value and a mask, the asked bit flipped](../diagrams/tg-flip.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A value and one mask"]
 A --> B["Xor flips the asked bit"]
 B --> C["Every other bit stays"]
 C --> D["Twice returns the value"]
```

</details>
