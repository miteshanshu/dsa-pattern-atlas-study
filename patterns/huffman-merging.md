[Patterns](../README.md) | [Repository root](../README.md)

# Huffman merging

![Diagram: join the two lightest](diagrams/huffman-merging.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A set of weights] --> B[Keep them in a min-heap]
  B[Keep them in a min-heap] --> C[Join the two lightest]
  C[Join the two lightest] --> D[Add the joined weight to the cost]
  D[Add the joined weight to the cost] --> E[Repeat until one tree is left]
```

</details>

## Central idea and why it works

A prefix code is a binary tree, and its cost is the sum of each weight times the depth of its leaf. Building the tree from the bottom turns that into a running total: every join adds the joined weight to the cost, so the reading is a sequence of choices about which two subtrees to join next.

Joining the two lightest is exact. In a best tree, a leaf that is heavier than a lighter leaf deeper down can be swapped with it without raising the cost, so some best tree has the two lightest leaves deepest, and joining them first loses nothing. The joined weight is then a leaf of the smaller problem, and the argument repeats.

## Complexity and when to choose it

One heap of the weights and one join per weight after the first, so a logarithmic step per join and a heap of the weights. Choose it whenever the problem is a set of weights merged pairwise and the total of the merged weights is what costs: connecting sticks, merging files, building a prefix code.

## Template implementation

```java
    /** Merges the two lightest weights until one tree is left, and reads the cost and the depths. */
    public static Run merge(int[] weights) {
        if (weights.length == 0) {
            return new Run(0, 0, new int[0]);
        }
        PriorityQueue<Node> heap = new PriorityQueue<>((a, b) -> a.weight == b.weight ? a.leaf - b.leaf
                : a.weight - b.weight);
        for (int at = 0; at < weights.length; at++) {
            heap.add(new Node(weights[at], at, null, null));
        }
        int cost = 0;
        int steps = 0;
        while (heap.size() > 1) {
            Node first = heap.poll();
            Node second = heap.poll();
            cost += first.weight + second.weight;
            steps++;
            heap.add(new Node(first.weight + second.weight, Math.min(first.leaf, second.leaf), first, second));
        }
        int[] lengths = new int[weights.length];
        depth(heap.peek(), 0, lengths);
        return new Run(cost, steps, lengths);
    }
```

## Pitfalls

- Joining the two heaviest, which builds a tree whose cost is far above the best. The reading is the two lightest.
- Forgetting that each join adds the joined weight, not the two original weights, which double counts on the second join onwards.
- Reading the depths from the weights instead of from the tree, which cannot see that a joined weight is a leaf of the smaller problem.
- Breaking ties by insertion order alone in a heap of equal weights, which makes the printed depths vary between runs. Break them by index, as the template does.

## Where to read next

- [Minimum Coins](../21-greedy-algorithms/notes/12-minimum-coins.md)
- [Huffman Coding](../21-greedy-algorithms/notes/13-huffman-coding.md)
- [2208 Minimum Operations to Halve Array Sum](../21-greedy-algorithms/solutions/minimum-operations-to-halve-array-sum-2208.md)
