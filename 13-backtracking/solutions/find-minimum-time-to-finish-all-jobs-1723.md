# 1723 Find Minimum Time to Finish All Jobs

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

Given the time each job takes and the number of workers, assign every job to exactly one worker and make the largest total working time as small as possible. There are between 1 and 12 jobs and between 1 and 12 workers, and a job takes up to ten million.

![Diagram: Minimum time for all jobs](../diagrams/combination-sum-ii-solution-1723.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the jobs largest first"] --> B
 B["One job at a time"] --> C
 C["Skip an equal load"] --> D
 D["Prune against the best"] --> E
 E["Undo and continue"] --> F
 F["Smallest largest time"]
```

</details>

## Approach

This is the cookie problem of the practice set at a harder size, and the code has the same shape. Sort the jobs largest first, keep the current load of every worker, and place the jobs one at a time. Two rules cut the search: a worker whose load equals the load of the worker just tried is skipped, and a worker whose load plus the job already reaches the best answer found so far is pruned.

```java
import java.util.Arrays;

/** Exact judge adapter for LeetCode 1723. */
class Solution {
    public int minimumTimeRequired(int[] jobs, int k) {
        int[] sorted = jobs.clone();
        Arrays.sort(sorted);
        for (int i = 0, j = sorted.length - 1; i < j; i++, j--) {
            int swap = sorted[i];
            sorted[i] = sorted[j];
            sorted[j] = swap;
        }
        return walk(sorted, 0, new int[k], Integer.MAX_VALUE);
    }

    private int walk(int[] jobs, int index, int[] loads, int best) {
        if (index == jobs.length) {
            int worst = 0;
            for (int load : loads) {
                worst = Math.max(worst, load);
            }
            return Math.min(best, worst);
        }
        for (int worker = 0; worker < loads.length; worker++) {
            if (worker > 0 && loads[worker] == loads[worker - 1]) {
                continue;
            }
            if (loads[worker] + jobs[index] >= best) {
                continue;
            }
            loads[worker] += jobs[index];
            best = walk(jobs, index + 1, loads, best);
            loads[worker] -= jobs[index];
            if (loads[worker] == 0) {
                break;
            }
        }
        return best;
    }
}
```

## Why it is correct

Every assignment is a path, so the smallest largest load over the paths is the answer. The skip of an equal load removes only copies of paths, because two workers with equal loads are interchangeable in the rest of the assignment. The prune removes only paths that cannot improve the best answer, because loads never decrease. Placing the largest job first makes both rules bite early, which is why the search stays small even at twelve jobs.

## Cost

The search tries at most the number of workers to the power of the number of jobs paths, and the skip and the prune cut that down. The depth is the number of jobs, which is at most twelve, so the recursion depth is safe. The space is the array of worker loads.

## Edges

One worker takes every job, so the answer is the sum of the jobs. As many workers as jobs puts every job on its own worker, so the answer is the largest job. Twelve equal jobs of 1 with twelve workers gives 1, and twelve equal jobs of 5 with three workers gives 20, and the tests check both at the full size of the official limits.

## What is checked

The tests run both official examples, the two full size cases above, and 150 random cases against an oracle that tries every assignment of the jobs. The oracle is exponential, so it runs only on small inputs, and the full size cases are checked against answers that follow from the values. No online judge verdict is claimed.
