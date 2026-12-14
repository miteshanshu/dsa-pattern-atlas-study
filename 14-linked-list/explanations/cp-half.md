[Linked List](../README.md) | [Repository root](../../README.md)

# Why reversing the second half is enough

## The argument

A chain is a palindrome when the value at position i equals the value at position n minus one minus i, for every i. That pairing walks inwards from both ends at once.

A chain only walks forwards, so the route builds the second end instead of walking it. It finds the middle, reverses everything from the middle to the last node, and now the node that was last is reachable by following next from the middle. One pointer walks forwards from the head, the other walks forwards from the old last node, and each step compares the pair that the definition asks about.

Nothing else is needed. The route never counts the length, never copies a value, and never needs an index.

![Diagram: Two halves that face each other](../diagrams/cp-half.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Slow and fast find the middle"]
 A --> B["Reverse from the middle on"]
 B --> C["The two halves now mirror"]
 C --> D["Walk one from each end"]
 D --> E["The middle meets itself"]
```

</details>

## Where the middle lands

The slow pointer takes one step for every two of the fast pointer, so when the fast pointer cannot move again the slow one is at the middle.

- Odd length, seven nodes: the fast pointer makes three double steps, the slow pointer lands on the fourth node, which is the middle, and the reversal covers four nodes.
- Even length, six nodes: the fast pointer makes three double steps again, the slow pointer lands on the fourth node, which is the second of the two middle nodes, and the reversal covers three nodes.

That is why the second half includes the middle node on an odd length. The pairing then compares the middle with itself, which cannot fail, and it is the reason the route spends four comparisons on the seven node chain where the array route spends three. The extra comparison is the price of not special casing the odd middle.

## The precondition

The fast pointer must be tested before it is advanced, and its next reference before that one is followed: `fast != null && fast.next != null`. Without the second test, an even length reads one node past the end.

The route also needs the chain to be writable, because reversing the tail rewrites one next reference per node of the second half. A chain that must be handed back unchanged has to be restored, and the restore is the same reversal again.

## What the argument does not promise

It does not promise that the route is cheap. The middle walk, the reversal, the comparisons and the restore are four passes' worth of work over the same half, and on the seven node chain they add up to twenty-two moves against seven for copying the values out.

It promises only that the answer is the definition's answer, and that nothing outside the chain is needed to get it. The [storage page](cp-space.md) prices that trade and the [forms page](../comparisons/cp-forms.md) measures it.
