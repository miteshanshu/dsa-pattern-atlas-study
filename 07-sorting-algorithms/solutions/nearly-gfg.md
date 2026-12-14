# Nearly Sorted, native in-place array function

[Official problem](https://www.geeksforgeeks.org/problems/nearly-sorted-1587115620/1) | Medium | [Practice](../problem-sets/nearly-sorted-practice.md) | [Chapter](../README.md) | [Root](../../README.md)

## The promise makes the next k+1 values sufficient

The current task has 1<=n<=1000000, 0<=k<n and 1<=arr[i]<=1000000. Every value is at most k positions away from its sorted location. The native Java method returns void and rearranges arr. A general comparison sort is a correct reference but does not exploit k. A heap of k+1 candidates does.

![Diagram: nearly-gfg](../diagrams/nearly-gfg.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Array 2, 3, 1, 4; k = 2<br/>Read candidates 1, 2, 3"] --> B["Write 1 at output index 0<br/>Admit unread value 4"]
 B --> C["Remove 2, then 3, then 4<br/>No unseen smaller value is allowed"]
 C --> D["Caller array becomes 1, 2, 3, 4<br/>Void method, O(k + 1) heap space"]
```

</details>

Read the first k+1 values. Remove the minimum into the next output slot, then admit one unread value. The next required sorted value originated no later than outputIndex+k, so it must already be among the candidates. This maintains a sorted output prefix. An out-of-promise array has no guarantee; this native method does not validate displacement.

For `[2, 3, 1, 4]`, k=2, initial candidates are logically `[1, 2, 3]`. Emit 1, admit 4, then emit 2, 3, 4. Read is strictly beyond write whenever another unread value exists, so overwriting arr[write] cannot destroy arr[read]. At k=0 each original value is held before its slot is written.

## Cost and checks

Let h=min(n,k+1). O(n log(h+1)) time and O(h) heap storage. In-place means mutation, not constant workspace. Repeated offers initialize the heap, so no linear heapify is claimed. Native k<n makes k+1 safe; the reusable library additionally supports huge nonnegative k safely. Both official examples, 8000 seeded valid block shuffles and million-element full-window/zero-window boundaries pass. Inputs outside official bounds need the library's separate contract.

```java
import java.util.PriorityQueue;

class Solution {
    public void nearlySorted(int[] arr, int k) {
        PriorityQueue<Integer> candidates = new PriorityQueue<>();
        int width = Math.min(arr.length, k + 1);
        for (int i = 0; i < width; i++) candidates.offer(arr[i]);
        int read = width;
        for (int write = 0; write < arr.length; write++) {
            arr[write] = candidates.remove();
            if (read < arr.length) candidates.offer(arr[read++]);
        }
    }
}
```

[Exact standalone class](../judge/nearly-gfg/Solution.java). The package adapter changes only package and class visibility. No online submission or acceptance is claimed. [Full proof](../patterns/bounded-displacement-frontier.md).
