# 4Sum II

A pair-sum frequency represents all ways to choose one position from each of two arrays. I can match that summary against the other two arrays.

[Official 454, Medium](https://leetcode.com/problems/4sum-ii/) | [Practice](../problem-sets/count-pairs-practice.md) | [Repository](../../README.md)

![Diagram: four sum count 454](../diagrams/four-sum-count-454.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose every first-array a<br/>And every second-array b"] --> B["Group a plus b by frequency<br/>Retain every index-pair choice"]
 B --> C["Choose every third c and fourth d<br/>Need negative of c plus d"]
 C --> D["Add matching first-pair frequency<br/>Unique split for each tuple"]
```

</details>

## Four independent index domains

The arrays all have length n, 1<=n<=200. Choose one index from each array. Values lie in[-2^28, 2^28], and the four values must sum to zero. Equal numeric indices from different arrays are allowed because they refer to different domains. The native fourSumCount method accepts four int arrays and returns int.

Four nested loops are the straightforward correct baseline. Every tuple is visited exactly once. Time is O(n^4), auxiliary state O(1). This remains useful for tiny random tests, but not at n 200.

## Compress the first two choices

For every a from the first array and b from the second, increment the frequency of a+b. If five different index pairs have the same sum, retain count 5. A set would wrongly make them one choice.

For every c from the third array and d from the fourth, look up-(c+d). Add that frequency. Each matching first-half pair can combine with this second-half pair independently. The map can be completely built first. There is no earlier-index constraint between these separate arrays, so prefix insertion order is not needed.

Using the official example, first-half sums are-1, 0, 0, 1 with frequencies 1, 2, 1. Second-half sums are-1, 1, 2, 4. The first two second-half sums each match a first-half frequency 1, producing total 2. The two occurrences of first-half sum 0 are still retained even though this example has no second-half zero.

To prove correctness, split any valid tuple into its unique first two indices and last two indices. Their sums are opposites, so it is added during that second-half iteration. Conversely, every added first-half pair gives a zero-total tuple with the current second-half pair. The split is unique, so there is no duplicate representation of one tuple.

## Complete native Java

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        Map<Long, Integer> firstPairs = new HashMap<>();
        for (int first : nums1) {
            for (int second : nums2) {
                long sum = (long) first + second;
                firstPairs.put(sum, firstPairs.getOrDefault(sum, 0) + 1);
            }
        }
        int tuples = 0;
        for (int third : nums3) {
            for (int fourth : nums4) {
                tuples += firstPairs.getOrDefault(-((long) third + fourth), 0);
            }
        }
        return tuples;
    }
}
```

## Costs and arithmetic

Both pair enumerations contain n^2 choices. Expected time is O(n^2) with ordinary HashMap operations. Space is O(s), where s is the number of distinct first-half sums and s<=n^2. The algorithm returns a scalar rather than allocating matching tuples.

The code widens before adding and uses Long keys, so no intermediate sum or negation depends on wrapped int arithmetic. The official bounds would keep pair sums within int, but widening makes the reasoning explicit. A frequency is at most n^2<=40000. The answer is at most n^4<=1600000000, so the official int return is safe. If lengths were much larger, this return type would need review even with long keys.

Do not divide by two: array roles give the tuple its orientation. Do not skip equal numeric indices across different arrays. Do not sort or deduplicate values unless their occurrence counts remain represented. The implementation does not change any array. Unequal lengths and null inputs are outside this native problem's promises, not silently advertised extensions.

Tests compare 3000 tiny cases with four nested loops, cover extreme allowed values and all-zero length 200 arrays. The zero case returns 1600000000. A separately compiled native class passes 20000 additional cases. [Compiled adapter](../src/main/java/atlas/hashing/nativeadapters/FourSumCount454.java), [JUnit](../src/test/java/atlas/hashing/CountPairsPracticeTest.java).

Revision: explain why two equal sums need their full frequency, why no query-before-insertion rule is needed and why the index tuple cannot be counted twice.
