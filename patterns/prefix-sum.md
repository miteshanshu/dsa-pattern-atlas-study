# Prefix Sum

## Central idea

Store or carry totals before boundaries. If P[b] is the sum of positions before b, then the contiguous range `[a,b)` has sum P[b]-P[a]. The same earlier positions occur in both totals and cancel. A boundary before the first item has total zero. The empty prefix is a useful boundary even when the answer itself must be nonempty.

That identity is a building block, not one complete algorithm. A table answers specified range queries. Enumerating all endpoint pairs still takes quadratic time. A maximum-sum search can summarize all eligible earlier boundaries by their least prefix total and become linear. An exact-target count would need a different summary and is a later source row.

## Recognition, typical uses and preconditions

Look for repeated sums of contiguous ranges, totals from the beginning through a position, or an objective expressible as a difference of two boundary totals. Additive values support subtraction, so signed values are fine. Positivity is not a precondition for the range identity or minimum-prefix maximum search.

The tested maximum-range method takes a nonempty int array, rejects null and empty input, preserves original positions and returns a long sum plus zero-based start/exclusive end. Ties prefer earlier start, then earlier end. The table helper uses a through-position table of length n, not an unchecked n+1 allocation expression. All arithmetic starts in long.

This guide implements the additive range identity and the maximum-difference specialization. It does not claim to finish prefix XOR, two-dimensional tables, exact-target HashMap counting or all future rows merely because the word prefix appears in their proofs. A minimum over an arbitrary range cannot generally be obtained by subtracting two prefix minima. The operation and its inverse matter.

## Template implementation

```java
  public static Segment byMinimumPrefix(int[] values) {
    requireNonempty(values);
    Segment best = new Segment(values[0], 0, 1);
    long prefix = 0;
    long minimum = 0;
    int minimumBoundary = 0;
    for (int i = 0; i < values.length; i++) {
      prefix += values[i];
      // Only boundaries before i + 1 are eligible for this nonempty candidate.
      best = better(best, prefix - minimum, minimumBoundary, i + 1);
      if (prefix < minimum) {
        minimum = prefix;
        minimumBoundary = i + 1;
      }
    }
    return best;
  }
```

This exact compiled method depends on MaximumSegments.requireNonempty, better and Segment. Keep those dependencies from the complete class below. It is not a standalone pasted judge class.

## Why range subtraction works

Write P[b] as the sum before a followed by the sum of `[a,b)`. P[a] is exactly that earlier part. Subtracting leaves the desired range, with no reordering. This is why prefix sums work with negative values and why changing input order would change which ranges the expression describes.

To enumerate all ranges using a through-position table, use total-through-end minus total-before-start, with zero before start zero. The boundary form and through-position form express the same identity but shift indices differently. Mixing their offsets is a common source of a missing first element or one extra element.

For one specified range, a prepared table gives O(1) query arithmetic. Building it costs Theta(n) time and O(n) storage, so a single query does not gain a free preprocessing pass. For q queries on unchanged input, total cost is Theta(n+q), excluding input/output handling. Mutating an earlier input position makes later totals stale; a static table is not a dynamic-update data structure.

## Minimum earlier prefix invariant

At the start of the iteration whose exclusive endpoint will be b, minimum is the least P[a] over boundaries a strictly before b, and minimumBoundary is the earliest boundary achieving it. Prefix becomes P[b] after the new item is added. The greatest sum ending at b is therefore P[b]-minimum. Any larger eligible prefix would subtract more and give no better sum.

Compare this candidate with the best earlier complete tuple. Then update minimum using P[b] for the next iteration. Strict improvement changes the stored boundary; equality preserves its earlier position. This maintains both eligibility and the earlier-start tie rule. Initially minimum zero at boundary zero is the only candidate start for the first item. After the last endpoint, every nonempty range was either represented by an endpoint's strongest candidate or dominated by one, proving the result.

The current endpoint must not enter the minimum until its candidate is checked. Otherwise `[b,b)` becomes eligible. On `[-7]`, inserting prefix -7 first makes the computed difference zero and invents an illegal empty answer.

