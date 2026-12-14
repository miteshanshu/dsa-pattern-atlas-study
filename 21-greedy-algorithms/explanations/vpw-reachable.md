# The set reading and the two-pass reading

## The set reading

The range reading keeps two numbers and assumes the counts between them are all reachable. The set reading drops the assumption and keeps the counts themselves.

Start with the set `{0}`. An opening bracket replaces each count with the count plus one. A closing bracket replaces each count with the count minus one, dropping the counts that would go below zero. A star does all three, so each count can stay, rise or fall. If the set ever becomes empty, no reading survives and the answer is no. At the end the answer is yes exactly when zero is in the set.

The set is slower, because its size can grow with the length of the string, but it says what the range only implies. When the two readings disagree, the range is wrong; the checks look for exactly that and find no disagreement.

## The two-pass reading

The third reading uses no range and no set. It reads the string twice with a plain counter.

Left to right, count an opening bracket as plus one and anything else, including a star, as plus one as well, and fail if the count goes negative. That pass asks whether the string can be read with every star opening. Right to left, count a closing bracket as plus one and anything else, including a star, as plus one, and fail if that count goes negative. That pass asks the mirror question, whether the string can be read with every star closing.

Both passes passing is the same as some reading balancing. One direction is easy: if a reading balances, then the generous pass, which opens at least as much as that reading at every prefix, cannot dip below zero, and the mirror pass cannot either. The other direction is the reason the pair is enough: the generous left pass rules out a closing bracket that arrives too early, and the mirror pass rules out an opening bracket that is never closed, which are the only two ways to fail.

The two-pass reading is the cheapest of the three, since it holds two counters and makes two passes. It is also the least obvious, which is why the row leads with the range and keeps this one as the cross-check.

## What the checks show

The row's harness compares the range reading, the set reading and the two-pass reading with a search that tries every reading of every star, on every string of brackets and stars up to length six, and on two hundred longer random strings. The three readings agree with the search on every one of those cases.

That is evidence rather than proof, and the row says so: the range argument above is the proof for the range reading, and the agreement is what makes the two-pass reading trustworthy in this row.

## Which reading to use

- Use the range when the answer is a yes or a no and the state is one number with a floor. It is linear time and constant space.
- Use the set when the state is a set of counts and the range argument does not hold, for example when a wildcard can change the count by more than one.
- Use the two-pass counter when the string is long and the question is the same yes or no, and you want the smallest constant.
- Use the search only to check the others, because it costs three to the number of stars.

![Diagram: the set reading](../diagrams/vpw-reachable.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Keep the set of reachable counts] --> B[An open moves a count up]
    B --> C[A close moves a count down]
    C --> D[A star does all three]
    D --> E[An empty set fails the string]
    E --> F[Zero in the set at the end decides]
```

</details>
