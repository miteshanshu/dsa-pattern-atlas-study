[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 1986. Minimum Number of Work Sessions to Finish the Tasks

Medium. There are n tasks, the i th of them takes tasks of i hours, and a work session is at most sessionTime hours of work followed by a break. A task cannot be split across two sessions. The question is the fewest sessions that finish every task.

## The examples

- One, two, three with a session of three answers two: the three alone, and the one with the two.
- Three, one, three, one, one with a session of eight answers two: three, one, three and one together, and the last one alone.
- One, two, three, four, five with a session of fifteen answers one: everything fits in one session.

## The solution

Sort the tasks from largest to smallest, then walk them one at a time. Each task goes into one of the sessions already open that has room, or into a new session. The walk keeps the best count of sessions found so far and stops a branch as soon as it has opened that many, because no branch can then be better. Two prunings make the walk shorter: at each call a session whose load was already tried is skipped, and after an empty session has failed the walk gives up on the rest of that call.

## What it costs

The walk is exponential in the number of tasks, which the statement bounds at fourteen, and the prunings cut it a great deal in practice. The memory is one array of session loads, one entry per task.

## How it relates to the row

This is the lesson's bucket assignment with the bucket count unknown. The lesson asks whether k buckets suffice; this problem asks for the smallest k. The walk is the same, the undo is the same, and the difference is that the answer is a count and so the walk has to keep the best one instead of stopping at the first.

![Diagram: Sessions as buckets](../diagrams/bucket-assignment-solution-1986.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort tasks largest first"] --> B["Open a session"]
 B --> C["Task in open session with room"]
 C --> D["Else a new session"]
 D --> E["Best count kept"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

The session count is what gets minimised, so the walk has to try every arrangement. Start from the largest task: it has the fewest sessions that can hold it.

</details>

<details>
<summary>Hint 2</summary>

A session that already holds the same load as another is the same session under another name. Skipping it at the same call removes a whole family of repeats.

</details>

<details>
<summary>Hint 3</summary>

Keep the best count found so far and stop a branch the moment it has opened that many sessions, because it can only get worse.

</details>

## The accepted source

The class is kept in the chapter at native/minimum-number-of-work-sessions-to-finish-the-tasks/SessionPacking.java, and the judge adapter is judge/minimum-number-of-work-sessions-to-finish-the-tasks/Solution.java.

```java
import java.util.Arrays;

class Solution {
    private int best;

    public int minSessions(int[] tasks, int sessionTime) {
        int[] sorted = tasks.clone();
        Arrays.sort(sorted);
        for (int i = 0, j = sorted.length - 1; i < j; i++, j--) {
            int swap = sorted[i];
            sorted[i] = sorted[j];
            sorted[j] = swap;
        }
        best = sorted.length;
        search(sorted, 0, new int[sorted.length], 0, sessionTime);
        return best;
    }

    private void search(int[] tasks, int index, int[] sessions, int used, int limit) {
        if (index == tasks.length) {
            if (used < best) {
                best = used;
            }
            return;
        }
        if (used >= best) {
            return;
        }
        int value = tasks[index];
        int tried = -1;
        for (int s = 0; s < used; s++) {
            if (sessions[s] == tried) {
                continue;
            }
            tried = sessions[s];
            if (sessions[s] + value > limit) {
                continue;
            }
            sessions[s] += value;
            search(tasks, index + 1, sessions, used, limit);
            sessions[s] -= value;
            if (sessions[s] == 0) {
                break;
            }
        }
        sessions[used] = value;
        search(tasks, index + 1, sessions, used + 1, limit);
        sessions[used] = 0;
    }
}
```
