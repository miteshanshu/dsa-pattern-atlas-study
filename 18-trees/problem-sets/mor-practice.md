[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for a threaded walk

## Two problems, one borrowed reference

Both problems read a search tree in order and both are usually written with a stack, which is what makes them worth doing with threads.

- [501, Find Mode in Binary Search Tree](https://leetcode.com/problems/find-mode-in-binary-search-tree/) reads the values in order and keeps the longest run, so it needs the previous value and nothing else.
- [230, Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) reads the values in order and stops at the k-th, so it can return before the walk finishes.

## How to work them

For 501, walk the tree in order with threads, keep the previous value and a run length, and reset the list of modes whenever a longer run appears.

For 230, walk the same way and count the values as they are read, returning as soon as the count reaches k.

## Order

Do 501 first, because it reads the whole order and only has to remember one value. Then do 230, where the walk can stop early and the threads made so far are the only ones left to give back.

## What to watch

- 501 must keep the modes of the longest run only, and duplicates make the run longer rather than starting a new one.
- 501 must report every mode when two values tie.
- 230 counts values read, not nodes visited, so a node with a left subtree is counted once.
- 230 stops inside the walk, so the threads it made are cleared only for the nodes it passed.

![Diagram: two problems on one order](../diagrams/mor-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[501 counts runs in order] --> B[Keep every mode]
  B --> C[230 counts values]
  C --> D[Stop at the k-th]
```

</details>
