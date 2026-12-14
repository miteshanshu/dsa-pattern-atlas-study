# Edit distance trace, cat to cut

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

![Diagram: Full prefix rows and reverse witness](../05-strings/diagrams/edit-distance-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[cat to cut] --> B[Empty boundaries: 0 1 2 3]
 B --> C[c row: 1 0 1 2]
 C --> D[a row: 2 1 1 2]
 D --> E[t row: 3 2 2 1]
 E --> F[Backtrack keep t]
 F --> G[Replace a with u]
 G --> H[Keep c; reverse steps]
 H --> I[c stays, a becomes u, t stays: cost 1]
```

</details>

## Write the state labels first

Rows consume source `cat`; columns consume target `cut`. Each cell is the minimum cost for those prefixes, not a count of equal characters. The empty prefix occupies row zero and column zero.

| a / b | empty | c | cu | cut |
| --- | ---: | ---: | ---: | ---: |
| empty | 0 | 1 | 2 | 3 |
| c | 1 | 0 | 1 | 2 |
| ca | 2 | 1 | 1 | 2 |
| cat | 3 | 2 | 2 | 1 |

## Fill the middle cell

At `(2,2)`, source character `a` differs from target character `u`. Replacement extends `(1,1)=0`, deletion extends `(1,2)=1`, and insertion extends `(2,1)=1`. Add one to the minimum and write one. This means the prefixes `ca` and `cu` need one edit, not that only one character has been processed.

At `(3,3)`, both final characters are `t`. Keep them and copy `(2,2)=1`. The answer is the bottom-right cell. A whole row is not an edit script; it contains answers for several different target prefixes.

## Follow the witness backward

Start at `(3,3)`. Emit KEEP `t`, moving diagonally to `(2,2)`. The mismatch there follows a replacement predecessor, emitting `a` to `u`, and reaches `(1,1)`. KEEP `c` reaches the origin. Reverse the three columns to obtain KEEP `c`, REPLACE `a` with `u`, KEEP `t`.

The consumed characters concatenate to `cat`. Produced characters concatenate to `cut`. Exactly one column is not KEEP. These checks catch invalid witness construction even if the table's final number is right. The result is an alignment, not instructions that reuse original indices after earlier insertions.

## Empty and shifted examples

For empty source and target `abc`, only the first row exists: `0,1,2,3`. Backtracking emits insertions in reverse target order, then reversing restores `a,b,c`. For `abc` and empty target, the first column counts deletions. For identical strings every character can be kept at zero cost.

For `at` to `cat`, the added `c` shifts later positions, but the aligned `a` and `t` are still free keeps. This is why positional mismatch counting fails. For `ab` to `ba`, the answer is two because adjacent swapping is not a primitive operation in this contract.
