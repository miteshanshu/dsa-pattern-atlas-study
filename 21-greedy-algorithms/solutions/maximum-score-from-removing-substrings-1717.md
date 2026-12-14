# 1717. Maximum Score From Removing Substrings

## The statement

A string can have "ab" or "ba" removed, each for its own number of points, as often as possible. Return the largest total score.

## Hints

1. Removing one kind of pair can create the other, so the order of removals matters.
2. Take the more valuable pair first, always.
3. A stack removes one kind of pair in a single pass; run it twice.

## The solution

```java
    /** The largest score from removing both kinds of pair. */
    public static int maximumGain(String s, int x, int y) {
        if (x >= y) {
            String left = remove(s, 'a', 'b');
            return x * ((s.length() - left.length()) / 2) + y * ((left.length() - remove(left, 'b', 'a').length()) / 2);
        }
        String left = remove(s, 'b', 'a');
        return y * ((s.length() - left.length()) / 2) + x * ((left.length() - remove(left, 'a', 'b').length()) / 2);
    }
```

## What it costs

Two passes over the string and a buffer for the survivors, so the time is linear and the extra space is the length of the string.

## On the official examples

- `cdbcbbaaabab` with 4 for ab and 5 for ba gives 19: the ba pairs go first, then the ab pairs.
- `aabbaaxybbaabb` with 5 for ab and 4 for ba gives 20: the ab pairs go first, and the order flips.

The demo prints these as `q1717 first 19 brute 19` and `q1717 second 20 brute 20`.

## Why the valuable pair goes first

Every removal of one pair can expose or destroy an opportunity for the other, so an order has to be chosen. Taking the more valuable pair first is never worse: any removal of the cheaper pair that blocks a more valuable one can be replaced by the more valuable removal, and the leftover string is the same or better.

The row's tests compare the reading with a search that tries every removal order recursively, on two hundred random strings, and the two agree on every case.

## Where to read next

- [Practice](../problem-sets/lxc-practice.md)
- [The feasible prefix rule](../explanations/lxc-feasible.md)
- [Lexicographical greedy with a feasible prefix](../../patterns/lexicographical-feasible-prefix.md)
- [Chapter 21](../README.md)

![Diagram: maximum score from removing substrings](../diagrams/lxc-solution-1717.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Compare the two pair values] --> B[Remove the more valuable pair first]
    B --> C[One stack pass for that pair]
    C --> D[Run the other pair on what is left]
    D --> E[Add both scores]
```

</details>
