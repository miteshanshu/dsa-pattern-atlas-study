[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# What a Write Changes

## One bit, and nothing else

A write turns the asked bit on and leaves every other bit where it was. That is a stronger promise than it sounds: because the or never clears anything, a write can be made on a value that is being built up one bit at a time, and the order of the writes does not matter.

## Why a repeated write is harmless

- A write to a bit that is already one answers the same value, because one or one is one.
- So writing the same position twice is the same as writing it once, which makes a write idempotent.
- That is why the counters separate writes from changes: three writes can be two changes and one repeat.
- A repeat is not an error, it is the bit already being what the caller asked for.

## What the counters show

- One step per write made, however many of them changed the value.
- One change per write that altered the value, and one unchanged per write that found the bit already set.
- The counters are the only place a repeat is visible, because the value alone cannot say whether a write happened.

## What the numbers say

On the lesson thirteen is `01101`. Writing bit one gives `01111`, fifteen, and the value changed. Writing bit four gives `11111`, thirty-one, and the value changed again. Writing bit three gives thirty-one once more, because bit three was already one, so that write is counted as unchanged.

The oracle reaches the same four values by adding the mask whenever the bit is clear, which is the arithmetic way of saying the same thing.

## Where it goes wrong

- Reporting a write as a change without comparing the value before and after.
- Assuming a write always changes the value, which is false for every bit that is already set.
- Writing a position outside the width, which the width check refuses rather than silently dropping.
- Treating the or as a toggle, which is the next row's operation and turns a set bit off.

![Diagram: a value and a mask, the bit turns on](../diagrams/st-write.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A value and one mask"]
 A --> B["Or turns the bit on"]
 B --> C["Every other bit stays"]
 C --> D["Setting twice changes nothing"]
```

</details>
