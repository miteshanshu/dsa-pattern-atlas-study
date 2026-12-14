[Queue](../README.md) | [Repository root](../../README.md)

# 2073. Time Needed to Buy Tickets

## What the problem asks

People stand in a line and each wants a number of tickets. One ticket takes one second, a person buys one ticket at a time, and a person who still wants more goes to the back of the line. A person who is done leaves. The question is how many seconds pass before the person at position `k` is done.

The official contract is at https://leetcode.com/problems/time-needed-to-buy-tickets/ and its two examples answer `6` for `2`, `3`, `2` with `k` at two, and `8` for `5`, `1`, `1`, `1` with `k` at zero.

## Three hints, in order

- The line is served from the front and a survivor returns at the back, so a deque holds the line.
- The line holds positions rather than counts, because a person's remaining tickets are read from the array.
- The moment the timed person's count reaches zero is the answer, so that check comes before the survivor goes back.

## The solution

```java
    public int timeRequiredToBuy(int[] tickets, int k) {
        Deque<Integer> line = new ArrayDeque<>();
        for (int i = 0; i < tickets.length; i++) {
            line.addLast(i);
        }
        int seconds = 0;
        while (!line.isEmpty()) {
            int buyer = line.removeFirst();
            seconds++;
            tickets[buyer]--;
            if (buyer == k && tickets[buyer] == 0) {
                return seconds;
            }
            if (tickets[buyer] > 0) {
                line.addLast(buyer);
            }
        }
        return seconds;
    }
```

The loop removes at the front, counts a second and decrements. The timed person is checked for zero before the survivor step, because a person who is done does not go back to the line. The other exit, an empty line, returns the same count for a script where the timed person was served last.

## What it costs

- Each pass of the loop serves one ticket, so the time is the total number of tickets sold before the timed person finishes, which is at most the sum of the array.
- The line holds at most `n` positions.
- No array is copied and nothing is sorted.

## What the tests check

- Both official examples.
- Two hundred random arrays of up to eight people, each compared against a slow simulation that serves one ticket per second over the whole line.


![Diagram: the line and its timed buyer](../diagrams/dq-solution-2073.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Queue the people in order"]
 A --> B["Each round serves the front"]
 B --> C["The target leaves on its last turn"]
```

</details>
