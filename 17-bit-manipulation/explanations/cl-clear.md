[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# What a Clear Changes

## One bit to zero, and nothing else

A clear turns the asked bit to zero and leaves every other bit where it was. Because the and with a clear mask never sets anything, a clear can be made on a value that is being taken apart one bit at a time, and the order of the clears does not matter.

## Why a repeated clear is harmless

- A clear of a bit that is already zero answers the same value, because zero and anything is zero.
- So clearing the same position twice is the same as clearing it once.
- The counters therefore separate clears from changes, exactly as the writing row did.
- A clear that changed nothing is not a mistake: the bit was already what the caller asked for.

## What the counters show

- One step per clear made, however many of them changed the value.
- One change per clear that altered the value, and one unchanged per clear that found the bit already zero.
- The counters are the only place a repeat is visible, because the value alone cannot say whether a clear happened.

## What the numbers say

On the lesson thirteen is `01101`. Clearing bit one answers thirteen, because that bit was already zero. Clearing bit two answers nine, and clearing bit three answers one, and both of those changed the value.

The oracle reaches the same four values by taking the mask away whenever the bit is set, which is the arithmetic way of saying the same thing.

## Where it goes wrong

- Reporting a clear as a change without comparing the value before and after.
- Using a bare not for the mask, so the and clears bits above the width too.
- Treating a clear as a toggle, which turns a zero bit on and is the next row's operation.
- Clearing a position outside the width, which the width check refuses rather than silently ignoring.

![Diagram: a clear mask, the asked bit dropped](../diagrams/cl-clear.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A value and one clear mask"]
 A --> B["And drops the asked bit"]
 B --> C["Every other bit stays"]
 C --> D["Clearing twice changes nothing"]
```

</details>
