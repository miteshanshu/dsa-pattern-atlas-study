# Edit distance, deletion distance and storage choices

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

![Diagram: Choose by operations and required output](../05-strings/diagrams/edit-distance-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Which operations are allowed?] --> B[Insert delete replace, cost one]
 A --> C[Delete only from either string]
 A --> D[Adjacent swap is one operation]
 B --> E[Levenshtein prefix DP]
 C --> F[Deletion distance or LCS]
 D --> G[Different recurrence and state assumptions]
 E --> H{Need witness?}
 H -->|yes| I[Retain full table]
 H -->|no| J[Rolling row]
```

</details>

## The operation list decides the recurrence

Unit-cost Levenshtein distance permits insertion, deletion and replacement in one source string. Deletion distance permits deletion from either input until the remaining strings agree. The latter is `m+n-2L`, where `L` is the longest common subsequence length. It cannot use replacement as a one-step shortcut.

For `a` and `b`, Levenshtein distance is one replacement. Deletion distance is two deletions. For `sea` and `eat`, deletion distance is two; deleting the first `s` and final `t` leaves `ea`. These are different statements, not rival implementations that must return the same answer.

An adjacent-transposition metric adds another operation. For `ab` and `ba`, it may return one, whereas the implementation in this batch returns two. A recurrence with an extra diagonal jump needs its own operation semantics and proof. Do not append one condition and label it universally correct Damerau-Levenshtein distance.

## Full table or rolling row

| Need | Full table | Rolling row |
| --- | --- | --- |
| Distance value | Yes | Yes |
| Simple backward alignment in this batch | Yes | No |
| Auxiliary integer storage | `(m+1)(n+1)` | `min(m,n)+1` |
| Work per interior cell | Constant | Constant |
| Main risk | Empty boundaries or wrong predecessor | Mixing old and new row values |

The rolling row saves storage but not time. The full table is often easier to inspect and is already small under the 500-character input bounds. A witness needs additional output space regardless of table representation. Linear-space divide-and-conquer reconstruction is possible in a different implementation, but is not claimed here.

## Weighted and text-aware variants

Giving replacement cost two can make some answers match deletion/insertion-only distance, but that is a new cost model. Giving insertion and deletion different costs can break symmetry, so swapping the input strings to save memory needs care. Character-level distance also does not measure word meaning or spelling likelihood.

Java code units, Unicode code points and user-perceived characters are distinct units. This library deliberately accepts only lowercase ASCII. A broader text system must define normalization and its edit unit before publishing complexity or correctness claims. [The main lesson](../05-strings/notes/24-edit-distance.md) keeps that limit explicit.
