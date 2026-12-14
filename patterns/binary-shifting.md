[Patterns](../README.md) | [Repository root](../README.md)

# Binary Shifting

## Central idea and why it works

A shift moves every bit of a value by a fixed number of positions. A left shift by one multiplies the value by two, a right shift by one divides it by two and drops the remainder, and both are one instruction whatever the width. What matters in practice is that a shift happens inside a width: a left shift can push a high bit past the width and a right shift drops a low bit, and both losses have to be named rather than assumed away.

The rules:

- Fix the width first, and refuse a value that does not fit it.
- A left shift multiplies by a power of two, and the bits pushed past the width are lost.
- A right shift divides by a power of two, and the bits dropped from the low end are lost.
- Report what a shift lost, so a reader can tell a move from a truncation.

## Complexity and when to choose it

A shift costs one instruction whatever the distance and the width, which is why a power of two is better expressed as a shift than as a loop of doublings. Choosing between a shift and an arithmetic operation is a question of intent: a shift says the value is a row of bits, and a multiplication says it is a number.

## Template implementation

The row's engine: the walk's loop, which applies one move at a time and reports what each move lost.

```java
        for (int step = 0; step < moves.length; step++) {
            int move = moves[step];
            if (move > 0) {
                int lost = Shift.lostLeft(value, move, width);
                value = Shift.left(value, move, width);
                stats.recordLeft(lost);
            } else if (move < 0) {
                int bits = -move;
                int lost = Shift.lostRight(value, bits, width);
                value = Shift.right(value, bits, width);
                stats.recordRight(lost);
            } else {
                throw new IllegalArgumentException("a move of zero is not a shift");
            }
            results[step + 1] = value;
        }
```

## Where it goes wrong

- Shifting left without a mask, so a bit that should have left the width silently widens the value.
- Shifting right and expecting the low bits back, which is a division's remainder and not the shift's business.
- Reading a shift as a rotation, which is a different operation that keeps every bit.
- Treating a shift by the width as a shift by nothing, when it empties the value.
- Reporting the result without reporting the loss, so a truncation looks like a move.

![Diagram: a value, a move, a loss](diagrams/binary-shifting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A value in its width"]
 A --> B["Move it left or right"]
 B --> C["What leaves is lost"]
```

</details>
