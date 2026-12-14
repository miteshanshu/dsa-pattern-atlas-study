# Duplicate next-permutation trace

The goal is the immediate larger arrangement of `[1,3,3,2]`. The questions are where the first change must occur, how little that value must increase, and how small the rest can become.

![Diagram: next permutation duplicate trace](diagrams/next-permutation-duplicate-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original: 1 3 3 2"] --> B["Pivot index 0; successor index 3"]
 B --> C["After swap: 2 3 3 1"]
 C --> D["Reverse indices 1..3"]
 D --> E["Next: 2 1 3 3; status true"]
 E --> F["Now a separate maximum example: 3 3 2 1"]
 F --> G["No pivot: reverse the whole array"]
 G --> H["1 2 3 3; status false after mutation"]
```

</details>

## Find the forced position

At p=2, 3>=2 extends the non-increasing suffix. At p=1, 3>=3 also extends it. At p=0, 1<3 stops the scan. The suffix `[3,3,2]` is already maximal. Changing only it cannot increase the input, so position 0 must change.

## Increase it by the least amount

Start successor at 3. Its value 2 is strictly greater than pivot 1, so no further search is needed. The suffix is non-increasing, so no smaller strict greater value is hidden to its left. Swap positions 0 and 3. The array becomes `[2,3,3,1]`. The suffix `[3,3,1]` remains non-increasing.

## Minimize the remainder

Reverse indices 1..3. The outer swap exchanges 3 and 1; index 2 stays 3. The result is `[2,1,3,3]`. Every permutation beginning with 1 is no larger than the original maximum suffix arrangement. Among permutations beginning with 2, this suffix is minimum. Starting with 3 would be a larger jump. That rules out every possible intervening arrangement.

For the separate maximum `[3,3,2,1]`, the pivot scan reaches -1. No greater arrangement exists. The helper reverses the whole input into `[1,2,3,3]` and returns false. A loop enumerating all orders must use that status rather than print the wrapped minimum twice. Start from a sorted minimum for a complete cycle.

The steps use O(n) worst-case work and O(1) auxiliary words. Duplicates reduce the number of distinct arrangements, not the correctness of the scan. The test oracle independently enumerates and sorts unique arrangements. Whole-cycle tests check no order is skipped or repeated.

[Main note](../04-arrays/notes/19-next-permutation.md) | [Pivot proof](../patterns/rightmost-pivot-finding.md) | [Suffix proof](../patterns/reverse-nonincreasing-suffix.md) | [Root](../README.md)
