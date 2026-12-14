# Solution: Number of Music Playlists (920)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 920](../diagrams/fibonacci-solution-920.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["State: playlist length and different songs"] --> B
 B["Length 0: 1 only with 0 songs"] --> C
 C["Last song is new: n minus songs so far"] --> D
 D["Last song repeats: songs minus k, at least 0"] --> E
 E["Add the two, reduce, store"]
```

</details>

## Problem and contract

[Problem 920](https://leetcode.com/problems/number-of-music-playlists/) asks for the number of playlists of `goal` songs, built from `n` different songs, where every song is played at least once and a song can be played again only after `k` other songs have played, modulo `10^9 + 7`. Official examples: `n = 3, goal = 3, k = 1` gives `6`, `n = 2, goal = 3, k = 0` gives `6`, and `n = 2, goal = 3, k = 1` gives `2`. Official constraint: `0 <= k < n <= goal <= 100`.

## Approach

Let `f(length, songs)` be the playlists of that length with exactly that many different songs. A playlist of length `0` counts as `1` only with `0` songs. A longer playlist must use at least one song, and cannot use more different songs than its length, so those cases return `0`. The last song is either new, which leaves a playlist of length one less with one song fewer and gives `n - (songs - 1)` choices, or a repeat, which leaves a playlist of length one less with the same songs and gives `max(songs - k, 0)` choices. Add the two, reduce, and store. The answer is `f(goal, n)`. The deepest chain is `goal + 1` calls, at most 101.

## Native code

```java
/** Standalone solution: a playlist of a given length with a given number of different songs ends in a new song or in a repeat, so two calls on a shorter playlist are added and a table keeps each (length, songs) answer, modulo 10^9 + 7. */
public final class MusicPlaylists {
    private static final int MOD = 1_000_000_007;

    public int numMusicPlaylists(int n, int goal, int k) {
        long[][] memo = new long[goal + 1][n + 1];
        for (long[] row : memo) java.util.Arrays.fill(row, -1);
        return (int) lists(goal, n, n, k, memo);
    }

    private long lists(int length, int songs, int n, int k, long[][] memo) {
        if (length == 0) return songs == 0 ? 1 : 0;
        if (songs == 0 || songs > length) return 0;
        if (memo[length][songs] >= 0) return memo[length][songs];
        long fresh = lists(length - 1, songs - 1, n, k, memo) * (n - (songs - 1)) % MOD;
        long repeat = lists(length - 1, songs, n, k, memo) * Math.max(songs - k, 0) % MOD;
        memo[length][songs] = (fresh + repeat) % MOD;
        return memo[length][songs];
    }
}
```

## Complexity

Time O(goal * n) states with two calls each, at most about `10000` states. Space O(goal * n) for the table and `goal + 1` calls waiting.

## What was tested

The official examples above, every `n` from 1 to 4, `goal` from `n` to 6 and `k` below `n` against a search over every sequence, the case `n = goal = 100`, which must equal `100!` modulo `10^9 + 7` for any `k`, and a case of `50` songs in `100` places against a bottom-up table, in the module tests. The separate harness (seed 1041) uses a bottom-up table for 30000 random cases. That table is built from the same two cases, so it is not independent of the recurrence, and one case in 50 is also checked against a search over every sequence.

## Mistakes to avoid

- Forgetting that every song must be played. The answer is `f(goal, n)`, not a sum over any number of songs.
- Letting the repeat factor go negative when `songs` is below `k`. It is `max(songs - k, 0)`.
- Counting the new-song factor as `n - songs`. Before the new song is added there are `songs - 1` songs used, so there are `n - (songs - 1)` choices.
- Multiplying two reduced values in an `int`. The product needs a `long`.
