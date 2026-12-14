[Stack](../README.md) | [Repository root](../../README.md)

# The lesson expression, token by token

## The input

Five tokens: `* + 2 3 4`, which is the product of the sum of two and three and the number four.

## The ledger

- Read `4` from the right: push. Stack `[4]`, one waiting value.
- Read `3`: push. Stack `[3, 4]`, two waiting.
- Read `2`: push. Stack `[2, 3, 4]`, three waiting.
- Read `+`: pop the left side `2`, pop the right side `3`, push `5`. Stack `[5, 4]`, two waiting.
- Read `*`: pop the left side `5`, pop the right side `4`, push `20`. Stack `[20]`, one waiting.

## The totals

Five reads, five pushes, four pops, and one value waiting at the end. The value is `20`, and the pushes minus the pops is that one value.

## The same expression through the descent

The descent reads `*` first, then descends into `+ 2 3` for the left side and `4` for the right side. It reads the same five tokens, applies two operators, and also answers `20`, with two pushes and four pops because only the applied operators are counted.

## The shapes beside it

- `+ 2 3` gives `5`.
- `- 7 4` gives `3` and `- 2 7` gives `-5`.
- `/ 6 2` gives `3`.
- The chain `- + 5 * + 1 2 4 3` gives `14`.

![Diagram: the ledger of the lesson](../diagrams/pe-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Five tokens"]
 A --> B["Five pushes"]
 B --> C["Four pops"]
 C --> D["Gives 20"]
```

</details>

