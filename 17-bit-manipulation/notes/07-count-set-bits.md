[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Count Set Bits

## The row and what it asks

The chapter has asked about one bit at a time so far. This row asks about all of them at once: how many bits of a value are set? Three counts are compared, and they agree on every value: reading each position with a shift, clearing the lowest set bit until nothing is left, and asking the machine for the count it already keeps.

The row's difficulty is the cost, not the answer. The shift count reads every position up to the highest one, so a value with one high bit costs thirty-one steps. The clearing count reads one step per set bit, so the same value costs one. The built-in count costs no loop at all, which is why the row teaches all three and says when each is the right one.

## The guides this row creates

Two techniques had no guide, so this row creates [Brian Kernighan's Algorithm](../../patterns/brian-kernighan.md) for the clearing count and [Built-in Popcount](../../patterns/built-in-popcount.md) for the instruction that replaces the loop.

## The three counts and their rules

- The shift count reads the low bit and shifts the value down, so it costs one step per position up to the highest set bit.
- The clearing count ands the value with one less than itself, which removes the lowest set bit, so it costs one step per one.
- The built-in count asks the machine, which costs one instruction whatever the value.
- All three answer the same number, and the row keeps the shift count as the baseline the other two are checked against.

## The lesson

Thirteen over five bits, counted three ways.

```
count      ones  steps  what it reads
shift         3      4  one step per position
clearing      3      3  one step per set bit
built in      3      0  no loop at all
```

- Thirteen is `01101`, so it has three ones.
- The shift count reads four positions, because the highest set bit is position three.
- The clearing count reads three steps, because there are three ones.
- The built-in count reads no steps, because the machine already knows.
- A written-out bit string also answers three, and all three counts agree with it on five hundred random values.

## Three more values, and what they show

- Zero has no ones and costs no steps in any of the three counts.
- Thirty-one has five ones, and the shift count and the clearing count both cost five steps.
- A single bit at position thirty costs the clearing count one step and the shift count thirty-one.

The last one is the reason the clearing count exists: a value with one high bit is cheap to clear and expensive to shift.

## What the answer has to keep true

- Every count refuses a negative value, because a negative number has bits above the width that the count would read.
- The counters say what each count read: steps for the loops, and nothing for the instruction.
- The three counts agree on five hundred random values, and each agrees with a written-out bit string.
- A count of zero is a count, not a special case.

## Where this goes next

The next row uses the same clearing step to ask whether a value is a power of two, which is a count of one.

![Diagram: thirteen, clear the lowest one, three steps](../diagrams/07-count-set-bits.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Thirteen over five bits"]
 A --> B["Clear the lowest one"]
 B --> C["Three steps, three ones"]
```

</details>
