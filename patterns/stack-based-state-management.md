[Patterns](../README.md) | [Repository root](../README.md)

# Stack-Based State Management

## Central idea and why it works

A feature with a current state, a step back and a step forward is two stacks and a current value. One stack holds the states behind the current one, newest on top, and one holds the states ahead of it, also newest on top, so a step is a transfer of one state from current to the opposite stack and one state from that stack back to current.

The rule that makes the two stacks describe one path is the clear. A new state is written after the current one, which means the states that were ahead are no longer ahead of anything, so the forward stack is emptied on every new write. Without the clear, a forward step could reach a state the user has already left, which is a branch that never happened.

The rules:

- Keep the current state apart from both stacks, so the stacks hold only the states on either side of it.
- Push the current state before replacing it, and clear the forward stack in the same operation.
- Take one step at a time, and stop on an empty source stack rather than failing.
- Read the answer from the state after the operation, not from a count of operations.

## Complexity and when to choose it

Every operation is a constant number of pushes, pops and clears, so a single step is constant time and a step of `k` is `k` transfers. The space is one entry per state on the path, split between the two stacks and the current state, so it is linear and nothing is stored twice.

Choose it when the question allows steps in both directions and the path is all that matters, because a stack cannot be indexed into by mistake and the clear is one operation rather than a truncation of a list. Choose a list with a position when index arithmetic reads more clearly and extra space is free, which is the form the tests in this repository use as an oracle. When the direction is one way only, a pointer with a map keeps less and does less work, which is the ordered-stream form.

## Template implementation

The row's engine: one step back, which transfers the current page and stops at the start of the history.

```java
    public String back(int steps) {
        while (steps > 0 && !behind.isEmpty()) {
            ahead.push(current);
            current = behind.pop();
            steps--;
            backs++;
        }
        return current;
    }
```

## Where it goes wrong

- Keeping the states that were ahead after a new write, which lets an abandoned branch come back.
- Pushing the new state before the old one, which loses the state a step should return to.
- Treating an empty source stack as an error instead of the end of the path.
- Counting the current state twice when reporting what is reachable, once on a stack and once as current.
- Reporting the current state only when the steps were enough, which answers the wrong state after a short step.


![Diagram: the pattern in four steps](diagrams/stack-based-state-management.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Hold the current state"]
 A --> B["Push the old one before changing"]
 B --> C["Pop to step back"]
 C --> D["A new change clears the future"]
```

</details>
