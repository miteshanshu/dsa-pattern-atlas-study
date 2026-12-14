[Patterns](../README.md) | [Repository root](../README.md)

# Recursion

## Central idea and why it works

Recursion solves a case by handing a smaller case of the same shape to itself, and stops when the case is small enough to answer directly. The whole method rests on one agreement: the smaller call is correct, and the current call only has to do the work around it.

The rules:

- Write the base case first, because it is the only place the answer is known without another call.
- Make every call strictly smaller, so the sequence of calls must reach the base case.
- Do the work either before the call or after it, and know which: work before the call runs on the way down, work after it runs on the way back up.
- Trust the smaller answer instead of tracing it, or the reasoning never ends.
- Keep one copy of the answer, not one per call, when the work after the call needs a container.

## Complexity and when to choose it

The number of calls and the work per call give the cost. A call that makes one smaller call is linear; a call that makes two is exponential unless the repeated cases are remembered, which is what a memo does.

Space is the call stack: a chain of `n` calls holds `n` frames, so a recursion as deep as the input needs stack room for the whole input. That is why a loop is often the safer choice for a long sequence and why the depth is worth counting.

Choose recursion when the structure is itself recursive, such as a tree, a nested expression or a problem whose answer for a range comes from a smaller range. Choose a loop when the shape is a single pass and the depth would grow with the input.

## Template implementation

The row's engine: a reversal that takes the front value, reverses the rest, and then puts the front at the back.

```java
    public void reverse(RingLine line) {
        if (line.isEmpty()) {
            return;
        }
        int front = line.dequeue();
        depth++;
        deepest = Math.max(deepest, depth);
        reverse(line);
        line.enqueue(front);
        depth--;
    }
```

## Where it goes wrong

- A missing base case, which runs until the stack overflows.
- A call that is not smaller, which never reaches the base case.
- Doing the work on the wrong side of the call, which reverses the order twice or not at all.
- Counting the depth after the call instead of before it, which reports the wrong maximum.
- Recomputing the same case from both branches without a memo, which turns a linear problem into an exponential one.
- Assuming the call stack is free, when a deep input can overflow it.

![Diagram: the pattern in three steps](diagrams/recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Solve the smaller case"]
 A --> B["Trust the answer"]
 B --> C["Build the whole from it"]
```

</details>
