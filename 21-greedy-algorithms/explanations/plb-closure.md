# The closure reading

## The idea

Start at the first character of a part and look up where it last occurs. That index is the end so far. Then walk forward to that end, and for every character met, push the end out to that character's last occurrence if it is further. When the walk reaches the end, the part is closed and the next one starts after it.

This is the same answer as the running maximum, and the reason is that both compute the smallest set of positions closed under "contains every occurrence of its characters". The closure reading makes that phrase literal.

## Why it is worth having

The running maximum is shorter, but the closure explains the problem. It is also the version that generalises: when the rule is not "every occurrence" but "every occurrence within a window", or when the parts must also satisfy some other condition, the closure is the shape that survives.

It also makes a good check. The two readings share only the last-index table, so agreeing on three hundred random words is real evidence rather than the same code run twice.

## Where the two can drift apart

They cannot, as long as the last-index table is the same. A reading that recomputed last occurrences inside the loop, or that used a different alphabet, could disagree, which is why the row builds the table once and passes it to both.

![Diagram: the closure reading](../diagrams/plb-closure.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Start at the first character] --> B[End is its last index]
    B --> C[Walk to the end]
    C --> D[Extend for every character met]
    D --> E[Close and start again]
```

</details>
