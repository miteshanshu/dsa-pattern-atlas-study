# The scan reading and what the heap buys

## The rule again

The same rule, a different way of finding the candidate. Each round, look through the tasks that are still free and affordable, keep the one with the largest gain, take it, and add its gain to the budget.

## The scan

```java
    /** The same budget, picking the best affordable task by scanning the affordable set instead of a heap. */
    public static long maxBudgetByScan(int rounds, long start, int[] need, int[] gain) {
        int n = need.length;
        boolean[] taken = new boolean[n];
        long budget = start;
        for (int round = 0; round < rounds; round++) {
            int best = -1;
            for (int i = 0; i < n; i++) {
                if (taken[i] || need[i] > budget) {
                    continue;
                }
                if (best < 0 || gain[i] > gain[best] || (gain[i] == gain[best] && i < best)) {
                    best = i;
                }
            }
            if (best < 0) {
                break;
            }
            taken[best] = true;
            budget += gain[best];
        }
        return budget;
    }
```

The scan is easy to check by eye, and it is the reading the row's tests compare against the heap on every case. It costs one pass over the tasks per round, so a full run is O(nk) with k the number of rounds.

## The heap

Sort the tasks by cost once. Keep the affordable gains in a max-heap and push each task when the budget first covers it. Then a round is a pop, and the work per round is a push and a pop, so a full run is O(n log n) with the sort and the pushes, and O(k log n) for the rounds alone.

The heap does not change the answer, only the work. What it buys is that the cost per round stops depending on how many tasks exist: with a million tasks and ten rounds, the scan reads ten million entries and the heap reads ten.

## Which one to write

Write the heap when the candidate set is large or the number of rounds is small relative to the number of candidates, which is the usual case in an interview. Write the scan when the candidates are few and the code should be obvious, or as the second implementation that checks the first. The row does both, and the tests keep them equal.

## What the row checks

The two readings are compared on every exhaustive case and every random case, and both are compared with a search over every affordable sequence. The comparison page puts the three side by side.

![Diagram: the scan reading](../diagrams/sbc-scan.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Look through the free tasks]
    B[Keep the largest affordable gain]
    C[Take it and add the gain]
    D[Scan again next round]
    E[Same answer, more work]
    A --> B
    B --> C
    C --> D
    D --> E
```

</details>
