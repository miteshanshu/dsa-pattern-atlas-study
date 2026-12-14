# Fruit 904 is exactly a two-type budget

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Contract and reduction

Official Medium [Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/) has 1 through 100000 trees, with fruit types from 0 through n-1. Each basket holds one type with unlimited copies. Starting at any tree and taking every following tree until a type cannot fit is exactly a longest contiguous range with at most two distinct values.

## Baseline and optimized reasoning

For each start, count types while extending until a third appears. Expected quadratic visits are possible. The optimized map maintains live positive counts and repairs until at most two keys remain. Every expired start already contains a third type and remains unusable under future extension. The settled suffix is the longest valid range ending here; comparing its length covers the optimum.

For [1, 2, 3, 2, 2], the first 3 expires 1, leaving [2, 3]. The later 2 copies extend that two-type suffix to length 4. Official examples [1, 2, 1], [0, 1, 2, 2] and [1, 2, 3, 2, 2] return 3, 3 and 4. Copies do not spend new basket types.

## Costs and mistakes

Each position enters once and expires at most once. Expected time O(n), transient support at most three keys, O(1) with this fixed two-type budget. Input is read-only. Returning a length avoids an output slice. A set without counts cannot know whether an expired copy frees a basket. The nonempty official input differs from the reusable core's valid empty input.

## Original ordinary Java class

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer,Integer> counts = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < fruits.length; right++) {
            counts.put(fruits[right], counts.getOrDefault(fruits[right], 0) + 1);
            while (counts.size() > 2) {
                int old = fruits[left++], next = counts.get(old) - 1;
                if (next == 0) counts.remove(old);
                else counts.put(old, next);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
```

The matching packaged adapter and independent checks use the same method body. These are local validations, not an online verdict. Return to the [practice route](../problem-sets/distinct-budget-practice.md).

## Visual explanation

![Diagram: Fruit 904 is exactly a two-type budget](../diagrams/distinct-budget-fruit-904.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Fruit type repeats do not spend baskets"] --> B
 B["Add incoming type count"] --> C
 C["Third type violates two-basket budget"] --> D
 D["Expire until one type reaches zero"] --> E
 E["Measure repaired contiguous suffix"]
```

</details>

[Editable diagram source](../diagrams/distinct-budget-fruit-904.mmd).
