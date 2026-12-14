[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Three Ways to Count Ones

## The three counts

- The shift count: read the low bit, shift the value down, and stop when it is empty.
- The clearing count: remove the lowest set bit, and stop when it is empty.
- The built-in count: ask the machine, which answers in one instruction.

All three answer the same number, and the row teaches all three because they cost different amounts.

## What each count reads

- The shift count reads one step per position up to the highest set bit, so its cost is the value's width.
- The clearing count reads one step per set bit, so its cost is the number of ones.
- The built-in count reads nothing, because the machine keeps the answer already.
- The first two say what they read in their steps, and the third has no steps to report.

## What each count costs

- The shift count is at most thirty-one steps for a value inside an int.
- The clearing count is at most thirty-one steps too, but only for a value of all ones.
- The built-in count is one instruction, which is why it is the one a real program uses.
- None of them needs memory, and all three are constant space.

## Where they differ

- On a sparse value the clearing count is much cheaper than the shift count.
- On a value of all ones the two loops cost the same.
- The built-in count is cheapest always, but it hides the trick the chapter is teaching, which is why the row writes the other two first.
- A negative value is refused by all three, because a signed value has bits above the width.

## What the row keeps

The row keeps the shift count as the baseline, the clearing count as the guide it creates, and the built-in count as the one the tests check the other two against. A reader who can write the first two knows what the third is doing.

![Diagram: three ways to count](../diagrams/ct-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to count"]
 A --> B["Shift and read"]
 B --> C["Clear the lowest one"]
 C --> D["Ask the machine"]
```

</details>
