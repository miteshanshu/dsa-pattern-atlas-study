[Linked List](../README.md) | [Repository root](../../README.md)

# Two dummies, two tails

## The problem with one chain

Partitioning in place needs the walk to know where the small part ends. That boundary moves every time a small node is found, and finding it again after a detour is a walk of its own.

Two chains remove the problem: the boundary is the small part's tail, held in a reference, so appending is one write and no search. The walk never returns to a node it has passed.

## The route

Two dummy nodes start the two parts, and two tail references start on them. The walk reads each node once. A node below x is attached to the small tail and becomes the small tail; any other node is attached to the big tail and becomes the big tail. At the end the small tail is joined to the big part's first node and the big tail is set to nothing.

That is one pass and eight link writes on the six node lesson chain: six attachments, one join and one close. The two dummies are the only nodes created, and they are thrown away.

![Diagram: Two chains built in one walk](../diagrams/pt-route.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A dummy for each part"]
 A --> B["Attach to its own tail"]
 B --> C["Never look back"]
 C --> D["Join small to big"]
 D --> E["One pass, no memory"]
```

</details>

## Why the dummies matter

Without them the first node of each part would be a special case: there is no tail to attach to yet, so the code needs a branch for an empty part, and that branch has to be right for an empty chain as well.

With them, the tail always exists and the attachment is the same line for the first node and the hundredth. The answer is the small dummy's next, which is nothing when no node was small, so the empty part needs no code either.

## What the tests pin down

- The answer is partitioned and its order matches an order read from the original without touching a link, on the lesson chain and on two hundred random chains.
- One pass, eight link writes and nothing remembered, asserted as numbers, so a route that walks twice fails.
- A node equal to x goes to the second part.
- An empty chain, an all small chain and an all big chain are all answered.
- The node count is unchanged, so no node was dropped or copied.

## When to choose it

Choose it whenever a chain has to be split into two groups that each keep their order, which is a stable partition. It is one pass, no memory, and two extra writes for the join, and it is the route to write first because there is nothing to get wrong beyond the two tails.
