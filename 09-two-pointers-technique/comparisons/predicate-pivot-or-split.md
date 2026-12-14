# Predicate border, fixed pivot or Hoare split

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Ask what the number proves

These methods rearrange selected occurrences and preserve outside values, but their returned numbers support different next steps. [PartitionContracts](../src/main/java/atlas/twopointers/PartitionContracts.java) names its methods separately to keep the promises visible.


### Binary predicate

Return: first false-group index. Either endpoint is possible. Use the resulting groups as categories; no fixed rank is promised.

### Pivot-final strict-less

Return: a chosen occurrence at its final sorted rank. The index may be the first or last selected cell. Exclude exactly that fixed index in a matching recurrence.

### Hoare first-pivot

Return: start of a nonempty right cross-ordered group. Neither endpoint is possible for length>=2. Keep [from,cut) or [cut,to); no cut cell is fixed.

### DNF

Return: a half-open equal-pivot interval. It may be empty for an absent external pivot. Skip the whole equal interval only when the target lies there.

Read the [main note](../notes/15-partition-array.md), [Hoare proof](../patterns/hoare-split-progress.md) and [DNF note](../notes/14-dutch-national-flag.md) for exact conditions. An external threshold need not appear; a chosen pivot index must name an occurrence. A Hoare pivot must be installed where its sentinel proof expects it.

## Copying the wrong recurrence

Using cut+1 as the right start after Hoare skips an unfinalized value. Repeating [from,cut) after a binary all-true partition fails to shrink because cut=to. Treating a DNF equalStart as one fixed pivot ignores the rest of the finished equal interval. These bugs can survive examples where two methods happen to return the same number.

On [3,1,2], Hoare gives [2,1,3], cut=2. The left group is not sorted. A binary boundary on values all below a high threshold is the exclusive end; reading its cell is invalid. A boundary is not itself an ordered key.

## Time, storage and stability

One binary pass makes k category tests, Theta(k+1) time. A nonempty pivot-final pass makes k-1 key comparisons, Theta(k) time. Hoare scans collectively cost Theta(k). DNF is also linear but its comparison has three outcomes. A comparison call is not a machine-instruction count; measured constants need an actual benchmark.

These basic kernels use constant auxiliary space. Consumers can differ: recursive quicksort adds a stack, while iterative selection avoids it. Uniform random selection gives expected linear total work and quadratic worst case. A linear partition alone does not imply worst-case linear selection.

Basic swaps are unstable. With threshold 3, [9,8,1,2] becomes [2,1,8,9] under our binary method, reversing both groups. Stable rotation produces [1,2,9,8], with quadratic worst-case shifts and constant workspace. A stable buffer uses linear time and linear output space. More advanced stable constant-workspace methods exist; these simple choices are not an impossibility theorem.

## Duplicate keys change the tradeoff

On k equal keys strict-less pivot-final fixes a pivot at the start and leaves k-1 active values. Hoare equality stops advance both scans and give a near-half split. DNF finishes the entire equal interval at once. Which fits depends on the consumer and required output, not a claim that one method is universally fastest.

Our [215 solution](../solutions/hoare-select-215.md) deliberately consumes a split. Its earlier three-way native implementation stays unchanged. The [41 solution](../solutions/positive-prefix-mark-41.md) filters positives and marks signs, while the earlier home-index method remains another valid path. [905](../solutions/parity-binary-905.md) needs only grouping, so rank machinery would add work without a required guarantee.

## Recognition and failures

Original-index output needs an index mapping if values move. Stability rejects ordinary swaps. Alternation cannot be represented by a single contiguous border. Full-int comparisons should not subtract keys. Bounds validation is not rollback for an arbitrary callback that fails halfway; our threshold API avoids callbacks entirely.

Before a recurrence, state whether the return is a category count, fixed rank, cross-order cut or equal interval. Then prove the next range shorter. The [practice route](../problem-sets/partition-contract-practice.md) tests this choice directly.

![Diagram: predicate pivot or split](../diagrams/predicate-pivot-or-split.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose exactly ONE required certificate"]
 A --> B["Category grouping<br/>binary border may be from or to"]
 A --> C["Fixed occurrence rank<br/>pivot-final excludes that index"]
 A --> D["Two nonempty ordered groups<br/>Hoare keeps cut in RIGHT side"]
 A --> E["Finished equal interval<br/>DNF may skip all equals"]
 B ~~~ C
 C ~~~ D
 D ~~~ E
```

</details>

[Editable diagram](../diagrams/predicate-pivot-or-split.mmd) | [SVG](../diagrams/predicate-pivot-or-split.svg)
