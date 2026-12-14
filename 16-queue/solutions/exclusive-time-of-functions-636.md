[Queue](../README.md) | [Repository root](../../README.md)

# 636. Exclusive Time of Functions

## What the problem asks

A single-threaded program logs every function start and end as `id:start:stamp` or `id:end:stamp`. A function's exclusive time is the time it ran with nothing of its own below it on the call stack. The answer is that time for every function id.

The official contract is at https://leetcode.com/problems/exclusive-time-of-functions/ and its examples answer `3` and `4` for the two functions of the first log, and `13` for the recursive second one.

## Three hints, in order

- The open calls form a stack, and only the top frame is running, so the gap between two log lines belongs to exactly one function.
- Keep the previous timestamp. A start adds the gap to the frame below it and then opens a new frame; an end adds the gap plus one, because the end stamp counts as a full unit, and closes the frame.
- The `previous` marker is set to the start stamp on a start and to the end stamp plus one on an end, which keeps every gap counted exactly once.

## The solution

```java
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] time = new int[n];
        Deque<Integer> open = new ArrayDeque<>();
        int[] startedAt = new int[n];
        int previous = 0;
        for (String log : logs) {
            String[] parts = log.split(":");
            int id = Integer.parseInt(parts[0]);
            int stamp = Integer.parseInt(parts[2]);
            if (parts[1].equals("start")) {
                if (!open.isEmpty()) {
                    time[open.peek()] += stamp - previous;
                }
                open.push(id);
                startedAt[id] = stamp;
                previous = stamp;
            } else {
                time[id] += stamp - previous + 1;
                open.pop();
                previous = stamp + 1;
            }
        }
        return time;
    }
```

Every line is read once. A start charges the frame below for the time it spent waiting, and an end charges its own frame for the whole final unit, which is why the end adds one and moves the marker past that unit.

## What it costs

- One pass over the log, so linear in the number of lines.
- One push or one pop per line, and one array read per line.
- The stack holds at most the nesting depth, and the answer array holds one number per function.

## What the tests check

- Both official examples, and a single one-unit call.
- Two sibling calls under one frame.
- Three hundred random well-formed logs, each compared against an interval model that subtracts each frame's children from its own length.


![Diagram: one stack of open frames](../diagrams/rs-solution-636.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read one log line"]
 A --> B["Close the gap on the open frame"]
 B --> C["Push or pop the frame"]
```

</details>
