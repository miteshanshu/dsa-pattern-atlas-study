[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one six-node tree

## The tree

The lesson builds one tree and reads every word off it.

```
        1
       / \
      2   3
     / \    \
    4   5    6
```

One is the root. Two and three are its children. Four and five are the children of two, and six is the right child of three, with nothing on its left. Four, five and six have no children, so they are the leaves.

## The walk, node by node

The walk starts at one with depth zero. It counts one as a node, records that the deepest depth so far is zero, and because one has children it is not a leaf. It goes to two with depth one, then to four with depth two, which is a leaf, then back up to five at depth two, which is also a leaf. Back at one it goes to three at depth one, finds no left child, then goes to six at depth two, the third leaf.

Six nodes were visited, so the walk costs six steps. The deepest depth it reached was two, so the tree's height is two. Three nodes had no children, so there are three leaves. The depths read `1=0 2=1 3=1 4=2 5=2 6=2`, and they add up to eight.

## The heights, node by node

The height is counted from each node down. Four, five and six are leaves, so each answers zero. Two answers one more than the taller of its children, which are both leaves, so one. Three has one child, six, so it also answers one. One answers one more than the taller of two and three, so two. The heights read `1=2 2=1 3=1 4=0 5=0 6=0`, and the root's height is the tree's height.

## The same answers without the tree

The tree can also be written as one parent index per value: value one has no parent, values two and three have one as their parent, and four and five have two, six has three. Following each parent chain up gives the same depths, counting the values with no child gives the same three leaves, and the largest depth gives the same height. Two independent readings of one tree agreeing is what makes the ledger worth keeping.

## What the ledger proves

The counters are not guesses: six nodes, three leaves, a height of two and a depth sum of eight all come out of one walk, and a second reading from the parent indices confirms them. The lesson's own demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the ledger of one tree](../diagrams/tt-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Root one, children two and three] --> B[Two carries four and five]
  B --> C[Three carries six on its right]
  C --> D[One walk counts six nodes]
  D --> E[Three of them are leaves]
  E --> F[The height is two]
```

</details>
