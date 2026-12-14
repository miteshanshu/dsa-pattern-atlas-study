# Find the middle by tying positions to pointer speeds

[Chapter](../README.md) | [Repository](../../README.md)

## Recognise a positional question

A singly linked list gives a next reference, not an array index. If I need the middle, I can first count the nodes and then walk to the target. Slow-fast pointers remove that explicit length count from the positional search. The important clue is not just "two pointers". Both pointers follow the same stable successor chain, and one advances twice per completed round.

Middle means position, not numeric median. In [90,1,80,2,70], the middle node contains 80 even though 70 is the middle value after sorting. Repeated values do not merge nodes. Six distinct nodes all containing 7 still have different lower and upper middle references.

Read [forward pointer contracts](02-same-direction-two-pointers.md) and [cycle detection](16-linked-list-cycle-detection.md). The list must be stable during traversal. A ring has no end to trigger the ordinary midpoint rule. Concurrent link changes invalidate the proof even if the method itself writes nothing.

## Choose the even-length contract first

For n positive nodes and zero-based indices, the lower middle is floor((n-1)/2); the upper middle is floor(n/2). Odd n gives one common node. For n=6, lower is index 2 and upper is index 3. Neither choice is universally correct. Official 876 asks for upper. Splitting after lower makes two strictly smaller parts for recursive merge sort.

The checked [MidpointQuery](../src/main/java/atlas/twopointers/MidpointQuery.java) names these Bias.LOWER and Bias.UPPER. Null input returns null for either nonnull bias. Null bias throws NullPointerException. A reachable cycle throws IllegalArgumentException before positional work. The result is a borrowed node, not a copy or immutable list. Its future next links can change if the caller changes them.

## Begin with counting

After validating acyclicity, walk once to count n. Choose the target index under the requested bias. Start again from head and walk that many next edges. The counter uses long. Empty input is handled before the lower-middle arithmetic, so there is no accidental use of Java's negative division rule as a definition.

Every node before the target has a smaller position, and walking exactly the target number of edges reaches that node. This is a direct correctness argument and a useful independent baseline. Counting plus target traversal costs O(n) time, not O(n²), and O(1) extra storage. It visits n nodes for counting and about half the list again, not every node exactly twice. The checked cycle guard adds another linear traversal. Copying all references to an array would make target lookup easy but add O(n) storage that this baseline does not need.

## Derive upper middle from an invariant

Start slow=head and fast=head. Continue only while fast is nonnull and fast.next is nonnull. A round moves slow one edge and fast two. After r completed rounds, slow is at index r and fast is at conceptual index 2r. Index n means null. Short-circuit && checks fast before reading fast.next; do not replace it with eager &.

If n=2m, the final round makes fast null at index 2m. Slow is at m, the upper middle. If n=2m+1, fast ends on the last node at 2m and cannot take another round. Slow is at m, the unique middle. This parity argument is more useful than saying "slow is roughly halfway". It also explains why the two-node case returns the second node.

For six nodes, (slowIndex,fastIndex) progresses (0,0),(1,2),(2,4),(3,null). For five nodes it stops at (2,4). The guards prevent invalid dereferences; they do not require fast.next.next to be nonnull, because assigning null to fast is safe and is the even-length stopping event.

## Derive lower middle by a head start

For a nonempty list, start fast=head.next while slow stays at head. After r completed rounds, slow is r and fast is 2r+1, or null. The guard is otherwise unchanged. On n=2m, fast stops on index 2m-1 and slow is m-1. On n=2m+1, fast becomes null at 2m+1 and slow is m. For a singleton, fast starts null and slow remains head. Six-node states are (0,1),(1,3),(2,5).

This is a choice between two initial configurations. Do not run upper and then lower as consecutive phases on one pair of moving pointers. The [dedicated pattern](../patterns/parity-anchored-middle.md) has a full standalone template. The [worked ledger](../worked-examples/middle-parity-ledger.md) uses actual compiled stdout, with duplicate values to expose identity mistakes.

## Separate kernel cost from validation and diagnostics

The positional kernel takes O(n) time and O(1) auxiliary storage. Both references move forward only, but "one pass" does not mean each node is touched once across both references. It also does not make this algorithm usable with one destructive stream iterator: slow and fast need independent access to the same nodes.

Our checked bySpeed first calls the earlier cycle guard and then runs this kernel. Its total remains O(n) time/O(1) space, but it is not a single-pass-total API. byLength also validates before counting. Rejecting a cyclic input takes O(mu+lambda), the number of distinct reachable nodes. These costs are part of the contract, not free preprocessing.

trace records a Step at the initial state and after each round. That retained diagnostic list costs O(n) time and O(n) storage. List.copyOf protects the step container, not the borrowed result node. The sentinel fastIndex=-1 represents null in the trace only; it is not a possible node index or payload. The [comparison](../comparisons/middle-query-splice-or-split.md) separates these ownership rules from mutating applications.

## Applications need their own proof

[876](../solutions/middle-position-876.md) returns the upper middle without changing links. [2095](../solutions/middle-splice-2095.md) must also track its predecessor, handle one node and splice out the upper middle. Knowing the answer node does not by itself give its predecessor in a singly linked list.

[148](../solutions/middle-split-148.md) cuts after lower middle, sorts both halves and merges. A two-node split must shrink: lower is the first node, not the second. For odd n the left part has ceil(n/2) nodes and right has floor(n/2), so claiming left is never longer is wrong. Recursive sorting uses O(log n) stack and is not the O(1)-extra-space follow-up. These practices do not mark later sorting or intersection source rows complete.

The [practice route](../problem-sets/middle-position-practice.md) gives increasing hints. Verified relevant problems here are Easy 876 and Medium 2095/148. Fixed-k reversal 25 is Hard, but does not practise half-speed middle selection. It is not added only to fill a difficulty label.

## Failures, edges and revision

Check empty, singleton, two nodes, both parities, all-equal payloads, arbitrary suffix heads and long chains. Compare references, not values. A numeric median needs ordering information this method never inspects. Changing the guard changes the even answer. Forgetting cycle preconditions can loop forever in a raw template; changing links during a read-only query breaks caller expectations.

For an interview, derive the final indices for 2m and 2m+1 under both configurations. Explain why checking equality before movement detects a different property than reaching null. Say which methods validate cycles, which trust the judge contract and which write links. State where diagnostic storage grows. Then reproduce the two-node and six-node traces without guessing.

![Diagram: 17 find middle of linked list](../diagrams/17-find-middle-of-linked-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Six distinct nodes<br/>all values are 7<br/>indices 0 1 2 3 4 5"] --> B["Choose ONE convention"]
 B --> C["LOWER<br/>fast starts at index 1<br/>ends slow 2, fast 5"]
 B --> D["OR UPPER<br/>fast starts at index 0<br/>ends slow 3, fast null"]
 C ~~~ D
```

</details>

[Editable diagram](../diagrams/17-find-middle-of-linked-list.mmd) | [SVG](../diagrams/17-find-middle-of-linked-list.svg)
