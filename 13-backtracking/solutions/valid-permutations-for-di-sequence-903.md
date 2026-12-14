# 903 Valid Permutations for DI Sequence

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

The input is a string of at most two hundred I and D characters. The answer is how many arrangements of zero to n follow every step, modulo one billion and seven. The number of arrangements is far too large to list, so the answer is a count.

![Diagram: Count by the rank of the last value](../diagrams/generate-permutations-solution-903.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Prefix of the string"] --> B
 B["Rank of its last value"] --> C
 C["I adds the ranks below"] --> D
 D["D adds the ranks above"] --> E
 E["One row per step"] --> F
 F["Sum the last row"]
```

</details>

## Approach

Only one fact about a prefix matters for the steps that come after it: the rank of its last value among the values the prefix used. Two prefixes with the same rank can be extended in the same number of ways, so a row of counts by rank is enough. For an I the next rank must be larger, so each rank takes the sum of the rows below it; for a D it takes the sum of the rows above. Running sums make each row cost the number of ranks, so the whole table costs n squared.

```java
class Solution { public int numPermsDISequence(String s) { int n = s.length(); long[] ways = new long[n + 2]; ways[1] = 1; int reach = 1; for (int step = 0; step < n; step++) { long[] next = new long[n + 2]; if (s.charAt(step) == 'I') { long run = 0; for (int rank = 1; rank <= reach + 1; rank++) { next[rank] = run; run = (run + ways[rank]) % 1_000_000_007L; } } else { long run = 0; for (int rank = reach + 1; rank >= 1; rank--) { run = (run + ways[rank]) % 1_000_000_007L; next[rank] = run; } } ways = next; reach++; } long total = 0; for (long way : ways) { total = (total + way) % 1_000_000_007L; } return (int) total; } }
```

## Cost

Two hundred steps give about forty thousand additions, which is instant. The memory is two rows of ranks, not the table, because a row only needs the row before it.

## What the tests check

The official case of DID with its five arrangements, the single-step cases, a rejected null and a rejected letter, a rejected string of two hundred and one steps, and every string up to length seven compared with a slow count that walks every arrangement. The practice page says this problem counts orders instead of writing them, which is a different use of the row's idea.
