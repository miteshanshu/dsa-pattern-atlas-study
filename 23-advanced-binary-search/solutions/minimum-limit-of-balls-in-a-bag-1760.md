# 1760. Minimum Limit of Balls in a Bag

![Diagram: the smallest bag limit whose cuts fit](../diagrams/amp-solution-1760.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A penalty limit"] --> B["Each bag costs v minus one over the limit"]
 B --> C["Sum the cuts"]
 C --> D["Cuts within the operations allowed"]
 D --> E["Smallest limit that fits"]
```

</details>

## The statement

An array of bags, each holding a number of balls, and a number of operations allowed. One operation splits any bag into two new bags with a positive number of balls each. The penalty is the largest bag left at the end. Return the smallest penalty reachable within the operations allowed. A bag of nine with two operations can be cut into three, three and three, so the penalty is three.

## Hints

Start from the answer rather than from the cuts: if the penalty is fixed at some limit, what does that limit cost? A bag of five cut down to pieces of at most two needs two cuts, because it becomes three pieces and every extra piece costs one cut. So the cost of a limit is a sum over the bags, and the sum only falls as the limit rises. Then the smallest limit whose cost fits inside the operations allowed is a search over capacities.

## The solution

For a limit, the cuts a bag of `v` balls needs is `(v - 1) / limit`, which is the number of pieces minus one, since cutting a bag into `p` pieces takes `p - 1` cuts and a bag needs at least `ceil(v / limit)` pieces. Bags that already fit need no cuts, and the integer division gives zero for them without a special case. Summing that over the bags gives the cost of the limit.

The cost is monotone: a larger limit needs no more pieces from any bag, so it needs no more cuts. The search therefore runs over the range from one, the smallest legal penalty, to the largest bag, which needs no cuts at all, and keeps the smallest limit whose total cost is at most the operations allowed. The demo answers three for a bag of nine with two operations, and two for the bags two, four, eight, two with four operations.

## What it costs

The cost of one limit is a pass over the bags, so the search costs the number of bags times the logarithm of the largest bag. The sum of the cuts is held in a long, because a bag of a thousand million split to pieces of one costs nearly a thousand million cuts, and the total over the bags exceeds a 32-bit integer.

## Why the cost is exact

The cuts are independent between bags, so the cheapest way to reach a limit is to cut each bag as little as it needs. There is no arrangement to search: the count of pieces a bag must become is fixed by the limit, and the cuts that produce them are always achievable by cutting off pieces of the limit until the remainder fits. That is why this test is a sum rather than a packing, and why the row's own greedy walk does not appear here.

## Where to read next

- [The practice route](../problem-sets/amp-practice.md)
- [2560. House Robber IV](house-robber-iv-2560.md)
- [Binary search over a capacity with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
