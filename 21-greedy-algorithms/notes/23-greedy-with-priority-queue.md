# 23. Greedy With Priority Queue

## The problem in one line

Take the best candidate that is available right now, when the set of candidates changes as you go, and keep the best one a pop rather than a search.

## The two readings

A greedy that selects the best available candidate needs two things: a rule that says which candidate is best, and a way to get that candidate quickly while the set of candidates changes. The rule is the greedy choice; the heap is what makes it cheap.

The row's problem has a budget that only grows. There are tasks, each with a cost to start and a gain once finished, and a number of rounds. A round may take any one remaining task whose cost the current budget already covers, and taking it adds its gain to the budget. The rule is: take the largest gain among the affordable tasks. Because a larger gain leaves at least as much budget as a smaller one and every task stays available, no later round can be worse off after the larger gain. That is the whole proof.

The second reading takes the same task by looking through the affordable tasks each round instead of keeping them in a heap. It answers the same, and it is the reading the row's tests use as a check on the first.

## On the lesson runs

The lesson is two rounds, a budget of 0, and three tasks with costs 0, 1 and 2 and gains 1, 2 and 3. The first round can only take the task that costs 0, which adds 1. The second round can afford the task that costs 1, which adds 2, and the task that costs 2 is still out of reach. The answer is 3, and the scan reading and the search over every affordable sequence both give 3.

Costs of 5 and 6 against a budget of 0 leave nothing affordable, so the budget stays 0. A single round with three free tasks takes the largest gain. Two tasks with equal gains reach the same budget in either order. No tasks leaves the starting budget untouched.

Two hundred random cases agree with a search over every affordable sequence of rounds.

## The code

The heap reading, which is the one the row is built around:

```java
    /** The largest budget reachable in the given number of rounds, taking the best affordable task each round. */
    public static long maxBudget(int rounds, long start, int[] need, int[] gain) {
        int n = need.length;
        Integer[] byCost = new Integer[n];
        for (int i = 0; i < n; i++) {
            byCost[i] = i;
        }
        Arrays.sort(byCost, (one, other) -> Integer.compare(need[one], need[other]));
        PriorityQueue<Integer> affordable = new PriorityQueue<>(Comparator.reverseOrder());
        int next = 0;
        long budget = start;
        for (int round = 0; round < rounds; round++) {
            while (next < n && need[byCost[next]] <= budget) {
                affordable.add(gain[byCost[next]]);
                next++;
            }
            if (affordable.isEmpty()) {
                break;
            }
            budget += affordable.poll();
        }
        return budget;
    }
```

## What it costs

Sorting the tasks by cost is one pass at O(n log n). Each round pops the best affordable gain and pushes at most the tasks whose cost the budget has just reached, so the rounds cost O(n log n) together in the worst case and O(k log n) in practice. The scan reading costs O(n) per round, which is O(nk) overall: the same answer with more work, which is exactly why it is a check and not the shipped reading.

## Where to read next

- [Why the best affordable candidate is safe](../explanations/sbc-candidates.md)
- [The scan reading and what the heap buys](../explanations/sbc-scan.md)
- [The three readings side by side](../comparisons/sbc-forms.md)
- [The ledger](../worked-examples/sbc-ledger.md)
- [Practice](../problem-sets/sbc-practice.md)
- [Select the best available candidate](../../patterns/select-best-available-candidate.md), this row's guide
- [Chapter 21](../README.md)

![Diagram: greedy with a priority queue](../diagrams/23-greedy-with-priority-queue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort the tasks by cost]
    B[Push what the budget covers]
    C[Take the largest gain]
    D[Add the gain to the budget]
    E[Repeat while rounds remain]
    A --> B
    B --> C
    C --> D
    D --> E
```

</details>
