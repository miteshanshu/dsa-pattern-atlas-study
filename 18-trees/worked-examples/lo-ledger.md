[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one level order walk

## The tree

```
        1
       / \
      2   3
     / \    \
    4   5    6
```

## The size form, level by level

The queue starts with one, so the first level's width is one. One is taken out, its children two and three go in behind, and the level is `[1]`.

The queue now holds two and three, so the second level's width is two. Two is taken out and pushes four and five; three is taken out and pushes six. The level is `[2, 3]` and the queue holds four, five and six.

The third level's width is three. All three are taken out and none of them has a child, so the queue empties and the walk ends. The levels are `[[1], [2, 3], [4, 5, 6]]`: six visits, a largest queue of three and three levels.

## The marker form, level by level

The queue starts with one and a marker. One is read and two and three go in behind the marker, so the marker comes out first and closes `[1]`; a new marker goes in behind two and three. Two and three are read, their children go in, and the marker closes `[2, 3]`. The last marker closes `[4, 5, 6]` and no new marker is pushed, because the queue is empty.

Six visits, three markers, and a largest queue of four, because the marker is an entry like any other.

## The same levels from the array form

Written as slots, the tree is `[1, 2, 3, 4, 5, gap, 6]`. Reading it by position gives the same three levels, with the gap leaving six where it belongs.

## What the ledger proves

Both forms agree on the levels, and the counters say what each one cost: six visits and a queue of three, or six visits, three markers and a queue of four. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the levels in order](../diagrams/lo-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One is the only node of the first level] --> B[Two and three follow]
  B --> C[Four, five and six are the last level]
  C --> D[Six nodes in three levels]
  D --> E[The widest level holds three]
```

</details>
