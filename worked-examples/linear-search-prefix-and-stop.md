# First, last and every match have different exits

[Linear search](../06-searching-algorithms/notes/01-linear-search.md) · [Pattern](../patterns/sequential-traversal-search.md) · [Repository](../README.md)

Take `values = [8, 3, 8, 8, 1]` and target `8`. Before reading anything, the first-match answer is unknown. A successful equality at index `0` settles it immediately. The answer is `0`, with one target comparison. A scan from the back tests index `4`, rejects `1`, tests index `3` and returns `3`. That is the last index, with two target comparisons in that direction.

## Trace every-match state

Start `answer = []`. At index `0`, append `0`. Index `1` is not a match. Index `2` appends `2`. Index `3` appends `3`. Index `4` adds nothing. Only then can the method return `[0, 2, 3]`. Counting follows the same five comparisons but keeps `0, 1, 1, 2, 3, 3` as the initial and subsequent counts instead of storing positions.

![Diagram: Sequential search reasoning](diagrams/linear-search-prefix-and-stop.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 8, 3, 8, 8, 1; target 8"] --> B["First: test index 0; return 0"]
 B --> C["Last: start at index 4; reject 1"]
 C --> D["Then match index 3; return 3"]
 D --> E["All: visit every index 0 through 4"]
 E --> F["Collect 0, 2, 3; return after final test"]
```

</details>

For target `6`, every equality fails. First-index search returns `-1`, count returns `0`, and all-indices returns `[]`. Those are contract-specific representations of absence. A zero count is not a valid substitute for the first-index absence marker because index zero can be a real answer.

For `[]`, the loop body never executes. For `[8]`, first and last are both `0`. For `[3]` and target `8`, both are `-1`. The invariant needs no special repair for these cases. The empty prefix and an exhausted array already cover them.

## Nested traversal without duplicate word indices

Now use `words = ["abc", "bcd", "aaaa", "cbc"]` and target `'a'`. In word `0`, character `0` matches and the inner scan stops. Save word index `0`, not character index `0`. Word `1` rejects all three characters. Word `2` matches its first character and saves index `2` once, despite containing four copies of `'a'`. Word `3` rejects all three characters. Return `[0, 2]`.

The word's index advances only after the current word is settled. `break` exits the inner character loop. It must not terminate the outer loop and it must not continue adding the same word for later character matches. [The standalone word adapter](../06-searching-algorithms/judge/linear-word-membership/Solution.java) is independently compilable. [The generic source](../06-searching-algorithms/src/main/java/atlas/searching/LinearSearch.java) additionally checks nulls and freezes outputs.

That membership phase makes eight character comparisons for this example: `1 + 3 + 1 + 3`. The generic method also checks the four word references before beginning membership. When the target is absent, the character count equals total word length. The worst case is `O(w + L)` for `w` words and `L` total code units, not a blanket `O(w squared)`. Lengths need not equal the number of words.

## What the tests prove, and what they do not

JUnit enumerates every ternary array through length eight and five targets, checking first, last, all, count, observed first-comparison count and input preservation against an index-stream oracle. Seeded cases test sorted ranks separately. Word tests include all binary words through length eight, empty words and surrogate code units. Large repeated arrays check both ends and full misses.

Those checks do not establish Unicode grapheme matching or concurrent-array safety. Neither is the declared contract. See [the original practice solutions](../problem-sets/linear-search-practice.md) for the narrower lowercase-English task.
