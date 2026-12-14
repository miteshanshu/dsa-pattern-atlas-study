[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 767. Reorganize String

## The statement

Rearrange the characters of a string so that no two neighbouring characters are equal, and return the empty string when no such arrangement exists.

## Hints

1. Only the most frequent character can make the arrangement impossible, because every other character has somewhere to go.
2. The most frequent character has to be placed as early as possible, and it cannot be placed twice in a row.
3. A max heap of the counts gives the most frequent in one read, and holding it back for one round is what stops the repeat.

## The solution

```java
/** LeetCode 767. Reorganize String. */
public final class Q767 {

    private Q767() {
    }

    /**
     * Rearranges the string so that no two neighbouring characters are the same, or returns the empty
     * string when that is impossible.
     *
     * <p>The reading is the row's: a max heap of the counts takes the most frequent character each
     * round, and that character is held back for one round so it cannot be placed twice in a row. A
     * character that appears more often than the places that can separate it makes the arrangement
     * impossible, which the check on the largest count decides before any placement happens.</p>
     */
    public static String reorganizeString(String s) {
        return CharRefill.byHeap(s).text();
    }
}
```

## What it costs

The heap holds at most one entry per distinct character, so each round costs the logarithm of the alphabet and the whole arrangement costs the length times that. The counts are one array over the alphabet.

## On the official examples

- The string aab arranges as aba, with the b between the two a's.
- The string aaab has no arrangement, because the three a's need two characters between them and only one b exists.
- The string vvvlo arranges as vlvov, with the three v's separated by the l and the o.

## Why the ceiling of half decides it

A character that appears c times needs at least c minus one other characters to separate it, so c can be at most one more than everything else, which is the same as c being no more than the ceiling of half the length. Checking that before placing anything is what turns an impossible input into an empty answer instead of a half built string.

![Diagram: the ceiling, the pop, the release and the hold](../diagrams/cr-solution-767.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count the characters] --> B[Refuse a count above the ceiling of half]
  B --> C[Pop the largest count and append it]
  C --> D[Release the character held before]
  D --> E[Hold the one just used]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/max-heap-greedy-refill.md)
- [String Without AAA or BBB](string-without-aaa-or-bbb-984.md)
- [The row that teaches the reading](../notes/15-reorganise-string.md)
