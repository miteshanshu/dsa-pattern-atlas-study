# Why the long ropes wait

Every rope's length is paid for once for every join it takes part in, so a rope joined early is paid for many times and a rope joined last is paid for once. The reading that joins the two shortest first is the reading that gives the largest number of payments to the smallest lengths.

## The swap

Suppose an order of joins has a longer rope joined before a shorter one. Swap the two in the order: the longer rope now takes part in no more joins than the shorter one did, and the shorter takes part in no fewer, so the total cannot rise. Repeating the swap gives an order, no worse than the one we started with, in which the two shortest ropes are joined first.

That is the whole argument, and it is the same one the prefix-code row proves with weights and depths. Ropes are the case where the identity is easiest to see, because the cost is literally the sum of the joined lengths.

## What it rules out

It rules out joining a long rope early because it looks convenient. In the case 1, 1, 1, 1 and 100, joining the 100 with a 1 first would pay for the 100 in every later join, and the reading instead joins the four 1s among themselves and pays for the 100 once, for a total of 112 rather than far more.

![Diagram: the long rope waits](../diagrams/rop-long-last.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A rope is paid for at every join it joins"] --> B["Early joins are paid for most often"]
 B --> C["So the shortest ropes should join first"]
 C --> D["Swapping a longer rope later never raises the total"]
 D --> E["The long ropes wait until last"]
```

</details>

[Editable diagram](../diagrams/rop-long-last.mmd).

## What the argument does not say

It does not say the order of joins is unique. Equal lengths can be joined in any order at the same cost, which is why the row's tests assert the cost and only sometimes the order.

## Where to read next

- [Why two queues work](rop-two-queues.md)
- [The ledger](../worked-examples/rop-ledger.md)
- [Huffman merging](../../patterns/huffman-merging.md)
