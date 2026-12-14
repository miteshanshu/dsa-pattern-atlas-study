# Missing copies and satisfied types are different counters

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Count the positive deficits

For each required token c, deficit(c)=need(c)-have(c). Positive means missing copies, zero means exactly enough, and negative means surplus. missing is the sum of positive deficits. With target AABC it starts at four, not three.

On entry, lower missing only when the old deficit was positive, then decrement that deficit. On removal, increment the deficit, then increase missing only when the new deficit is positive. The [core byMissingCopies](../src/main/java/atlas/window/MinimumCoverWindow.java) uses the equivalent old-deficit-equals-zero removal test. Irrelevant characters never create deficit keys.

## Compare the same window

For target AABC and window AB, A lacks one and C lacks one. missing is two. formed is one because only B is fully satisfied. For AAB, missing is one and formed is two. For AAABBC, missing is zero and formed is three. They answer the same boolean question using different quantities.

Do not initialize missing to distinct count or formed to target length. Do not decrement missing merely because a token occurs in the target; surplus A copies cannot satisfy a missing C. A signed deficit can hold surplus without adding another map, but its sign changes must be read at the right time.

## Equivalent result, independent update path

Both optimized methods expand until cover and record before removing left. They preserve the same code-point objective and earliest-tie rule, returning the same Range. Independent sorted-multiset enumeration checks the result rather than trusting agreement between two similar loops.

For AAABBC/AABC, after three A copies the A deficit is -1. The two B copies produce B deficit -1, and C makes missing zero. Removing the first A changes -1 to 0 without increasing missing. Removing the second changes 0 to 1 and makes missing one. That is why the candidate [1,6) is recorded and [2,6) is not.

## Boundaries and cost

Empty target is handled before the shrinking loop. Otherwise zero missing would keep an empty-target loop running past the source. Null source and null target both reject, even when the other string is empty. Code-point decoding does not normalize composed versus decomposed accents.

The map contains only target keys, O(k). Whole-API decoding and offsets remain O(m+n) space. Expected linear work assumes suitable hash operations. The [contract](cover-units-and-ownership.md) separates returned coordinates from copied output strings. The [validity guide](cover-validity-counter.md) is the source-mapped primary method; this is a comparison, not a second source-row completion.

For revision, write a four-column trace of old deficit, new deficit, missing and formed when a necessary copy enters or leaves. Explain why the two scalars are equal only in special cases, not in general.

## Visual explanation

![Diagram: Missing copies and satisfied types are different counters](../diagrams/cover-copy-deficits.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Target AABC] --> B[Missing starts at four copies]
 B --> C[Necessary copies lower missing]
 C --> D[Missing zero means covered]
 D --> E[Alternative formed starts at zero]
 E --> F[Threshold crossings raise formed]
 F --> G[Formed three means covered]
 G --> H[Same cover predicate different counters]
```

</details>

[Diagram source](../diagrams/cover-copy-deficits.mmd) | [Sliding Window](../README.md) | [Repository root](../../README.md)
