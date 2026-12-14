# Select the Best Available Candidate

[Greedy note](../21-greedy-algorithms/notes/23-greedy-with-priority-queue.md) | [Practice](../21-greedy-algorithms/problem-sets/sbc-practice.md)

Some problems are a sequence of rounds, where each round may take any one of the items that are available at that moment, and the answer is the total value of the items taken. The set of available items is not fixed: it grows as a budget grows, or a key shrinks as an item is used, or an item leaves and comes back. The rule is to take the best available item each round, and the structure that keeps the best item on top is a heap.

![Diagram: select the best available candidate](diagrams/select-best-available-candidate.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Ask what is available right now]
    B[Keep the available items in a heap]
    C[Take the best one]
    D[Update what is available]
    E[Repeat while rounds remain]
    A --> B
    B --> C
    C --> D
    D --> E
```

</details>

[Editable source](diagrams/select-best-available-candidate.mmd).

## Recognition and preconditions

Three things have to hold before the rule is safe. The availability test must be monotone in the thing that drives it, so that taking an item never makes a better item unavailable. Taking an item must not consume a resource that a later item needs in a way that could make the later choice worse. And the value of the items taken must add up, so that a locally best choice is a globally best one.

The row's own problem has all three: the budget only grows, so a task that was affordable stays affordable; tasks are taken at most once and taking one does not block another; and the total is a sum of gains. With those, the exchange argument is short: if an answer takes a smaller gain while a larger one is available, swapping the two keeps every later choice available and raises the total.

When one of the three fails, the rule fails, and the fix is a different problem, not a different comparator. A problem where the best item has to be held for a round is the cooldown pattern; a problem where taking an item can block a later one needs a feasibility test at each step.

## Template implementation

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

The method belongs to [BestCandidate](../21-greedy-algorithms/src/main/java/atlas/greedy/BestCandidate.java); the scan reading and the exhaustive search live beside it, and the row's tests keep all three equal.

## Cost

Sorting by the availability key is O(n log n). Each item is pushed at most once, so the rounds cost O(n log n) with the pushes and O(k log n) for k rounds alone. The extra space is the heap, one entry per available item. The scan reading costs O(nk), which is the price of not keeping the candidates ordered.

## When it fails

A fee on each pick, a cap on the number of picks of one kind, or a value that depends on the order of picks all break the sum argument. So does an availability rule that can shrink: if taking a task lowers the budget, a later task may become unaffordable, and the exchange no longer goes through. In each of those cases the safe answer is a different model, usually a table over the rounds and the state that matters.

## Edge cases and mistakes

Nothing available leaves the total unchanged. Equal values can be taken in any order. An item that costs exactly the budget is available, not out of reach, which is the boundary most often got wrong. And an item may only be taken once, so the heap must not hold duplicates: that mistake is what a second reading catches.

## Revision and practice

Say the rule, then say why the exchange is legal, then say what keeps the candidates ordered. Use the row's [note](../21-greedy-algorithms/notes/23-greedy-with-priority-queue.md) for the worked cases and the [practice page](../21-greedy-algorithms/problem-sets/sbc-practice.md) for a key that shrinks after every pick and a set whose members come and go.
