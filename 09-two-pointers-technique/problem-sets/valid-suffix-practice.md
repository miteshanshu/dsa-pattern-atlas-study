# Practice the contribution before the implementation

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/19-count-subarrays-under-valid-constraints.md)

## Two verified contracts, two different states

These exercises practise the same valid-start family, but they do not use the same arithmetic state. The first tracks a positive product. The second tracks a positive sum and a length-dependent score. Read the official input promises before opening the implementation. Changing the input domain changes the proof.

Medium [713. Subarray Product Less Than K](https://leetcode.com/problems/subarray-product-less-than-k/) asks for contiguous ranges whose product is strictly below k. The current official input has 1 to 30,000 values, each from 1 to 1,000, and k from 0 to 1,000,000. The required Java method returns int. It practises suffix counting, exact factor removal, threshold guards and an arithmetic bound tied to official constraints. The original [solution explanation](../solutions/positive-product-713.md) has the complete native source.

Hard [2302. Count Subarrays With Score Less Than K](https://leetcode.com/problems/count-subarrays-with-score-less-than-k/solutions/) defines score as sum times length and requires a strict upper bound. The current official input has 1 to 100,000 positive values no larger than 100,000, and k from 1 to 10 to the fifteenth power. The Java return type is long. It practises a monotone composite statistic, endpoint contributions and safe widening. The separate [solution explanation](../solutions/positive-score-2302.md) proves both monotonicity and numeric bounds.

No unrelated Easy exercise is inserted to fill a label. These difficulty labels come from the current official problems. Local test results do not claim an online accepted verdict or personal solve history.

## Medium 713 hints

<details><summary>Hint 1: identify every answer at one endpoint</summary>

For one fixed right, ask which starts make the product small enough. Positive integer factors are at least one. Removing a left factor cannot increase the product, so valid starts form one suffix. Do not try to enumerate the ranges after finding that boundary.

</details>

<details><summary>Hint 2: handle an impossible threshold</summary>

Every nonempty positive-integer product is at least one. For k<=1 the answer is zero under the official contract. This guard also prevents the naive multiply-then-shrink loop from trying to shrink an empty product that is still too large.

</details>

<details><summary>Hint 3: prove the multiplication before relying on it</summary>

At the end of an iteration the retained product is below k, which is at most 1,000,000. The incoming factor is at most 1,000. The temporary multiplication is therefore below one billion, and long is safe. After shrinking, add right-left+1, not one. The generalized full-long-threshold core cannot reuse this small numeric bound and guards before multiplication instead.

</details>

## Hard 2302 hints

<details><summary>Hint 1: test the composite rule</summary>

With positive values, extending a nonempty range increases its sum and length. Removing its leftmost value decreases both. Therefore score=sum*length has the monotonicity needed for a valid suffix. Prove this before copying a sum-only window.

</details>

<details><summary>Hint 2: keep only removable state</summary>

Keep the sum and the left index. The length follows from the endpoints. Insert one value, then remove left values while score>=k. A singleton can be removed too. When left becomes right+1, its contribution is zero and the empty score is zero.

</details>

<details><summary>Hint 3: distinguish answer overflow from score overflow</summary>

The official score is at most 10 to the fifteenth power, which fits long. The answer can be 5,000,050,000 for length 100,000, so it needs long as well. These are separate proofs. For arbitrary full-int values and long k, compare sum>(k-1)/length rather than multiply a score that might overflow.

</details>

## Checks to do before reading the solutions

For product, test [10,5,2,6] with k=100 and verify eight ranges. A product exactly 100 is excluded. Test [1,1,1] with k=2 and with k=1. Test a single factor at least k, then a later factor of one; the discarded start cannot return.

For score, test [2,1,4,3,5] with k=10 and verify six ranges. [1,4] has score 10 and is excluded. Test [1,1,1] with k=5: only the length-three range is excluded, giving five. Check a singleton whose value equals k, which must leave an empty retained window.

Then leave the native domain deliberately in a separate test of the checked core. Pass zero or a negative value to a positive-only method and require rejection before an answer-zero shortcut. Use full-int factors and Long.MAX_VALUE to exercise guarded arithmetic. Test 100,000 zeros only on the nonnegative-sum core, not on the product contract.

## Related exercises without extra completion claims

Official Medium [930. Binary Subarrays With Sum](https://leetcode.com/problems/binary-subarrays-with-sum/) uses exact binary sum, including goal zero. Official Hard [992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/) uses exact distinct counts. Their full current statements and Java starters were read for comparison. They are not newly implemented or separately executed by this checkpoint, so they are not part of its native execution claim.

The [exact-band comparison](../comparisons/suffix-band-and-holes.md) explains the nested-family idea they share. The earlier [hashing chapter](../../08-hashing/README.md) owns its existing distinct-count work. Do not treat these cross-links as new coverage for later sliding-window rows. Finish the two primary solutions and explain the failure examples before moving on.


## Visual reasoning

![Diagram: Practice the contribution before the implementation](../diagrams/valid-suffix-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[First prove the valid-start suffix]
 A --> B[Medium 713
Track exact positive product]
 A --> C[Hard 2302
Track sum and length score]
 B --> D[Guard k at most one
Prove temporary product bound]
 C --> E[Remove while score at least k
Prove long score and answer bounds]
 D --> F[Count starts after repair
Check against enumeration]
 E --> F
```

</details>
