# Two pointers, prove what each boundary move settles

## Central idea

Two pointers keep two positions in one evolving state. The useful part is not the number of variables. It is the argument that a move settles output or safely removes candidates. For array reversal, two endpoints are known mirror partners. For sorted pair search, an inequality rules out an endpoint's remaining partners. Those are different invariants.

## Why it works

In mirror placement, each swap finalizes two positions. The middle still holds the original values needed next, so both boundaries move. No value comparison chooses the move. In sorted pair elimination, the values' ordering justifies discarding one side; moving both by default could miss a pair. I write down what leaves the unresolved region before trusting either loop.

## Recognition clues

Look for a sequence with two useful boundaries, a required order or candidate interval, and a monotonic measure of unfinished work. Reversal explicitly gives partner positions. A sorted target-pair problem can give a candidate-elimination inequality. A pair of loop variables with no shrinking measure or sufficient-state proof is not automatically this pattern or automatically linear.

## Preconditions

The template handles a checked half-open range of a nonnull int array and permits caller-visible mutation. Every payload is allowed and no sortedness is required. The separate [sorted pair template](two-pointers.md) requires nondecreasing values and distinct indices. Do not transplant that ordering condition into reversal or remove it from pair elimination.

## Typical problem types

Mirror permutations, sorted pair existence, read/write compaction and merging can all use two positions. Their outputs and movement rules differ. This guide fully implements mirror placement; the other source rows retain their own teaching/review requirements. A generic guide does not complete every mapped occurrence in the inventory.

## Template implementation

```java
  public static void reverseRangeInPlace(int[] values, int from, int to) {
    Objects.requireNonNull(values, "values");
    Objects.checkFromToIndex(from, to, values.length);
    int left = from;
    int right = to - 1;
    while (left < right) {
      int saved = values[left];
      values[left] = values[right];
      values[right] = saved;
      left++;
      right--;
    }
  }
```

This exact method is extracted from the [complete compiled ArrayReversal class](../04-arrays/src/main/java/atlas/arrays/ArrayReversal.java). Keep its Objects import and owning class. The excerpt is not a standalone Java file. Run `mvn -pl 04-arrays -am test` from the repository root.

## Worked example

For [4,1,3], reversal swaps four/three to get [3,1,4]. Left/right then meet at one. This works despite unsorted payloads. If instead the question asks whether a pair sums to four, the original one/three is valid. A sorted-only elimination rule starts with four/three, sees seven, discards three, and loses that valid pair on this unsorted input.

## Step-by-step dry run

For the range [1,4) in [9,2,7,4,5], start left=1,right=3. Save two, write four at one, restore two at three, then move to left=2,right=2 and stop. The nine and five never enter the live interval. One swap settles both required positions, rather than rejecting either payload.

## Pattern-specific diagram

![Diagram: two pointers boundaries](diagrams/two-pointers-boundaries.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two boundary indices<br/>What does one move settle?"] --> B["Mirror placement on 4,1,3<br/>Swap positions 0 and 2<br/>3,1,4; center already correct"]
 B -. "Different question" .-> C["Target pair 4 on unsorted 4,1,3<br/>4 plus 3 is too large<br/>Dropping 3 loses the valid 1 plus 3"]
 C --> D["Placement needs index symmetry<br/>Pair elimination needs ordering<br/>Two pointers alone proves neither"]
 style D fill:#e5f2ed,stroke:#347568
```

</details>

[Editable source](diagrams/two-pointers-boundaries.mmd).

## Complexity

A length-k reversal needs floor(k/2) iterations, giving Theta(k+1) time and constant scalar workspace. A sorted pair loop also has O(n) worst-case work because every nonterminal iteration removes at least one candidate endpoint; it may stop early on equality. These bounds follow from progress, not merely two declared variables. Sorting previously unsorted data adds its own cost and changes the original-order contract.

## Common variants

Opposite-direction placement moves both ends after a safe swap. Sorted elimination normally moves one end according to a proved inequality. Same-direction read/write compaction keeps an output prefix instead. A variable-size window additionally needs a state describing its contents and valid expansion/shrinking rules. None inherits the others' proof from sharing pointer syntax.

## Common mistakes

Using an unsorted pair inequality, moving past the meeting point, treating a position as a saved payload, or claiming a linear loop while resetting a boundary and rescanning earlier work. For reversal, iterating all n mirror swaps undoes every pair. For original-index answers, sorting bare payloads can discard the needed identity.

## Failure conditions

The move is unsafe when it throws away information the output may still need. A mirror contract is absent in a target-sum search; ordering can be absent in a purported sorted elimination. Mutation can also be forbidden. Changing these assumptions changes which method is admissible even when a sample answer happens to match.

## Alternative patterns

Fresh index mapping preserves original storage for a reversal. Enumeration or complement lookup can answer unsorted pair questions without a sorted-elimination proof. A different requested aggregate may need only [tracking](single-pass-tracking.md). Choose the state from the output, not from a preferred loop shape.

## Practice problems

[Reverse String](../problem-sets/reverse-string.md) requires mirror writes to the supplied array. [Reverse Prefix of Word](../problem-sets/reverse-prefix-of-word.md) first discovers a valid boundary, then reverses only that prefix in copied character storage. [Two Sum](../problem-sets/two-sum.md) makes the original-index versus sorted-candidate distinction concrete.

## Read/write compaction is a separate movement rule

[Move Zeroes](../04-arrays/notes/07-move-zeroes.md) moves both indices forward, but not together on every item. Read always advances. Write advances only after keeping a nonzero. The established output prefix and write<=read protect unread originals. There is no mirror-partner identity and no sorted-pair inequality. The complete [Read-Write Pointers guide](read-write-pointers.md) proves this invariant with exact Java, stale-tail and zero-gap variants.

For [0,1,2], an opposite-end swap gives [2,1,0], violating nonzero order. Encounter-order compaction gives [1,2,0]. A prefix-only output and a full zero suffix are also different contracts. This context addition does not change the compiled reversal template or its proof. The [comparison](../comparisons/stable-compaction-vs-permutation.md) separates the choices.

## Related patterns

[In-place Swapping](in-place-swapping.md) preserves the two endpoint payloads. [The comparison](../comparisons/mirror-placement-vs-endpoint-elimination.md) separates progress, preconditions and ownership. [Reverse Traversal](reverse-traversal.md) may need no permutation at all.

[Arrays](../04-arrays/README.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Root](../README.md)
