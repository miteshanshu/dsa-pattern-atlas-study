# 1046 Last Stone Weight, max-heap warm-up

[Official problem](https://leetcode.com/problems/last-stone-weight/) | Easy | [Practice](../problem-sets/nearly-sorted-practice.md) | [Chapter](../README.md) | [Root](../../README.md)

## Keep all live stones eligible

The task has 1<=n<=30 and weights 1..1000. Remove the two heaviest weights. Equal stones vanish; otherwise reinsert their positive difference. This is a heap warm-up, not a nearly-sorted-array solution. There is no displacement k and no reason to discard all but a lookahead window.

![Diagram: nearly-1046](../diagrams/nearly-1046.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Weights 2, 7, 4, 1, 8, 1<br/>Remove 8 and 7, insert 1"] --> B["Remove 4 and 2<br/>Insert their difference 2"]
 B --> C["Remove 2 and 1<br/>Insert their difference 1"]
 C --> D["Remove 1 and 1<br/>Both disappear"]
 D --> E["One weight 1 remains<br/>Return 1"]
```

</details>

A repeated-sort reference is straightforward: sort live weights after every smash. It can take O(n² log(n+1)) work over n-1 smashes. A max heap preserves access to the largest two without sorting the entire live set. Its invariant is that it stores exactly the weights of all surviving stones. Removing two and reinserting their nonzero difference matches one legal simulation step.

For `[2, 7, 4, 1, 8, 1]`, remove 8 and 7, insert 1. Remove 4 and 2, insert 2. Remove 2 and 1, insert 1. Remove 1 and 1, insert nothing. One 1 remains. Equal weights must not produce a retained zero stone, and natural min-heap order would choose the wrong pair.

## Costs and verification

There are at most n-1 smashes and logarithmic heap updates, O(n log(n+1)) time and O(n) space. The input array is read only. Positive native bounds make heavier-lighter safe in int. Comparator.reverseOrder avoids subtraction-based ordering. Two official examples, 8000 independent repeated-sort cases and 30 maximum-weight stones pass in isolated native compilation. The JUnit suite adds 10000 random cases and checks input preservation.

```java
import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int stone : stones) heap.offer(stone);
        while (heap.size() > 1) {
            int heavier = heap.remove(), lighter = heap.remove();
            if (heavier != lighter) heap.offer(heavier - lighter);
        }
        return heap.isEmpty() ? 0 : heap.remove();
    }
}
```

[Exact standalone class](../judge/nearly-1046/Solution.java). No online acceptance is claimed. [Frontier comparison](../comparisons/displacement-versus-run-frontiers.md).
