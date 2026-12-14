[Linked List](../README.md) | [Repository root](../../README.md)

# Three routes and their costs

All three routes answer the same chain, and the row measures each of them on the chain one through eight with k of three. The numbers below are the demo's, and the tests assert them.

![Diagram: Same order, different costs](../diagrams/kg-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three routes"]
 A --> B["Rewire in place"]
 B --> C["Stack per group"]
 C --> D["Recurse on the rest"]
 D --> E["Same order, costs differ"]
```

</details>

## Rewire in place

The route counts each group from the node before it, rewires the group with a borrowed sentinel, and joins the near end with one write.

- Fifteen moves, eight writes, two groups on the lesson chain.
- Nine moves are counting and six are rewiring.
- Constant space: five references whatever k is.
- The only route that changes nothing outside the groups it reverses, and the only one that keeps the chain's own nodes in place.

## Stack per group

The route pushes each group's nodes onto an array of k references while it counts them, then pops them back onto the chain in reverse order.

- Eight moves, seven writes, two groups on the lesson chain.
- Each node is touched once: pushed while counting, popped while writing.
- Space is k references, so a large k is a large array.
- The chain is rebuilt from the front, so the route needs a dummy node and a tail reference rather than a node before each group.

The stack route is the cheapest of the three in moves, and that is the honest finding of this row: the in place route walks every full group twice, once to measure it and once to rewire it, so it cannot beat a route that measures and rewires in one pass. What the in place route buys is the array.

## Recurse on the rest

The route counts the first k nodes, rewires them if they exist, and then calls itself on what follows, joining its own last node to what the call answers.

- Fourteen moves, eight writes, two groups on the lesson chain.
- One move cheaper than the loop, because the failing count stops when the reference becomes nothing instead of stepping onto it.
- Space is one frame per group, which in Java is a real cost rather than a theoretical one.
- The base case is the short tail, returned unchanged, and that is where the row's boundary rule lives in this form.

## Which one to write

- Write the in place route when the chain is long, k is large, or the question asks for constant space.
- Write the stack route when k is small and the chain may be rebuilt, because it is the fewest moves.
- Write the recursion when the code should read as the rule, and say in the answer that the frames cost memory.

None of the three is wrong. The difference is which resource the answer is spending, and the row's numbers say that the in place route spends moves to save an array.

## The same chain at other group sizes

- k of two: seventeen moves and twelve writes, four groups. Detection is nine moves because the failing check is one step, and the rewiring is eight moves for four groups of two.
- k of eight: seventeen moves and nine writes, one group. The whole chain is one group, and the answer is the chain reversed.
- k of one: no moves and no writes, because the route returns before it counts anything.
