[Linked List](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The calls

The lesson class has one static build call, one static copy to an array, and six calls on a list: size, sum, prepend, append, insert after and remove by value, plus reverse. Each changing call returns the head of the list it produced, because a change at the front produces a different head.

## What it refuses

An insert after a null node is refused and answers nothing, with no save and no write. That is the only refusal in the lesson, because every other call can answer for an empty list: size and sum answer zero, remove and reverse answer an empty list, prepend answers a one node list, and append answers a one node list as well.

## What the counters mean

The counters describe the last call on that object and nothing else. Steps counts the nodes visited, writes counts the next fields assigned, and saves counts the next references read into a local variable before a field was overwritten. A second call resets all three, so a reader who wants two sets of counters uses two objects, which is what the demo does.

A traversal has writes of zero and saves of zero. A prepend has steps of zero and one write. A reverse has steps, saves and writes all equal to the length of the list, which is the clearest single number in the row.

## What it does not touch

The build call copies values into fresh nodes, so the caller's array is never changed, and no call shares a node with a list built by an earlier call. The test class checks that a caller's array comes back unchanged after a full round of calls.

## What the answer does not depend on

The values in a node are never reordered by a walk, and a reverse twice is the original list. The answer of size, sum and remove depends only on the values in the chain, not on how the chain was built.

## What it does not promise

It does not promise a running time beyond the walk it performs: every call that needs a position pays one step per node before it. It does not promise anything about a caller who keeps a reference to a removed node, and it does not promise that the list is a copy of the caller's array in any other sense than its values.

![Diagram: The contract](../diagrams/list-walk-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Inputs checked first"] --> B["Counters of last run"] --> C["Caller array unchanged"] --> D["Null node refused"]
```

</details>
