# GFG First Negative in Windows of Size K

[Chapter](../README.md) | [Repository](../../README.md)

## Verified native contract

The current [official problem](https://www.geeksforgeeks.org/problems/first-negative-integer-in-every-window-of-size-k3345/1) is Medium. It receives an int array and k, with 1 <= k <= n. Current problem data bounds n by 10^6 and item magnitude by 10^5. Return one value per complete window, zero when no negative exists. The current Java driver calls static List<Integer> firstNegInt(int[] arr, int k). This differs from older long-array examples online.

The native method relies on those valid judge inputs. It does not expose the general core's explicit invalid-width or empty-input contract. The [packaged adapter](../src/main/java/atlas/window/adapters/gfg/FirstNegativeGfg.java) changes package/class names and public visibility only. Java 17 compilation checks compatibility without claiming a service verdict.

## Reasoning from the baseline

A direct scan checks every window from left to right until it sees a negative. That costs O((n - k + 1) * k) in the worst case. Repeated windows revisit the same negative candidates. Because first means original position, their useful order is arrival order. Keep all active negative positions rather than a sorted multiset.

For each right endpoint, remove front <= right - k. Append right only if arr [right] <0. Once a complete window exists, its first queued index is earliest and negative. An empty queue contributes 0. The exact-membership invariant is proved in the [candidate guide](../patterns/negative-candidate-queue.md).

## Complete native Java

```java
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    static List<Integer> firstNegInt(int[] arr, int k) {
        List<Integer> result = new ArrayList<>();
        ArrayDeque<Integer> pending = new ArrayDeque<>();
        for (int right = 0; right < arr.length; right++) {
            while (!pending.isEmpty() && pending.peekFirst() <= right - k) pending.removeFirst();
            if (arr[right] < 0) pending.addLast(right);
            if (right >= k - 1) result.add(pending.isEmpty() ? 0 : arr[pending.peekFirst()]);
        }
        return result;
    }
}
```

All imports are included. There are no repository-only dependencies. Do not remove the static modifier merely because a driver happens to call it through an object. Keep the verified native signature.

## Dry run and official examples

For [-8, 2, 3, -6, 10], k = 2, right 1 has queued index 0 and emits -8. At right 2, index 0 expires and no negative enters, so emit 0. At right 3, index 3 enters and emits -6. It remains for the final window, giving [-8, 0, -6, -6].

The official longer example [12, -1, -7, 8, -15, 30, 16, 28], k = 3 gives [-1, -1, -7, -15, -15, 0]. The all-positive [12, 1, 3, 5], k = 3 gives [0, 0], not an empty list. All three examples are executed by the [practice tests](../src/test/java/atlas/window/FirstNegativePracticeTest.java).

## Complexity and mistakes

Each item is checked once. Each negative enters once and expires at most once, giving O(n) amortized time with ArrayDeque endpoint operations. Queue working storage is O(k), and the returned boxed list is O(n - k + 1). The list's backing growth is amortized too. Do not describe total storage as constant.

Expiry uses position, not value equality. Duplicate negatives retain their own identities. Zero is nonnegative. No abs, negation or sum is needed, so the general approach also handles signed-int endpoints. k = 1 must expire the previous candidate before answering the arriving item. A stale front or insertion at the wrong end changes that result immediately.

Use the [cursor alternative](../patterns/negative-array-cursor.md) for retained arrays when minimizing working storage. Use the [online stream](../patterns/negative-online-stream.md) when there is no source array to reread. Both must preserve this native output's positional meaning. Local oracle and random checks support the implementation; they do not claim the account solved or submitted the problem.

## Visual explanation

![Diagram: GFG First Negative in Windows of Size K](../diagrams/first-negative-gfg.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: -8, 2, 3, -6, 10; k 2"] --> B["Window -8, 2: position 0 gives -8"]
 B --> C["Window 2, 3: position 0 expires, answer 0"]
 C --> D["Window 3, -6: append position 3, answer -6"]
 D --> E["Window -6, 10: keep position 3, answer -6"]
```

</details>
