# Solution: Sliding Window Maximum (239)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 239: return the maximum of every window of length `k` in `nums`. Official limits: `1 <= nums.length <= 100000`, values from -10000 to 10000, `1 <= k <= nums.length`. This is a Hard problem on the official site. My code is the standalone native version, with the deque in a ring of size `k`.

![Diagram: Solution: Sliding Window Maximum (239)](../diagrams/deque-solution-239.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Ring of k indices"] --> B
 B["i equals front plus k: advance head"] --> C
 C["Smaller tail: shrink size"] --> D
 D["Write tail slot i"] --> E
 E["Full window: out start gets nums front"]
```

</details>

[Editable diagram](../diagrams/deque-solution-239.mmd).

## Approach

Keep indices in a deque whose values never increase from front to back. For each index: expire the front if it equals `i - k`, pop the back while its value is smaller than `nums[i]`, append `i`, and once `i >= k - 1` write `nums[front]` to the answer slot `i - k + 1`. The proof is on the [proof page](../explanations/deque-window-proof.md).

## Native code

```java
/** Standalone solution under the official 1 <= k <= nums.length contract. */
public final class WindowMaximums {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] out = new int[n - k + 1];
        int[] ring = new int[k];
        int head = 0, size = 0;
        for (int i = 0; i < n; i++) {
            if (size > 0 && ring[head] == i - k) {
                head = (head + 1) % k;
                size--;
            }
            while (size > 0 && nums[ring[(head + size - 1) % k]] < nums[i]) size--;
            ring[(head + size) % k] = i;
            size++;
            if (i >= k - 1) out[i - k + 1] = nums[ring[head]];
        }
        return out;
    }
}
```

## Complexity

Time O(n). Each index enters once and leaves at most once. Live space O(k) for the ring, plus the output array of `n - k + 1` values that the problem requires.

## What was tested

The native class matches the official eight-value example, `[3, 3, 5, 5, 6, 7]` for the sample array, and a one-element array. A direct oracle that scans every window agrees with it on 3000 random arrays in the practice test, and 20000 more in a separate smoke run before the tests were written. An array of 100000 values with `k = 50000` runs through the library class in the core test. This is local evidence only, not an online verdict.

## Mistakes to avoid

Indices expire when they equal `i - k`, not `i - k + 1`. A ring needs `% k` on every position, including the tail slot. With `k = 1` the ring has one slot, so the code must still expire and append correctly, and the test with `k = 1` checks it.

## Common wrong answers

Storing values and not indices, so the front cannot be expired. Expiring when the front equals `i - k + 1` instead of `i - k`, which drops a live maximum. Writing an answer before `i` reaches `k - 1`, which leaves the first slots wrong. Popping with the wrong comparison and assuming the front is the latest maximum. Rebuilding the deque for every window, which makes the solution O(nk) again.

## Questions to ask after it passes

Can the same code return the index of each maximum? Yes, the front already holds it. What changes for the minimum? The pop comparison flips. What changes for a window that can shrink? The deque rule still holds, but the expiry then depends on the left edge you track, as in the next problem.

## Explaining it in a few sentences

Each index goes in once and comes out once. A new value throws away every older, smaller value, because those can never win again. The front is the oldest survivor, so it is also the largest. When the front leaves the window, the next survivor takes over. That is the whole argument, and it gives O(n).
