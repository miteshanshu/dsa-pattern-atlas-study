[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 984. String Without AAA or BBB

## The statement

Given a copies of the letter a and b copies of the letter b, build a string that uses all of them with no three equal letters in a row. The problem guarantees that a valid string exists.

## Hints

1. The two counts are the only state, and a string is impossible only when one count is far larger than the other.
2. Taking the letter with more copies left keeps the counts close, which is what avoids a run of three.
3. The exception is the last two characters: when they are the same, the next letter must be the other one, whatever the counts say.

## The solution

```java
/** LeetCode 984. String Without AAA or BBB. */
public final class Q984 {

    private Q984() {
    }

    /**
     * Builds a string of a copies of "a" and b copies of "b" with no three equal characters in a row.
     *
     * <p>Each round takes the letter that still has more copies left, unless the last two characters
     * are that letter, in which case it takes the other one. Taking the larger count first is what
     * keeps the two counts from drifting apart, and the exception is what stops a run of three.</p>
     */
    public static String strWithout3a3b(int a, int b) {
        StringBuilder out = new StringBuilder(a + b);
        while (a > 0 || b > 0) {
            int length = out.length();
            boolean lastTwoSame = length >= 2 && out.charAt(length - 1) == out.charAt(length - 2);
            boolean takeA;
            if (lastTwoSame) {
                takeA = out.charAt(length - 1) == 'b';
            } else {
                takeA = a >= b;
            }
            if (takeA && a > 0) {
                out.append('a');
                a--;
            } else if (b > 0) {
                out.append('b');
                b--;
            } else {
                out.append('a');
                a--;
            }
        }
        return out.toString();
    }
}
```

## What it costs

One pass over the letters, so the work is the length and the space is the answer itself. There is no heap and no second structure, because two counts are all the state the greedy needs.

## On the official examples

- One a and two bs give a valid three letter string such as bab; the problem accepts any valid arrangement, so the test checks the length, the counts and the absence of three equal neighbours rather than one exact string.
- Four as and one b give aabaa, where the single b is the only thing that can separate the two pairs of a's.
- No as and two bs give bb, which needs no separation at all.

## Why the larger count goes first

If the larger count is always spent first, the two counts stay within one of each other, and two counts that differ by at most one can always be laid out without a run of three. The exception for the last two characters is the only place where that rule has to give way, because the run of three would break the string before the counts ever ran out.

![Diagram: the last two characters decide](../diagrams/cr-solution-984.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Look at the last two characters] --> B[If they are equal take the other letter]
  B --> C[Otherwise take the larger count]
  C --> D[Stop when both counts are used up]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/max-heap-greedy-refill.md)
- [Reorganize String](reorganize-string-767.md)
- [The row that teaches the reading](../notes/15-reorganise-string.md)
