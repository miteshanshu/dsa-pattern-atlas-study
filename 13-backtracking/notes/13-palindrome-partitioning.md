[Backtracking](../README.md) | [Repository root](../../README.md)

# Palindrome Partitioning

## The row and what it asks

The row of the PDF is Palindrome Partitioning and its technique is Partitioning + Palindrome Checking. A text is given, and the question is how it can be cut into pieces so that every piece reads the same forwards and backwards.

The lesson text is a a b:

```text
a a b
```

Three cuts are possible. Two of them leave only palindromes, a | a | b and aa | b, and the cut a | ab is refused because ab does not read the same both ways. The walk makes six calls, examines seven pieces, reaches a depth of three pieces, and the fewest cuts it finds is one.

The second text is a a b b a a, which is a palindrome itself. Its walk makes twenty five calls, examines thirty eight pieces, reaches a depth of six, finds ten cuts and needs no cut at all.

![Diagram: Palindrome Partitioning](../diagrams/13-palindrome-partitioning.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A text and a start position"] --> B["Try the next piece length"]
 B --> C["Read the piece both ways"]
 C --> D["Refused: try a longer piece"]
 D --> E["Accepted: take it and recurse"]
 E --> F["Text runs out: record the cut"]
 F --> G["Take the piece back"]
```

</details>

## Why the piece is read before the walk descends

The palindrome test runs on the piece the walk would add, before the call that adds it. A piece that fails is skipped and the next length is tried, so the walk never enters a branch that cannot lead to a cut. That is why nothing has to be undone: the only state that changes is the list of pieces, and it changes only when a piece has already passed the test.

This is the difference from the previous row, where the board had to be marked and the mark cleared. Here the check is on the text itself, which never changes, so the walk carries no mark at all.

## What the piece order decides

The pieces are tried shortest first, from one letter up to the rest of the text. That order decides which cut is recorded first, and it decides the shape of the tree: a text of one repeated letter has a piece of every length at every start, so its tree is the widest, and a text of distinct letters has only single letter pieces, so its tree is one chain.

## Three questions from one walk

One walk answers three questions. The listing form keeps the cuts themselves, the count form keeps only how many there are, and the fewest cuts form keeps the smallest number of cuts over the cuts found. All three descend the same tree in the same order, and the tests compare the first two against a reference that tries every set of cuts as one bit mask.

## Cost

Every call examines the pieces that start where it starts, so the work is the number of pieces examined and not the number of cuts found. The memory is the list of pieces on the current path, whose length is at most the number of letters, plus the recursion, whose depth is the same. A text of one repeated letter is the worst case, because every piece is a palindrome and every cut is recorded.

## What to read next

The [invariant](../explanations/palindrome-partition-invariant.md) page argues why every cut appears once, the [contract](../explanations/palindrome-partition-contract.md) page states what the lesson code promises, and the [comparison](../comparisons/palindrome-cut-forms.md) page puts the four forms side by side. The [ledger](../worked-examples/palindrome-ledger.md) follows the lesson text through the walk call by call.
