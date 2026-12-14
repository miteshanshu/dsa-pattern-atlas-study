[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 473. Matchsticks to Square

## What the problem asks

An array of stick lengths is given, and the question is whether all of them can be used exactly once to form a square.

The official contract is at https://leetcode.com/problems/matchsticks-to-square/ and its examples answer `true` and `false`.

## Three hints, in order

- Every stick is used, so the total must divide by four and no stick may exceed one side.
- Place the longest sticks first, because they constrain the search most.
- Backtrack over the four sides, and stop a branch when a side is still empty, because the four sides are interchangeable.

## The solution

```java
    public static boolean makesquare(int[] matchsticks) {
        if (matchsticks == null) {
            throw new IllegalArgumentException("missing matchsticks");
        }
        if (matchsticks.length == 0) {
            throw new IllegalArgumentException("empty matchsticks");
        }
        int total = 0;
        for (int stick : matchsticks) {
            if (stick <= 0) {
                throw new IllegalArgumentException("not a length: " + stick);
            }
            total += stick;
        }
        if (total % 4 != 0) {
            return false;
        }
        int side = total / 4;
        int[] sorted = matchsticks.clone();
        Arrays.sort(sorted);
        for (int i = 0; i < sorted.length / 2; i++) {
            int swap = sorted[i];
            sorted[i] = sorted[sorted.length - 1 - i];
            sorted[sorted.length - 1 - i] = swap;
        }
        if (sorted[0] > side) {
            return false;
        }
        return place(sorted, 0, side, new int[4]);
    }
```

The search is over the four side sums rather than over a mask, and the mask of used sticks is what the recursion names when it moves to the next stick. The early exits on the total and on the longest stick do most of the work.

## What it costs

- Exponential in the worst case, with the longest-first order and the empty-side cut keeping it small.
- Four side sums and the recursion stack.
- No memo table, which a mask-keyed memo would need and which is easy to get wrong here.

## What the tests check

- Both official examples, four equal sticks, three sticks and twelve sticks.
- The agreement with an independent assignment search on five hundred random arrays.
- A missing array, an empty array and a zero length, refused.

![Diagram: total, place, backtrack](../diagrams/sb-solution-473.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Matchsticks] --> B[Total divided by four]
  B --> C[Place each stick on a side]
  C --> D[Backtrack when a side overflows]
  D --> E[Four equal sides]
```

</details>
