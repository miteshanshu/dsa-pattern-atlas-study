# 1995, preserve the special quadruplet order

The [official Easy problem](https://leetcode.com/problems/count-special-quadruplets/) asks how many a<b<c<d satisfy nums [a]+nums [b]+nums [c]=nums [d]. Values are 1..100 and n is 4..50. I keep the original array unchanged. Sorting [6,1,2,3] would manufacture an answer that does not exist in that original order.

## Baseline and better state

Four increasing loops directly check the relation. That takes Theta(n to the fourth) primitive work and constant extra state, and it is usable as an independent oracle for this small domain. The optimized equation is nums [a]+nums [b]=nums [d]-nums [c]. I need frequencies, not a set, because equal-valued suffix pairs can name different positions.

Walk second b from n-3 down to 1. Before querying this b, insert every difference for c=b+1 and d>c. Previous iterations already inserted all pairs with c>b+1. The table now holds exactly every b<c<d pair. For each a<b, add the frequency of nums [a]+nums [b]. The temporal boundary certifies disjoint indices and the correct order without an overlap check.

![Diagram: 1995, preserve the special quadruplet order](../diagrams/special-1995.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk second index b from right to left"] --> B["Add pairs c=b+1,d>c"]
 B --> C["Store frequency of nums[d]-nums[c]"]
 C --> D["For a before b, query nums[a]+nums[b]"]
 D --> E["All stored c exceed b; no index overlap"]
 E --> F["Decrease b; retain older legal suffix pairs"]
```

</details>

[Editable source](../diagrams/special-1995.mmd).

## Complete native Java

```java
class Solution {
    public int countQuadruplets(int[] nums) {
        // Original order matters. Sorting would change the permitted positions.
        int[] differences = new int[201];
        int answer = 0;
        for (int second = nums.length - 3; second >= 1; second--) {
            int third = second + 1;
            for (int fourth = third + 1; fourth < nums.length; fourth++)
                differences[nums[fourth] - nums[third] + 100]++;
            for (int first = 0; first < second; first++) {
                int sum = nums[first] + nums[second];
                if (sum <= 100) answer += differences[sum + 100];
            }
        }
        return answer;
    }
}
```

## Detailed trace

For [1,1,1,3,5], begin b 2, c 3. Insert difference 5-3=2 once. Queries a 0 and a 1 both have sum 2, so add 2. Next b 1, c 2. Insert differences 3-1=2 and 5-1=4. Together with the earlier difference 2, the table now has difference 2 twice and difference 4 once. Query a 0 gives sum 2 and adds 2. Total 4.

The two additions at b 2 select distinct a positions. The two at b 1 select distinct c, d suffix pairs. No quadruplet appears at two different b positions. On [3,3,6,4,5], every queried pair sum misses its legal suffix differences, so the result is 0.

## Correctness and bounds

Take a valid a<b<c<d. When b is processed, the pair(c, d) is in the table, and its difference equals nums [a]+nums [b], so that selection is counted. Conversely, every credited frequency comes from a stored c, d with b<c<d, and the query fixes a<b. It is a legal selection. Each selection has one b, a query and one stored c, d occurrence, so it is counted once.

There are O(n squared) difference insertions and pair queries. The 201-cell table covers differences-99..99 at offset 100. Pair sums range 2..200. A sum above 100 cannot match a difference, so it is skipped; the sum 100 lookup is harmless because no legal difference 100 exists. This table is valid only for the official positive domain. General integers require different bounds or a map and widened arithmetic.

The final answer is at most choose(50,4)=230300, safely int. Each difference frequency is also bounded by the number of suffix pairs. Auxiliary space is O(1) for the fixed official value range, not a general unbounded-value promise. The input is read only. Native null and invalid-domain behavior are not part of the official contract.

## Edge cases and mistakes

Repeated values are different positions. Keep their frequencies. Add the newly legal c=b+1 suffix pairs before querying b; forgetting that step loses solutions, while including c=b reuses the second position. Reset state per call. Do not sort or silently replace the ordered equation with total sum equality.

All three official examples and 30000 seeded original-order cases pass an independent four-loop oracle. The 50-element boundary case and repeated calls pass. The [practice hints](../problem-sets/two-anchor-quadruples-practice.md) lead to this state gradually. Explain why old suffix pairs remain legal after b decreases before looking at the code again.

[Chapter](../README.md) | [Repository](../../README.md)
