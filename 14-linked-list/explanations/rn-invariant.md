[Linked List](../README.md) | [Repository root](../../README.md)

# Why the gap holds the answer

## The invariant

The claim is one sentence: while the two pointers move together, the lead is always exactly n plus one nodes ahead of the trail.

That is true at the moment the gap is set, because the lead is moved n plus one steps from the dummy while the trail stays on it. It stays true at every step of the loop, because each step moves both pointers exactly once. A gap that starts at n plus one and is never changed is still n plus one when the loop ends.

## What the invariant buys

When the lead leaves the chain, count from the other end. The trail is n plus one nodes from the end of the chain, so the node after the trail is n nodes from the end. That node is the one to drop, and the trail is the node whose reference must change.

The count never mentions the length. That is the point: the invariant replaces the length, which is why the route works in a single pass.

![Diagram: Counting first, then walking](../diagrams/rn-twopass.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the length"]
 A --> B["Position is length minus n"]
 B --> C["Walk to the node before"]
 C --> D["Unlink one reference"]
```

</details>

## Why the two-pass route also works

The two-pass route computes the same node from the other side. It knows the length, so position length minus n from the front is the node to drop, and it walks to the node before that position.

Both routes end on the same node, which is why the tests assert that all three forms agree on two hundred random chains. The difference is only what each one has to know before it starts.

## Why the dummy is part of the proof

Without the dummy, the trail has nowhere to stand when the node to drop is the head. The branch for that case would have to return a different head, and the proof above would have to be stated twice.

The dummy makes the head an ordinary node with an ordinary predecessor. The invariant then covers every n from one to the length without a case split, and the answer is always the dummy's next reference.

## The failure the invariant catches

If the lead is advanced n steps instead of n plus one, the invariant reads n and the trail ends on the node to drop. The write then removes the node after it, which is off by one and silent: the chain is still valid, the length is still right, and only a test that checks every position catches it.

That is why the row's tests assert the full answer rather than the length, and why they cover n equal to the length and n equal to one.
