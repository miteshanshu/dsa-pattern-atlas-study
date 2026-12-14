# 2560. House Robber IV

![Diagram: the smallest capability that still reaches k houses](../diagrams/amp-solution-2560.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A capability"] --> B["Take the first house within it"]
 B --> C["Skip the next house"]
 C --> D["Count the houses reached"]
 D --> E["Smallest capability that reaches k"]
```

</details>

## The statement

A row of houses, each holding some money, and a number of houses the robber will take. He refuses to take two adjacent houses, and his capability is the largest amount he takes from any one house. Return the smallest capability that still lets him take at least the required number of houses. The statement guarantees that taking that many houses is always possible.

## Hints

The capability is a ceiling on one house, so fix a capability and ask how many houses the robber can still take under it. That count only rises as the capability rises, so the smallest capability that reaches the required number is a search over capacities. The count itself is a single pass, and the neighbour rule decides what the pass does after it takes a house.

## The solution

On a fixed capability, walk the houses from the left. Take the first house whose money is within the capability and then skip its neighbour, and continue. The count of houses taken is the most any allocation can take under that capability: at each step the house taken is the earliest eligible one, and taking it can never cost a later house, because the only house it forbids is its immediate neighbour, which comes before every house the pass could take next.

The search then runs from the cheapest house, where only that house is within the capability, to the richest, where every house is. It keeps the smallest capability whose count reaches the required number. The demo answers five for the houses two, three, five, nine with two houses to take, and two for two, seven, nine, three, one with two.

## What it costs

The count is a pass over the houses, so the search costs the number of houses times the logarithm of the range of amounts. The pass needs no extra memory, and the skip is done by advancing the index one extra step rather than by an array of decisions.

## Why the greedy skip is exact

Two adjacent houses cannot both be taken, so every allocation is a set of houses with no two next to each other. If the earliest eligible house is left out, the allocation can take the next eligible house instead, and that substitution forbids only the house after it, which the original allocation could also not take alongside the first. So there is always an allocation of the same size that includes the earliest eligible house, which is what the pass takes, and the count it returns is the maximum.

## Where to read next

- [1760. Minimum Limit of Balls in a Bag](minimum-limit-of-balls-in-a-bag-1760.md)
- [The practice route](../problem-sets/amp-practice.md)
- [Binary search over a capacity with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
