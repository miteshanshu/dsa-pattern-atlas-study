[Linked List](../README.md) | [Repository root](../../README.md)

# Four ways to merge, and what each one writes

## The forms

- Dummy tail. A dummy node, `tail` starting on it, one loop for both chains, the survivor linked after the loop, the answer read from `dummy.next`.
- Head chosen by hand. The first node is picked before the loop, `tail` starts there, and the loop and the survivor link are the same. No dummy exists.
- Recursive merge. The smaller head is kept and its `next` becomes the merge of the rest of that chain with the other. The base cases return the chain that is left.
- Array merge. Read both chains into arrays, merge the arrays, build a new chain. This is the reference the other three are checked against, not a form the row teaches.

![Diagram: Four merge forms](../diagrams/mg-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Dummy tail"]
 A --> B["Head chosen by hand"]
 B --> C["Recursive merge"]
 C --> D["Same values"]
 D --> E["Different write counts"]
```

</details>

## What the demo measures

On one, two, four and one, three, four, all three chain forms return one, one, two, three, four, four.

- Dummy tail: five comparisons, six writes, five loop turns.
- Head chosen by hand: five comparisons, five writes, five loop turns.
- Recursive merge: five comparisons, five writes.

The difference is exactly one write, and it is the write that attaches the first node to the dummy. Nothing else changes: the comparisons are the same because the same pairs are compared in the same order, and the loop turns are the same because the same nodes are taken.

## What that one write buys

The dummy removes a branch. Without it the function must decide, before the loop, which chain supplies the head, and that decision is a comparison plus two assignments that exist nowhere else. With it the loop is the only place a node is attached, so there is one code path instead of two, and the empty-input cases fall out of the same loop rather than needing their own returns.

It also removes a class of bug. The hand-written head has to advance the pointer it took from, and forgetting that leaves the loop comparing a node with itself; the dummy version cannot make that mistake because the take and the advance are the same statement pair in the same branch.

## What the dummy costs

One node allocated per call, one extra write, and a return value that is not the node the function started with. That last point is the one that bites: the answer is `dummy.next`, and returning `dummy` puts a placeholder at the front.

## The recursive form

The recursive merge is the shortest to read and the shortest to get wrong. It writes each kept node's `next` once, so it costs the same five writes as the hand-written head, and it uses one stack frame per node taken, which is a real cost on a long chain. The row keeps the iterative dummy form as the taught shape and the recursive form as a comparison, because a merge of two long chains should not depend on the stack.

## The array form

Reading both chains into arrays and merging the arrays is what the reference does. It is honest about values and useless as an answer: it allocates two arrays and a new chain, so it neither relinks nor stays in constant space. It earns its place by being obviously correct, which is what a reference needs.
