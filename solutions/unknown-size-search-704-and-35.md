# Keep free known-array solutions and hidden-reader teaching distinct

[Lesson](../06-searching-algorithms/notes/12-search-in-infinite-sorted-array.md) · [Repository](../README.md)

![Diagram: Keep free known-array solutions and hidden-reader teaching distinct](diagrams/unknown-size-search-704-and-35.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
A["704: find lower bound in known array"] --> B["Index within length and equal? Return index"]
 B --> C["Otherwise return -1"]
 C --> D["35: return lower bound directly"]
 D --> E["Hidden reader: add exponential discovery first"]
 E --> F["Validation wrapper costs O(n); fast core trusts order"]
```

</details>

## 704: narrow first, then require equality

Use low=0 and high=nums.length as a half-open interval. All indices below low are below target; high is an exclusive boundary for remaining candidates. When nums[mid] is at least target, it may be the first match, so keep it through high=mid. Otherwise discard through mid. On convergence, the returned lower bound may equal length; check that before reading the array.

```java
class Solution {
    public int search(int[] nums, int target) {
        int low = 0, high = nums.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] < target) low = mid + 1;
            else high = mid;
        }
        return low < nums.length && nums[low] == target ? low : -1;
    }
}
```

The official examples return 4 for target 9 and -1 for target 2 on -1,0,3,5,9,12. The algorithm is O(log n) time and O(1) auxiliary space under the official sorted unique input promise. It does not do a linear validation pass.

## 35: the lower bound is the answer

The same interval rule returns 2,1 and 4 for targets 5,2 and 7 on 1,3,5,6. Unlike 704, absence is not -1: the insertion position is the required result.

```java
class Solution {
    public int searchInsert(int[] nums, int target) {
        int low = 0, high = nums.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] < target) low = mid + 1;
            else high = mid;
        }
        return low;
    }
}
```

This also takes O(log n) time and O(1) auxiliary space. The standalone classes compile separately and have exact official signatures. They intentionally use known length, because hiding length in these official contracts would add an artificial interface.

## Complete hidden-reader version

The original [UnknownSizeSearch](../06-searching-algorithms/src/main/java/atlas/searching/UnknownSizeSearch.java) combines exponential discovery with lower bound over a tagged reader. The [pattern](../patterns/exponential-bracketing-then-lower-bound.md) is the correctness explanation. Its checked free-practice adapters copy and validate input in O(n), so their end-to-end time is linear even though the core search uses logarithmic reads.

No 702 implementation is presented as official-signature verified, because only its paid metadata was available from the official source. The local reader exercise covers the full technique without that claim. No online acceptance or personal solve history is claimed.
