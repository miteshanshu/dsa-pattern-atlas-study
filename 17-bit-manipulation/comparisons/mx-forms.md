[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Trie or greedy

| Route | Structure | Passes | Answers queries later | When to use it |
| --- | --- | --- | --- | --- |
| Binary trie | One node per bit prefix | One insert and one query per value | Yes | Interleaved inserts and queries, as in 1707 |
| Bitwise greedy | A set of prefixes per bit | Thirty-one | No | The whole array is known up front |

## What separates them

The trie can grow: values are inserted as they become eligible, which is how the harder problem answers a query with a limit. The greedy rebuilds its prefix set at every bit, so it cannot answer a later query without starting again.

## What they share

Both fix the high bits first and both answer the same number, which the tests check on five hundred random arrays and on the lesson. The trie's steps are twice the greedy's here, because it inserts and queries.

## Where it goes wrong

- Choosing the trie when the array never changes, and paying for nodes.
- Choosing the greedy when queries interleave with inserts.
- Comparing the two by their steps, which count different work.

![Diagram: a trie, or a prefix set per bit](../diagrams/mx-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values] --> B[Trie of bits]
  B --> C[Prefix set per bit]
  C --> D[Both answer twenty eight]
```

</details>