![Diagram: prefix nonempty boundary](diagrams/prefix-nonempty-boundary.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One value: -7"] --> B["Legal nonempty range 0..1 has sum -7"]
 B --> C["Before end 1, eligible prefix minimum is 0 at boundary 0"]
 C --> D["Candidate -7 minus 0 equals -7"]
 D --> E["Only now record new minimum -7 at boundary 1"]
 E --> F["Updating minimum first would compare -7 minus -7 and invent empty sum 0"]
```

</details>

[Editable diagram source](diagrams/prefix-nonempty-boundary.mmd).

## Worked example and complete dry run

Use `[4,-9,7,-1,7]`. Begin at boundary zero with prefix/minimum zero. At end one, prefix is four, candidate four and best `[0,1)`. Minimum stays zero. At end two, prefix is -5. The candidate -5 does not beat four; only after that comparison does minimum become -5 at boundary two.

At end three, prefix two minus minimum -5 gives seven on `[2,3)`. At end four, prefix one minus -5 gives six, so best stays seven. At end five, prefix eight minus -5 gives thirteen on `[2,5)`, the final answer. The best range begins after a very negative prefix, not necessarily at the smallest individual input value.

![Diagram: prefix minimum trace](diagrams/prefix-minimum-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values: 4, -9, 7, -1, 7; initial prefix 0, minimum 0 at boundary 0"] --> B["end 1: prefix 4 minus min 0 gives 4; minimum stays 0"]
 B --> C["end 2: prefix -5 minus min 0 gives -5; THEN minimum becomes -5 at 2"]
 C --> D["end 3: prefix 2 minus min -5 gives 7, range 2..3"]
 D --> E["end 4: prefix 1 minus min -5 gives 6"]
 E --> F["end 5: prefix 8 minus min -5 gives 13, range 2..5"]
 F --> G["The current end never enters the minimum before its candidate"]
```

</details>

[Editable diagram source](diagrams/prefix-minimum-trace.mmd).

On `[0,2]`, the equal zero prefix at boundary one does not replace boundary zero. That keeps the earlier range `[0,2)` when the sum two appears. On `[0,0]`, best keeps `[0,1)` because the same start with a later end loses the second tie comparison.

## Complexity and storage model

The streaming minimum method performs constant work per input item, Theta(n) time and O(1) peak auxiliary storage. It returns a constant-size Segment. Improving tuples may allocate records over time, so peak storage and total allocation traffic are distinct. The prefix-table endpoint enumeration takes Theta(n squared) time and O(n) extra long storage, despite each candidate difference being O(1).

For int-array inputs, any prefix or contiguous sum has magnitude below 2^62 and fits long. Widen before the arithmetic. The mathematical difference of the particular two ordered prefixes equals a real contiguous sum, so it is safe under that bound. No such guarantee follows for arbitrary unrelated long inputs or indefinitely growing streams.

A table of length n can still fail allocation on a real machine. O(n) storage describes growth, not available memory or guaranteed JVM allocation. The method avoids n+1 overflow but cannot remove physical resource limits.

## Variants and alternatives

Kadane summarizes the strongest range ending immediately before the next item. Minimum prefix summarizes the weakest earlier total. Their recurrences are equivalent for this nonempty maximum-sum objective, though the state meaning and ordering are different. See the [comparison](../comparisons/kadane-vs-prefix-minimum.md) rather than assuming their variables are interchangeable.

Stored prefixes suit many static range-sum queries. A fixed-length sum can use a rolling window without retaining all prefixes. A mutable range-sum system may need a different data structure; its implementation belongs to later source topics. Exact-target signed sums need more than the one smallest prefix, because a specific earlier value rather than the minimum may be required. This checkpoint does not implement that later row.

## Mistakes and failure conditions

Do not subtract the global minimum prefix if it occurs after the proposed right endpoint. For `[5,-9]`, choosing the later total -4 for the first endpoint would use the future. Eligibility is temporal, not just numeric. Do not update the current minimum before checking a nonempty candidate. Do not replace an earlier equal minimum if earlier-start ties matter.

Do not label all-pairs enumeration O(n) just because each range query is constant time. Do not apply sum subtraction to range maxima or products with zeros without a different proof. Do not sort the input to simplify signed values; that destroys contiguity and original positions. A sliding-window shrink rule requires its own validity argument, not merely an available prefix table.

## Practice, related patterns and revision

[Maximum Subarray](../problem-sets/maximum-subarray.md), verified Medium 53, compares minimum prefix, Kadane, rolling endpoint enumeration and divide-and-conquer. [Maximum Sum Circular Subarray](../problem-sets/maximum-sum-circular-subarray.md), verified Medium 918, compares ordinary ranges with complements. Both have increasing hints and complete independently compiled code. Local instance adapters are dependency-explicit; no online acceptance is claimed.

Derive the prefix identity before memorizing indices. State which boundaries are in the minimum just before a candidate is evaluated. Explain why keeping only the smallest earlier prefix is enough for maximum sum but insufficient for an arbitrary exact target. Then separate table construction, query cost and complete search cost.

**Does a negative input break prefix sums?** No. Addition and subtraction still satisfy the identity.

**Can the minimum be inserted first?** Not for this nonempty-range scan. That would admit the current boundary as its own start.

[Complete compiled class](../04-arrays/src/main/java/atlas/arrays/MaximumSegments.java) | [Kadane](kadane.md) | [Source note](../04-arrays/notes/12-maximum-subarray-sum.md) | [Recognition guide](../PATTERN-RECOGNITION.md)

## Sources

- https://ics.uci.edu/~goodrich/teach/cs161/notes/MaxSubarray.pdf
- https://dl.acm.org/doi/pdf/10.1145/358234.381162
- https://leetcode.com/problems/maximum-subarray/description/
- https://docs.oracle.com/javase/specs/jls/se17/html/jls-4.html
