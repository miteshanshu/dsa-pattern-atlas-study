[Linked List](../README.md) | [Repository root](../../README.md)

# Check Palindrome

## The row and what it asks

This row is the seventeenth of the chapter and the eleventh about moving along a chain. It is mapped to one technique, Find Middle + Reverse Second Half, because that is the route it teaches: find the middle with two speeds, reverse the second half, and walk the two halves against each other.

The question is whether a chain reads the same in both directions. On an array that is a walk from both ends. A chain has no index to walk back from, so one of the two ends has to be built first, and the three routes here build it three different ways.

All three are measured on the same chain rather than ranked by reputation, because on this row the cheapest route in moves is not the cheapest in space.

![Diagram: Three routes to the same mirror](../diagrams/17-check-palindrome.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A chain and its mirror"]
 A --> B["Copy the values out"]
 B --> C["Or push the first half"]
 C --> D["Or reverse the second half"]
 D --> E["Compare the two ends"]
 E --> F["Restore if it must stay"]
```

</details>

## What the question means on a chain

A sequence is a palindrome when the value at position i equals the value at position n minus one minus i, for every i. On a chain there is no position, so the pairing is a pairing of nodes: the first with the last, the second with the second last, and so on to the middle.

That is all the row asks. The difficulty is not the comparison, it is getting two nodes that face each other, because a chain only walks forwards.

## Route one: copy the values out

Walk the chain once and copy the values into an array, then compare from both ends of the array. On the lesson chain of seven nodes this costs seven moves and three comparisons, and it answers true.

It is the simplest route and the least surprising, and it never touches the chain. What it costs is a copy of every value, which is a second structure as long as the chain.

## Route two: keep the first half on a stack

Count the chain, push the first half onto a stack, skip the middle node when the length is odd, then pop and compare against the rest of the chain.

On the same seven nodes this costs fourteen moves and three comparisons: seven to count, three to push, one to step over the middle, and one move per comparison. The stack holds three references instead of seven values.

## Route three: find the middle and reverse the second half

Move a slow pointer one step and a fast pointer two steps until the fast one cannot move, which leaves the slow pointer on the middle. Reverse the chain from that node to the end, then walk one pointer from the head and one from the reversed end, comparing as they go. Reverse the tail again if the chain must be handed back as it arrived.

On the lesson chain this costs twenty-two moves, eight writes and four comparisons, and it answers true. It keeps nothing outside the chain: two pointers and a counter.

## What the in place route really buys

It buys the storage, and that is the whole of it. On the lesson chain it costs twenty-two moves against seven for the array route, and four comparisons against three, because the middle node ends up compared with itself.

The writes are the price of that storage: eight on the odd chain, four to reverse and four to restore, against none at all for the two copying routes. On the even chain the same route costs eighteen moves, six writes and three comparisons, and dropping the restore takes the writes down to three.

So the honest summary is that the row's technique is the only constant space route, and it is the most expensive one in moves and the only one that changes the chain. The [forms page](../comparisons/cp-forms.md) sets the three side by side.

## The edges

- One node: a palindrome, and the route still reverses and restores it, which is four moves and two writes.
- Two nodes that match: two writes, one comparison, and the answer is true.
- Two nodes that differ: false on the first comparison, before any walk of a half.
- An even length: the slow pointer stops on the second of the two middle nodes, so the two halves come out the same length, while an odd length puts the middle node in the second half.
- An empty chain: nothing to reverse and nothing to compare, so the answer is true with no moves.
- A chain that breaks in the middle: the comparison fails at the first pair that differs, which is the third pair on the broken lesson chain.

## Where it goes wrong

- Skipping the middle node on an odd length to save one comparison, which adds a special case that has to be tested on both parities.
- Advancing the fast pointer without testing that its next reference exists, which reads past the end of an even chain.
- Reversing from the node before the middle, so the two halves overlap by one node and the walk compares a node with itself twice.
- Forgetting the restore, then answering true on a chain that is now half reversed.
- Copying the values out and then walking the copy against the chain, which compares a chain with itself and can never fail.
- Stopping the slow pointer one node early, which leaves the middle node in both halves and pairs it with its neighbour.

## What to read next

- [Why reversing the second half is enough](../explanations/cp-half.md) proves the pairing and prices the middle comparison.
- [What each route keeps outside the chain](../explanations/cp-space.md) puts the three storage costs side by side.
- [Three routes and their costs](../comparisons/cp-forms.md) compares them on measured numbers.
- [One palindrome, call by call](../worked-examples/cp-ledger.md) walks the lesson chain pointer by pointer.
- [Practice](../problem-sets/cp-practice.md) holds two problems that ask what a mirror is without a chain.
- The shared guide [Find middle and reverse the second half](../../patterns/find-middle-reverse-second-half.md) writes the technique once for any chain.
