[Stack](../README.md) | [Repository root](../../README.md)

# The rule that keeps the stack decreasing

## The invariant

At every moment, the stack holds the positions whose answer is not known yet, and their values decrease from the bottom to the top. The top is therefore the smallest value still waiting, which is the value a new arrival is most likely to be greater than.

The invariant is worth stating because it explains both the push and the pop. A position is pushed after every waiter it answers has been popped, so the value below it is at least as large as it is. A position is popped only by a value greater than it, which is exactly its answer.

## The loop

For each position from left to right:

- While the stack is not empty and the value at the top is smaller than the arriving value, pop the top and record the arriving position as its answer.
- Push the arriving position.

Nothing else happens. There is no search and no second look, because the pops happen in the only order that can be correct: the smallest waiter first.

## Why the top is the right comparison

Suppose the stack holds two waiters, with values five below and three above, and a value four arrives. Four is greater than three, so three is answered and popped. Four is not greater than five, so five keeps waiting, and four is pushed above it.

If the stack had kept three below five instead, four would have compared against five, found nothing, and left three unanswered even though four is greater than it. The decreasing order is what prevents that mistake, and the order is maintained by the pops themselves.

## Why the total work is linear

Each position is pushed once and popped at most once, so the number of pops over the whole pass is at most the length. The inner loop looks expensive at a rising array, where every arrival pops the single waiter, but the total is still one pop per position.

That is the argument an interviewer wants: not that the inner loop never runs, but that its runs are paid for by pushes that happen once.

## What the pass cannot do

The pass answers the next greater value to the right. It does not answer the previous greater value, which needs a pass from the other side, and it does not answer the second greater value, which needs a second stack. The next rows of the chapter are those variations.

![Diagram: The top is the smallest waiter](../diagrams/ng-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The top is the smallest waiter"]
 A --> B["A greater value answers it"]
 B --> C["Then the next waiter below"]
 C --> D["A smaller value just waits"]
```

</details>

