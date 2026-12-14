[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 1871. Jump Game VII

## The statement

A row of positions is given as a string of zeros and ones, with the reading starting on the first position. Every jump must be at least a given length and at most another, and it may only land on a zero. Return whether the last position can be reached.

## Hints

1. The places an index can come from are the indexes between the two jump lengths behind it, which is a window that slides forward by one.
2. Keep a flag per position saying whether it can be reached, and one count of the reachable positions inside the window.
3. A position can be reached when the count is positive and the position holds a zero.

## The solution

```java
package atlas.greedy;

/** LeetCode 1871. Jump Game VII. */
public final class Q1871 {

    private Q1871() {
    }

    /**
     * Returns whether the last index can be reached when every jump is between the two limits and lands
     * on a zero.
     *
     * @param s the row of positions, where a one cannot be landed on
     * @param minJump the shortest jump allowed
     * @param maxJump the longest jump allowed
     * @return true when the last index is reachable
     */
    public static boolean canReach(String s, int minJump, int maxJump) {
        int size = s.length();
        if (s.charAt(size - 1) != '0') {
            return false;
        }
        boolean[] reachable = new boolean[size];
        reachable[0] = true;
        int window = 0;
        for (int at = 1; at < size; at++) {
            int entering = at - minJump;
            if (entering >= 0 && reachable[entering]) {
                window++;
            }
            int leaving = at - maxJump - 1;
            if (leaving >= 0 && reachable[leaving]) {
                window--;
            }
            if (window > 0 && s.charAt(at) == '0') {
                reachable[at] = true;
            }
        }
        return reachable[size - 1];
    }

    /** Tries every jump from every reachable position, for small inputs. */
    public static boolean brute(String s, int minJump, int maxJump) {
        int size = s.length();
        boolean[] reachable = new boolean[size];
        reachable[0] = true;
        for (int at = 0; at < size; at++) {
            if (!reachable[at]) {
                continue;
            }
            int limit = Math.min(size - 1, at + maxJump);
            for (int to = at + minJump; to <= limit; to++) {
                if (s.charAt(to) == '0') {
                    reachable[to] = true;
                }
            }
        }
        return reachable[size - 1];
    }
}
```

## What it costs

One pass over the positions, with two array reads per position for the count, so the positions once and one flag and one count as extra space. The search in the same file expands every reachable position in full and costs the positions times the jump range.

## On the official examples

- 011010 with jumps of two to three reaches the end: from 0 the reading jumps to 3, which is a zero, and from 3 it jumps to 5, the last position.
- 01101110 with the same jumps does not, because the zeros that remain reachable cannot reach the end within the limits.
- 0000 with jumps of exactly one reaches the end, and there the window is one position wide, so every position has to be reachable for the next one to be.

## Why the count is enough

The flag for a position asks whether any reachable position lies inside its window, and the count answers exactly that. Which one it is does not matter, because every position in the window can reach the position being decided, and the reading only needs one.

The count is kept as the window slides: one position enters at the near end and one leaves at the far end, and each changes the count only if it was reachable. That is what keeps the whole reading linear instead of the positions times the jump range.

## Why the single number does not survive

The row's own problem carries one number because its reachable set is a stretch. Here a smallest jump length of two skips the position next door, so the reachable set has holes, and a number that describes a stretch would call a hole reachable. The count is the smallest summary that survives the holes.

![Diagram: Count the reachable positions in the window](../diagrams/jmp-solution-1871.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count reachable positions in the window] --> B[Add the one entering]
  B[Add the one entering] --> C[Drop the one leaving]
  C[Drop the one leaving] --> D[Land only on a zero]
```

</details>

## Where to read next

- [Maximum Reach Tracking](../../patterns/maximum-reach-tracking.md)
- [Jump Game](jump-game-55.md)
- [When the reachable set is not a stretch](../explanations/jmp-window.md)
- [The row that teaches the reading](../notes/07-jump-game-i.md)
