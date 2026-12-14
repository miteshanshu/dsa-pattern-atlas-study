[Patterns](../README.md) | [Repository root](../README.md)

# Encoded Minimum

## Central idea and why it works

The auxiliary stack buys constant time with a second stack. The encoded form buys the same constant time with no second stack, by writing the change of minimum into the entry itself.

When a value arrives that is not below the current minimum, the entry is the value. When a value arrives that is below the minimum, the entry is twice the value minus the old minimum, which is always negative, and the current minimum becomes the value. The sign of the entry is the flag: a negative entry marks the position where the minimum changed, and the same formula run backwards recovers the old minimum when that entry is popped.

The rules:

- Push the value itself when the stack is empty or the value is not below the minimum.
- Push twice the value minus the old minimum when the value is below the minimum, and update the minimum.
- On a pop, a negative entry means the value being removed is the current minimum, and the old minimum is twice the current minimum minus the entry.
- `top` answers the current minimum when the entry is negative, and the entry otherwise.

## Complexity and when to choose it

Every operation is a constant number of pushes, pops, peeks and arithmetic steps, so the time is constant and the space is one entry per value, which is half of the auxiliary form.

Choose it when the space has to be one stack, when the values fit twice their range in the chosen type, and when the code can say plainly why the encoding works. Choose the auxiliary stack when clarity matters more, which is most of the time, and choose neither when the minimum is asked once.

## Template implementation

The row's engine: one stack whose entries encode a change of minimum as a negative number.

```java
    public void push(int value) {
        if (entries.isEmpty()) {
            entries.push(value);
            currentMin = value;
        } else if (value < currentMin) {
            entries.push(2 * value - currentMin);
            currentMin = value;
        } else {
            entries.push(value);
        }
        pushes++;
    }
```

## Where it goes wrong

- Encoding an equal value, which then cannot be told apart from a value that changed the minimum.
- Comparing the entry with zero instead of with the current minimum, which breaks once the values are negative.
- Overflowing the doubled value on a large input, which the code has to state.
- Forgetting to update the minimum on a push, so the next pop restores the wrong one.
- Reading the top as the entry when the entry is negative, instead of the current minimum.

![Diagram: the pattern in four steps](diagrams/encoded-minimum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep one stack"]
 A --> B["Encode a new minimum"]
 B --> C["The entry goes negative"]
 C --> D["Pop restores the old one"]
```

</details>

