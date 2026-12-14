[Backtracking](../README.md) | [Repository root](../../README.md)

# Ledger for the lesson text

## The text

Three letters, and the two cuts that survive:

```text
a a b   ->  a | a | b
            aa | b
```

The refused cut is a | ab, and the walk refuses it before it is added.

![Diagram: Ledger of the lesson text](../diagrams/palindrome-partition-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at position zero"] --> B["Take a"]
 B --> C["Start at one, take a"]
 C --> D["Start at two, take b"]
 D --> E["Record a, a, b"]
 E --> F["Back at zero, take aa"]
 F --> G["Then b: record aa, b"]
```

</details>

## The walk call by call

- Call one, start zero, no pieces. It examines a and takes it, then examines aa and takes it, then examines aab and refuses it.
- Call two, start one, holding a. It examines a and takes it, then examines ab and refuses it.
- Call three, start two, holding a a. It examines b and takes it.
- Call four, start three, holding a a b. The start is the end of the text, so the cut is recorded.
- Call five, start two, holding aa. It examines b and takes it.
- Call six, start three, holding aa b. The cut is recorded.

The order matters for reading the numbers. The whole branch under a is walked before aa is examined at the top, which is why the cut a a b is recorded before aa b even though aa is the shorter cut.

## The counters

Six calls, seven pieces examined, a depth of three and two cuts. The pieces break down as three examined at the top, two at start one, one at the first start two and one at the second start two. The depth is the number of pieces in the longest cut, which is the three single letters.

The second text, a a b b a a, makes twenty five calls and examines thirty eight pieces, reaches a depth of six, finds ten cuts and needs no cut at all, because the whole text reads the same both ways.

## What the ledger shows

The numbers follow the text and not the answers. A text of distinct letters has one cut and still examines every piece, and a text of one repeated letter has a cut for every set of positions, so both its answers and its work grow fast. The count form is the one a reader can check by hand, which is why the tests use it as the evidence for the other forms.
