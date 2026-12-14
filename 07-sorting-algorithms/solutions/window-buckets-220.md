# Contains Duplicate III, value cells inside an index window

[Sorting chapter](../README.md) | [Repository root](../../README.md) | [Practice](../problem-sets/bucket-contract-practice.md)

[LeetCode 220](https://leetcode.com/problems/contains-duplicate-iii/) is Hard. The result is existence of distinct positions with index distance at most indexDiff and value distance at most valueDiff. Native length is 2 through 100000, values are -1000000000 through 1000000000, indexDiff is 1 through length and valueDiff is 0 through 1000000000. The required method returns boolean.

## Start with legal pairs

The direct baseline tests each new value against up to indexDiff earlier values, using long subtraction. It costs O(n*min(n,indexDiff)) time and O(1) extra space. An ordered-window tree is another option, with O(log w) search and update time for active window size w. Bucketing instead groups values into cells of width valueDiff+1.

Use mathematical floor division, not Java truncating division. In one cell, any two integer values differ by at most width-1, exactly valueDiff. If a new value shares an occupied cell, return true. Otherwise only the immediately adjacent cells can hold a qualifying value. Values at least two cells away differ by at least width+1, exceeding valueDiff. Neighbor membership alone is not sufficient, so check the actual long difference.

## The active-window invariant

Before processing index i, the map contains earlier positions from max(0,i-indexDiff) through i-1, unless a qualifying pair already returned. It contains at most one value per cell, because a second active value in a cell would have returned true immediately. Query before insertion to avoid matching the value with itself. Insert the new value, then remove i-indexDiff when that position has had its last legal comparison. The next iteration now has exactly the next legal range.

## Trace signed cells and expiry

For `[1,2,3,1]`, indexDiff=3 and valueDiff=0, width is one. Before the last 1, the first 1 remains inside the legal window. Same-cell lookup returns true. For `[1,5,9,1,5,9]` with indexDiff=2 and valueDiff=3, width is four. Values just outside the active index range are evicted, and neighboring-cell differences exceed three, so the answer is false.

With width two, -1 belongs to cell -1 and 1 belongs to cell 0. Their actual difference is two, so valueDiff=1 must reject them. Truncating both into cell zero would produce a false positive. The library uses Math.floorDiv on long values. Width is widened before adding one, and differences are long.

## Cost and scope

There are a constant number of HashMap operations per input. Under the ordinary expected constant-time hash-operation model, total time is O(n), with O(min(n,indexDiff)) active storage. This is not a worst-case hash-table guarantee and does not assume uniformly distributed numeric input. The map uses HashMap hashing internally, while the bucket key preserves local numeric distance. Those are different ideas.

No per-bucket sorting occurs. The output asks whether a pair exists, so one representative and neighboring-cell checks suffice. This is a boundary application of Value Distribution, not full bucket sort and not completion of a later window or hashing source row. Test zero valueDiff, negative boundaries, distances exactly at both limits, expired duplicates and differences near two billion.


![Diagram: window-buckets-220](../diagrams/window-buckets-220.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["At index i<br/>Only earlier legal indices active"] --> B["Floor-divide value by valueDiff+1"]
 B --> C["Check same cell<br/>Return true if occupied"]
 C -->|No match| D["Otherwise inspect neighbor cells<br/>Check actual long differences"]
 D --> E["If no pair, insert current<br/>Then evict i-indexDiff"]
 E --> F["Next iteration has exact legal window<br/>No local sorting"]
```

</details>

## Java implementation

```java
import java.util.HashMap;
import java.util.Map;
class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        long width = (long) valueDiff + 1;
        Map<Long, Long> window = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            long value = nums[i], bucket = Math.floorDiv(value, width);
            if (window.containsKey(bucket)) return true;
            Long left = window.get(bucket - 1), right = window.get(bucket + 1);
            if (left != null && value - left <= valueDiff) return true;
            if (right != null && right - value <= valueDiff) return true;
            window.put(bucket, value);
            if (i >= indexDiff) window.remove(Math.floorDiv((long) nums[i - indexDiff], width));
        }
        return false;
    }
}
```

Read the [main note](../notes/09-bucket-sort.md) for the complete distribution and local-sort pipeline. Local oracle checks establish behavior within the tested domains, not online judge acceptance.
