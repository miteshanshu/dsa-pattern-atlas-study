# The practice route

![Diagram: the two practice routes](../diagrams/amp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1760 cuts bags to a limit"] --> B["The cut count only falls"]
 B --> C["1898 counts reachable houses"]
 C --> D["The count only rises"]
 D --> E["Both answers are the smallest passing capacity"]
```

</details>

## 1760. Minimum Limit of Balls in a Bag

A list of bags, a number of splits allowed, and a penalty equal to the largest bag left at the end. Split any bag into two positive parts, at most the allowed number of times, and return the smallest penalty reachable. A penalty of the limit costs one split for every bag larger than it, and the cost of a bag of nine cut down to pieces of three is two splits, so the test sums the cuts over the bags and compares the total with the operations allowed. The cost falls as the limit rises, so the smallest limit whose cost fits is a binary search over one to the largest bag. The official examples answer three and two.

## 2560. House Robber IV

A row of houses with money in each, and a number of houses the robber will take. He refuses two adjacent houses, and his capability is the largest single haul. Return the smallest capability that still lets him reach the required number of houses. A capability is enough when a pass that takes the first house within it and then skips the next still reaches the number required, and that count only rises with the capability, so the smallest capability that reaches it is a binary search over the cheapest house to the richest. The official examples answer five and two.

## Why these two

The first problem's test is a sum over independent items, and nothing about order enters: the bags do not interact, so the test is a count of cuts and the search is the whole of the difficulty. The second problem's test carries a state, because the houses do interact through the neighbour rule, so the greedy pass has to skip rather than simply add. Between them the two picks show the two shapes a feasibility test takes in this row's technique, and both are the smallest passing capacity, which is the reading the row teaches.

## Where to read next

- [1760. Minimum Limit of Balls in a Bag](../solutions/minimum-limit-of-balls-in-a-bag-1760.md)
- [2560. House Robber IV](../solutions/house-robber-iv-2560.md)
- [The ledger of cases](../worked-examples/amp-ledger.md)
- [Binary search over a capacity with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
