[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 1718. Construct the Lexicographically Largest Valid Sequence

Medium. The value one appears once and every other value from one to n appears twice, and the two copies of a value must sit exactly that many positions apart. Among all the arrays that obey this, the largest one is wanted, read from the left.

## The examples

```text
n = 3  ->  [3, 1, 2, 3, 2]
n = 5  ->  [5, 3, 1, 4, 3, 5, 2, 4, 2]
```

The array always has two n minus one positions. For n equal to three that is five positions, and the statement notes that 2, 3, 2, 1, 3 is valid as well but smaller.

## The solution

The array is filled from the left. At each empty position the largest unused value is tried first, and a value is refused when the position its second copy needs is already taken. Because the values are tried from large to small, the first complete array the search reaches is the largest one, so the search can stop at the first answer instead of comparing answers.

This is the row's placement rule read against what is already placed. The row refuses a colour a neighbour holds; this refuses a value whose partner position is occupied.

## What it costs

The search is bounded by the number of values, which the statement keeps at twenty, so the array has at most thirty nine positions. The recursion goes one level per position, so it never goes deeper than thirty nine frames, and the search stops at the first complete array.

## How it relates to the row

The row's rule reads the neighbours of the vertex being decided. This reads the two positions that the value touches: the current one and the one exactly value places further on. It is the same check on a line instead of a graph, and the same undo when a value turns out to block the rest.

![Diagram: Placing a value at a distance](../diagrams/graph-backtracking-solution-1718.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Largest unused value first"] --> B["Second copy value places on"]
 B --> C["That place is taken: refuse"]
 C --> D["Array full: largest answer"]

```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

Fill the array from the left. The first empty position must be filled by something, and trying the largest value there is what makes the answer the largest.

</details>

<details>
<summary>Hint 2</summary>

The value one is the exception: it appears once, so it needs no partner position. Every other value needs the position value places to its right to be empty.

</details>

<details>
<summary>Hint 3</summary>

Because the values are tried from large to small, the first array that fills every position is already the largest. There is no need to keep a best answer and compare.

</details>

## The accepted source

```java
class Solution {
    public int[] constructDistancedSequence(int n) {
        int[] answer = new int[2 * n - 1];
        boolean[] used = new boolean[n + 1];
        fill(answer, used, n, 0);
        return answer;
    }

    private boolean fill(int[] answer, boolean[] used, int n, int at) {
        if (at == answer.length) {
            return true;
        }
        if (answer[at] != 0) {
            return fill(answer, used, n, at + 1);
        }
        for (int value = n; value >= 1; value--) {
            if (used[value]) {
                continue;
            }
            if (value == 1) {
                answer[at] = 1;
                used[1] = true;
                if (fill(answer, used, n, at + 1)) {
                    return true;
                }
                used[1] = false;
                answer[at] = 0;
                continue;
            }
            int partner = at + value;
            if (partner < answer.length && answer[partner] == 0) {
                answer[at] = value;
                answer[partner] = value;
                used[value] = true;
                if (fill(answer, used, n, at + 1)) {
                    return true;
                }
                used[value] = false;
                answer[partner] = 0;
                answer[at] = 0;
            }
        }
        return false;
    }
}
```

The same class is kept in the chapter at [native/construct-the-lexicographically-largest-valid-sequence/DistanceFill.java](../native/construct-the-lexicographically-largest-valid-sequence/DistanceFill.java), and the judge adapter is [judge/construct-the-lexicographically-largest-valid-sequence/Solution.java](../judge/construct-the-lexicographically-largest-valid-sequence/Solution.java).
