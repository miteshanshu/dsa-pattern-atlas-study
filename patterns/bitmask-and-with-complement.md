[Patterns](../README.md) | [Repository root](../README.md)

# Bitmask and And With Complement

## Central idea and why it works

A clear mask is the width's row of ones with one bit taken out, and the and of that mask with a value drops the named bit and keeps every other bit. The position is named by the gap the mask leaves, the and does the clearing, and because the mask is built inside the width the and cannot reach bits the value does not have.

The rules:

- Build the clear mask from the position and the width, not from the value.
- Take the complement inside the width, so the bits above the width are never touched.
- Expect a clear of a zero bit to change nothing, and count it rather than call it a failure.
- Refuse a position outside the width instead of clearing it.

## Complexity and when to choose it

One and costs one instruction whatever the width and the position, so a clear is constant time and constant space. Choosing the and over subtracting the mask is a question of what the code says: the and keeps the position visible as a gap and cannot borrow, where subtracting needs a check to stay inside the width.

## Template implementation

The row's engine: the walk's loop, which builds one mask per clear and and-s it into the value.

```java
        for (int step = 0; step < positions.length; step++) {
            int position = positions[step];
            if (position < 0 || position >= width) {
                throw new IllegalArgumentException("a clear names a bit inside the width");
            }
            int mask = Mask.bit(position);
            stats.record((held & mask) == mask);
            held = held & ~mask;
            results[step + 1] = held;
        }
```

## Where it goes wrong

- Taking a bare not of the mask, which brings in every bit above the width.
- Subtracting the mask without a check, which borrows when the bit is already clear.
- Building the clear mask from the value, so the clear changes with the value.
- Counting positions from one, which leaves the gap one place too high.
- Treating a clear that changed nothing as a failure, when the bit was already clear.

![Diagram: a position, a mask, its complement, an and](diagrams/bitmask-and-with-complement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A position"]
 A --> B["A mask with one bit"]
 B --> C["Its complement inside the width"]
 C --> D["And clears that bit"]
```

</details>
