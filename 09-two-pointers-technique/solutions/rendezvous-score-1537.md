# Get the Maximum Score, join histories at common values

[Chapter](../README.md) | [Repository](../../README.md)

[Official 1537](https://leetcode.com/problems/get-the-maximum-score/) is Hard and free. The Java starter is int maxSum(int[] nums1,int[] nums2). Each input has 1..100000 strictly increasing positive values, at most 10^7. A path starts at index 0 of either input, proceeds rightward and may switch arrays only at a common value. A common value counts once. Return the best score modulo 10^9+7.

## A baseline that follows the actual choices

Recursively enumerate staying on the same path or switching after each shared value. Accumulate the current value once, then recurse from the next index on the chosen path. This is exponential in the number of rendezvous choices without memoization, and locating matching values by scan adds more work. It is a useful tiny-input oracle, not a large-input solution. A DAG view with a vertex per distinct value and consecutive-input edges gives an independent dynamic-programming model.

## Two frontier scores

leftScore is the best total of a path reaching the consumed prefix of nums1; rightScore is the corresponding total for nums2. At a smaller left head, only the left path consumes that key. It cannot connect to the current right head because inputs are strictly increasing. The smaller key will never occur later in the other array after that head. The symmetric rule advances right.

At a common key x, both candidate histories can reach the same rendezvous. Either outgoing suffix can use max(leftScore,rightScore)+x. Set both totals to that value, and consume x from both inputs. The common value is counted once, not once per input. Keeping only the best arrival is safe because every future option from the rendezvous is identical regardless of how that arrival was reached.

This is a two-path dynamic program with a merge-shaped scan. It is not the rule of taking whichever visible value is larger. Without any shared key, switching is impossible and the final answer is the better whole-array path.

## Java 17

```java
class Solution {
    public int maxSum(int[] nums1, int[] nums2) {
        int i = 0, j = 0;
        long leftScore = 0, rightScore = 0;
        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] < nums2[j]) leftScore += nums1[i++];
            else if (nums1[i] > nums2[j]) rightScore += nums2[j++];
            else {
                long joined = Math.max(leftScore, rightScore) + nums1[i];
                leftScore = joined;
                rightScore = joined;
                i++; j++;
            }
        }
        while (i < nums1.length) leftScore += nums1[i++];
        while (j < nums2.length) rightScore += nums2[j++];
        return (int) (Math.max(leftScore, rightScore) % 1_000_000_007L);
    }
}
```

## Official trace

For A=[2,4,5,8,10], B=[4,6,8,9], first consume 2 into leftScore. At 4, both totals become max(2,0)+4=6. Next consume 5 on left and 6 on right, giving 11 and 12. At 8, both become 20. Remaining 10 and 9 give 30 and 29. Return 30. The best path is [2,4,6,8,10].

The other official results are 109 for [1,3,5,7,9] and [3,5,100], and 40 for [1,2,3,4,5] and [6,7,8,9,10]. The latter has no rendezvous, so summing both arrays would invent an illegal path.

## Why modulo waits

If scores are compared after modulo, a larger true total can look smaller. For example 10^9+8 reduces to 1 while 100 stays 100. The correct choice is still the first. Keep exact long scores for every comparison and reduce only the final answer. A valid path contains at most m+n occurrences and each is at most 10^7, so its score is at most 2*10^12, safely inside long. int is not enough.

## Cost, limits and tests

Each pointer advances at most its input length. Time is O(m+n), including draining unmatched tails, with O(1) auxiliary state and no mutation. Equal values within an input are outside the official contract; do not silently apply the unique-rendezvous proof to duplicates. Negative weights or the ability to stop early would change the baseline and path assumptions.

Tests compare thousands of cases with a separate value-DAG oracle, all official examples and maximal-length large totals. A separate tiny exhaustive oracle enumerates the actual stay/switch paths rather than repeating this recurrence. No online accepted verdict is claimed. [Practice](../problem-sets/merge-frontier-practice.md) and [ownership](../patterns/merge-pointer-ownership.md) connect this application to the source merge pattern without pretending it emits a merged array.


## Diagram

![Diagram: rendezvous-score-1537](../diagrams/rendezvous-score-1537.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before shared 4<br/>Left score 2, right score 0"] --> B["At 4 join histories<br/>Both scores 6"]
 B --> C["Separate segment<br/>Left adds 5, right adds 6"]
 C --> D["At 8 join best 12 plus 8<br/>Both scores 20"]
 D --> E["Final tails 10 and 9<br/>Choose 30 over 29"]
```

</details>
