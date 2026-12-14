# 135. Candy: when a local constraint needs both directions

[Practice](../07-sorting-algorithms/problem-sets/wave-practice.md) | [Wave comparison](../comparisons/wave-contracts-and-local-repair.md) | [Repository](../README.md)

[Official problem](https://leetcode.com/problems/candy/), Hard/free, checked 25 November 2026. Every child needs at least one candy, and a higher-rated child needs more candies than each lower-rated adjacent child. Minimize the total. Ratings stay fixed. The Java starter is `int candy(int[] ratings)`. Official examples `[1,0,2]` and `[1,2,2]` require 5 and 4.

This is a transfer exercise for local ordering, not a disguised wave-sort problem. Swapping ratings changes the question. A slow correct baseline starts every allocation at one and repeatedly raises any child violating a lower-rated neighbor. Strict rating increases form an acyclic dependency relation, so repeated relaxation terminates at minimal lower bounds. Multiple sweeps can cost quadratic time on an adversarial order. A factorial assignment search is unnecessary.

![Diagram: Two directional lower bounds](../07-sorting-algorithms/diagrams/wave-candy-135.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Ratings stay fixed: 1, 0, 2<br/>Every allocation starts at 1"] --> B["Left-neighbor lower bounds<br/>Candies: 1, 1, 2"]
 B --> C["Add right-neighbor requirements<br/>Candies: 2, 1, 2"]
 C --> D["Both directions satisfied<br/>Minimum total: 5"]
```

</details>

The left pass stores the minimum candies forced by the immediate left neighbor and its rising run. The right pass enforces the symmetric requirement, using the maximum when the left pass already requires more. For `[1,0,2]`, left bounds are `[1,1,2]`. The right pass raises the first child to 2, giving `[2,1,2]` and total 5. For `[1,2,2]`, equality needs no extra candy, so `[1,2,1]` totals 4.

Every valid allocation is at least each left-run lower bound by induction along the run. It is also at least each right-run bound. Their pointwise maximum is therefore a lower bound for every valid allocation. It satisfies both neighbor rules: when one rating is higher, either its directional bound supplies the needed increment or an even larger opposite-direction bound already does. Thus the combined assignment is feasible and no feasible assignment can have a smaller total.

```java
import java.util.Arrays;

class Solution {
    public int candy(int[] ratings) {
        int[] needed = new int[ratings.length];
        Arrays.fill(needed, 1);
        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > ratings[i - 1]) needed[i] = needed[i - 1] + 1;
        }
        for (int i = ratings.length - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) needed[i] = Math.max(needed[i], needed[i + 1] + 1);
        }
        int total = 0;
        for (int count : needed) total += count;
        return total;
    }
}
```

Both passes and the final sum are linear, so time is O(n); the allocation array is O(n). Ratings are unchanged. Under the official maximum length 50000, the largest possible total is the monotone-run triangular value 1250025000, within signed int. For a broader API use a long sum rather than assuming arbitrary lengths fit. Equal ratings impose no order; singleton output is one; a fully decreasing run is the important case a left-only pass misses.

Tests compare against independent repeated-relaxation oracles, check both official examples and mixed slopes, and exercise the 50000 increasing bound. The point of this problem is recognizing that local constraints do not automatically permit one-pass swapping. No later greedy source row is counted from this preview. No online acceptance claim.
