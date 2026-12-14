[Stack](../README.md) | [Repository root](../../README.md)

# 1441 Build an Array With Stack Operations

## What the problem asks

A target array and a stream of the numbers one to n. A push reads the next number from the stream onto the stack and a pop removes the top. The stack must end holding exactly the target from the bottom to the top, and the answer is any list of operations that does it. The official statement is at https://leetcode.com/problems/build-an-array-with-stack-operations/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The stream is the numbers from one upwards, so the stack is built in increasing order and the target is increasing too.

</details>

<details>
<summary>Hint two</summary>

A number the target does not contain has to be read, because the stream cannot be skipped, and then removed, because it must not stay on the stack.

</details>

<details>
<summary>Hint three</summary>

So every skipped number is a push followed by a pop, and every number in the target is a push on its own.

</details>

## The solution

Walk the target with a counter that says which number the stream is on. For each wanted value, push and pop every number between the counter and the wanted value, then push the wanted value. The counter then moves past it.

The answer is a list of operations, and its length follows from the target: one push per target value plus two operations per skipped number. Nothing is simulated, because the rule makes the simulation unnecessary: the operations are determined by the gaps.

The solution also replays the operations against the array stack from this chapter, which is how the tests check that the answer builds the target rather than merely looking plausible. The replay is a real stack, so the check exercises both this problem and the row's own code.

![Diagram: Push and pop every skipped number](../diagrams/st-solution-1441.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Stream counts from one"]
 A --> B["Skipped numbers push then pop"]
 B --> C["Kept numbers push once"]
 C --> D["Stop at the last target"]
```

</details>

## Complexity

One walk over the target, with one operation per target value and two per skipped number, so the time is the number of operations produced and the space is the answer itself. The largest number the stream reaches is the last value of the target, not n, because the rules stop as soon as the stack equals the target.

## Where it goes wrong

- Reading up to n instead of up to the last target value, which produces operations the problem does not want.
- Popping a number the target contains, which leaves the stack short of the target.
- Pushing a skipped number and forgetting to pop it, which leaves extra values on the stack.
- Building the answer by simulating the stack and comparing to the target on every step, which is more work than the walk and no more correct.
- Forgetting that the stream cannot be skipped, which makes the popped numbers look unnecessary.
