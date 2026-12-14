[Patterns](../README.md) | [Repository root](../README.md)

# Two-Stack Amortised Method

## Central idea and why it works

When the container you have answers the wrong end, the answer is often a second container of the same kind and a rule about when to move values between them. A queue built from two stacks is the clearest case: the inbox takes every offer, and the outbox serves every poll after the inbox has been turned over into it.

The rules:

- One stack takes arrivals and the other gives departures, and a value is in exactly one of them.
- The giving stack is refilled only when it is empty, because a refill on a partly full stack would put newer values on top of older ones.
- A refill drains the whole taking stack, which reverses it, so the oldest value ends up on top of the giving stack.
- The size is the two stack sizes added, because there is no third place for a value to sit.
- Every value crosses between the stacks at most once, so the number of transfers over a run is bounded by the number of arrivals.
- A single call can be linear and the average call is constant, which is what makes the method amortised rather than cheap.

## Complexity and when to choose it

An offer is one push. A poll is one pop, plus a refill when the giving stack is empty; the refill costs one push and one pop per value in the taking stack, and no value is ever refilled twice. Over a run of `n` offers and polls the total work is linear in `n`, so the average cost per call is constant.

Choose the method when the two ends are given as stacks, such as a pair of existing stack objects, a call stack, or an interface that only exposes push and pop. Choose a block with two indices when the queue is the point and the worst case matters, because a block has no expensive call at all.

## Template implementation

The row's engine: the refill that makes the queue out of two stacks.

```java
    private void fill() {
        if (!outbox.isEmpty()) {
            return;
        }
        if (inbox.isEmpty()) {
            throw new IllegalStateException("the queue is empty");
        }
        while (!inbox.isEmpty()) {
            outbox.push(inbox.pop());
            transfers++;
        }
    }
```

## Where it goes wrong

- Refilling while the giving stack still holds values, which puts newer values on top of older ones.
- Refilling only part of the taking stack, which leaves the oldest value buried.
- Reporting one stack's size as the container's size, which ignores the values in the other.
- Refilling on every call, which moves values more than once and loses the bound.
- Claiming a constant worst case, which the one expensive call contradicts.
- Answering a sentinel from an empty container, which cannot be told apart from a real value.
- Copying the taking stack into a block and re-heading it, which is a different structure wearing the same name.


![Diagram: the pattern in three steps](diagrams/two-stack-amortised-method.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One stack takes, one gives"]
 A --> B["A value moves at most once"]
 B --> C["The average cost is constant"]
```

</details>
