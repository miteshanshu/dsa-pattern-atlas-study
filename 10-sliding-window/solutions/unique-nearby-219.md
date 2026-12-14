# Nearest previous equality decides a distance bound

[Chapter](../README.md) | [Repository](../../README.md)

## Current official contract

Easy 219 asks whether distinct indices i and j hold equal values with abs(i-j) <= K. Length is 1 through 100,000; values range from minus one billion to one billion; K can be zero through 100,000. The Java starter returns boolean. Official examples [1,2,3,1],3 and [1,0,1,1],1 return true; [1,2,3,1,2,3],2 returns false.

## Recognition and proof

A global membership set detects equality but loses distance. At current right, the latest previous equal position minimizes the positive distance among all earlier equal positions. If it is within K, return true. If it is too far, every earlier equal copy is even farther. Store right for the next query. The put operation returns the old position, so no second historical structure is needed.

For [1,0,1,1] with K=1, the 1 at index 2 is too far from index 0. Updating last to 2 is necessary. The final 1 then has distance one and succeeds. K=0 always fails because previous and current indices are distinct. There is no need to take an absolute value when scanning in increasing order.

## Cost and limits

Expected time is O(n) and storage O(D) historical distinct keys, not O(K). Current valid indices keep right-previous within int range, and values are never subtracted. Input is not modified. Early success is part of the judge's valid-input contract, not a reusable whole-input validator. An expiry-bounded set is a valid alternative if live-memory limits matter.

## Complete native Java 17 class

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> last = new HashMap<>();
        for (int right = 0; right < nums.length; right++) {
            Integer previous = last.put(nums[right], right);
            if (previous != null && right - previous <= k) return true;
        }
        return false;
    }
}
```

[Native file](../native/nearby-219/Solution.java) and [exact packaged adapter](../src/main/java/atlas/window/practice/uniquesubstring/Nearby219.java) differ only in package/class declarations. The [practice tests](../src/test/java/atlas/window/UniqueSubstringPracticeTest.java) check current examples, independent references, numeric limits and unchanged input. Local execution is not an online judge verdict.


## Visual explanation

![Diagram: Nearest previous equality decides a distance bound](../diagrams/unique-nearby-219.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Read current value] --> B[Recover nearest previous equal index]
 B --> C[If distance is at most K return true]
 C --> D[Otherwise keep current index as latest]
 D --> E[Continue or return false]
```

</details>

[Editable diagram source](../diagrams/unique-nearby-219.mmd).
