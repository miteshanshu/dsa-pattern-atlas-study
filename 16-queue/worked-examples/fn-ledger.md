[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Six Characters, Six Answers

## The script

A line of two cells starts empty and is fed `a a b c b d`, one character at a time. After each arrival the answer is written down, and the recounting oracle runs beside it so the two can be compared.

## Call by call

- Feed `a`. Counts hold one `a`, the line holds `a`, the answer is `a`.
- Feed `a` again. The count becomes two, so the front is trimmed, then the next front is trimmed as well, and the line is empty. The answer is `#`.
- Feed `b`. Counts hold `b` once, the line holds `b`, the answer is `b`.
- Feed `c`. The line holds `b c` and the answer is still `b`, which is the oldest unique character.
- Feed the second `b`. Its count becomes two, so the front is trimmed and the line holds `c b`. The answer is `c`.
- Feed `d`. The line holds `c b d`, the answer is still `c`, and the stream ends.

## What the counters say

- Six characters fed and six enqueues, one per arrival.
- Three trims, which is one for the second `a`, two for the second `a` again, and one for the second `b`. The line is empty after the first of those and holds two characters after the last.
- Three characters still waiting at the end, and a peak of three, reached when `b c b` was in the line.
- Two characters reached a count of two, which are `a` and `b`.

## Reading the answers

The answers read `a # b b c c`. The hash is not a character from the stream; it is the marker for "nothing is unique right now", which happens when the line has been emptied by trimming.

The oracle writes the same six answers, because it recomputes the counts from the whole stream at every step and scans for the first character with a count of one.

## The two problems, traced

The first problem asks for the first letter whose second occurrence appears earliest.

- For `abccbaacz`, the second occurrences are `a` at index five, `b` at four and `c` at three, so the answer is `c`.
- For `abcdd`, only `d` repeats, so the answer is `d`.

The second problem asks how many copies of a target word can be built from a source string.

- For the source `ilovecodingonleetcode` and the target `code`, the letter `c` appears twice in the source, so at most two copies are possible.
- For `abcba` and `abc`, the single `c` allows one copy, and for `abbaccaddaeea` and `aaaaa` the five `a`s allow one.


![Diagram: six arrivals, six answers](../diagrams/fn-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Feed six characters"]
 A --> B["A hash then b b c c"]
 B --> C["Three trims leave three"]
```

</details>
