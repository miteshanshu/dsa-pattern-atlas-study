# Solution: Elimination Game (390)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 390](../diagrams/tower-of-hanoi-solution-390.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["State: n numbers, pass from the left"] --> B
 B["One pass keeps 2, 4, 6 and so on"] --> C
 C["That is n / 2 numbers, pass from the right"] --> D
 D["The mirror gives n / 2 + 1 minus it"] --> E
 E["Double the survivor"]
```

</details>

## Problem and contract

[Problem 390](https://leetcode.com/problems/elimination-game/) gives a list `arr` of the integers `1` to `n` in increasing order. Remove the first number and every other number after it, from left to right. Then repeat from right to left, removing the rightmost number and every other number from the remaining numbers. Alternate until one number remains, and return it. Official examples: `n = 9` gives 6 and `n = 1` gives 1. Official constraint: `1 <= n <= 10^9`.

## Approach

After the first pass from the left only the even numbers are left, `2, 4, 6` and so on, which is `n / 2` numbers, and each is twice its place in the list. The next pass runs from the right. Number the remaining list from 1. The survivor of a pass from the right in a list of `m` numbers is the mirror of the survivor of a pass from the left: if the pass from the left leaves place `p`, the pass from the right leaves place `m + 1 - p`. So the survivor of `n` numbers is `2 * (n / 2 + 1 - last(n / 2))`, where `last` is the survivor of the same question for `n / 2` numbers with the pass from the left. The base case is `n = 1`, which is 1. The calls are `n` halved down to 1, so about 30 for 10^9, and the depth is the same. The state is the size and the direction, and the direction flips by the mirror, as the roles of the pegs do in the lesson.

## Native code

```java
/** Standalone solution: after the first left-to-right pass only the even numbers remain, which is a list half as long numbered 2, 4, 6 and so on. The next pass runs right to left, so the survivor of n numbers is 2 * (n / 2 + 1 - the survivor of n / 2 numbers). */
public final class EliminationGame {
    public int lastRemaining(int n) {
        return last(n, new int[1]);
    }

    /** The calls made for this n, counted by running the search. */
    public int calls(int n) {
        int[] calls = new int[1];
        last(n, calls);
        return calls[0];
    }

    private int last(int n, int[] calls) {
        calls[0]++;
        if (n == 1) return 1;
        return 2 * (n / 2 + 1 - last(n / 2, calls));
    }
}
```

## Complexity

Time O(log n) calls. Space O(log n) for the calls. The largest input, 10^9, makes 30 calls.

## What was tested

The official examples above, every `n` from 1 to 3000 against a list with removals, 3000 random `n` up to 10^9 against a loop that keeps the first number and the step, and 10^9 itself, in the module tests, plus 10000 random cases from a separate harness (seed 1051), half against the list and half against the loop. The two oracles are different methods from the recursion.

## Mistakes to avoid

- Forgetting the mirror, so the second pass gives the wrong place.
- Doubling without adding back the 1 in `n / 2 + 1`.
- Simulating the list for `n` up to 10^9, which runs out of memory.
- Mixing the survivor of a pass from the right with the survivor of a pass from the left.
