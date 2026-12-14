# GFG direct maximum: respect the return-type limit

[Chapter](../README.md) | [Repository](../../README.md)

## Verified task and the source contradiction

[Max Sum Subarray of Size K](https://www.geeksforgeeks.org/problems/max-sum-subarray-of-size-k5313/1) is currently Easy. The statement asks for the largest sum of a contiguous width-k subarray. The displayed limits allow up to 10^6 positions, values from zero through 10^6, and a fitting positive k. The current Java stub is `public int maxSubarraySum(int[] arr, int k)`.

Those limits can produce a 10^12 answer, which an int cannot represent. A return type is part of the contract, not a cosmetic choice. The [signed long core](../src/main/java/atlas/window/MaximumSumK.java) and [standalone long template](../native/maximum-sum-k-template/MaximumSum.java) support such sums. The exact current-stub adapter below is restricted to answers representable as int. It throws ArithmeticException on larger answers rather than quietly wrapping. No implementation with this int signature can return every mathematical answer permitted by the displayed bounds.

## From rebuilding to rolling

The straightforward method enumerates each of n-k+1 starts, sums k values and retains the largest. It is correct because it checks every legal candidate. It takes O((n-k+1)k) time and constant state. A long sum is still required in that baseline.

Adjacent candidates share k-1 values. Build the first sum, then remove arr[right-k] and add arr[right]. Save the larger complete sum after both changes. The state invariant gives the exact current range sum; enumerating the first range and every incoming position covers all starts. The best-so-far invariant then establishes the maximum.

## Original exact-stub implementation

```java
class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        long sum = 0;
        for (int i = 0; i < k; i++) sum += arr[i];
        long best = sum;
        for (int right = k; right < arr.length; right++) {
            sum -= arr[right - k];
            sum += arr[right];
            if (sum > best) best = sum;
        }
        // The displayed judge constraints can exceed its int return type.
        // This adapter fails visibly rather than returning a wrapped answer.
        return Math.toIntExact(best);
    }
}
```

## Trace, numeric check and tests

For [100,200,300,400], k=2, the first sum is 300. Removing 100 and adding 300 gives 500. Removing 200 and adding 400 gives 700, the final optimum. The official other examples produce 39 and 400. These examples do not expose the return-type contradiction.

A length-3000 array filled with 1,000,000 is within the displayed domain and has one full-width sum of 3,000,000,000. The core returns that long exactly. The adapter throws on narrowing. The tests assert both behaviors, making the limitation visible instead of claiming a false general pass.

## Costs, pitfalls and revision

The rolling scan takes O(n) time and O(1) extra storage for fitting k. It uses no array of all sums. Do not use an int accumulator or perform an int difference before widening. Do not change the official signature and label it an exact native adapter. Do not conceal the displayed-domain conflict by asserting an unsupported smaller bound.

Local isolated compilation and tests are not a remote judge verdict. Use the [main lesson](../notes/02-maximum-sum-of-size-k.md) for signed input and a witness, and the [practice route](../problem-sets/maximum-sum-k-practice.md) for increasing hints. Explain why a mathematically correct long algorithm cannot fix an incapable public return type by itself.

## Visual explanation

![Diagram: GFG direct maximum: respect the return-type limit](../diagrams/maximum-sum-k-maximum-sum-gfg.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Build first full sum in long] --> B[Keep best long sum]
 B --> C[Expire old and add new]
 C --> D[Compare full candidate]
 D --> E{More candidates?}
 E -- Yes --> C
 E -- No --> F{Best fits int?}
 F -- Yes --> G[Return exact int]
 F -- No --> H[Throw instead of wrap]
```

</details>
