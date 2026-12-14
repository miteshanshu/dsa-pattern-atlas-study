[Linked List](../README.md) | [Repository root](../../README.md)

# The ledger of one entry

## The chain

The chain is the official example's shape: three, two, zero, minus four, with the last node pointing back at the second node. Its size is four, its tail is one node and its loop holds three.

## The first phase

Both references start on the three. Round one: the tortoise moves to the two and the hare moves to the zero. Round two: the tortoise moves to the zero and the hare moves from the zero to the minus four and then round to the two. Round three: the tortoise moves to the minus four and the hare moves from the two to the zero and then to the minus four. Both stand on the minus four, which is inside the loop but one step past its entry.

Three tortoise steps and six hare steps, which is what the demo prints.

![Diagram: The ledger](../diagrams/ent-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Chain three, two, zero, minus four"]
 A --> B["Loop at the second node"]
 B --> C["Three tortoise steps, six hare"]
 C --> D["Second phase takes one step"]
 D --> E["Entry is two, loop is three"]
```

</details>

## The second phase

One reference goes back to the three and the other stays on the minus four. They are not the same node, so both step once: the three's successor is the two and the minus four's successor is the two. They agree on the two, which is the loop's first node, after one step.

The step count is one, which is the tail's length. Standing on the minus four and walking round until it returns counts three, which is the loop's length. Together they are four, one more than the chain's length, because the entry node is counted in both.

## The other positions

At the head the meeting node is already the entry, so the second phase makes no step and the entry is the three. At the third node the second phase takes two steps and the entry is the zero; at the last node it takes three and the entry is the minus four. The demo prints all four, and the pattern in the numbers is the invariant: the second phase's steps always equal the tail's length.

## The two practice problems

The same walk answers 1806 in disguise: the shuffle is a permutation whose cycles decide when the array returns to the identity, and the answer is the first return. On 2127 the cycles are the whole answer: a two cycle can take the chains that feed it, while a longer cycle can only seat its own members.
