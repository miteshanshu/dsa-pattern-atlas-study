[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the stack implementation row

## What the row already holds

The row's own problem is the implementation itself: an array stack and a chain stack, with their costs counted. So no practice slot is spent on building a stack. The two picks below use a stack as a tool, which is what every later row of the chapter does, and this page says plainly that neither one implements a stack.

## Pick one: 1441 Build an Array With Stack Operations, Medium

A target array, a stream of the numbers one to n, and two operations, push and pop. The stack has to end holding exactly the target, from the bottom to the top, and the answer is the list of operations that gets it there.

The official example is the target one and three with n of three: push one, push two, pop, push three. The stream counts up, so two is read and thrown away, and three is read and kept.

The lesson is that a stack's operations can be planned from the outside. Every number the target skips is pushed and then popped, which leaves the stack exactly as it was, and every number the target keeps is pushed once. The answer is therefore a walk over the target rather than a simulation of the stack.

The official statement is at https://leetcode.com/problems/build-an-array-with-stack-operations/ and the method name buildArray follows the official template.

## Pick two: 71 Simplify Path, Medium

An absolute Unix path with repeated slashes, single periods and double periods, and the answer is the canonical path: one slash between segments, no trailing slash unless it is the root, and no periods that mean the current or the parent directory.

The official examples are a trailing slash removed, a doubled slash collapsed, a parent directory resolved, a parent at the root that does nothing, and a path whose dots that are longer than two are ordinary names.

The lesson is a stack of segments. A real name is pushed, a single period is dropped, and a double period pops the last name if there is one, which is exactly the stack's last in first out rule applied to directories. Joining what is left gives the answer.

The official statement is at https://leetcode.com/problems/simplify-path/ and the method name simplifyPath follows the official template.

![Diagram: Two problems that use a stack](../diagrams/st-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1441 replays push and pop"]
 A --> B["71 keeps the path segments"]
 B --> C["Both use a stack as the tool"]
```

</details>

## How the two fit the row

Neither builds a stack, and both need one. 1441 needs the operations to be replayed against a stack to check the answer, which the solution does with the array stack from this row. 71 needs the most recent segment, which is the top of a stack.

That is the chapter's pattern in miniature: the stack is not the subject of the question, it is the structure the question assumes.

## What to do

1. Write 1441 by walking the target and pushing and popping for every skipped number, then replay the operations on the array stack and check the result equals the target.
2. Write 71 by splitting on slashes and keeping a stack of names, then check all five official examples by hand before running anything.
3. Change 1441 to simulate the stack and stop when it equals the target, and compare how much work each version does.
4. Change 71 to build the answer with a list and remove the last element, and say what that costs compared with a stack.
