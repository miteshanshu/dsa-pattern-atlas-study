# The ledger of the subset recursions

[Backtracking](../README.md) | [Repository root](../../README.md)

## What this page records

Every number here comes from running the lesson classes and the three practice classes. The demo prints them, and the tests check them again.

![Diagram: the ledger of the subset recursions](../diagrams/generate-all-subsets-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Decide item 1"] --> B
 B["Decide item 2"] --> C
 C["Leaf keeps a copy"] --> D
 D["Three items give 8 subsets"] --> E
 E["Pick form makes 15 calls"] --> F
 F["Include form makes 8 calls"]
```

</details>

## Three items, 1, 2 and 3

- Pick or not pick: 8 subsets, 15 calls, depth 3.
- Include or exclude: 8 subsets, 8 calls, depth 3.
- Count by mask: 8.
- The pick order: empty, 3, 2, 2 and 3, 1, 1 and 3, 1 and 2, all three.
- The include order: empty, 1, 1 and 2, all three, 1 and 3, 2, 2 and 3, 3.

## Four items, 1, 2, 3 and 4

- Pick or not pick: 31 calls.
- Include or exclude: 16 calls.
- Both: 16 subsets and a depth of 4.

## The trace of 1 and 2

- not pick 1
- not pick 2
- subset empty
- pick 2
- subset 2
- pick 1
- not pick 2
- subset 1
- pick 2
- subset 1 and 2

## The missing copy

For three items the method without the copy returns 8 entries, one distinct list, and that list is empty at the end. The demo prints entries=8 distinct=1 value=[]. The test checks that every entry is the same list.

## The practice answers

- 1534 with the array 3, 0, 1, 1, 9, 7 and the gaps 7, 2 and 3: 4 triplets.
- 1534 with the array 1, 1, 2, 2, 3 and the gaps 0, 0 and 1: 0 triplets.
- 784 with a1b2: a1b2, a1B2, A1b2, A1B2.
- 784 with 3z4: 3z4, 3Z4.
- 1994 with 1, 2, 3 and 4: 6 good subsets.
- 1994 with 4, 2, 3 and 15: 5 good subsets.
- 1994 with 2, 2 and 3: 5 good subsets, since each 2 is a separate index and 2 with 3 works twice.
- 1994 with only 1s: 0 good subsets, since a product of 1 is not a product of one or more distinct primes.

## The large case

For 100000 values that alternate between 2 and 1, the answer is 50000 times 2 to the 50000, modulo 1000000007. Each 2 is a separate index and each 1 may be added or left out, so the count is the number of choices of a non-empty set of 2s times the choices of the 1s. The test checks that number and does not build any subset.
