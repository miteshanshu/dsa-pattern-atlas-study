# The disjoint set read closely

[The row itself](../notes/06-connected-components.md) · [Chapter 24](../README.md)

![Diagram: the disjoint set read closely](../diagrams/cc-union-find.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Each vertex is its own root"] --> B["An edge arrives"]
    B --> C["Find both roots"]
    C --> D{"Same root?"}
    D -->|yes| E["Nothing to join"]
    D -->|no| F["Smaller root points at larger"]
    F --> G["Group count falls by one"]
```

</details>

## The three arrays worth knowing

A disjoint set keeps one number per vertex: its parent. A vertex whose parent is itself is a root, and every vertex belongs to the group of the root its parents lead to. The group count starts at the vertex count and falls by one on every union that actually joins two groups.

Two more arrays make it fast rather than merely correct: a size per root, so a union can point the smaller tree at the larger one, and nothing at all for the path, because the find shortens it as it goes.

## Find

A find follows the parents to the root. On the way back it points every vertex it passed at that root, so a second question about the same vertex is answered in one step. That is the whole trick: the first find pays for the path, and every later find on it is constant.

## Union

A union finds both roots, and if they are the same it changes nothing and answers no. Otherwise the root of the smaller group is pointed at the root of the larger, and the count falls by one. Pointing the smaller at the larger is what keeps the trees shallow, so the shortening above has little to do.

## Why the two together are enough

Either trick alone leaves a bad case. Union by size alone gives a tree of logarithmic height, so a find costs a logarithm; path shortening alone can build a long chain once. Together the cost per operation is so close to constant that it is written as inverse Ackermann, which is under five for any input a machine can hold.

## What it cannot do

A disjoint set joins and asks, and it cannot split a group again. A question that removes edges needs a different structure, and a question that asks for the members of a group needs a walk over the parents or a list per root, which is why the row keeps the walk as well.
