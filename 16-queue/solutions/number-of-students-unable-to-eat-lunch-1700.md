[Queue](../README.md) | [Repository root](../../README.md)

# 1700. Number of Students Unable to Eat Lunch

## What the problem asks

Students stand in a line, each preferring a circular sandwich (0) or a square one (1), and a stack of sandwiches is given in order. The student at the front takes the top sandwich when it matches their preference and leaves; otherwise they go to the back. The answer is how many students are still waiting when no one left can be served.

The official contract is at https://leetcode.com/problems/number-of-students-unable-to-eat-lunch/ and its examples answer `0` for `1, 1, 0, 0` against `0, 1, 0, 1` and `3` for `1, 1, 1, 0, 0, 1` against `1, 0, 0, 0, 1, 1`.

## Three hints, in order

- The line is a queue and the sandwiches are a position in a fixed order, so one index says which sandwich is on top.
- A rotation is a student going to the back, and a match is a student leaving and the top moving on.
- The serving ends when a full lap passes with no match, because that means nobody left wants the sandwich on top.

## The solution

```java
    public int countStudents(int[] students, int[] sandwiches) {
        Deque<Integer> line = new ArrayDeque<>();
        for (int student : students) {
            line.addLast(student);
        }
        int top = 0;
        int waiting = line.size();
        int passed = 0;
        while (!line.isEmpty() && passed < waiting) {
            int student = line.removeFirst();
            if (student == sandwiches[top]) {
                top++;
                waiting = line.size();
                passed = 0;
            } else {
                line.addLast(student);
                passed++;
            }
        }
        return line.size();
    }
```

The counter is the whole trick. A match resets it, because the line has changed enough that the next lap is a fresh chance; a rotation adds one. When the counter reaches the number of students still waiting, every one of them has been seen and refused the same sandwich, so no further lap can help and the answer is the size of the line.

## What it costs

- Each student is removed and re-added at most once per lap, and the number of laps is bounded by the number of students, so the work is at most quadratic in the worst case and linear in practice.
- The space is one entry per waiting student.

## What the tests check

- Both official examples.
- Two hundred random lines of up to eight students against a count of each preference, which is the closed form: once the sandwiches run out of a kind nobody wants, the rest of the line cannot be served.

![Diagram: rotate until a lap finds nothing](../diagrams/fifo-solution-1700.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Students wait in a queue"]
 A --> B["A match leaves, a mismatch rotates"]
 B --> C["A full lap ends the serving"]
```

</details>
