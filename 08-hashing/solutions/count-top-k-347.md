# Top K Frequent Elements

[Official problem](https://leetcode.com/problems/top-k-frequent-elements/) | [Hashing](../README.md) | [Practice](../problem-sets/frequency-counting-practice.md)

This is an original explanation and implementation against the verified official contract. No online acceptance or personal solve claim is made.

## Count first, then rank

A map counts each integer. That alone does not identify the k largest frequencies. Create buckets indexed from zero through n. Put each distinct key into the bucket equal to its count. Scan from n down to one. Every key in a higher bucket is at least as frequent as any key still in a lower bucket. Therefore stopping after k emissions selects a valid top-k set.

For `[1,1,1,2,2,3]`, bucket three contains 1, bucket two contains 2 and bucket one contains 3. With k two, emit 1 and 2. The source array is not changed. The official contract allows any result order and guarantees a unique answer set. Extra tied inputs in the tests accept any selected key whose count is at least every excluded key's count.

A baseline sorts distinct count entries after counting, taking expected O(n+d log d) time with hash qualifications. This can become O(n log n), which does not meet the required better-than-n-log-n bound. Frequency buckets avoid comparison sorting because counts are bounded integers.

The implementation initializes n+1 bucket references, allocates lists only for occupied counts and visits at most n bucket indices and d stored keys. Time is expected O(n+d), space O(n+d), including buckets and map. Hash operation claims require proper dispersion and bounded key work. Iterating the fresh normally grown map costs capacity plus d; its capacity is O(d+1) for this build. This count-indexed array is not the same representation as a key-indexed frequency table.

![Diagram: count-top-k-347-invariant](../diagrams/count-top-k-347-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 1,1,1,2,2,3<br/>Select two keys"] --> B["Counts 1:3, 2:2, 3:1"]
 B --> C["Bucket 3 holds key 1<br/>Bucket 2 holds key 2"]
 C --> D["Scan counts high to low<br/>Emit 1, then 2"]
 D --> E["Two keys emitted<br/>No excluded key ranks higher"]
```

</details>

## Native Java

The [standalone class](../native/count-top-k-347/Solution.java) uses the official Java signature. Its adapter changes only package and class identity for JUnit. Inputs outside the stated alphabet or k range are not a reusable validation promise.

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int value : nums) frequency.put(value, frequency.getOrDefault(value, 0) + 1);
        List<List<Integer>> buckets = new ArrayList<>(nums.length + 1);
        for (int i = 0; i <= nums.length; i++) buckets.add(null);
        for (var entry : frequency.entrySet()) {
            int count = entry.getValue();
            if (buckets.get(count) == null) buckets.set(count, new ArrayList<>());
            buckets.get(count).add(entry.getKey());
        }
        int[] result = new int[k];
        int used = 0;
        for (int count = nums.length; count > 0 && used < k; count--) {
            List<Integer> group = buckets.get(count);
            if (group == null) continue;
            for (int value : group) {
                result[used++] = value;
                if (used == k) break;
            }
        }
        return result;
    }
}
```

## Independent checks

Run `mvn -pl 08-hashing -am clean verify`. FrequencyPracticeTest contains official examples, randomized comparisons with a different oracle and long or endpoint cases. The original native class also compiles in isolation. Counting and the additional ranking or window invariant are checked separately.
