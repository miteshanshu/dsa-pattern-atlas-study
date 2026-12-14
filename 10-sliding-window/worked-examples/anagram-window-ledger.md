# Trace every duplicate and overlap

[Chapter](../README.md) | [Repository](../../README.md)

## Use actual starts, not distinct strings

Take text aabaabaa and pattern aaba. Pattern counts are a 3, b 1. Every candidate has width 4. Only a and b occur here, but the implementation still validates the whole alphabet and retains 26 bins. Zero entries for other symbols matter to the general proof.

- Start 0, candidate aaba. Counts a=3 and b=1. Differences (0,0), nonzero=0. Match.
- Start 1, candidate abaa. Counts a=3 and b=1. Differences (0,0), nonzero=0. Match.
- Start 2, candidate baab. Counts a=2 and b=2. Differences (1,-1), nonzero=2. Reject.
- Start 3, candidate aaba. Counts a=3 and b=1. Differences (0,0), nonzero=0. Match.
- Start 4, candidate abaa. Counts a=3 and b=1. Differences (0,0), nonzero=0. Match.

Starts 0 and 3 contain the same string, but represent different occurrences. Starts 1 and 4 likewise count separately. The count is 4, and ascending starts are [0, 1, 3, 4]. The GFG example's short explanation describes the repeated windows loosely; do not turn that wording into a claim that all four literal substrings are aaba.

## Audit the move from start 1 to start 2

The old candidate abaa occupies [1, 5). The new candidate baab occupies [2, 6). Incoming index 5 is b. Outgoing index 1 is a. Starting differences are all zero. Adding b changes its difference from 0 to-1, so nonzero becomes 1. Removing a changes its difference from 0 to 1, so nonzero becomes 2. Query only now. The window lacks one a and has one surplus b.

At start 3, incoming index 6 is a and outgoing index 2 is b. A goes 1 to 0, then b goes-1 to 0. Nonzero returns to 0. This is why only checking distinct-letter membership cannot distinguish the middle failure from its neighbors.

## A smaller trap for update order

For text aaab and pattern ab, starts 0 and 1 are aa and fail. At right 3, b arrives while the stale width 3 state is aab. Its differences are a=-1, b=0. Removing the old a leaves ab, whose differences are both 0. The only reported start is 2. A missing-target-type counter can see sufficient b before removal, but must still rely on exact width and the correct invariant, not exact-count wording.

For text abab and pattern ab, every complete window matches. The move from ab to ba changes a twice. The final histogram is the same even though the candidate order changes. This checks that two updates to the same bin do not leave the scalar off by one.

## Before calling a trace correct

Check the source indices, the half-open interval and the outgoing character independently. For each query, reconstruct the candidate from the original text and count it afresh. The [core tests](../src/test/java/atlas/window/AnagramWindowsTest.java) compare against a separate character-removal oracle as well as sorting. The [demo](../src/main/java/atlas/window/AnagramWindowsDemo.java) prints count 3, starts [0, 1, 3, 4], starts [0, 1, 2], starts [2] and an empty list for its five cases. Confirm actual compiled stdout before treating that as execution evidence.

## Visual explanation

![Diagram: Trace every duplicate and overlap](../diagrams/anagram-window-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["start zero: aaba, counts a3 b1"] --> B["start one: abaa, counts unchanged"]
 B --> C["start two: baab, a2 b2, reject"]
 C --> D["Remove b and add a"]
 D --> E["start three: aaba, accept"]
 E --> F["start four: abaa, accept"]
 F --> G["Four occurrences, not two distinct strings"]
```

</details>

[Editable source](../diagrams/anagram-window-ledger.mmd) | [SVG](../diagrams/anagram-window-ledger.svg)
