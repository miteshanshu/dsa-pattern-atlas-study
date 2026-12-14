# Sort Array by Increasing Frequency

[Official statement](https://leetcode.com/problems/sort-array-by-increasing-frequency/) | [Main note](../notes/10-sort-by-frequency.md) | [Chapter](../README.md)

Native difficulty: Easy. Original local implementation, no online submission claim.

![Diagram: Native output contract](../diagrams/frequency-array-1636.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 2, 3, 1, 3, 2"] --> B["Counts: 2:2, 3:2, 1:1"]
 B --> C["Lowest count first<br/>Key 1 precedes keys 2 and 3"]
 C --> D["Count 2 tie<br/>Higher key 3 precedes key 2"]
 D --> E["Expand: 1, 3, 3, 2, 2"]
```

</details>

## Frequency ascending, value descending

The output key is `(count ascending,value descending)`. I finish all counts before sorting distinct values. For `[2,3,1,3,2]`, counts are 2:2,3:2,1:1. Key 1 comes first. Keys 2 and 3 tie, so 3 comes before 2. Expanding gives `[1,3,3,2,2]`.

The direct alternative counts each candidate repeatedly and insertion-sorts groups, O(n²) time. The implementation below builds a HashMap once, then sorts u keys. Each comparator call reads two already final counts. There is no mutation during sorting, so the comparison relation stays fixed. Integer.compare avoids overflow for the generic signed-key reasoning, even though the native limits are only-100..100.

## Why it works

Counting preserves the exact input multiset. The comparator puts every lower-count key before every higher-count key, and every larger tied key before every smaller tied key. Emitting all copies of each key preserves counts and makes all equal values contiguous. The result therefore matches the statement's complete ordering.

Expected O(n+u log u) time includes counting, sorting and n writes. Extra live map/list/sort memory is O(u); returned output is O(n). A 201 entry count array is a valid alternative for the native range. This solution uses HashMap so the mapped technique is visible and does not silently assume the same bounded range in the general library.

## Edge cases and checks

All equal returns the same values in a new array. All distinct sorts values descending because frequencies all equal 1. Negative values follow the same comparison. The input is unchanged. Tests check the 3 official examples and 16000 seeded arrays against independent direct selection, including input ownership. Native bounds require nonempty arrays; empty/null behavior outside those bounds is not an additional judge guarantee.

## Hints and mistakes

Count first. Compare frequency before value. Reverse only the value tie here. Do not reverse the whole comparator just to change one key, and do not assume map order gives a valid tie. [Practice](../problem-sets/frequency-order-practice.md) has staged hints. [General library](../src/main/java/atlas/sorting/FrequencyOrdering.java) handles both frequency directions and first-appearance grouping.

## Runnable native class

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
class Solution {
    public int[] frequencySort(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : nums) counts.merge(value, 1, Integer::sum);
        List<Integer> keys = new ArrayList<>(counts.keySet());
        keys.sort((a, b) -> {
            int byCount = Integer.compare(counts.get(a), counts.get(b));
            return byCount != 0 ? byCount : Integer.compare(b, a);
        });
        int[] result = new int[nums.length];
        int next = 0;
        for (int key : keys)
            for (int i = 0; i < counts.get(key); i++) result[next++] = key;
        return result;
    }
}
```

The [standalone source](../judge/frequency-order-1636/Solution.java) and compiled adapter have the same method bodies.
