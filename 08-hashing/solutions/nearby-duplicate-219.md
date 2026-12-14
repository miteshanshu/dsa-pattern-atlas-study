# 219. Contains Duplicate II, a distance window

[Hashing](../README.md) | [Repository root](../../README.md)

## What the judge asks

[Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) is Easy. The current Java signature is `boolean containsNearbyDuplicate(int[] nums, int k)`. Input length is 1 to 100000, values may be negative, and k is 0 to 100000. We need two distinct equal-valued positions whose index distance is at most k. The array is not modified.

I query only earlier positions before inserting the current one. This prevents a position from matching itself. Before querying right, retain indices `[max(0,right-k),right)`. That interval has at most k positions, while a range containing both the old and incoming positions can span k+1 positions. Calling this simply a width-k candidate subarray would hide an off-by-one.

![Diagram: 219. Contains Duplicate II, a distance window](../diagrams/nearby-duplicate-219.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Incoming index 3, value 1<br/>distance bound 2"]
 A --> B["Previous allowed positions<br/>indices 1 and 2 only"]
 B --> C["Old value 1 at index 0<br/>already expired"]
 C --> D["No match in 2 3<br/>do not report a duplicate"]
```

</details>

[Editable source](../diagrams/nearby-duplicate-219.mmd).

## From the pair baseline to retained history

The direct solution tests each pair i<j and checks equality plus j-i<=k. It takes O(n²) time in the worst case and O(1) auxiliary space. Restricting j to the next k positions gives O(n*min(n,k)) checks. There is no reason to revisit all those pairs if we only need existence.

At right, expire `right-k-1` when right>k. The remaining ledger is the allowed earlier interval. If the incoming value is already present, return true. Otherwise insert it and proceed. The map uses counts for explicit expiry. Until a return occurs, all retained values are unique, so the inserted count is 1. A set would also work under that early-return invariant, but it would not justify the same deletion rule in a program reporting all arbitrary fixed windows.

## Original native implementation

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> live = new HashMap<>();
        for (int right = 0; right < nums.length; right++) {
            if (right > k) {
                int outgoing = nums[right - k - 1];
                int remaining = live.get(outgoing) - 1;
                if (remaining == 0) live.remove(outgoing);
                else live.put(outgoing, remaining);
            }
            if (live.containsKey(nums[right])) return true;
            live.put(nums[right], 1);
        }
        return false;
    }
}
```

The [native file](../native/nearby-duplicate-219/Solution.java) is standalone for the judge contract. The [runnable adapter](../src/main/java/atlas/hashing/adapters/windowdistinct/NearbyDuplicate219.java) changes only package and class name. The [general helper](../src/main/java/atlas/hashing/DistinctWindowPractice.java) additionally rejects negative distance and null input.

## Dry run and correctness

For `[1,2,3,1]`, k=2, the queried history at right 3 must be positions 1 and 2. Position 0 expires before the query, so the new 1 does not match it. Return false. With k=3, position 0 remains and the method returns true. With k=0, every previous position expires before the next query, so no two different indices can qualify.

Inductively, expiry removes exactly the one index that has just become too old. A live matching key witnesses an earlier equal value within distance k, so a true result is sound. If a valid pair exists, its earlier index is still retained when the later index is queried, unless the method already found another valid pair. Thus a false result means no allowed equal pair exists.

## Costs, edge cases and revision

Each position enters once and expires at most once. Expected time is O(n) under normal hash dispersion; early success can stop sooner. Auxiliary storage is O(min(n,k+1)) including the just-inserted position between iterations. No output collection is allocated. The input and previous method calls do not share mutable state.

Test `[1,0,1,1]`,k=1 which returns true at the final adjacent 1 s. Test `[1,2,3,1,2,3]`,k=2 which returns false. A gap equal to k is included, so expire right-k-1, not right-k. Query before insertion or every nonempty input would match itself. The official constraints allow k=0, unlike the positive-width core count API.

The [practice ladder](../problem-sets/window-distinct-practice.md) compares this distance window with a [fixed-width sum](distinct-sum-2461.md). The state geometry is the part to remember, not the variable name k.
