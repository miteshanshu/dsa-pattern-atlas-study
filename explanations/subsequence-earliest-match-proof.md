# Why the earliest subsequence match is safe

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## The claim needs an objective

For order-preserving unweighted existence, choosing the earliest feasible next matching text position cannot destroy success. This says nothing about how many embeddings exist or which weighted embedding is best. I make that boundary explicit before calling the move greedy.

Let the candidate have m code units and the text n. A valid embedding is a strictly increasing sequence p0 through p(m-1), with candidate[j] equal to text[pj]. Strictly increasing is what prevents using one text position for both copies of a repeated letter.

## Exchange argument by induction

Take any valid embedding. Greedy chooses the earliest occurrence of candidate[0], so g0 <= p0. Now assume gj <= pj. Because p(j+1) > pj, p(j+1) is also after gj. It is a feasible next match for greedy. Greedy chooses the earliest feasible one, so g(j+1) <= p(j+1). The argument repeats to the final candidate position.

Therefore if a valid embedding exists, greedy finds all m positions. Conversely every greedy success directly produces a valid embedding because it advances the text before considering the next match. These two implications prove both true and false answers. Failure to find a next match cannot be repaired by choosing an earlier candidate match later.

## Visual dominance chain

![Diagram: subsequence earliest match proof](../05-strings/diagrams/subsequence-earliest-match-proof.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Any valid embedding uses p0, p1, ..."] --> B["First greedy match g0 is no later than p0"]
 B --> C["Assume gj is no later than pj"]
 C --> D["Next solution position is still available after gj"]
 D --> E["Greedy next match is no later than that position"]
 E --> F["Every existing embedding implies greedy success"]
```

</details>

[Editable source](../05-strings/diagrams/subsequence-earliest-match-proof.mmd).

## Loop invariant and termination

Before scanning text position j, matched is the maximum length of a candidate prefix that can be embedded in text[0,j). On mismatch, the new text unit cannot extend that prefix. A longer prefix was impossible before and cannot appear without extending this one. On equality, one more candidate unit becomes possible. A single new text unit cannot extend two positions of an embedding because its positions must be distinct.

The text pointer increases on every iteration and is bounded by n. The matched pointer never decreases and is bounded by m. The loop checks matched < m before accessing the next candidate unit. Empty candidate succeeds without indexing it.

## Actual example

Candidate `aab`, text `aaababb`. Greedy returns [0,1,3]. Another solution [1,2,5] is valid but leaves less room at every corresponding position. Skipping a at 0 cannot improve the existence answer. For candidate `aec`, text `abcde`, the earliest a and e leave no c. There is no alternative e before the chosen one, so no hidden later choice can save the match.

## Counterexamples to broader claims

Candidate `aa` in `aaa` has embeddings [0,1], [0,2] and [1,2]. A boolean greedy scan returns true once, not count three. If text positions have rewards, the earliest match may have a lower reward than a later one. If the task asks for the longest sequence common to both inputs, it must decide which candidate units to skip too. This lesson treats the candidate as fixed and mandatory.

A substring cannot skip b from `abc` to match `ac`. A multiset check accepts reordered `ba` and `ab`, which is wrong for subsequences. These are separate specifications, not edge cases to patch into the same algorithm.

## Implementation and validation

The [scan template](../patterns/subsequence-two-pointers.md) matches [compiled Java](../05-strings/src/main/java/atlas/strings/Subsequences.java). Tests compare 31 candidates through length four with 255 texts through length seven, 7905 pairs, against deletion-mask enumeration. Random arbitrary UTF-16 pairs use an independent Boolean table. Witness indices are checked for equality and strict increase; empty/null, reuse, ownership and long inputs are tested separately.

## Revision questions

What exactly is earliest about the returned witness? It is coordinatewise no later than any other embedding. Does this imply the fewest skipped positions overall? No, the objective here is existence, and leading/trailing gaps are not optimized. Why not reset on mismatch? Skipping unmatched text is allowed. Why not sort? Sorting changes the relative order that defines the answer.

[Lesson](../05-strings/notes/13-subsequence-checking.md) | [Trace](../worked-examples/subsequence-frontier-trace.md) | [Practice](../problem-sets/subsequence-checking-practice.md)
