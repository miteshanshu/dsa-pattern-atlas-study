# Count Number of Pairs With Absolute Difference K

A positive gap gives two possible earlier values. I count both, then record the current value.

[Official 2006, Easy](https://leetcode.com/problems/count-number-of-pairs-with-absolute-difference-k/) | [Practice](../problem-sets/count-pairs-practice.md) | [Repository](../../README.md)

![Diagram: difference pairs 2006](../diagrams/difference-pairs-2006.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Current x; positive gap k<br/>Two distinct partner keys"] --> B["Count earlier x minus k<br/>And earlier x plus k"]
 B --> C["Add both frequencies<br/>All matches use earlier positions"]
 C --> D["Record x after querying<br/>No self-pair"]
```

</details>

## Contract and baseline

Count index pairs i<j with absolute difference k. The current official contract has 1<=n<=200, 1<=nums[i]<=100 and 1<=k<=99. It asks for a count, not distinct value pairs. The Java starter is countKDifference(int[] nums, int k), returning int. No online acceptance is claimed.

The direct method visits all i<j pairs and compares the absolute difference. This takes O(n^2) time and O(1) state. The independent test oracle widens before subtraction, even though the official values are small. It is useful for checking the frequency implementation.

## Keep the same prefix, change the partner rule

Before processing x, earlier[v] counts positions below the current index with value v. The equation |v-x|=k has two solutions, v=x-k and v=x+k. Because k>0, they cannot be the same key. Add both frequencies, then record x. All matches are earlier positions, so no self-pair enters the count.

For [1, 2, 2, 1] and k 1, the first 1 adds 0. The first 2sees one 1 and adds 1. The next 2 also sees that one 1 and adds 1. The final 1 sees two earlier 2s and adds 2. Total 4. Two equal 2s do not match each other because their gap is zero.

Every valid pair has a unique later index. At that index its earlier value appears in exactly one of the two lookups. Therefore it is added once. No value outside those two keys can satisfy the gap. Recording x after the lookup preserves the next prefix.

## Complete native Java

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int countKDifference(int[] nums, int k) {
        Map<Integer, Integer> earlier = new HashMap<>();
        int pairs = 0;
        for (int value : nums) {
            pairs += earlier.getOrDefault(value - k, 0);
            pairs += earlier.getOrDefault(value + k, 0);
            earlier.put(value, earlier.getOrDefault(value, 0) + 1);
        }
        return pairs;
    }
}
```

## Costs, bounds and mistakes

Expected time is O(n), using ordinary HashMap dispersion, with O(u) entries for u distinct values. Under this contract u<=100. The maximum number of unordered pairs is 200&#42;199/2=19900, so int can hold the result. Keys x-k and x+k lie within[-98, 199], so these particular subtractions and additions are also safe in int. These bounds belong to the official problem, not every possible library extension.

If k were 0, both lookups would address x and double the valid earlier matches. A general nonnegative-gap method would branch once for zero. The native implementation relies on the actual positive-k promise instead of claiming that extension. Negative k, null input and out-of-range values are outside the official contract.

Storing only presence loses duplicate choices. Updating before querying risks a self-pair when the contract changes to zero. Scanning full frequencies with both positive and negative directions needs a different double-count proof. The prefix version has no final division.

JUnit compares 5000 random valid inputs against all index pairs and checks input bytes. A separately compiled native class passes 20000 additional independent cases. See the [adapter](../src/main/java/atlas/hashing/nativeadapters/DifferencePairs2006.java) and [tests](../src/test/java/atlas/hashing/CountPairsPracticeTest.java). Revision: prove why two keys are disjoint, then explain what must change at k=0.
