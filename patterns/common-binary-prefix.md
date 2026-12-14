[Patterns](../README.md) | [Repository root](../README.md)

# Common Binary Prefix

## Central idea and why it works

The AND of every value between two ends keeps a bit only when every value has it, so every bit that changes anywhere in the range is cleared. The bits that survive are exactly the high bits the two ends share, which is their common binary prefix. Shifting both ends right until they are equal finds that prefix, and shifting it back by the number of shifts restores its place.

The rules:

- Shift both ends, never one.
- Stop when the two ends are equal, which is when only the shared prefix is left.
- Count the shifts, because that is how far the prefix must be restored.
- Expect the answer to depend on the width, not on the length of the range.

## Complexity and when to choose it

One step per differing bit, so at most thirty-one for a 32-bit value, with two numbers of memory. Choose it whenever the question is about a whole range's bits, because walking the range itself is linear in its length and the range can span billions.

## Template implementation

The row's engine: shift both ends together, then restore the prefix.

```java
    /** Shifts both ends right until they are equal, then shifts back: the shared high bits are the answer. */
    public static PrefStats andRange(int left, int right) {
        require(left, right);
        int steps = 0;
        int a = left;
        int b = right;
        while (a != b) {
            a >>>= 1;
            b >>>= 1;
            steps++;
        }
        return new PrefStats(steps, a, a << steps);
    }
```

## Where it goes wrong

- Shifting one end only, which compares a number with itself.
- Shifting until one end is zero, which overshoots the shared prefix.
- Forgetting to shift the restored prefix back.
- Looping over the range instead, which is correct but far too slow.

![Diagram: the bits two ends still share](diagrams/common-binary-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two numbers] --> B[Shift both right until they agree]
  B --> C[The bits they still share]
  C --> D[Shift back by the count]
  D --> E[The AND of everything between them]
```

</details>
