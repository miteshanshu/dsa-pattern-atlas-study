# Solution: Letter Tile Possibilities (1079)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1079](../diagrams/generate-permutations-solution-1079.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the tiles"] --> B
 B["A call tries each unused tile"] --> C
 C["Skip a copy of the previous tile"] --> D
 D["Each tile taken makes a sequence"] --> E
 E["Return the sum of the counts"]
```

</details>

## Problem and contract

[Problem 1079](https://leetcode.com/problems/letter-tile-possibilities/) gives `n` tiles, each with a letter printed on it. Return the number of possible non-empty sequences of letters you can make using the letters printed on those tiles. Official examples: `tiles = "AAB"` gives 8, `tiles = "AAABBC"` gives 188 and `tiles = "V"` gives 1. Official constraints: `1 <= tiles.length <= 7` and the tiles are uppercase English letters.

## Approach

Sort the tiles so equal letters sit together, and keep a used flag for each tile. A call tries each tile that is not used. It skips a tile that equals the one before it when that one is not used, so equal tiles are taken in order and each distinct sequence is made once. A tile that is taken makes one sequence, and the call below counts the sequences that extend it, so the call adds one plus the count of the call below. The flag is cleared when the call returns. The top call makes no sequence of its own. The depth is at most 8. This is the used-array form of the lesson without a refusal test, and it counts and does not list.

## Native code

```java
import java.util.Arrays;

/** Standalone solution: sort the tiles, then one call extends the path by each unused tile with a used array. A tile is skipped when it equals the one before it and that one is not used, so each distinct sequence is made once. Every path of one or more tiles counts. */
public final class LetterTiles {
    public int numTilePossibilities(String tiles) {
        char[] c = tiles.toCharArray();
        Arrays.sort(c);
        return count(c, new boolean[c.length], new int[1]);
    }

    /** The calls made for these tiles, counted by running the search. */
    public int calls(String tiles) {
        char[] c = tiles.toCharArray();
        Arrays.sort(c);
        int[] calls = new int[1];
        count(c, new boolean[c.length], calls);
        return calls[0];
    }

    private int count(char[] c, boolean[] used, int[] calls) {
        calls[0]++;
        int total = 0;
        for (int i = 0; i < c.length; i++) {
            if (used[i]) continue;
            if (i > 0 && c[i] == c[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            total += 1 + count(c, used, calls);
            used[i] = false;
        }
        return total;
    }
}
```

## Complexity

Time: the calls are the sequences plus one, which is 13700 for seven different letters, the largest count. Each call scans the tiles, so the work is about 7 times that. Space O(n) for the calls and the flags.

## What was tested

The official examples above, 500 random tile strings against a set of the permutations of every mask of the tiles, in the module tests, the largest case `ABCDEFG` with 13699 sequences, plus 10000 random cases from a separate harness (seed 1050) that uses a table with binomial counts. The set oracle shares the permutation idea with the solution, and the table is a different method.

## Mistakes to avoid

- Counting only the sequences that use every tile.
- Counting the empty sequence.
- Skipping a copy when the one before it is used, which loses sequences.
- Forgetting to clear the used flag.
