# Solve the two peak contracts separately

[Practice](../problem-sets/peak-element-practice.md) · [Lesson](../06-searching-algorithms/notes/11-find-peak-element.md) · [Repository](../README.md)

## 162: any strict local peak

![Diagram: Solve the two peak contracts separately](diagrams/peak-element-162-and-852.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["162 input: nonempty, unequal neighbours"] --> N1
 N1["852 input: strict interior mountain"] --> N2
 N2["Both standalone files trust official input"] --> N3
 N3["Compare a[mid] with a[mid+1]"] --> N4
 N4["Retain the side certified by its new boundary"] --> N5
 N5["Return index in O(log n) time and O(1) space"] --> N6
 N6["Local checked adapters scan the full domain"] --> N7
 N7["Validation makes checked total O(n)"]
```

</details>

The official contract guarantees nonempty input with unequal adjacent values. Keep inclusive bounds. A rising middle edge certifies a peak to the right; a falling edge certifies one at the middle or to the left. The boundary invariant from the lesson ensures a result relative to the original array, not merely a subarray with invented endpoints.

The [standalone submission](../06-searching-algorithms/judge/find-peak-element-162/Solution.java) matches the verified Java signature. It relies on official constraints and has no package declaration or repository dependency.

```java
class Solution {
    public int findPeakElement(int[] nums) {
        int low = 0, high = nums.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] < nums[mid + 1]) low = mid + 1;
            else high = mid;
        }
        return low;
    }
}

```

For `[1,2,3,1]`, intervals `[0,3]`, `[2,3]`, `[2,2]` return 2. For `[1,2,1,3,5,6,4]`, the result is 5; index 1 would also be valid. Test the peak property rather than assuming every correct algorithm chooses the same answer.

## 852: the unique mountain apex

The stronger official contract supplies a strict increasing prefix and strict decreasing suffix with an interior peak. The same middle comparison selects the side containing that apex. Upward signs are monotone here, unlike general 162 input.

The [standalone submission](../06-searching-algorithms/judge/peak-index-mountain-852/Solution.java) matches the separate verified signature.

```java
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int low = 0, high = arr.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] < arr[mid + 1]) low = mid + 1;
            else high = mid;
        }
        return low;
    }
}

```

Official examples `[0,1,0]`, `[0,2,1,0]` and `[0,10,5,2]` all return 1. Equality on either slope, an endpoint-only maximum, or a second rise after descending violates the mountain contract.

## Validation is separate work

The compiled [checked adapters](../06-searching-algorithms/src/main/java/atlas/searching/PeakElementJudge.java) reject inputs outside each official domain. 162 checks length and every adjacent pair. 852 checks length, value range, an initial rise, an interior turn and a strictly descending suffix.

Those checks take `O(n)` time before calling the `O(log n)` core. They exist for local callers and tests, not as a hidden stage in the claimed logarithmic submissions. The core and both standalone files use `O(1)` auxiliary space and never modify the array. An instrumented trace stores `O(log n)` step records.

## What to verify

The neighbour-scan oracle finds the set of all strict peaks independently. For every legal general input, the fast answer must belong to that set. Check every trace update, its shorter interval, both retained boundary inequalities and at least one remaining oracle peak. Include full integer extremes so subtraction-based comparison bugs cannot hide.

For mountain input, generate strict rises and falls with a known apex at every interior position. Include length 100000 with a peak next to either end and in the middle. Reject plateaus and second rises in the checked adapter. Compile each standalone file independently under Java 17 because both classes are called `Solution`.

No online acceptance or personal solve history is claimed. Local validation receipts are added only after the corresponding checks run.
