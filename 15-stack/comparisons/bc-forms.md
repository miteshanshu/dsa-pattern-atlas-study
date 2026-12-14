[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to keep the same count

## The three records

- A running balance: one number, plus one for an opener, minus one for a closer, reset to zero whenever it would go below.
- A stack of openers: the openers still waiting, pushed and popped, with an empty stack standing for a dip.
- A ledger of dips: the number of dips and the balance at the end, kept apart and added at the close.

The first two are compiled in this row. The third is what the row's arithmetic already is: the before count and the after count, which the demo prints next to the total.

## The same lesson strings, three ways

- Close then open. The balance dips once and ends at one, so two additions. The stack is empty at the first character and holds one opener at the end, so two as well.
- Two closers then two openers. Two dips and a final balance of two, four additions, and the stack holds two at the end.
- Open close close. One dip and a final balance of zero, one addition, and the stack pushes once and pops once.
- Three openers. No dip and a final balance of three.
- A balanced pair. Nothing on any of the three records.

## What separates them

The balance is the smallest record and the least informative. It knows how many openers are waiting but not which ones, so it can count what is missing and cannot say where.

The stack knows which openers are waiting, so it can report a wrong type, the positions of the pairs and the count of what was left. That is what the last row needed and what any string with more than one bracket type needs.

The ledger is not a structure at all. It is the arithmetic both routes compute, and writing it as a ledger is what makes them comparable: each has to produce a number of dips and a final balance, and the row's answer is their sum.

## Costs

- The balance is one pass and constant space.
- The stack is one pass and space equal to the deepest nesting.
- The ledger is the answer, not a pass over anything.

For a string of a million characters the difference in space is the difference between four integers and a stack that can hold a million indices. That is why the counter is the right record for this question and the stack is the right record for the question that needs partners.

## When each is the answer

- One bracket type and a count wanted: the balance.
- One bracket type, the count and the openers needed too: the stack.
- Several bracket types: the stack, always.
- A structure that has to be reported rather than counted: the stack.

![Diagram: Three ways to count](../diagrams/bc-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to count"]
 A --> B["A running balance"]
 B --> C["A stack of openers"]
 C --> D["A ledger of dips"]
```

</details>
