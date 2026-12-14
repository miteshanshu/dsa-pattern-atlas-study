[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one tree DP

## The tree

The lesson tree holds one at the root, two and three below it, and four, five and six under the two. Its six nodes are visited once by each pass.

## The camera states

| Node | Left | Right | Decides |
| --- | --- | --- | --- |
| four | covered | covered | needs one |
| five | covered | covered | needs one |
| two | needs one | needs one | takes a camera |
| six | covered | covered | needs one |
| three | needs one | covered | takes a camera |
| one | covered | covered | needs one |

The leaves report that they need a camera, so two and three each take one. That covers their children and their parent, so the root ends up covered and needs nothing. The answer is two cameras, and the root's own check adds nothing.

## The subtree sums

| Node | Sum |
| --- | --- |
| four | four |
| five | five |
| two | eleven |
| six | six |
| three | nine |
| one | twenty-one |

The sums come up in the order the leaves are finished, and the last one is the total.

## The split

Each of the six edges gives a product: four against seventeen, five against sixteen, eleven against ten, six against fifteen, nine against twelve, and one against twenty. The best is eleven times ten, one hundred and ten.

## What the ledger shows

The states decide the answer with no search, and the sums give every split from one pass. Neither pass asks a subtree for anything twice.

![Diagram: the ledger](../diagrams/dp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Leaves need a camera] --> B[Two and three take one]
  B --> C[The root is covered]
  C --> D[Sums give every split]
```

</details>
