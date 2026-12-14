[Patterns](../README.md) | [Repository root](../README.md)

# Sort by Ending Time

![Diagram: sort by the end and take what fits](diagrams/sort-by-ending-time.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The end is what an activity frees] --> B[Sort by the end]
  B[Sort by the end] --> C[Take it if it starts after the last end]
  C[Take it if it starts after the last end] --> D[The earliest end leaves the most room]
```

</details>

## Central idea and why it works

An activity contributes one thing to the rest of a plan: the time at which it frees the room. So the choice that leaves the most room is the one that frees it earliest, and sorting by the end puts that choice first.

The exchange argument is what makes it a rule rather than a habit: take any best answer and let its first activity be A. The activity the rule takes, B, ends no later than A, so replacing A with B keeps every later activity valid and keeps the count the same. Repeating the argument on the rest shows some best answer is exactly the rule's answer.

The same order answers the weighted question, but not with one choice at a time: there the reading keeps the best total up to every end, because a weight can make a later end worth more than an earlier one.

## Complexity and when to choose it

The sort costs the activities times the logarithm of the activities and the pass after it is one look per activity, so the count reading is the sort. The weighted reading adds one search per activity, which a binary search makes the logarithm of the activities. Choose the sort-by-end reading whenever activities or intervals have to be chosen without overlap, and choose between the count and the table by asking whether the answer is how many or how much.

## Template implementation

```java
        int[][] byFinish = activities.clone();
        Arrays.sort(byFinish, (one, other) -> Integer.compare(one[1], other[1]));
        int lastEnd = Integer.MIN_VALUE;
        int taken = 0;
        int steps = 0;
        for (int[] activity : byFinish) {
            steps++;
            if (activity[0] >= lastEnd) {
                taken++;
                lastEnd = activity[1];
            }
        }
```

## The removal reading

The same order answers the question the other way round. The intervals that stay and the intervals that go split the list between them, so the fewest removals is the length of the list minus the most that can be kept, and the rule above counts the kept ones. Nothing is counted twice and no second rule is needed.

What counts as overlapping is the boundary decision again. With closed intervals, two intervals that meet at one point share it, so only one of them can stay: 1 to 2 and 2 to 3 cannot both be kept, and a collection of four intervals whose best answer keeps two removes two. With half-open intervals the same pair is fine, and the rule reads "starts at or after the last end".

The greedy rule stops at counting once the intervals carry weights. A heavy interval that blocks two light ones has to be compared rather than assumed, and that comparison is a dynamic program over the same end order: skip the interval, or take it plus the best total up to the last interval that finishes before it starts. The interval chapter's weighted rows take that up.

## Pitfalls

- Sorting by the start, which lets a long early activity block two shorter ones.
- Using a strict comparison where the problem allows a shared boundary, or the reverse.
- Keeping the last start instead of the last end, which compares the wrong two numbers.
- Using the count reading on a weighted problem, which answers a different question.
- Forgetting that the table needs the ends in order before the search can run.
- Taking the activity with the smallest duration rather than the earliest end.

## Where to read next

- [Local Optimal Choice](local-optimal-choice.md) is the loop this order feeds.
- [Exchange Argument](exchange-argument.md) is the proof of the order.
- [The row that writes this guide](../21-greedy-algorithms/notes/02-activity-selection.md)
