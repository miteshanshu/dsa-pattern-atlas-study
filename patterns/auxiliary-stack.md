[Patterns](../README.md) | [Repository root](../README.md)

# Auxiliary Stack

## Central idea and why it works

A stack answers questions about its top in one step and knows nothing about the rest of its contents. When a second question has to be answered just as quickly, the usual answer is a second stack that holds exactly the summary needed at every height.

The min stack is the standard case: a stack of values beside a stack of the smallest value at or below that height. Both stacks grow on a push and shrink on a pop, so they stay the same height, and the summary is a peek away.

The rules:

- Push the value on the value stack, and push the smaller of the value and the current summary on the summary stack.
- Pop one entry from each stack, so the heights never drift.
- Answer the summary question from the top of the summary stack.
- Push an equal value on the summary stack too, or the summary will be lost when that value is popped.

## Complexity and when to choose it

Every operation is a constant number of pushes, pops and peeks, so the time is constant and the space is two entries per value. The summary is only valid while the two stacks agree, which is why every operation touches both.

Choose it when a second question about the whole structure has to be answered in constant time, when the summary can be updated from the incoming value alone, and when the extra space is affordable. Choose a heap when the question is about the smallest or largest value with removals anywhere, and choose a scan when the question is asked once.

## Template implementation

The row's engine: a value stack and a summary stack that grow and shrink together.

```java
    public void push(int value) {
        values.push(value);
        pushes++;
        if (minimums.isEmpty() || value <= minimums.peek()) {
            minimums.push(value);
        }
    }
```

## Where it goes wrong

- Pushing the minimum only when it changes, which makes the two stacks different heights.
- Comparing with the top of the value stack instead of the top of the summary stack.
- Using a strict comparison, which loses a repeated minimum after one pop.
- Forgetting that a pop has to remove from both stacks.
- Answering the summary from the value stack after a pop, when the summary stack is the only place that still knows it.

![Diagram: the pattern in four steps](diagrams/auxiliary-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push a value"]
 A --> B["Push the new minimum too"]
 B --> C["The minimum is on top"]
 C --> D["Pop both together"]
```

</details>

