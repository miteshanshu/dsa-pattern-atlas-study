# Solution: Find the K-th Character in String Game I (3304)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 3304](../diagrams/tower-of-hanoi-solution-3304.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start from k"] --> B
 B["Find the length, a power of two"] --> C
 C["k is 1: the letter a"] --> D
 D["Else k is in the second half"] --> E
 E["Ask for k minus half, add one"]
```

</details>

## Problem and contract

[Problem 3304](https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/) starts Alice with the string `word = "a"`. The operation changes each character to the next letter and appends the result to the word. Return the k-th character of the word after enough operations for it to have at least `k` characters. Official examples: `k = 5` gives `b` and `k = 10` gives `c`. Official constraint: `1 <= k <= 500`.

## Approach

Each operation doubles the word, so after `m` operations the word has `2^m` characters. Find the smallest length `len` that is a power of two and at least `k`. If `k` is 1 the letter is `a`. Otherwise `k` is in the second half of the word of length `len`, because `len / 2` is below `k`. The second half is the first half with every letter moved on by one, so the answer is the letter at position `k - len / 2`, moved on by one. That is the same question for a smaller position, and the call asks it. Each call removes the highest bit of `k - 1`, so the calls are the number of one bits in `k - 1` plus one, at most 9 for `k` up to 500, and the depth is at most 9. This is a weak fit for the lesson: it makes one call and lists no moves, and building the word is simpler.

## Native code

```java
/** Standalone solution for the first game: the word doubles each round, so the k-th character is the character at k minus half the length with one added letter. */
public final class KthCharacterOne {
    public char kthCharacter(int k) {
        return (char) ('a' + shift(k, new int[1]));
    }

    /** The calls made for this k, counted by running the search. */
    public int calls(int k) {
        int[] calls = new int[1];
        shift(k, calls);
        return calls[0];
    }

    private int shift(long k, int[] calls) {
        calls[0]++;
        if (k == 1) return 0;
        long len = 1;
        while (len < k) len *= 2;
        return (shift(k - len / 2, calls) + 1) % 26;
    }
}
```

## Complexity

Time O(log k) calls, each with a loop to find the length, so O(log^2 k) steps at most, and under 100 steps for `k` up to 500. Space O(log k) for the calls.

## What was tested

The official examples above, every `k` from 1 to 500 against the word built by running the operations, the call counts for `k = 1` and `k = 5`, in the module tests, plus 10000 random cases from a separate harness (seed 1051). The building oracle is a different method from the recursion.

## Mistakes to avoid

- Moving the letter on in the first half and not the second.
- Taking the length as the first power of two above `k` and not at least `k`, which is wrong when `k` is a power of two.
- Forgetting that `z` goes back to `a`, which cannot happen below 26 steps here but matters in 3307.
- Counting positions from 0 in one place and from 1 in another.
