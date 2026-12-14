[Linked List](../README.md) | [Repository root](../../README.md)

# The Carry, Column by Column

## What the carry is

A carry is the part of a column's sum that does not fit in that column. Adding two digits gives at most eighteen, and with a carry in hand at most nineteen, so at most one ten has to move to the left. The carry is therefore always zero or one, and that is what makes it cheap to hold.

The route keeps the carry in a single number. Nothing else survives from one column to the next: the digits already read are gone, the nodes already written are behind the walk, and the chains are read once.

![Diagram: One column of the carry](../diagrams/at-carry.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add 6 and 7"]
 A --> B["Thirteen, write 3"]
 B --> C["Carry the 1"]
 C --> D["Next column adds it"]
 D --> E["Last column carries out"]
```

</details>

## Why nothing else is needed

Addition is the rare column problem where the answer of one column depends on the previous column and on nothing earlier. There is no borrow that reaches back two columns, as subtraction can have, and no product that spans places, as multiplication does. One carry in, one carry out, and the loop is complete.

That is also why the route can build the answer front to back while it reads the input front to back. The node it writes is the next digit of the sum, and it is written before the next column is read, so the answer needs no reversal and no second pass.

## Reading the carry out of a sum

The carry is the sum divided by ten, taken as a whole number, and the digit written is the sum minus ten times the carry. On a sum of thirteen the digit is three and the carry is one. On a sum of nine the digit is nine and the carry is zero. On a sum of nineteen the digit is nine and the carry is one, which is the largest a column can produce.

Writing the carry as the sum minus ten is the common slip. It agrees with division only while the sum is below twenty, which every legal column is, so the two forms look interchangeable on the row's own numbers and part company nowhere. The difference that matters is the reason: the carry is how many tens the sum holds, and division says that directly.

## The carry at the end

The last column has no next column to hand the carry to, so the loop has to be written to allow one more step after both chains are spent. That step writes the final carry as a node of its own, which is the only way the answer ever grows past the longer input.

On ninety nine plus one the three columns are two digits and one, and the answer is three nodes: zero, zero, one. The route reads three digits, which is why the row measures three moves, and writes three nodes, which is six writes.

## What to take away

- The carry is the route's whole state, and it is always zero or one.
- The carry is the sum divided by ten, and the digit written is what remains.
- The loop condition must include the carry, or the answer loses its leading digit.
- The route reads each chain once and writes each answer node once.
