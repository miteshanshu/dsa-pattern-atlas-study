# The ledger of duplicate skipping

[Backtracking](../README.md) | [Repository root](../../README.md)

## What this page records

Every number here comes from running the lesson classes and the three practice classes. The demo prints them, and the tests check them again.

![Diagram: the ledger of duplicate skipping](../diagrams/subsets-with-duplicates-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort 1, 2, 2"] --> B
 B["Plain recursion 8 answers"] --> C
 C["Skip recursion 6 answers"] --> D
 D["Closed count 2 times 3"] --> E
 E["Three ones give 4"] --> F
 F["Three distinct give 8"]
```

</details>

## 1, 2 and 2

- Plain recursion: 8 subsets, 8 calls, depth 3.
- Skipping recursion: 6 subsets, 6 calls, depth 3.
- Order of the skipping recursion: empty, 1, 1 and 2, 1 and 2 and 2, 2, 2 and 2.
- Closed count: 2 times 3, which is 6.
- The trace has 8 lines and two skips of the second 2 at position 2.

## The other small cases

- Three 1s: closed count 4, and the skipping recursion keeps 4 subsets.
- Three distinct values, 3, 1 and 2: closed count 8, and the skipping recursion keeps 8 subsets.
- The empty array: 1 subset, 1 call, depth 0, closed count 1.
- 2 and 2: the plain recursion keeps 4 subsets and two of them are the list 2, and the skipping recursion keeps 3.

## The practice answers

- 2506 with aba, aabb, abcd, bac and aabc: 2 pairs.
- 2506 with aabb, ab and ba: 3 pairs.
- 2506 with nba, cba and dba: 0 pairs.
- 954 with 3, 1, 3 and 6: false.
- 954 with 2, 1, 2 and 6: false.
- 954 with 4, -2, 2 and -4: true.
- 1655 with 1, 2, 3, 4 and the quantity 2: false.
- 1655 with 1, 2, 3, 3 and the quantity 2: true.
- 1655 with 1, 1, 2, 2 and the quantities 2 and 2: true.
