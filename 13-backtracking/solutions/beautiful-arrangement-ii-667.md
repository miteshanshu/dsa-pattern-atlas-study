# 667 Beautiful Arrangement II

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

The input is n and k with one at most k below n at most ten thousand. The answer is an arrangement of the numbers one to n whose neighbour gaps take exactly k different sizes. Any arrangement that hits k is accepted.

![Diagram: One zigzag gives k gaps](../diagrams/generate-permutations-solution-667.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take 1 to k+1"] --> B
 B["Smallest then largest"] --> C
 C["Gaps fall by one"] --> D
 D["k sizes are used"] --> E
 E["Rest of the numbers in order"] --> F
 F["Only gap 1 repeats"]
```

</details>

## Approach

The first k plus one numbers are placed in a zigzag: the smallest free value, then the largest, then the next smallest, and so on. The gaps of that zigzag are k, then k minus one, then k minus two, so the first k plus one slots already show exactly k different sizes. The numbers from k plus two to n follow in increasing order, and their gaps are all one, which is a size the zigzag has already used. The count therefore stays at k and never grows.

```java
class Solution { public int[] constructArray(int n, int k) { int[] out = new int[n]; int lo = 1, hi = k + 1; for (int i = 0; i <= k; i++) { out[i] = i % 2 == 0 ? lo++ : hi--; } for (int i = k + 1; i < n; i++) { out[i] = i + 1; } return out; } }
```

## Cost

One pass to build the answer, so the work is linear in n and the memory is the answer. The construction never backtracks, which is why ten thousand is comfortable.

## What the tests check

The two official examples, the rejected pairs where k is not below n, every pair from n of two up to n of sixty checked for both facts the problem asks, and a brute gap counter that agrees with the lesson counter. The practice page says the arrangement is built rather than searched for.
