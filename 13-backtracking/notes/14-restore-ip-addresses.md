[Backtracking](../README.md) | [Repository root](../../README.md)

# Restore IP Addresses

## The row and what it asks

The row of the PDF is Restore IP Addresses and its technique is Recursive Partitioning + Validation. A text of digits is given, and the question is which ways it can be cut into four pieces so that each piece is a number from zero to 255 written without a leading zero.

The lesson text is the published one:

```text
2 5 5 2 5 5 1 1 1 3 5
```

Two cuts survive. They are 255.255.11.135 and 255.255.111.35, and the walk finds them in nineteen calls after examining twenty pieces, refusing two and pruning seven branches. The short text 1 1 1 1 has one cut, 1.1.1.1, in ten calls with nine pieces examined and five branches pruned, and 0 1 0 0 1 0 has two, 0.10.0.10 and 0.100.1.0, in thirteen calls with twenty pieces examined and eight refused.

![Diagram: Restore IP Addresses](../diagrams/14-restore-ip-addresses.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A text of digits and a start"] --> B["Try a piece of one to three digits"]
 B --> C["Refused: a leading zero or over 255"]
 C --> D["Accepted: place it and recurse"]
 D --> E["Four pieces and no digits left: record"]
 E --> F["Digits cannot fill the open slots: prune"]
```

</details>

## Two gates before a branch is entered

The first gate is the piece rule. A piece of more than one digit may not start with zero, and a piece of three digits may not pass 255. The piece is read before it is placed, so a text like 0 1 0 0 1 0 never holds 01 or 00 as a piece.

The second gate is the count of digits left. With s slots still open and r digits left, a branch can only finish when s is at most r and r is at most three times s. That check runs once at the top of a call, before any piece is tried, and it is what keeps a long text from being walked to the end of every dead path.

## What the piece order decides

Pieces are tried shortest first, so the shortest first piece is placed first and 255.255.11.135 is recorded before 255.255.111.35. The order changes which address is printed first and nothing else, because every set of four valid pieces is reached exactly once.

## Three questions from one walk

One walk answers three questions. The listing form keeps the addresses, the count form keeps how many there are, and the existence form stops at the first one. The lesson keeps the first two, and the tests compare both against a reference that tries every set of three cut positions with its own rule.

## Cost

Each call tries at most three pieces, the depth is four pieces, and the digit bound cuts the branches that cannot finish, so the work is small even for twelve digits. The memory is the four pieces on the path plus the recursion, whose depth is four.

## What to read next

The [invariant](../explanations/ip-partition-invariant.md) page argues why every address appears once and why the bound removes none, the [contract](../explanations/ip-partition-contract.md) page states what the lesson code promises, and the [comparison](../comparisons/ip-partition-forms.md) page puts the four ways to cut one text side by side. The [ledger](../worked-examples/ip-partition-ledger.md) follows the short text through the walk call by call.
