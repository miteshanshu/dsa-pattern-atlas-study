[Patterns](../README.md) | [Repository root](../README.md)

# Binary Digit Traversal

## Central idea and why it works

A tree whose levels are digit positions turns a question about many values into a walk of one step per digit. Every value is stored as a path from the most significant digit down, so values that share a prefix share a path, and a count kept on each node says how many values pass through it. A question then reads the digits of the thing being asked about and chooses a branch at each level, adding whole branch counts instead of visiting values. The digits can be bits, where the questions are about xors, or letters, where the questions are about prefixes; the walk is the same.

The rules:

- Start at the most significant digit, because that is the one that decides the most.
- Keep a count on every node, so a branch can be added without being opened.
- Create a branch only when the digit has no branch yet, so shared prefixes stay shared.
- Mark the node where a stored item ends, so a path is not mistaken for an item.
- Stop when a branch is missing, because nothing below it exists.

## Complexity and when to choose it

One step per digit for an insert and one step per digit for a walk, with one node per distinct prefix. Choose it when a question compares many values against one value, or asks about prefixes, and prefer comparing pairs directly when the list is short, because the tree costs memory and the comparison does not.

## Template implementation

The row's engine: counting values below a limit, one digit at a time.

```java
    /** How many inserted values x have (x xor value) below the limit. */
    public long countBelow(int value, long limit) {
        if (value < 0) {
            throw new IllegalArgumentException("negative value " + value);
        }
        if (limit <= 0) {
            return 0;
        }
        if (limit >= (1L << (TOP + 1))) {
            return inserted;
        }
        int node = 0;
        long counted = 0;
        for (int bit = TOP; bit >= 0; bit--) {
            if (node < 0) {
                return counted;
            }
            int digit = (value >>> bit) & 1;
            int limitBit = (int) ((limit >>> bit) & 1);
            steps++;
            if (limitBit == 1) {
                int same = child[digit][node];
                if (same >= 0) {
                    counted += through[same];
                }
                node = child[1 - digit][node];
            } else {
                node = child[digit][node];
            }
        }
        return counted;
    }
```

## Where it goes wrong

- Walking from the least significant digit up, which loses the order the answer depends on.
- Adding a branch when the limit's digit is zero, which counts items that are above it.
- Storing items without marking their ends, so a prefix looks like a word.
- Reading a missing node instead of stopping there.
- Assuming a count on a node is the number of items, when it is the number of items that pass through it.

![Diagram: one level per digit](diagrams/binary-digit-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A tree of digits] --> B[One level per digit]
  B --> C[Choose a branch per digit]
  C --> D[Counts live on the branches]
  D --> E[The walk answers in digit steps]
```

</details>
