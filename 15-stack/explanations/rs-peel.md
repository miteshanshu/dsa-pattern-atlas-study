[Stack](../README.md) | [Repository root](../../README.md)

# Peeling the Top Off

## The shape

`reverse` does three things in a fixed order: it removes the top value, it reverses what is left, and it puts the removed value at the bottom of the result. The middle step is the same call, which is what makes the whole thing recursive.

The base case is an empty stack, where there is nothing to remove and nothing to reverse, so the call returns immediately.

## The peel, step by step

With the stack holding `1`, `2`, `3` from bottom to top:

- The first call removes `3` and holds it in its own frame, then calls itself on `1`, `2`.
- The second call removes `2` and holds it, then calls itself on `1`.
- The third call removes `1` and holds it, then calls itself on the empty stack.
- The fourth call finds nothing and returns.

Three frames are now waiting, each holding one value, and the stack itself is empty. That is the whole point: the values that a second stack would have held are held by the call stack instead, which costs nothing but the depth.

## The unwinding

Each frame resumes where it left off, which is at the insertion step. The innermost frame inserts `1` into the empty stack, the next inserts `2` at the bottom of that, and the outermost inserts `3` at the bottom of both.

Because the insertions run from the value that was peeled last to the value that was peeled first, and each one lands underneath the ones already placed, the final order is the reverse of the original.

## The cost

There is one pop per value while peeling and, on the way back, one insertion per value, and each insertion costs a pop for every value above the bottom. The total number of pops is therefore the sum of the heights, which is quadratic in the number of values, and the depth is the height of the stack.

The form is worth choosing when no extra structure is allowed, or when the same insertion at the bottom is needed for another reason. A list or a second structure with random access reverses the same values in linear time.

## Where it goes wrong

- Inserting before reversing the rest, which places every value in the wrong order.
- Treating an empty stack as an error in `reverse`, when it is the base case.
- Forgetting to push the saved top back in `insertAtBottom`, which loses every value that was lifted.
- Returning the popped value from `insertAtBottom` and ignoring it, which drops it.
- Letting the depth run past the height of the stack, which happens when the peel and the insertion are mixed into one call.

![Diagram: the peel and the call stack](../diagrams/rs-peel.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The top is removed"]
 A --> B["The rest is reversed by the same call"]
 B --> C["The call stack holds the value"]
 C --> D["Nothing else is needed"]
```

</details>
