[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# What a Clear Mask Is

## A mask of ones with one gap

A clear mask is the width's mask of ones with one bit taken out: inside five bits the mask of ones is thirty-one, and the clear mask of bit three is twenty-three, which is `10111`. The gap sits exactly where the clear happens, so the and keeps everything else and drops that bit.

## Why the complement needs the width

- A machine's not turns over every bit of its word, so not of eight is a large negative number rather than `0111`.
- Anding a value with that would keep bits the width does not have, which is why the complement is taken inside the width.
- Building the clear mask as the width's ones with one bit removed avoids the not entirely, and it says what the mask is.
- The two forms agree inside the width, and only the width-bounded one is safe outside it.

## What a width of ones is

A mask of five ones is thirty-one, built by shifting and filling. The clear mask is that value with one bit taken out, so a clear mask is never the mask of ones and never zero unless the width is one.

The single-bit mask names a position, and the clear mask names the same position by the gap it leaves.

## What the numbers say

- The clear mask of bit zero inside five bits is thirty.
- The clear mask of bit one is twenty-nine, of bit two twenty-seven, of bit three twenty-three and of bit four fifteen.
- Thirteen and the clear mask of bit two is nine, and thirteen and the clear mask of bit three is five.

## Where it goes wrong

- Taking a bare not of the mask, which brings in every bit above the width.
- Building the clear mask from the value instead of the position and the width.
- Counting positions from one, which puts the gap one place too high.
- Confusing the clear mask with the value's complement, which is a different number.

![Diagram: a position, a mask, its complement, an and](../diagrams/cl-mask.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A position"]
 A --> B["A mask with one bit"]
 B --> C["Its complement in the width"]
 C --> D["And clears that bit"]
```

</details>
