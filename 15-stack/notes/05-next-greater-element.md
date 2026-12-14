[Stack](../README.md) | [Repository root](../../README.md)

# Next Greater Element

## The row and what it asks

This row gives every position in an array a question of its own: which position to the right holds the first value greater than this one, or nothing if none does. The source maps the row to one technique label, Monotonic Decreasing Stack.

The direct answer is a scan from every position, which reads to the right until it finds a greater value. That is quadratic on an array that falls all the way, because every position reads everything after it and finds nothing. The row's answer is a single pass that keeps the positions still waiting, in an order that makes the next comparison the right one.

The order is the whole idea: the waiting positions hold values that decrease from the bottom of the stack to the top, so the top is the smallest value still waiting. A new value that is greater than the top therefore answers the top, and then the next one below, until it meets a waiter it cannot answer.

## Why the stack stays decreasing

A position is pushed when it arrives and popped when a greater value arrives, so at the moment a position is pushed, every value on the stack is at least as large as it. The stack is decreasing from the bottom to the top by construction, not by a sort, and the property is restored by the same pops that produce answers.

That is what makes one comparison enough per pop. A new value does not have to search the waiters for the ones it answers, because the ones it answers are exactly the ones on top of it, in order.

## What the row counts

- The reads, which are one per position, because the pass looks at each value once.
- The pushes, which are one per position, because every position waits at least until it is answered.
- The pops, which are at most one per position, because a position leaves the stack only by being answered.
- The positions still waiting at the end, which are the ones with no greater value to their right.

Those four numbers are what makes the pass linear, and the row prints them so the claim is visible rather than asserted.

![Diagram: Each value waits for a greater one](../diagrams/05-next-greater-element.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each value waits for a greater one"]
 A --> B["The stack keeps the waiters"]
 B --> C["A greater value answers the top"]
 C --> D["The rest stay waiting"]
```

</details>

## The lesson array

Eight values: three, one, four, one, five, nine, two, six.

- Three waits, one waits on top of it, and four arrives and answers both, so the answers at the first two positions are four's position.
- One waits, five arrives and answers it, then waits.
- Nine answers five and then waits itself, and nothing after it is greater, so nine is never answered.
- Two waits and six answers it, and six waits to the end.

The answers are the positions two, two, four, four, five, none, seven and none, with eight pushes, six pops and two positions left waiting. The direct scan reads ten pairs on the same array, and the gap between ten and eight is the work the stack avoids.

## The three shapes worth knowing

- A falling array answers nothing and pops nothing, so the stack grows to the length of the array. This is the worst case for space and the best case for work.
- A rising array answers every position at the moment the next one arrives, so the stack never holds more than one value. This is the worst case for pops in a single step and still one pop per position over the pass.
- Equal values do not answer each other, because the question asks for a value strictly greater. A run of equal values therefore sits on the stack together.

## What the answer has to keep true

- The lesson array gives the same answers on both routes, with eight pushes, six pops and two left waiting.
- Random arrays agree with a scan that shares no code with either route, on three hundred cases.
- Every answer points at a position to the right, at a strictly greater value, and at the nearest such position.
- The stack route reads each position once and pushes each position once, and pops no more than the length.

## Where this goes next

The next rows turn the same stack around: the next smaller element, then the previous greater and smaller, then the rows that measure spans and areas with it. The rule changes and the structure does not.

