[Stack](../README.md) | [Repository root](../../README.md)

# Recursive Stack Reversal

## The row and what it asks

The row before this one moved a stack's values through a queue. This row moves them through nothing at all: reverse a stack using only its own operations, with no second stack, no array and no queue.

A stack can reach its top and nothing else, so the value at the bottom cannot be touched while anything sits above it. Reversing the stack means the bottom value has to become the top one, and the only place to keep the values that are in the way is the recursion itself: each call holds one value in its own frame while the call below it works.

The row has one mapped technique, [Recursion + Insertion at Bottom](../../patterns/recursion-insertion-at-bottom.md), and it had no guide before it, so this row creates the guide and its diagram.

## Why a second stack does not do it

The obvious route is a second stack: pop everything into it and push everything back. That is two reversals, and two reversals give the original order back, so the second stack alone cannot reverse anything.

What the second stack is missing is a place to put a value under the others. The recursive form gets that place for free, because a call frame can hold a value while the stack below it is emptied, and the value can then be pushed onto an empty stack, which is the bottom by definition.

## Two calls that carry the whole idea

`reverse` takes the top value off, reverses whatever is left, and then puts that value at the bottom of the reversed remainder.

`insertAtBottom` takes the top value off, inserts its own value at the bottom of what is left, and then puts the saved top back. When the stack is empty it simply pushes, which is where the value finally lands.

Neither call needs anything but `push`, `pop` and `isEmpty`.

## What the row counts

- One pop for every value `reverse` peels off.
- One pop for every value `insertAtBottom` lifts to make room, and one push to put it back.
- One placement for every value that lands on an empty stack, which is one per value.
- The deepest frame the insertion reaches, which is the height of the stack at the start of the call.

## The lesson sequence

Push `1`, push `2`, push `3`, so the top is `3`, and then reverse.

- `reverse` peels `3`, then `2`, then `1`, and the last call returns on an empty stack.
- The insertions then run deepest first: `1` lands on the empty stack, `2` is placed under `1`, and `3` is placed under both.
- The top is now `1`, and reading from the top gives `1`, `2`, `3`.
- The counts are three pushes, six pops, three placements and a depth of three.

## What the answer has to keep true

- The recursion agrees with a plain stack whose contents are read backwards, on fifty random sequences.
- Reversing twice gives the original order back, on every size.
- `insertAtBottom` puts a value under everything else without disturbing the rest.
- An empty stack reverses to nothing and refuses `pop` and `peek` rather than returning a guess.
- The depth never exceeds the number of values, so a stack of a hundred values needs a hundred frames and no more.

## Where this goes next

The next row keeps a history instead of a stack of values, and asks what a back button has to remember. The practice problems here remove a letter with a digit and cut a part off the top of a string, both of which are the same top-only access this row works around.

![Diagram: reversing a stack with the call stack](../diagrams/23-recursive-stack-reversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the top off"]
 A --> B["Reverse the rest first"]
 B --> C["Put the top at the bottom"]
 C --> D["The stack is reversed"]
```

</details>
