[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: pairs in a range, and the same walk on letters

One Hard and one Medium, both free, neither used earlier in this repository.

## 1803. Count Pairs With XOR in a Range

[Solution](../solutions/count-pairs-with-xor-in-a-range-1803.md)

Pairs whose xor falls between two limits, which is this row's count and subtract. Each value is counted against the values already inserted, so every pair is counted once, and the tree answers in one pass per value. The official examples answer six and eight.

## 208. Implement Trie (Prefix Tree)

[Solution](../solutions/implement-trie-prefix-tree-208.md)

The same walk with letters as the digits: insert a word by following a branch per letter, mark the node where it ends, and answer a search or a prefix question by reading the path back. It is the row's structure without the counting, which makes it the place to see the shape plainly. The official example answers true, false, true and then true after the shorter word is inserted.

## How to work them

- For 1803, write the pairs of one, four, two and seven by hand and say which fall between two and six.
- For 208, draw the tree after inserting apple and app, and say which node the word ends on.
- Then read both solutions and say what each one stores on a node.

![Diagram: the practice route](../diagrams/bt-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Practice route] --> B[1803 pairs in a range]
  B --> C[208 the same walk on letters]
  C --> D[Both decide one digit at a time]
```

</details>
