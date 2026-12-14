# Count unequal bins, not matching letters

[Chapter](../README.md) | [Repository](../../README.md)

## What the counter actually means

Let need[c] be the pattern frequency and have[c] the live-window frequency. Define `unequal` as the number of alphabet bins where these integers differ. It does not count missing copies, distinct pattern letters, surplus copies or matching positions. There are exactly 26 bins under this contract. Equal zero bins count as equal too.

For pattern `aab` and window `aaa`, need is a:2,b:1 and have is a:3. Only a and b disagree, so unequal is 2. There are not three mismatches simply because the window has three positions. When the window becomes `aab`, both disagreeing bins become equal and unequal becomes zero.

## Derive the update

Only one bin changes when an occurrence enters or leaves. All other equality facts stay true or false exactly as before. Subtract 1 if the old bin was unequal. Apply delta +1 or -1. Add 1 if the new bin is unequal. The total now counts all unequal bins again. This is a local contribution proof, independent of whether the update is an insertion or expiration.

The possibilities are unequal-to-unequal, unequal-to-equal, equal-to-unequal and equal-to-equal. A nonzero delta cannot keep equal-to-equal for this one bin, but the generic contribution rule remains correct. A complete slide can return to equality when its entering and leaving letters are the same. There must be no answer query in the intermediate width-m+1 state.

At initialization have is zero. Unequal is therefore the number of nonzero bins in need, not 26. A target `aaaa` starts with unequal 1. A matches-counter formulation would instead start with 25 equal zero bins. Both can work, but mixing one formulation's initialization with the other's success condition cannot.

## Why zero is an exact certificate

Unequal is a count of failed equalities, so unequal zero means every bin agrees. Full frequency equality implies the same total mass automatically. The explicit full-window guard remains useful because it states the query point and prevents the implementation from relying on an unstated mass argument during warm-up. With a nonempty valid pattern, exact full histogram equality cannot happen in a shorter range anyway.

By contrast, a counter of target letter types satisfied at least to quota does not certify equality for arbitrary width. Pattern `ab` is covered by `aXb`, but the range is not a permutation. At fixed width m, meeting every quota uses all m positions, so no surplus remains. That extra width-and-total-mass proof is required if using a containment counter.

## Complexity and implementation tradeoff

Each update checks two integer equalities and changes one count. There are O(n) updates plus O(m+26) initialization and complete validation. Working state is two arrays and one scalar. With a variable alphabet, rescanning all bins costs O(q sigma), while a maintained contribution counter can avoid that factor. With sigma fixed at 26, both versions are asymptotically linear.

Read the `update` helper in [PermutationWindow](../src/main/java/atlas/window/PermutationWindow.java). The [trace](../worked-examples/permutation-first-witness-ledger.md) independently recomputes all bins in tests, so a corrupted counter cannot silently validate itself. Practice should include a surplus repeated letter, a disappearing needed letter, an irrelevant letter and equal entering/leaving symbols. Explain these cases before writing compressed one-line updates.

## Visual explanation

![Diagram: Count unequal bins, not matching letters](../diagrams/permutation-equality-counter.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["One frequency bin will change"] --> N1
 N1["Subtract one if the old bin was unequal"] --> N2
 N2["Apply the insertion or expiration"] --> N3
 N3["Add one if the new bin is unequal"] --> N4
 N4["All other bins keep their contributions"] --> N5
 N5["Counter zero means every bin agrees"]
```

</details>

[Editable source](../diagrams/permutation-equality-counter.mmd) | [SVG](../diagrams/permutation-equality-counter.svg)
