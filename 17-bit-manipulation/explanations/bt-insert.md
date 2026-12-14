[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Inserting a value

## The walk

Take five, `101`. From the top bit down, each bit says which branch to take, and the branch is created if it does not exist yet. After the first value the tree has one path; the next value shares the prefix it can and branches off where it differs.

## Why the count sits on the nodes

Every insert adds one to the count at each node it passes through, so a node's count is the number of values that share that prefix. That is what lets a walk add a whole branch at once instead of visiting its values.

## What the counters say

Inserting one, two and three builds thirty-five nodes and costs ninety-three steps, one per bit per value. A walk that then counts values below a limit costs another thirty-one steps, which is why the lesson reports one hundred and twenty-four steps in total.

## Where it goes wrong

- Creating a node that already exists, which splits a shared prefix into two.
- Storing the value at the leaf instead of counting the nodes, which loses the branch totals.
- Starting from the lowest bit, which makes every value share the wrong prefix.

![Diagram: insert, create, count](../diagrams/bt-insert.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Insert five] --> B[Read its top bit]
  B --> C[Create the branch if missing]
  C --> D[Count one more at each level]
```

</details>
