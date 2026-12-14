[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 1439. Find the Kth Smallest Sum of a Matrix With Sorted Rows

Hard. A matrix whose every row is sorted, and a number k. Choosing exactly one value from each row makes a sum, and the question asks for the k th smallest such sum, counting equal sums separately. The matrix is at most forty by forty and k is at most two hundred.

## The examples

- One, three, eleven and two, four, six with k five answers seven: the five smallest sums are three, five, five, seven and seven, written in the statement as the pairs one and two, one and four, three and two, three and four, one and six.
- The same matrix with k nine answers seventeen.
- One, ten, ten and one, four, five and two, three, six with k seven answers nine.

## The solution

Build the answer row by row. The sums so far are sorted, so adding one row means merging two sorted sequences: the sums so far and that row's values, taking only the k smallest pairwise sums. A min heap over pairs does that merge without materialising every pair: seed it with the smallest pair, and after each poll push the two neighbours of the pair taken, marking each pair so it is not pushed twice.

![Diagram: Kth smallest sum](../diagrams/mk-solution-1439.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start with the sum zero"]
 A --> B["Merge in each row"]
 B --> C["Keep only k sums"]
 C --> D["Poll the smallest pair"]
 D --> E["Answer the k th sum"]
```

</details>

```java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    public int kthSmallest(int[][] mat, int k) {
        int[] sums = new int[]{0};
        for (int[] row : mat) {
            sums = keepSmallest(sums, row, k);
        }
        return sums[k - 1];
    }

    private int[] keepSmallest(int[] sums, int[] row, int k) {
        PriorityQueue<int[]> frontier = new PriorityQueue<>(Comparator.comparingInt(pair -> pair[0]));
        boolean[][] seen = new boolean[sums.length][row.length];
        frontier.add(new int[]{sums[0] + row[0], 0, 0});
        seen[0][0] = true;
        List<Integer> kept = new ArrayList<>();
        while (!frontier.isEmpty() && kept.size() < k) {
            int[] pair = frontier.poll();
            kept.add(pair[0]);
            int i = pair[1];
            int j = pair[2];
            if (i + 1 < sums.length && !seen[i + 1][j]) {
                seen[i + 1][j] = true;
                frontier.add(new int[]{sums[i + 1] + row[j], i + 1, j});
            }
            if (j + 1 < row.length && !seen[i][j + 1]) {
                seen[i][j + 1] = true;
                frontier.add(new int[]{sums[i] + row[j + 1], i, j + 1});
            }
        }
        int[] out = new int[kept.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = kept.get(i);
        }
        return out;
    }
}
```

## What it costs

Each row merges at most k sums against at most forty values, and the heap holds at most k pairs at a time, so the work per row is k log k and the space is k. Over m rows that is m times k log k, which is small at the stated limits and would not be small if the answer kept every sum.

## How it relates to the row

This is the row's merge with sums instead of nodes. The two sorted sequences are the sums kept so far and one row, and the k limit is what keeps the merged sequence from growing without bound. The heap holds one candidate per position rather than one head per chain, which is the same idea one dimension over.

## Three hints

<details>
<summary>Hint one</summary>

After some rows, only the k smallest sums can still matter, because every later sum only adds a positive value.

</details>

<details>
<summary>Hint two</summary>

Adding one sorted row to a sorted list of sums is a merge of two sorted sequences, and you only need its first k results.

</details>

<details>
<summary>Hint three</summary>

Seed the heap with the smallest pair and push the two neighbours of each polled pair, marking pairs so the same sum is not counted twice.

</details>
