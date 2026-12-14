[Stack](../README.md) | [Repository root](../../README.md)

# Remove K Digits

## The row and what it asks

The last two rows measured shapes: the largest rectangle under the bars, then the water the bars hold. This row turns the same stack on a string of digits and asks a different question. Take a number written as digits and remove exactly k of them, keeping the rest in their original order, so that what is left is the smallest number those digits can spell.

Order is fixed and only membership is free, which is what makes the row a stack row. The digits that survive keep their places, so the only decision is which ones to drop.

## Why the answer is about the first descent

Compare two neighbours. If the digit on the left is larger than the digit on the right, then dropping the left one makes the number smaller at the earliest place it can change, and no later choice can beat that. A larger digit sitting before a smaller one is the whole problem, one pair at a time.

So the pass keeps a stack of digits that rise from the bottom to the top. A new digit smaller than the top evicts the top, the budget falls by one, and the pass repeats until the top is not larger or the budget is gone. A larger or equal digit is simply pushed, because keeping it costs nothing yet.

## Why the budget is the greedy part

Each eviction spends one of the k removals, so the stack cannot evict forever. When the budget runs out the stack stops evicting and keeps pushing, which means the tail of the number can survive even when it is not rising. That is the part readers get wrong: the budget, not the digits, decides when the pass stops being clever.

If budget is left over after the last digit, the removals have to come off the end, because a rising number has nothing left to improve and the last digits are the least significant.

## Why leading zeros are trimmed

A number does not start with a zero. Removing digits can expose zeros at the front, as in one zero two zero zero with one removal, where the answer is two zero zero and not zero two zero zero. The pass trims the leading zeros after the removals are settled, and a number that trims to nothing is the number zero.

## The lesson number

Seven digits, one four three two two one nine, with three removals.

- The four goes when the three arrives, the three goes when the two arrives, and the second two goes when the one arrives.
- The budget is then empty, so the one, the two and the nine stay where they are.
- The kept number is one two one nine, in seven reads, seven pushes and three pops, which leaves four digits waiting at the end.

The brute route removes one digit per pass and rescans the number each time, so it pays for the same decision three times over.

## What the answer has to keep true

- Both routes give one two one nine on the lesson number.
- Random numbers agree with a reference that tries every subset of kept digits.
- A budget larger than the length gives zero, and a budget of zero gives the number itself.
- Zeros exposed at the front are trimmed, and an all zero number gives a single zero.

## Where this goes next

The next rows keep the stack on strings and brackets, where the pop is a match rather than a choice about size. The practice problems here spend the same budget on a letter that must appear a set number of times, and walk digits from the left until one descent settles everything.

![Diagram: The stack keeps the smallest digits](../diagrams/14-remove-k-digits.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A larger digit goes first"]
 A --> B["The stack keeps the smallest"]
 B --> C["The budget limits pops"]
 C --> D["The rest falls off the end"]
```

</details>

