# Three original submissions with different boundary outputs

[Practice](../problem-sets/lower-bound-practice.md) · [Main guide](../06-searching-algorithms/notes/05-lower-bound.md)

These standalone classes assume their verified official domains. They do not import the repository library. The checked wrappers validate domains separately. Local Java 17 isolation and oracle tests support these files; no online acceptance is claimed.


![Diagram: Three original submissions with different boundary outputs](diagrams/lower-bound-35-278-and-2300.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["35 uses half-open unknown array elements"]
 N1["Its converged index is insertion position"]
 N2["278 uses closed guaranteed-answer candidates"]
 N3["Its converged version is first bad"]
 N4["2300 searches sorted private potion copy"]
 N5["Long-product boundary b gives count m minus b"]
 N6["Each submission has isolated oracle checks"]
 N0 --> N1
 N1 --> N2
 N2 --> N3
 N3 --> N4
 N4 --> N5
 N5 --> N6
```

</details>

## 35: return the insertion coordinate

Unknown elements are `[low,high)`. A qualifying middle may be the first, so retain it as high. A smaller middle rules out itself and all earlier positions. Empty unknown elements leave one possible insertion coordinate. With distinct input this also finds a present key, but the algorithm's boundary rule works on nondecreasing duplicates too.

```java
class Solution {
    public int searchInsert(int[] nums, int target) {
        int low = 0, high = nums.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (nums[middle] >= target) high = middle;
            else low = middle + 1;
        }
        return low;
    }
}
```

For `[1,3,5,6]`, target two, midpoint two has five, then midpoint one has three. Both are true. Midpoint zero has one and is false, so low becomes one. There is no equality, yet the returned coordinate is correct. Time is logarithmic in length and extra state constant. Input validation is intentionally not added to this judge method, because a whole-array distinctness scan would contradict its requested logarithmic runtime.

## 278: the API guarantees a bad candidate exists

Keep closed boundary candidates `[low,high]`, initially `[1,n]`. The first bad version remains inside. A bad middle can be the first, so high becomes middle. A good middle and everything earlier are excluded, so low becomes middle plus one. When endpoints meet, the guaranteed first bad candidate is there. This representation does not call the API at zero or construct n plus one.

```java
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1, high = n;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (isBadVersion(middle)) high = middle;
            else low = middle + 1;
        }
        return low;
    }
}
```

For n five, bad four, middle three is good, leaving `[4,5]`. Middle four is bad, leaving `[4,4]`, which returns four. For n one no API call is needed because the one candidate must be bad under the guarantee. Call count is logarithmic, auxiliary state constant. The local VersionControl test stub is outside the submission and verifies that every call stays in range. A changing API would break the stable transition assumption.

## 2300: turn one boundary into a suffix count

Sort a private potion clone. For each original spell, search the first product at least success. Positivity preserves order under multiplication. Positions from low to the end succeed, so write sorted length minus low into that spell's result slot. Each potion occurrence counts separately.

```java
import java.util.Arrays;

class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int[] sorted = potions.clone();
        Arrays.sort(sorted);
        int[] result = new int[spells.length];
        for (int i = 0; i < spells.length; i++) {
            int low = 0, high = sorted.length;
            while (low < high) {
                int middle = low + (high - low) / 2;
                if ((long) spells[i] * sorted[middle] >= success) high = middle;
                else low = middle + 1;
            }
            result[i] = sorted.length - low;
        }
        return result;
    }
}
```

With spell three and sorted potions `[1,2,3,4,5]`, threshold seven, midpoint two gives nine and is true. Midpoint one gives six and is false. Boundary two leaves three successful potions. Spell one finds no true potion and returns zero. This is not the same output contract as insertion: the boundary becomes a suffix size.

If n is spell count and m potion count, cloning costs O(m), result creation O(n), sorting costs S(m) and searches cost `O(n log(m+1))`. The Java 17 primitive sort implementation gives the usual `O(m log m)` sorting term; separate its implementation storage from the explicit m-element clone and n-element output. Search loops use constant state. Casting before multiplication supports the official maximum product 10^10 without int overflow. Both caller arrays remain unchanged, and repeated calls allocate independent results.

## Checks and proof obligations

Each standalone class is compiled in its own directory so the repeated Solution name cannot hide a dependency. The 35 harness checks 557039 distinct-array/target combinations, three examples and maximum-domain extremes. The 278 harness checks 524800 small n/bad combinations including both examples, plus maximum-int boundaries and API-call limits. The 2300 harness checks 42627 small potion-array/threshold combinations with a full nested-loop oracle, both examples and maximum-domain long products. These counts describe local checks, not platform verdicts.

The shared proof is a stable monotonic partition and a strictly shrinking candidate range. The representations differ: half-open unknown elements for 35 and 2300, closed guaranteed-answer candidates for 278. Copying an endpoint update without carrying its invariant can skip the answer or loop. State the result meaning before reusing the pattern.
