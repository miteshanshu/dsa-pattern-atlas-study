[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one tree written out

## The tree

The lesson tree holds one at the root, two and three below it, and four and five under the three. Its slots are one, two, three, empty, empty, four, five.

## The depth-first tokens

| Token | Value |
| --- | --- |
| 1 | one |
| 2 | two |
| 3 | empty |
| 4 | empty |
| 5 | three |
| 6 | four |
| 7 | empty |
| 8 | empty |
| 9 | five |
| 10 | empty |
| 11 | empty |

The writer reaches two before three, because a preorder reads the left subtree first, and it writes two markers for each leaf. Eleven tokens: five values and six empty places.

## The level tokens

| Token | Value |
| --- | --- |
| 1 | one |
| 2 | two |
| 3 | three |
| 4 | empty |
| 5 | empty |
| 6 | four |
| 7 | five |

The row of one is written first, then the row of two and three. The markers for the two's children come before the values of the three's children, which is what makes the level code read row by row. The two markers after five are dropped, so the text ends at seven tokens.

## The search-tree form

The same values as a search tree would cost five tokens, `1,2,3,4,5`, and the reader would rebuild the tree from the bounds alone. That is the shortest of the three, and it is only available because the ordering is known.

## What the ledger shows

The depth-first code pays a marker for every empty place, the level code pays one for each missing child but drops the ones at the end, and the search-tree form pays nothing beyond the values.

![Diagram: the tokens in order](../diagrams/code-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One, then two, then three] --> B[Markers for every empty child]
  B --> C[The level code trims its tail]
  C --> D[Eleven tokens become seven]
```

</details>
