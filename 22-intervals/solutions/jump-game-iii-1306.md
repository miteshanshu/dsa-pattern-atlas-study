# 1306. Jump Game III

![Diagram: visiting every reachable index once](../diagrams/icv-solution-1306.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Start at the given index] --> B[Push both landings]
    B[Push both landings] --> C[Mark every index once]
    C[Mark every index once] --> D[A zero answers true]
    D[A zero answers true] --> E[Nothing left to visit answers false]
```

</details>

## The statement

An array of non-negative values and a start index. From an index you may move by the value stored there, forwards or backwards, and you win when you stand on a zero.

## Hints

1. The reachable indexes are a set, not a stretch, because the step length changes at every position.
2. Keep a mark per index so each one is visited once, and a stack of the indexes still to visit.
3. A zero anywhere in the visited set answers true; an empty stack answers false.

## The solution

```java
    /** True when some reachable index holds zero. */
    public static boolean canReach(int[] arr, int start) {
        if (arr == null || arr.length == 0 || start < 0 || start >= arr.length) {
            return false;
        }
        boolean[] seen = new boolean[arr.length];
        int[] stack = new int[arr.length];
        int size = 0;
        stack[size++] = start;
        seen[start] = true;
        while (size > 0) {
            int at = stack[--size];
            if (arr[at] == 0) {
                return true;
            }
            int down = at - arr[at];
            int up = at + arr[at];
            if (down >= 0 && !seen[down]) {
                seen[down] = true;
                stack[size++] = down;
            }
            if (up < arr.length && !seen[up]) {
                seen[up] = true;
                stack[size++] = up;
            }
        }
        return false;
    }
```

## What it costs

Each index is pushed at most once and read once, so the walk is linear in the array with one mark per index.

## Why the count of rounds does not apply

A round of the expansion assumes that everything reachable in one step is a stretch of neighbouring indexes. Here a position reaches two indexes that may be far apart, and a gap between them is not reachable, so the reachable set has holes and only a visit per index can answer the question.

## Where to read next

- [The practice route](../problem-sets/icv-practice.md)
- [The four questions side by side](../comparisons/icv-forms.md)
