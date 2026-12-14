# 1128 Number of Equivalent Domino Pairs: normalize before counting

[Hashing](../README.md) | [Repository](../../README.md)

The [official problem](https://leetcode.com/problems/number-of-equivalent-domino-pairs/) is Easy. Domino[a, b] equals[c, d] if both positions match or both match after a swap. Count index pairs i<j, not the number of distinct domino types. The official domain has 1..40000 dominoes with two faces each from 1 through 9.

Read [unordered encoding](../patterns/pair-state-encoding.md) and [composite equality](../patterns/composite-key-equality.md). The question makes orientation irrelevant. That is why sorting two ends is valid here, while sorting robot coordinates would be wrong.

![Diagram: 1128 Number of Equivalent Domino Pairs: normalize before counting](../diagrams/domino-1128.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Read domino a,b] --> B[Key: min, max]
 B --> C[Read earlier count c]
 C --> D[Answer adds c new pairs]
 D --> E[Store count c plus 1]
```

</details>

[Editable source](../diagrams/domino-1128.mmd).

## Baseline

Try every i<j and test both possible orientations. There are n(n-1)/2 pairs, each taking constant comparisons. Time is O(n squared), auxiliary space O(1), and the input stays unchanged. This is the independent test oracle for small random inputs.

## Count canonical keys

Map each domino to (min(a, b), max(a, b)). Two dominoes are equivalent exactly when their canonical pairs match. Before inserting the current domino, let c be the frequency already stored for that pair. There are exactly c earlier equivalent indices, so add c to the answer, then increment its frequency.

Every valid pair is counted when its later index is processed. It is not counted before that index exists, and never counted again afterwards. This proves the streaming update rather than just recognizing a frequency-map template.

## Complete native Java 17

```java
class Solution {
    public int numEquivDominoPairs(int[][] dominoes) {
        java.util.Map<Key,Integer> seen = new java.util.HashMap<>();
        int answer = 0;
        for (int[] d : dominoes) {
            Key key = new Key(Math.min(d[0],d[1]),Math.max(d[0],d[1]));
            int before = seen.getOrDefault(key,0);
            answer += before;
            seen.put(key,before+1);
        }
        return answer;
    }
    private record Key(int low, int high) { }
}
```

The [ordinary judge class](../judge/domino-1128/Solution.java) uses only standard Java. The [packaged adapter](../src/main/java/atlas/hashing/adapters/custom/Domino1128.java) changes only package and class declaration for JUnit. No online verdict is claimed.

## Dry run

For [1,2],[2,1],[1,2],[3,3], the keys are (1,2),(1,2),(1,2),(3,3). Earlier counts are 0,1,2,0. Answer changes 0,1,3,3. The three equal dominoes form three index pairs, not one group.

The maximum official answer is 40000*39999/2=799980000, which fits int. The implementation adds frequencies instead of multiplying two int counts. For a general larger input contract, the return type and bound would need reconsideration.

## Cost and alternatives

Expected time is O(n) under adequate hash dispersion, retained storage O(u) for u canonical types. In this official 1..9 domain u<=45. A direct small array using 10*low+high or a 10 by 10 table is also exact because the face bounds prove each decimal digit fits. It uses constant domain storage and deterministic O(n) time. The record map is chosen to teach canonical composite keys without depending on that special small alphabet.

Do not describe a decimal face encoding as safe for arbitrary coordinates. Do not increment before reading c, which would count a self-pair. Do not count only duplicate types. Do not mutate or sort whole domino arrays merely to sort two scalar fields.

## Checks and revision

Tests compare pair enumeration, repeat calls on one solver, check no input mutation and include 40000 identical dominoes. Empty arrays return 0 as a local extension; null and malformed rows are outside the native official-domain contract. Duplicate dominoes are the main case, not an error.

Why does canonical equality exactly match rotation? Why add the earlier frequency before increment? When would a small direct table beat a map? Compare [874](robot-874.md), where pair order is essential, and use the [practice hints](../problem-sets/custom-key-practice.md) before reading this solution.
