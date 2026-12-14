[Queue](../README.md) | [Repository root](../../README.md)

# 2582. Pass the Pillow

## What the problem asks

A line of `n` people, numbered from one, starts with the pillow at the first person. Every second the pillow moves one place, and at either end the direction turns. The question is which person holds the pillow after the given number of seconds.

The official contract is at https://leetcode.com/problems/pass-the-pillow/ and its examples answer `2` and `3`.

## Three hints, in order

- The line never changes, so the replay needs only the holder and the direction rather than a container of people.
- Test the next place before stepping into it, and turn the direction when it would leave the line.
- Count one second per step and answer the holder when the seconds run out.

## The solution

```java
    public static int passThePillow(int n, int time) {
        if (n < 2) {
            throw new IllegalArgumentException("a line holds two people or more");
        }
        if (time < 1) {
            throw new IllegalArgumentException("at least one second passes");
        }
        int holder = 1;
        int direction = 1;
        for (int second = 0; second < time; second++) {
            if (holder + direction < 1 || holder + direction > n) {
                direction = -direction;
            }
            holder += direction;
        }
        return holder;
    }
```

The replay walks one second at a time and turns at the ends, so the holder at the end is the answer. The container the row teaches is not needed here, because nothing ever waits: every person is in the line for the whole replay and the only state that changes is where the pillow is and which way it is going.

## What it costs

- One step per second, so the cost is the time given.
- Two numbers of state, the holder and the direction.
- Nothing is stored per person, and the line is never walked as a whole.

## What the tests check

- Both official examples.
- A line of two people, in both directions, where the turn happens on every step.
- The end of a five-person line, and the step after it, which answer 5 and 4.
- A line of a thousand people at the last step before the turn, which answers 1.
- A line of one person and a time of zero, both refused.

![Diagram: the holder, the direction and the turn](../diagrams/ts-solution-2582.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at the first person"]
 A --> B["Walk to the end"]
 B --> C["Turn and walk back"]
```

</details>
