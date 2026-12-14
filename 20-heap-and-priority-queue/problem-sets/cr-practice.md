[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the whole string rearranged, and two letters kept apart

The first problem is this row's reading on a string, and the second is the same greedy on two counts, where the only rule is that three equal letters may not stand together.

## 767. Reorganize String

Medium. Rearrange the characters so that no two neighbours are equal, or report that it cannot be done. The most frequent character decides it: a max heap takes it first, holds it for one round, and the ceiling of half decides whether any arrangement exists.

- Rearrange aab, where the answer is aba.
- Then aaab, where no arrangement exists, and say which count refused it.
- Then vvvlo, where the answer is vlvov, and say what the hold does on the second round.

## 984. String Without AAA or BBB

Medium. Build a string of a copies of a and b copies of b with no three equal letters in a row. Each round takes the letter with more copies left, unless the last two letters are that letter, in which case it takes the other.

- Build one a and two bs, where a valid answer is bab.
- Then four as and one b, where the answer is aabaa.
- Then say why the larger count is taken first, and what the exception protects against.

## The order to try them

1. Read [why the frequent character is held](../explanations/cr-hold.md) and write the hold from memory.
2. Solve 767, then say which count refuses a string.
3. Solve 984, then say what the last two characters have to do with the choice.
4. Come back to [the row](../notes/15-reorganise-string.md) and say what the two problems share.

![Diagram: the practice route](../diagrams/cr-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[767 rearranges the whole string] --> B[A character above the ceiling makes it impossible]
  B --> C[984 builds from two counts]
  C --> D[Take the larger count unless the last two are equal]
```

</details>

## Where to read next

- [Reorganize String](../solutions/reorganize-string-767.md)
- [String Without AAA or BBB](../solutions/string-without-aaa-or-bbb-984.md)
- [The guide this row writes](../../patterns/max-heap-greedy-refill.md)
