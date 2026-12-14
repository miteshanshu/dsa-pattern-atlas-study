[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Two ways to enumerate subsets

| Route | Time | Space | Order of the answers | When to use it |
| --- | --- | --- | --- | --- |
| Count masks | Two to the n times n | One subset at a time | By mask value | The bitmask route this row teaches |
| Take or skip | Two to the n | The whole list | By how many values were taken | When recursion is the point, or the values are not indexable |

## What separates them

The mask walk needs no recursion and no call stack, and it names each subset by a number, which is what a bitmask solution exploits. Taking or skipping builds the list by doubling it, which is easier to read but keeps a stack and gives the subsets in a different order.

## What they share

Both produce exactly two to the n subsets with no repeats, which is what the tests check on five hundred random arrays and on every length up to ten.

## Where it goes wrong

- Comparing the two by the order of their output rather than by their contents.
- Using the mask walk when the values are not in an array and cannot be indexed.
- Assuming the mask walk is faster, when both are exponential.

![Diagram: count masks, or take and skip](../diagrams/mk-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values] --> B[Count masks]
  B --> C[Take or skip each value]
  C --> D[Both give eight subsets]
```

</details>
