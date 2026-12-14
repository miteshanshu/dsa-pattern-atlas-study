# A validity counter counts satisfied types

[Sliding Window](../README.md) | [Repository root](../../README.md)

## State the meaning before the update

need maps each required code point to its target frequency. have keeps only required keys currently present. required is need.size(). formed is the number of keys c with have(c)>=need(c). It is not the number of tokens in the window and not the number of matched copies.

For target AABC, required is three. Empty window has formed zero. One A leaves formed zero. The second A makes formed one. A third A keeps formed one. Adding B then C reaches three. This threshold interpretation is the exact Frequency Map + Validity Counter mapping for [source row 10.11](../notes/11-minimum-window-substring.md).

## Entry and removal thresholds

On entry for required c, increment have(c), then compare the new count with need(c). Equality is the one upward crossing. Increasing again above the threshold cannot add another satisfied type. Irrelevant tokens do nothing to map state.

Before removing a required c, compare its old count with need(c). If equal, this removal crosses below the threshold, so formed decreases. Then decrement have, removing a zero key. If the old count was greater than need, the extra copy can leave without losing coverage.

For AAABBC/AABC at end six, have is A 3 B 2 C 1 and formed is three. Record [0,6). Remove the first A, leaving A 2 and formed three. Record [1,6). Remove another A, leaving A 1 and formed two. Stop shrinking. Dropping another token would not recover the missing A.

## Complete invariant and proof

Before each addition, need remains fixed and have describes exactly the current retained range for required keys. formed equals the number of satisfied types. Updating one count changes satisfaction only at the equality threshold, so the scalar remains correct. Coverage is equivalent to formed==required because all target requirements are positive.

Every removed start produced a valid candidate before removal. Future extension only makes that start's window longer. When the retained range becomes invalid, every later start is a subset and also invalid. Thus shrinking visits the only new starts that might improve the optimum. Combined with the counter invariant, this proves the minimum, not merely a valid result.

## Costs and alternatives

Each right token enters once; each left token leaves once. Map updates use expected constant time. The search is expected O(m+n), with O(k) map entries plus O(m+n) decoding/offset arrays in this implementation. Trace adds at most min(cap,m) immutable events and does not stop the scan when full.

The [missing-copy method](cover-copy-deficits.md) stores another invariant and is equivalent only after using its own update rules. The [objective comparison](../comparisons/minimum-cover-objectives.md) explains why direct at-most subtraction is unnecessary for minimum cover. The [practice route](../problem-sets/cover-counter-practice.md) transfers validity into counting and replacement.

For revision, build a test where target duplicates matter, a test where surplus removal stays valid, and a test where an irrelevant leading token should be removed. Explain why incrementing formed on every have>=need would overcount the third A.

## Visual explanation

![Diagram: A validity counter counts satisfied types](../diagrams/cover-validity-counter.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Target AABC has three required types] --> B[First A does not satisfy A]
 B --> C[Second A crosses threshold]
 C --> D[Third A is surplus]
 D --> E[B and C complete coverage]
 E --> F[Remove surplus A and stay valid]
 F --> G[Remove necessary A and lose one type]
```

</details>

[Diagram source](../diagrams/cover-validity-counter.mmd) | [Sliding Window](../README.md) | [Repository root](../../README.md)
