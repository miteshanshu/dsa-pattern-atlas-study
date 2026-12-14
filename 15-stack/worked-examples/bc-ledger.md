[Stack](../README.md) | [Repository root](../../README.md)

# The lesson strings, one character at a time

## The script

Five strings, each read once by the counter and once by the stack: close then open, two closers then two openers, open close close, three openers, and a balanced pair.

## The counter, character by character

- Close then open. The first character takes the balance to minus one, which is a dip, so the before count becomes one and the balance returns to zero. The second takes it to one. The pass ends with one before, one after and a total of two. Lowest balance minus one.
- Two closers then two openers. Each closer dips, so two before. Each opener then counts, so two after. Total four, and the lowest balance is minus one because the balance is reset after each dip.
- Open close close. The opener takes the balance to one and the first closer brings it back to zero. The last closer dips, so one before and none after. Total one.
- Three openers. No dip, and the balance ends at three, so three after and none before. Total three.
- A balanced pair. The balance goes to one and back to zero, so nothing before and nothing after.

## The stack, character by character

- Close then open. The first closer meets an empty stack, so one before. The opener is pushed and stays, so one after. Two.
- Two closers then two openers. Two closers meet an empty stack, so two before, and two openers are left, so two after. Four.
- Open close close. One push, one pop, then a closer meets an empty stack, so one before, and the stack ends empty. One.
- Three openers. Three pushes and no pops, so nothing before and three after.
- A balanced pair. One push and one pop, so nothing.

## Where the counts come from

The counter's before count is the number of times the balance would have gone below zero, and its after count is the balance at the end, which is the openers no closer took.

The stack's before count is the number of closers that found it empty, and its after count is its size at the end. The two pairs of numbers are equal on every string in the lesson, and the reads, pushes and pops say why: the counter reads every character and pushes nothing, and the stack pushes one per opener and pops one per match.

## What the numbers say

- Two, four, one, three and zero are the totals, and both routes produce each of them.
- One and one, two and two, one and zero, none and three, none and none are the before and after pairs.
- The reads are the length of each string, because the counter has no other way to look at a character.
- The pushes and pops are the openers and the matches, which is why the close then open string pushes once and never pops.

![Diagram: Read the string once](../diagrams/bc-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the string once"]
 A --> B["Record every dip"]
 B --> C["Count openers left"]
 C --> D["Add the two records"]
```

</details>
