# 220 Contains Duplicate III

[Practice](../problem-sets/find-duplicates-practice.md) | [Main note](../notes/04-find-duplicates.md) | [Repository](../../README.md)

[Official statement](https://leetcode.com/problems/contains-duplicate-iii/), Hard. Find distinct indices whose distance is at most indexDiff and whose value difference is at most valueDiff. The official bounds make both limits nonnegative, with indexDiff at least 1.

Exact duplicate lookup solves only the special case valueDiff=0. Values -4 and -1 are unequal but satisfy valueDiff=3. A quadratic baseline checks every eligible earlier index and subtracts as long to avoid overflow. Its worst-case time is O(n*min(n, indexDiff)), with O(1) auxiliary state.

For the fast method, let width=(long) valueDiff+1. Put each integer x in bucket floor(x/width). Any two integers in the same bucket differ by at most valueDiff. Close values in different buckets can only be in adjacent buckets. Buckets two or more apart have minimum difference width+1, which is too large.

![Diagram: A current value checks only its bucket and adjacent buckets](../diagrams/duplicate-range-220.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read x; compute bucket<br/>Width = valueDiff + 1"] --> B["Same bucket occupied?<br/>Return true if yes"]
 B --> C["Check adjacent buckets<br/>Verify actual long difference"]
 C --> D["No match: insert x<br/>Then expire oldest allowed index"]
```

</details>

Before processing index i, the map represents indices max(0, i-indexDiff) through i-1. Query before insertion so the current value cannot match itself. Check the same bucket and then actual differences against occupants of the two adjacent buckets. If none matches, insert the new value. Afterward remove index i-indexDiff when it exists. That index was allowed for this query but must not remain for the next one.

Only one occupant is needed per bucket. If a second active value entered the same bucket, the method would already return true. On a no-match execution there cannot be two active values in one bucket. Removing the old value's bucket therefore does not accidentally remove a newer replacement.

On [1, 9, 1], indexDiff=1, valueDiff=0, the first 1 has expired before the last 1 is checked, so return false. With indexDiff=2, it remains eligible and the last arrival returns true. With [-4,-1], width 4 places -4 in bucket -1 and -1 in bucket -1, and returns true. Floor division is required; truncating negative quotients toward zero does not describe these integer intervals correctly.

Java source: [native Solution](../native/duplicate-range-220/Solution.java). Width construction and differences use long. A subtraction in int could overflow before Math.abs sees it. For integer extremes, the mathematical difference can exceed Integer.MAX_VALUE even though both inputs are ints.

Expected time is O(n) under well-dispersed hashing, with O(min(n, indexDiff)) stored entries asymptotically. The query/insertion step can briefly hold indexDiff+1 entries before expiry. A balanced ordered set can instead search for a ceiling value in O(log indexDiff) per arrival. That is a useful deterministic comparison, not an exact HashSet lookup.

Tests compare the bucket method with all eligible pairs on 10000 seeded inputs, including negative values, wide differences, index-boundary equality and integer extremes. The general adapter returns false for nonpositive indexDiff or negative valueDiff; those defensive extensions are outside the official valid-input contract.

## Java implementation

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        if (indexDiff <= 0 || valueDiff < 0) return false;
        long width = (long) valueDiff + 1;
        Map<Long, Long> active = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            long value = nums[i];
            long bucket = Math.floorDiv(value, width);
            if (active.containsKey(bucket)) return true;
            Long lower = active.get(bucket - 1);
            Long upper = active.get(bucket + 1);
            if (lower != null && value - lower <= valueDiff) return true;
            if (upper != null && upper - value <= valueDiff) return true;
            active.put(bucket, value);
            // Query first: distance exactly indexDiff is still allowed.
            if (i >= indexDiff) {
                active.remove(Math.floorDiv((long) nums[i - indexDiff], width));
            }
        }
        return false;
    }
}
```
