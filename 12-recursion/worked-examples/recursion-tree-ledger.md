# Ledger: the trees of the lesson and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below was computed by running the classes and checked by hand against the rules of the lesson. The demo output is saved in the review evidence of this row.

![Diagram: the ledger](../diagrams/recursion-tree-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Lesson: SPLIT 8 has 15 calls, work 24"] --> B
 B["Lesson: FIBONACCI 30 has 2692537 calls"] --> C
 C["101: pairs of mirror nodes"] --> D
 D["222: spines, 477 steps at 50000"] --> E
 E["761: parts sorted on each level"] --> F
 F["Counts are exact, no times"]
```

</details>

## The lesson

- LINEAR 5: 6 calls, height 5, work 6, levels 1, 1, 1, 1, 1, 1.
- HALVING 16: 5 calls, height 4, work 5. The sizes are 16, 8, 4, 2, 1.
- SPLIT 8: 15 calls, height 3, work 24, levels 8, 8, 8, 0. SPLIT 6: 11 calls, height 3, work 16, levels 6, 6, 4, 0, since the sizes 6, then 3 and 3, then 1, 2, 1, 2, then the leaves.
- FIBONACCI 5: 15 calls, height 4, work 15, levels 1, 2, 4, 6, 2. FIBONACCI 20: 21891 calls. FIBONACCI 30: 2692537 calls, which is 2 F(31) - 1 with F(31) = 1346269.
- NESTED 5: 6 calls, height 5, work 15, levels 5, 4, 3, 2, 1, 0.
- SPLIT 1024: 2047 calls, height 10, work 10240. SPLIT 100000: height 17, work 1668928.
- HALVING 100000: 17 calls, height 16.

## Problem 101 Symmetric Tree

The tree 1 / 2 2 / 3 4 4 3 is symmetric. The call for the pair (2, 2) checks the values and then asks for the pairs (3, 3) and (4, 4), which are the outer pair and the inner pair. The tree 1 / 2 2 / null 3 null 3 is not symmetric, since the pair of the left child of one 2 with the right child of the other has a missing node on one side and a 3 on the other. A tree of 1 node is symmetric.

## Problem 222 Count Complete Tree Nodes

The tree 1 2 3 4 5 6 has 6 nodes. The root has a left spine of 3 nodes and a right spine of 2 nodes, so it is not perfect, and the call goes to both children. The left child, 2 with the leaves 4 and 5, has two spines of 2 and is perfect, so it returns 3. The right child, 3 with the leaf 6 on its left, has spines of 2 and 1, so it returns 1 plus the leaf 6 plus the missing right child, which is 2. The total is 1 + 3 + 2 = 6, and the class does 14 steps on the spines. For 50000 nodes it counts 50000 with 477 spine steps. For 32767, a perfect tree, it uses 30 steps and one call. For 32768 it uses 467 steps.

## Problem 761 Special Binary String

The string 11011000 has one primitive part, whose inside is 101100. Inside that, the parts are 10 and 1100. Sorting them from the largest gives 1100 and then 10, so the inside becomes 110010 and the whole string is 1 110010 0, which is 11100100. The string 10 has no inside and stays 10. The string 101100 is made of the parts 10 and 1100, and the largest order is 110010.

## Honest limits

- The call counts and the steps are from the demo and the tests and are exact. No times are claimed.
- No answer was submitted to an online judge.
