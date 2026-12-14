[Queue](../README.md) | [Repository root](../../README.md)

# Practice: A Window of Time and a Line of Students

## How these were chosen

Both problems are free on LeetCode, neither had been used in either repository, and both are answered by a queue whose whole job is first in first out: one drops values that have aged out of a window, and one rotates a line until nobody left can be served.

## 933. Number of Recent Calls

A counter answers, for each new time, how many of the times it has seen fall within the last three thousand units, counting the new one.

- The official example pings `1`, `100`, `3001` and `3002` and answers `1`, `2`, `3` and `3`.
- The window is kept as a queue: the new time goes to the back, and every time at the front that is older than `t - 3000` is dropped before the size is answered.
- The drop is what makes the answer a count of the window rather than a count of everything ever seen.

Read the solution: [933. Number of Recent Calls](../solutions/number-of-recent-calls-933.md).

## 1700. Number of Students Unable to Eat Lunch

Students wait in a line, each preferring a circular or a square sandwich, and the sandwiches come in a fixed order. A student who does not want the top sandwich goes to the back; a student who wants it takes it and leaves.

- The official examples answer `0` for `1, 1, 0, 0` against `0, 1, 0, 1`, and `3` for `1, 1, 1, 0, 0, 1` against `1, 0, 0, 0, 1, 1`.
- The line is a queue, and a full lap with no match is the signal to stop, because nobody in the line wants the sandwich on top.
- The lap is counted by resetting a counter on every match and adding one on every rotation.

Read the solution: [1700. Number of Students Unable to Eat Lunch](../solutions/number-of-students-unable-to-eat-lunch-1700.md).

## How to work them

Write the queue calls first and check the official examples before anything else. For 933, say what the window holds after each ping. For 1700, trace one full lap and say which student takes a sandwich and why the lap resets.


![Diagram: two problems, two queues](../diagrams/fifo-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["933 drops the times out of the window"]
 A --> B["1700 rotates the line"]
 B --> C["Both count a queue"]
```

</details>
