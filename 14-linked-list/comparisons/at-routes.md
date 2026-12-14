[Linked List](../README.md) | [Repository root](../../README.md)

# Three Routes and Their Costs

## The three routes

The row measures three ways to add two chains of digits. The carry loop walks both chains once with a carry in hand and writes a node per digit. The array route copies both chains into arrays, adds the arrays, then builds a new chain from the answer. The recursion hands the carry into the next call and hangs each node on the way back out.

All three answer the same sum. What separates them is what they do besides adding: the loop writes nodes, the array route writes an array as well, and the recursion writes nodes and uses the call stack to hold the pending work.

![Diagram: The same sum, three routes](../diagrams/at-routes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three routes"]
 A --> B["One pass with carry"]
 B --> C["Copy into arrays"]
 C --> D["Recurse on the tails"]
 D --> E["Same answer, costs differ"]
```

</details>

## What each route costs on three hundred and forty two plus four hundred and sixty five

- The carry loop: six moves, six writes, one pass.
- The array route: six moves, ten writes, four passes.
- The recursion: six moves, six writes, one pass, and three frames of stack.

The moves are the same in all three, because all three read the six digits. The writes are where they part: the array route writes four array cells before it writes any node, so it pays four writes the loop never spends. The recursion matches the loop on writes and reads, and spends stack instead.

## Why the loop is the one to write

The loop needs no array and no stack, so its extra memory is a handful of references whatever the length of the chains. The array route's extra memory grows with the longer chain, and the recursion's grows with the answer, which is the same order but is memory the machine holds for the whole descent.

The loop is also the one that reads best against the problem's own description: one column at a time, a carry in hand. The recursion is the elegant form when the chains are read in the other order, most significant digit first, because then the carry has to come back from the deeper call before the current digit can be written. In the order this row uses, the carry travels with the call and the recursion gains nothing.

## When the array route is the right one

The array route is worth writing when the digits are not in a chain at all, or when the answer is wanted as an array rather than a chain. The problem that asks for the sum as an array, rather than as a chain, is that case exactly, and then the array is not a detour, it is the answer.

It is also the route to reach for when the two numbers have to be added more than once, since the arrays can be reused where the chains would have to be walked again.

## The numbers in one place

- The carry loop: six moves, six writes, one pass, a few references of extra memory.
- The array route: six moves, ten writes, four passes, two input arrays and an answer array.
- The recursion: six moves, six writes, one pass, one frame per digit.

Those numbers are measured by the lesson's own counters, not estimated. The [worked example](../worked-examples/at-ledger.md) shows the loop's six writes one at a time.
