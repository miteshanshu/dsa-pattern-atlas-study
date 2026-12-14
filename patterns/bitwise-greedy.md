[Patterns](../README.md) | [Repository root](../README.md)

# Bitwise Greedy

## Central idea and why it works

An answer built from the top bit down can be decided one bit at a time, because a one at a higher bit is worth more than every lower bit together. At each bit the algorithm assumes the answer can gain a one and asks whether the data can produce that prefix; if it can, the bit is kept, and if it cannot, the bit stays zero. The assumption is tested, never trusted.

The rules:

- Walk the bits from the most significant down.
- Form the wanted prefix from the answer so far with a one appended.
- Keep the one only when the data can produce the wanted prefix.
- Rebuild the working set at each bit, since the prefixes change length.

## Complexity and when to choose it

One pass over the values per bit, so linear in the values times the width, with a set of prefixes as the only extra space. Choose it when the whole array is known up front and no queries arrive later; when they do, a trie is the structure that can grow.

## Template implementation

The row's engine: assume the bit, then check that a pair produces it.

```java
    /** Grows the answer one bit at a time, keeping only the prefixes that could produce it. */
    public static MaxStats greedy(int[] values) {
        require(values);
        int best = 0;
        int steps = 0;
        for (int bit = 30; bit >= 0; bit--) {
            best <<= 1;
            java.util.Set<Integer> prefixes = new java.util.HashSet<>();
            for (int value : values) {
                prefixes.add(value >>> bit);
                steps++;
            }
            int wanted = best | 1;
            for (int prefix : prefixes) {
                if (prefixes.contains(prefix ^ wanted)) {
                    best = wanted;
                    break;
                }
            }
        }
        return new MaxStats(steps, 31, best);
    }
```

## Where it goes wrong

- Keeping the one without checking that two prefixes produce it.
- Shifting by the wrong amount, so prefixes of different lengths are compared.
- Forgetting that a value may pair with itself, which is legal here and answers zero.
- Reusing one prefix set across bits, when the prefixes change length.

![Diagram: assume the bit, then test it](diagrams/bitwise-greedy.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Answer starts at zero] --> B[Try the next bit as one]
  B --> C[Look for two prefixes that differ there]
  C --> D[Keep it if a pair exists]
  D --> E[Otherwise leave it zero]
```

</details>
