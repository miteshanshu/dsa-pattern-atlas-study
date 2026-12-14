# Preserve the endpoint contract before choosing the implementation

[Main note](../06-searching-algorithms/notes/07-first-and-last-occurrence.md) · [Repository](../README.md)

The checked [library adapters](../06-searching-algorithms/src/main/java/atlas/searching/FirstLastOccurrenceJudge.java) validate current official domains. Standalone judge classes assume their statements' valid inputs. This matters for 34 because scanning to validate order would make total time linear. None of the classes changes the caller's array.


![Diagram: Preserve the endpoint contract before choosing the implementation](diagrams/first-last-34-and-2089.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["34: first search saves equal fallback"] --> B["Absent returns minus 1,minus 1"]
 B --> C["Present runs last search in other direction"]
 C --> D["2089: sort private clone"]
 D --> E["Lower and upper enclose equal positions"]
 E --> F["Emit half-open interval as increasing indices"]
 F --> G["Compare with independent scan and count"]
```

</details>

## 34: save equality and search for an improvement

Run first-endpoint search with saved minus one. Equality updates saved and moves high to middle. Run last-endpoint search with the opposite equality direction. Strict comparisons use sortedness to reject impossible matches. Each search halves its half-open interval, so total time is O(log(n+1)) and auxiliary space O(1). If the first search finds nothing, return [-1, -1] immediately.

On [5,7,7,8,8,10], target eight first appears at index three and last at four. Target six never sets a saved match. Empty input never reads an element. The standalone class is a new equality-aware variant; the earlier upper-bound checkpoint's 34 implementation remains unchanged.

```java
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = endpoint(nums, target, true);
        return first == -1 ? new int[]{-1, -1} : new int[]{first, endpoint(nums, target, false)};
    }
    private static int endpoint(int[] nums, int target, boolean first) {
        int low = 0, high = nums.length, saved = -1;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (nums[middle] == target) saved = middle;
            if (nums[middle] > target || (first && nums[middle] == target)) high = middle;
            else low = middle + 1;
        }
        return saved;
    }
}
```

## 2089: sorted positions, not original positions

Clone the input and sort the clone. Lower and upper boundaries surround exactly the equal values. Emit every index in that half-open interval. On [1,2,5,2,3], the sorted clone is [1,2,2,3,5]. Target two occupies [1,3), so the returned indices are [1,2]. If target is absent, both boundaries coincide and the loop emits nothing without a special invalid array read.

Sorting costs O(n log n), two searches O(log(n+1)) and emitting k positions O(k). The clone takes O(n) working storage, with O(k) output. This bound includes sorting rather than advertising only the searches.

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int first = boundary(sorted, target, false);
        int after = boundary(sorted, target, true);
        List<Integer> out = new ArrayList<>();
        for (int i = first; i < after; i++) out.add(i);
        return out;
    }
    private static int boundary(int[] values, int target, boolean strict) {
        int low = 0, high = values.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] > target || (!strict && values[middle] == target)) high = middle;
            else low = middle + 1;
        }
        return low;
    }
}
```

For this single-query problem, a better alternative counts smaller and equal values without sorting. If smaller is s and equal is k, the output is s through s+k-1. The library provides targetIndicesByCount in O(n+k) time and O(1) working counters besides output. The sorted-copy oracle independently verifies both variants over every length-one-through-seven array on four positive values and surrounding targets.


## Validation without overstating it

Tests compare exact endpoints with a full linear scan, not another binary loop. Exhaustive selected ranges, duplicate-heavy arrays, int and long extremes, empty and maximum official lengths, unchanged inputs, invalid domains and trace ownership are checked. Standalone classes are compiled with Java 17 and receive their own harnesses before publication. Passing those local checks does not mean a submission was accepted by the online judge.
