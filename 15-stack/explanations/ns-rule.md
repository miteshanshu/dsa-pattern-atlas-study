[Stack](../README.md) | [Repository root](../../README.md)

# The rule that keeps the stack increasing

## The invariant

At every moment the stack holds the positions whose answer is not known yet, and their values increase from the bottom to the top. The top is therefore the largest waiter, which is the one a smaller arrival is most likely to answer.

The invariant explains both halves of the loop. A position is pushed after every waiter smaller than it has been popped, so the value below it is at most as large as it is. A position is popped only by a value smaller than it, which is exactly its answer.

## The loop

For each position from left to right:

- While the stack is not empty and the value at the top is greater than the arriving value, pop the top and record the arriving position as its answer.
- Push the arriving position.

The comparison is greater than, not greater than or equal, because an equal value is not a smaller one. That single character decides whether a run of equal values answers itself.

## Why the top is the right comparison

Suppose the stack holds three below and five above, and a value four arrives. Four is smaller than five, so five is answered and popped. Four is not smaller than three, so three keeps waiting, and four is pushed above it.

If the stack had kept five below three, four would have compared against three, found nothing, and left five unanswered even though four is smaller than it. The increasing order is what prevents that, and the pops maintain the order.

## Why the total work is linear

Each position is pushed once and popped at most once, so the pops over the whole pass are bounded by the length. A falling array pops every position at the next one and still totals one pop per position.

## What the pass cannot do

It answers the next smaller value to the right. The previous smaller value needs a pass from the other end, and a value that needs the nearest smaller on both sides needs two passes or a stack that carries the boundary as it goes. The next rows of the chapter are those variations.

![Diagram: The top is the largest waiter](../diagrams/ns-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The top is the largest waiter"]
 A --> B["A smaller value answers it"]
 B --> C["Then the next waiter below"]
 C --> D["A larger value just waits"]
```

</details>

