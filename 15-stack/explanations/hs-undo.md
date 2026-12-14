[Stack](../README.md) | [Repository root](../../README.md)

# Undo and Redo on the Same Shape

## The shape

`UndoHistory` is the browser history with different names: a stack of the states that were left behind, a stack of the states that were undone, and the current state.

An applied change pushes the current state onto the undo stack, makes the new state current, and clears the redo stack. An undo pushes the current state onto the redo stack and pops the undo stack into current. A redo does the same in the other direction.

## What is different from a browser

Two things, and both are small. An undo or a redo asks for one step and not for `k` steps, so there is no loop. And an empty undo stack is not an error either, but it also does not move: the current state is returned unchanged and the call is a no-op.

The redo stack is cleared by a new change for the same reason the forward stack is cleared by a visit. A state that was undone and then replaced by a new change is a branch the user has left, and redoing into it would apply a change that never happened.

## The counts

- One push per applied change, and one clear of the redo stack with it.
- One transfer per undo, which is one pop and one push, and the same for a redo.
- The number of states reachable, which is the undo stack, the current state and the redo stack together.

## Why the same shape serves both

Both problems are about a single current value that a user moves along a line of earlier values, one step at a time, and both allow the line to be cut at the point where a new value is written. A stack holds the earlier values in exactly the order the steps need, newest on top, and a second stack holds the values that were stepped past so a step can be taken back.

The shape generalises: any feature with a current state, a step back and a step forward is these two stacks. An editor's cursor history, a wizard's pages and a drawing tool's shape list are all the same two stacks with different records inside them.

## Where it goes wrong

- Clearing the redo stack only when a redo is requested, which leaves an abandoned branch alive in the meantime.
- Making an undo on an empty stack throw, when the natural answer is the state that is already current.
- Applying a change without pushing the old state, which loses the only copy of what an undo would return.
- Counting an undo that did nothing as a step, which inflates the counts the demo prints.


![Diagram: undo and redo as two stacks](../diagrams/hs-undo.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Undo keeps the older states"]
 A --> B["Redo keeps the undone states"]
 B --> C["A new change clears redo"]
 C --> D["Each side keeps its order"]
```

</details>
