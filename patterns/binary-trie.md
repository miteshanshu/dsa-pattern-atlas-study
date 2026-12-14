[Patterns](../README.md) | [Repository root](../README.md)

# Binary Trie

## Central idea and why it works

A trie of bits stores every value as a path from the top bit down, with two children per node, one for a zero and one for a one. Because a higher bit outweighs every lower bit together, the best partner for a value is found by walking the path that differs at the highest possible bit: take the opposite child whenever it exists, and the same child when it does not. That greedy walk is optimal at every level.

The rules:

- Insert and query from the most significant bit down.
- Take the opposite child when it exists, because that bit is the one the XOR gains.
- Accumulate the bit that was won, not the node.
- Keep one node per new prefix, so the tree costs the number of distinct prefixes.

## Complexity and when to choose it

Thirty-one levels per value for insert and per query, so linear in the values and the queries times the width. Choose it when inserts and queries interleave, because the tree can grow between queries; a prefix set rebuilt per bit cannot.

## Template implementation

The row's engine: insert every value, then ask each value for its best partner.

```java
    /** Builds a trie of the values' bits and asks each value for its best partner. */
    public static MaxStats trie(int[] values) {
        require(values);
        int[][] child = new int[2][values.length * 32 + 2];
        int nodes = 1;
        for (int value : values) {
            int node = 0;
            for (int bit = 30; bit >= 0; bit--) {
                int side = (value >>> bit) & 1;
                if (child[side][node] == 0) {
                    child[side][node] = nodes++;
                }
                node = child[side][node];
            }
        }
        int best = 0;
        for (int value : values) {
            int node = 0;
            int found = 0;
            for (int bit = 30; bit >= 0; bit--) {
                int side = (value >>> bit) & 1;
                int wanted = 1 - side;
                if (child[wanted][node] != 0) {
                    found |= 1 << bit;
                    node = child[wanted][node];
                } else {
                    node = child[side][node];
                }
            }
            best = Math.max(best, found);
        }
        return new MaxStats(values.length * 62, 31, best);
    }
```

## Where it goes wrong

- Building the tree from the low bit, which makes the query prefer low bits.
- Querying a value that was never inserted.
- Reporting the node instead of the XOR accumulated along the walk.
- Allocating one node per value instead of one per distinct prefix, which overflows on wide arrays.

![Diagram: one node per bit level](diagrams/binary-trie.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values] --> B[One node per bit level]
  B --> C[Bit zero goes one way]
  C --> D[Bit one goes the other way]
  D --> E[Best partner is the opposite path]
```

</details>
