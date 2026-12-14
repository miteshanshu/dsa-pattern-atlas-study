[Patterns](../README.md) | [Repository root](../README.md)

# Bitmask or Or

## Central idea and why it works

A mask with a single one names a position, and the or of that mask with a value turns that bit on and leaves every other bit alone. The mask carries the position, the or does the writing, and because the or never clears anything the write is safe to repeat and safe to compose with other writes.

The rules:

- Build the mask from the position, so the write does not depend on the value.
- Or rather than add, so a bit that is already one costs nothing and cannot carry.
- Expect a write to a set bit to change nothing, and count it rather than call it a failure.
- Refuse a position outside the width instead of writing it.

## Complexity and when to choose it

One or costs one instruction whatever the width and the position, so a write is constant time and constant space. Choosing the or over adding the mask is a question of what the code says: the or keeps the position visible as a bit and cannot carry into a neighbour, where adding needs a check to stay inside the width.

## Template implementation

The row's engine: the walk's loop, which builds one mask per write and or-s it into the value.

```java
        for (int step = 0; step < positions.length; step++) {
            int position = positions[step];
            if (position < 0 || position >= width) {
                throw new IllegalArgumentException("a write names a bit inside the width");
            }
            int mask = Mask.bit(position);
            stats.record((held & mask) == mask);
            held = held | mask;
            results[step + 1] = held;
        }
```

## Where it goes wrong

- Adding the mask without a check, which carries into the next bit when the bit is already set.
- Using an and to write, which clears every position the mask does not cover.
- Building the mask from the value, so the write changes with the value.
- Counting positions from one, which writes the bit above the one that was meant.
- Treating a write that changed nothing as a failure, when the bit was already what the caller asked for.

![Diagram: a position, a mask, an or, a bit on](diagrams/bitmask-or.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A position"]
 A --> B["A mask with one bit"]
 B --> C["Or sets that bit"]
 C --> D["Other bits untouched"]
```

</details>
