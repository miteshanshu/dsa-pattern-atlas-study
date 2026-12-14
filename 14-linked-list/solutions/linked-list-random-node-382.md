[Linked List](../README.md) | [Repository root](../../README.md)

# 382 Linked List Random Node

## What the problem asks

A chain, and a request for a value chosen from it with every node equally likely. The class is built from the head, and each call answers one value. The official example draws five times from the chain one, two, three and shows that every value may come back. The official statement is at https://leetcode.com/problems/linked-list-random-node/ and the class and method names Solution and getRandom are the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A chain has no length until it is walked, so the answer cannot be a random index. The decision has to be made while walking.

</details>

<details>
<summary>Hint two</summary>

Keep a candidate answer and a count of nodes seen. At the i th node, replace the candidate with probability one over i.

</details>

<details>
<summary>Hint three</summary>

That rule leaves every node with the same chance, and it needs no second walk and no copy of the values.

</details>

## The solution

The walk keeps a candidate and a count. At each node the count grows, and the node replaces the candidate when a draw from zero up to the count minus one comes out zero, which happens with probability one over the count.

After the walk every node has been the candidate with the same probability, which is the reservoir sampling argument: the i th node is kept when it is chosen at its own step and never replaced afterwards, and the product of those chances is one over the length. The route uses one walk, two integers and one draw per node.

![Diagram: Replace with one in i](../diagrams/pt-solution-382.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk the chain once"]
 A --> B["Count nodes seen"]
 B --> C["Replace with one in i"]
 C --> D["Every node equally likely"]
```

</details>

## Complexity

Each call walks the whole chain, so time is the node count per call. The extra space is constant: a candidate, a count and the random source. Copying the values into an array first would make each call constant time and cost the array.

## Where it goes wrong

- Picking a random index from a length that was guessed, which is not uniform when the guess is wrong.
- Replacing the candidate with probability one over the count after incrementing, which shifts every chance by one.
- Copying the values and forgetting that the constructor runs once and the calls run many times.
- Using the same draw for the candidate and the count, which correlates the two.
