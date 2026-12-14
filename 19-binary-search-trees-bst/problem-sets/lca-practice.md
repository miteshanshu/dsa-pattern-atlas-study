[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the same question with the rule and without it

Both problems are free on the judge. The first asks the row's own question on a search tree, where the rule names the side at every node. The second asks it on a general tree, where nothing can be ruled out and the answer has to come from below.

## 235. Lowest Common Ancestor of a Binary Search Tree

- Difficulty: Medium.
- What it teaches: the rule turns the question into one descent, so the answer costs the depth and not the size.
- What to watch: the case where one value is the answer, and a tree whose two values are the root and one of its children.

## 236. Lowest Common Ancestor of a Binary Tree

- Difficulty: Medium.
- What it teaches: without the ordering there is no side to take, so the answer is collected from the children and passed up.
- What to watch: a node that is one of the two values answers with itself, and a value that is absent is reported as found, which is why the judge guarantees that both exist.

## The order to try them

1. Read [the note](../notes/12-lowest-common-ancestor.md) and write the three cases from memory.
2. Do 235 first, because it is the row's descent with a return value instead of a number.
3. Do 236 second, because it is the same question with the rule taken away.
4. Compare both against the [ledger](../worked-examples/lca-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/lca-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[235: the rule names the side] --> B[One descent answers it]
  B --> C[236: there is no rule]
  C --> D[The answer comes from below]
  D --> E[Both values exist in the judge's trees]
```

</details>

## Where to read next

235 and 236 each have three hints before their solution.
