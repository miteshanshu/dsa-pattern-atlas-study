# Linked lists: walking and rewiring chains

[Repository root](../README.md) | Exact source inventory

## What this topic covers

A linked list stores a sequence as nodes joined by references. Each node holds a value and the reference to the node after it, and the list itself is one reference, the head. Nothing is stored in a block of memory that can be indexed, so the two things this topic teaches are the two things a list can do: walk the chain by following references, and change the chain by rewriting one of them.

This chapter starts with the source's Singly Linked List row and its two techniques, Node Traversal and Pointer Manipulation. A traversal follows the next reference from the head until it runs out and changes nothing, so a five node list costs five steps to size and five steps to sum, with no write at all. A pointer manipulation changes what a next reference points to: a prepend is one write and no walk, an append is a walk to the last node and one write, an insert after a node is one save and two writes, and a reverse is one save and one write per node. That lesson is locally reviewed here. The second row, Doubly Linked List, adds the reference to the node before each node and its technique, Previous-Next Pointer Updates: on the list three, one, four an insert after the head costs one save and four writes, a removal of the tail costs two saves and two writes, and a move of the tail to the front costs two saves and six writes with no step at all. That lesson is locally reviewed too. The third row, Circular Linked List, closes the chain: the last node points back at the head, so a walk has to be stopped by the size rather than by running out of nodes. On the circle three, one, four the size answers three in three steps, an insert after the last node costs two writes, a removal after the head costs one, and a rotation by two costs one step and one write because the circle is already joined. That lesson is locally reviewed too. The fourth row, Insertion, is about joining a node rather than reading a chain: a join at the head costs one write and no walk, a join at the tail costs one write because the list keeps its last node, and a join in the middle costs a walk to the node before the place and then two writes, the new node's next reference first. That lesson is locally reviewed too. The fifth row, Deletion, is the same rewiring in reverse: a walk keeps the node before the one it examines, a removal at the head rewrites the list's own head reference, a removal in the middle rewrites one next reference on the node before the place, and a walk that removes more than one node has to save the successor before it unlinks, which is why this row's counters also count saved references. That lesson is locally reviewed too. The sixth row, Search Element, turns the walk into a search: a chain has no index, so a value is found by reading nodes from the head, a search that may stop on the match costs the position plus one visit, a count or a last match costs the whole chain, a search of a sorted chain may stop as soon as a value passes the target, and a sentinel node removes the emptiness test at the price of one extra visit when nothing matches. That lesson is locally reviewed too. The seventh row, Reverse Linked List, turns the chain round: three references move together, the node behind is pointed back at the node before it, and the reference that would otherwise be lost is saved first. The whole chain costs one visit and one write per node, a range costs the walk to its start and two joins, groups cost a measure before every reversal, and a form that moves values instead of links answers the same order while leaving every node in place. That lesson is locally reviewed too. The eighth row, Reverse Recursively, turns the same chain round with calls instead of a loop: a call walks to the last node first and each frame rewires on the way back, the call answers the new head so the frame above can point its own node at the rest, an accumulator form carries the reversed part into each call and writes once per node, and a form that stops at the k th node leaves the rest of the chain attached where it was. In Java every frame is kept, so the recursion is the readable form rather than the cheap one, and the row says so. That lesson is locally reviewed too. The ninth row, Find Middle, asks where the middle of a chain is without counting it: one reference takes one step at a time and another takes two, so when the fast reference can no longer move two steps the slow one has covered exactly half. The same loop answers the parity of the length, a second form answers the first of the two middles, and a split cuts the chain at the middle with one write. On the chain three, one, four, one, five the middle costs two slow steps, four fast steps and three tests of the fast reference, where counting the length first costs seven steps. That lesson is locally reviewed too. The tenth row, Detect Cycle, asks whether a chain ever ends: a tortoise takes one step at a time and a hare takes two, so a chain that ends runs the hare out first and a chain that loops brings the hare round to the tortoise. On the chain three, one, four, one, five the straight chain answers no after two tortoise steps, four hare steps and five tests of the hare, and with the last node pointing at the second node the walk answers yes after four tortoise steps and eight hare steps. A second phase finds the loop's first node, which is the one, and a third measure counts the loop, which is four. That lesson is locally reviewed too. The eleventh row, Find Cycle Starting Point, asks where a loop begins. The meeting node is inside the loop but is not its entry, so a second phase keeps the meeting node, sends one reference back to the head and advances both one step at a time: they agree at the loop's first node, and the number of steps they take is the tail's length. On the chain three, two, zero, minus four the walk meets after three tortoise steps and six hare steps and the second phase takes one step to answer the two, where the loop holds three nodes. That lesson is locally reviewed too. The twelfth row, Remove Cycle, acts on the loop instead of only reporting it. Exactly one reference closes a loop, the one that belongs to the loop's last node, so walking round from the entry until a node points back at it and setting that reference to nothing turns the chain back into one that ends. On three, two, zero, minus four every loop position is removed with one write and three walk steps and leaves the four values in order, where cutting at the entry would throw the tail away. That lesson is locally reviewed too. The thirteenth row, Merge Two Sorted Lists, joins two chains that are each already sorted into one, by relinking the nodes rather than copying them. A dummy node holds the answer, so the first node is attached exactly like every later one and no branch exists only for it: one tail pointer writes, two reading pointers walk, and only the chain a node was taken from advances. On one, two, four and one, three, four the merge takes five comparisons and writes six references through the dummy, five with the head chosen by hand and five recursively, two empty chains cost no write, and one empty chain costs exactly the write that attaches the survivor. That lesson is locally reviewed too. The fourteenth row, Merge K Sorted Lists, repeats the join as many times as there are chains, and the source row maps it to two techniques because it has two honest shapes. A min heap holding one head per chain is the whole frontier: poll the smallest, attach it, push that chain's successor, so every value is polled and pushed once and the work is one logarithmic operation per value. Halving the set of chains and merging the halves costs one merge per node per round, with no heap at all, and keeps the two-chain rule that a tie goes to the left. On three chains of one, four, seven and two, five, eight and three, six, nine the heap route takes nine polls, nine pushes and nine writes, the divide route twelve comparisons and fourteen writes, and the one-at-a-time fold thirteen comparisons and sixteen writes. That lesson is locally reviewed too. The fifteenth row, Remove Nth Node From End, is the same walk with the distance doing the work: a lead pointer is set n plus one nodes ahead of a trail that starts on a dummy, both move one step at a time, and when the lead leaves the chain the trail stands on the node before the one to drop. That buys a single pass for one extra pointer move, which the row measures rather than claims: on a chain of one through nine the gap route takes sixteen moves and one pass, the two-pass route fifteen moves and two passes, and copying the values out nine moves and eight writes. The row's technique had no guide before it, so one is written for it. That lesson is locally reviewed too. The sixteenth row, Find Intersection, asks where two chains become one, and the answer is a node rather than a value. Two chains of different lengths cannot be walked together from the heads, so the row has two honest routes: measure both lengths, advance the longer by the difference and walk in step, or let each pointer continue on the other chain when it reaches the end, which makes both walk the same total distance. On seven and five nodes sharing a tail of three the alignment route takes eighteen moves and three comparisons and the switching route eighteen moves, eleven comparisons and two switches. Neither technique had a guide before this row, so two are written for it. That lesson is locally reviewed too. That lesson is locally reviewed too. The seventeenth row, Check Palindrome, asks whether a chain reads the same in both directions, and answers it three ways: copy the values out and compare from both ends, push the first half on a stack and compare it against the rest, or find the middle with two speeds, reverse the second half and walk the halves against each other. On the seven node lesson chain the three routes cost seven moves and three comparisons, fourteen moves and three comparisons, and twenty-two moves, eight writes and four comparisons, so the only constant space route is also the most expensive in moves and the only one that changes the chain. Its technique had no guide, so one is written for it. That lesson is locally reviewed too. That lesson is locally reviewed too. The eighteenth row, Reorder Linked List, asks for the order first, last, second, second last, and reaches it in three steps: find the middle, cut the chain there, reverse the back half, then merge one node from each half. On the five node chain the route costs ten moves and seven writes, against ten moves and five writes for copying the values out and twelve moves and five writes for a stack, so the in place route writes more than either and saves only the allocation. The chapter already holds the same problem by the recursion lesson's unwind, and both pages say so. Its technique had no guide, so one is written for it. That lesson is locally reviewed too. That lesson is locally reviewed too. The nineteenth row, Reverse Nodes in K Groups, reverses every full group of k and leaves a shorter tail in its own order. A chain has no length, so the route counts k nodes from the node before each group before it writes anything, and that count is what lets it refuse the tail. On the eight node chain with k of three the in place route costs fifteen moves and eight writes, against eight moves and seven writes for a stack and fourteen moves and eight writes for the recursion, so the in place route is the expensive one in moves and the cheap one in space. Its rewiring borrows the node after the group, so the far end joins for free and only the near end needs a write. Both of its techniques had no guide, so two are written for them. That lesson is locally reviewed too. That lesson is locally reviewed too. The twentieth row, Rotate Linked List, moves a chain k places to the right, and the cut it needs is measured from the end, which a chain cannot walk to. So the route counts the chain, reduces the shift by that count, joins the last node to the head so the chain becomes a ring, walks to the node before the new head and cuts there. On the seven node chain with a shift of three that is nine moves and two writes, against fourteen moves and twenty one writes for copying the values out and twenty five moves and nineteen writes for three reversals, so the circular route is the cheapest in both counts and its write count does not grow with the chain. Its technique had no guide, so one is written for it. That lesson is locally reviewed too. The twenty first row, Add Two Numbers, adds two chains of digits column by column, least significant digit first. A column's sum is the two digits and the carry, the digit written is that sum's last digit, and the rest is the next carry. The loop runs while either chain has a node left or a carry is in hand, and that last condition is what writes the leading digit of a sum that grows. On three hundred and forty two plus four hundred and sixty five the loop costs six moves, six writes and one pass, against six moves, ten writes and four passes for copying both chains into arrays, and the recursion matches the loop because the carry travels the same way the digits are stored. Its technique had no guide, so one is written for it. That lesson is locally reviewed too. The twenty second row, Sort Linked List, puts a chain in order by merge sort, which is the sort a chain suits because a chain cannot be indexed. Two references walk the chain, one at a step and one at two, so the slower one stands at the middle and one write cuts the chain there; both halves are sorted the same way and merged by comparing their two front nodes, attaching the smaller and advancing only the chain it came from. On the seven value lesson chain the top down route costs twenty three moves, twenty five writes, six splits and six merges, against forty four moves, thirty eight writes, ten splits and seven merges for the bottom up route and fourteen moves and seven writes for sorting the values in an array and writing them back, so the value route is the cheapest and the only one that does not sort the chain. Its technique had no guide, so one is written for it. That lesson is locally reviewed too. The twenty third row, Flatten Linked List, takes a chain whose nodes can hold a child chain and makes it one level: the child run is flattened first, its tail is joined to the node's next, the node is joined to the child's head and the child link is cleared, which is five writes per splice. On the twelve node lesson chain two splices cost ten writes, against twenty five for the stack route and twenty six for collecting the order and relinking, and walking level by level gives a flat chain in the wrong order, which the pages say plainly. Its technique had no guide, so one is written for it. That lesson is locally reviewed too. The twenty fourth row, Clone Random Pointer List, copies a chain whose nodes carry a random link, and the copy has to point its random links at the copies. The map route remembers every original to copy pair and wires both links from the map, which is two passes and ten writes on the five node lesson chain with five remembered pairs; the interleaving route weaves each copy after its original, wires the random links from the neighbours and splits, which is three passes and twenty five writes with nothing remembered; and the scan route finds each target by scanning the original, which is eleven passes on five nodes and work that grows with the square of the length. Its HashMap technique already had a guide, and its Interleaving Nodes technique had none, so one is written for it. That lesson is locally reviewed too. The twenty fifth row, Partition Linked List, keeps the order inside each part while it moves every node below a value in front of every node at or above it: two dummy nodes give the head of each part, two tail references give the append in one write, and the join and the close are the only extra writes. On the six node lesson chain the two dummy route costs one pass and eight link writes, against three passes and six link writes for counting first and placing, and two passes and six value writes for moving the values instead of the links, which leaves the chain's shape untouched. Its technique had no guide, so one is written for it. That lesson is locally reviewed too. The twenty sixth row, Odd-Even Linked List, reorders a chain by position rather than by value: the odd positions come first in their own order and the even positions follow in theirs, with no node copied and no value moved. One walk with an odd pointer, an even pointer and the saved even head builds both chains, and one write joins them, which is one pass and seven link writes on the seven node lesson chain, against two passes and seven link writes for collecting the nodes by parity and relinking, and two passes and seven value writes for moving the values instead of the links. Its technique had no guide, so one is written for it. That lesson is locally reviewed too. The twenty seventh and last row, LRU Cache, is the chapter's first structure rather than a reordering: a map finds an entry by key and a doubly linked list keeps the entries in the order they were last used, so a read moves a node to the front in six writes and a write that finds the cache full drops the node before the tail. On the nine call lesson against a cache of two the answers are one, minus one, minus one, three and four, and the route makes fifteen hash lookups and thirty eight pointer writes with no comparisons at all, against six comparisons and twelve array writes for keeping the keys in an array and ten comparisons and nineteen writes for keeping them in a singly linked list. The work per call is constant only in the two way route, which the two hundred call script shows. Its technique had no guide, so one is written for it. That lesson is locally reviewed too, and the chapter is complete.

## Why it matters and where it appears

Lists appear wherever a sequence changes in the middle and the position of the change is already in hand: queues, stacks, the buckets of a hash table, the nodes of an LRU cache, and the adjacency lists of a graph. They also appear as the subject of their own questions, because a pointer mistake is invisible until the chain is walked.

The cost profile is the opposite of an array's. An array reaches the k th slot in one step and pays a copy of the tail for a change in the middle; a list pays a walk of up to k steps to reach the k th node and changes the middle in constant time. Every row of this chapter therefore says which of the two it is paying for, and the counters of the first lesson are counts of walks and of fields written.

## Prerequisites

Read [arrays](../04-arrays/README.md) first, and the row there on in place changes. This first lesson needs references, the difference between a value and the reference to it, a loop that follows a reference until it is nothing, and the reading of a save as the step that keeps the rest of a chain reachable. Later lessons add two references moving at different speeds, a second reference pointing back, and a table from a node to something else.

## Fundamental concepts and terminology

- A node holds a value and a next reference. The last node's next reference is nothing.
- The head is the only reference the list itself keeps. An empty list is a head that is nothing.
- A walk is a loop that starts at a node and follows next until it is nothing. Its cost is the number of nodes visited.
- A save is a read of a next reference into a local variable before that reference is overwritten. It is what keeps the rest of the chain reachable.
- A dummy head is a node in front of the real first node, used so that a change at the front needs no special case.
- A previous reference points at the node before. In a doubly linked list the head's previous reference and the tail's next reference are both nothing.
- A sentinel is a dummy node at an end, used so that a change at that end is the same writes as anywhere else.
- A circle is a chain whose last node points back at the head, so the head is reachable from every node and no walk ends by running out of nodes.
- A stop count is the number of nodes a walk visits before it stops itself. On a circle it is the size, and the size has to be counted once before any walk can stop.
- A join is the write or two writes that put a new node into a chain. Its place decides the cost: the head needs no walk, the tail needs the last node in hand, and the middle needs a walk to the node before the place.
- A removal is the write that makes the node before the place skip the node leaving. In a singly linked list no node knows its predecessor, so the walk has to carry the previous node beside the current one.
- A search is a walk that stops on the value it was sent for. Its cost is the number of nodes read, so a search that may stop early costs the position of the match and a search whose answer depends on the whole chain costs the length.
- A recursion over a chain pays a frame per node. In Java every frame is kept until the chain unwinds, so the stack is as deep as the chain and no tail call removes it.
- A call that answers the new head is what lets the frame above rewire its own node, so the reversal happens on the way back rather than on the way down.
- An accumulator form carries the reversed part into each call as an argument, which writes once per node and pays one more frame for the empty chain at the end.
- Two references can move at different speeds over one chain: a slow one that takes one step and a fast one that takes two, so the slow one is at the middle when the fast one can no longer move.
- The fast reference has to be tested before it is advanced, and its next reference before that one is followed, or a chain of even length reads past its end.
- A middle has two answers when the length is even, so a form has to say which of the two it answers and be checked on both.
- A walk that never ends must repeat a state, so two references moving at different speeds meet inside the repeat, and running out of chain proves there is none.
- The meeting node is inside the loop but is not the loop's first node; finding that node needs a second phase.
- A visited flag or a set answers the same question in one pass and needs storage that grows with the chain.
- The node where the two references meet is inside the loop but is not its first node.
- A reference from the head and a reference from the meeting node, advanced together, arrive at the loop's first node on the same step.
- That step count is the tail's length, so the second phase measures the tail without counting it separately.
- Exactly one reference closes a loop, the one belonging to the loop's last node.
- The cut belongs at the closing link, not at the entry: cutting into the entry throws the tail away.
- Removing a loop writes one reference and keeps every node, so nothing is copied and nothing is freed.
- A dummy node gives the first write a target, so the first node needs no branch of its own.
- Only the chain a node was taken from advances; advancing both skips a node.
- The survivor needs no comparisons: its head was just compared and not taken, so it belongs after the tail.
- The comparison is <= so equal values are taken from the left chain first and the merge is stable.
- Only a chain's first untaken node can be the smallest value left, so one head per chain is the whole frontier.
- Every value is polled once and pushed once, so a k-way merge costs one logarithmic operation per value.
- Halving the set of chains merges every node once per round, which is log k rounds.
- Merging the chains one at a time walks the growing answer again every time, which is why it grows with k.
- The heap route makes no stability promise across chains; the divide route keeps the left chain first on a tie.
- The distance between the two pointers is the whole state: set it once and the walk needs no length.
- The gap is n plus one, because the trail has to stop on the node before the one that is dropped.
- A dummy in front of the head makes removing the head the same write as removing anything else.
- One pass with two pointers costs one more move than two passes with one pointer, and saves the counting pass.
- Copying the values out and rebuilding is the route for a chain whose nodes cannot be relinked.
- The answer to an intersection is a node, so the comparison is node identity and never value equality.
- Two chains of different lengths never line up when walked from the heads.
- Alignment measures the difference and removes it before the walk; switching never measures it.
- Switching makes both pointers walk the same total distance, so they meet at the join.
- Switching saves the length pass, not the walking, and pays in comparisons when the lengths differ.
- A palindrome pairs the value at position i with the value at position n minus one minus i, so the check is a walk from both ends.
- A chain walks one way only, so the second end has to be built before it can be compared.
- Copying the values out builds the second end in an array and keeps every value.
- A stack holds the first half only, which halves the storage and adds a length count.
- Two speeds find the middle without a count: slow one step, fast two.
- Reversing the second half makes the two halves face each other, so one walk compares every pair.
- The second half starts at the middle node on an odd length, so that node is compared with itself.
- Constant space is bought with writes: the reversed half route rewrites half the chain twice if it restores.
- Reordering takes the first node, then the last, then the second, then the second last, so the back half has to be read in reverse order.
- A chain reads forwards only, so the back half is reversed once and then read like the front half.
- The middle walk leaves the slow pointer on the middle node, which stays with the front half on an odd length.
- The cut is what makes the merge safe: it puts nothing into the last front node's next reference.
- The merge saves both next references before it writes, so neither half is lost.
- On an even length both halves run out together; on an odd length the front half has one node left over.
- The in place route allocates nothing and writes more references than a rebuild.
- A group is a run of exactly k nodes, and a run shorter than k is not a group at all.
- A chain has no length, so a group is found by counting k nodes from the node before it, and the count happens before the first write.
- The node before a group is held across the group, because the near end join is the last write of the group.
- The node after a group is borrowed as the first value of the behind reference, so the far end joins without a write of its own.
- A group reversal writes each node once and the node before the group once, which is k plus one writes per group.
- The tail keeps its own order, which is the one thing a plain reversal does not have to decide.
- The in place route walks every full group twice, once to count it and once to rewire it.
- A rotation is a cut k places before the end, and a chain cannot walk to a position measured from the end.
- The length turns a position from the end into a position from the head, which is the only reason the cut can be found.
- A shift is reduced by the length, so a shift larger than the chain costs what its remainder costs and a shift of the length costs nothing.
- Closing the last node onto the head makes the wrap free, because the nodes that fall off the end are already joined to the front.
- The ring exists only between two writes: one to close it and one to open it at the new tail.
- The walk to the new tail is length minus shift minus one steps, and a shift of one makes it the longest walk the route has.
- A sum of two digits and a carry is at most nineteen, so the carry out of a column is always zero or one.
- The digit written is the sum's last digit, and the carry is the sum divided by ten.
- The carry is the only state the loop needs between columns, so no stack and no array are required.
- A missing digit on the shorter chain is a zero, which is what lets two chains of different lengths be walked together.
- The loop must run while a carry is left, because the last carry is the leading digit of a sum that grows.
- A chain has no index and no length to divide, so the middle is found by walking two references at different speeds.
- The cut is one write on the node the slow reference points at, and the node after it heads the second half.
- The halves differ in length by at most one, which is all the merge needs.
- The merge decides each node of the answer by comparing the two front values and nothing else.
- Only the chain a node came from advances, and the rest of a spent run is attached with one write.
- Taking the left node when the two values are equal is what makes the sort stable.
- A node can hold a whole chain on its child link, so a flat answer has to splice that chain in at the node that holds it.
- A splice is five writes: one to clear the child link, two to join the child's tail to the node's next, two to join the node to the child's head.
- The child run is flattened before its tail is used, or the tail joined is the run's head.
- The node's next is read before it is overwritten, because the splice replaces it.
- A stack holds the nodes to resume at, so the recursion becomes a loop with no call depth.
- Walking level by level gives a flat chain in the wrong order, which is why the order is checked against the depth first one.
- A random link points at a node, not at a value or a position, so the copy of that node is what the copy's random link has to reach.
- One walk can copy the values and the next links, and it cannot wire the random links, because the target's copy may not exist yet.
- A map keyed by the original node answers which copy belongs to it, which is one lookup per link.
- Interleaving puts each copy after its original, so the copy of any node is that node's next and no table is needed.
- The original's next has to be read before it is overwritten, or the walk steps into a copy and treats it as an original.
- The split rewrites both chains, so the original has to read as it did before the weaving.
- Finding a random target by scanning for its position is correct and quadratic, which is why it is the route to reject.
- A stable partition keeps the order each part already had, so the answer is not a sort and a sort does not answer it.
- Two dummy nodes give the head of each part, so the first node of either part is attached like every later node.
- Two tail references make the append one write and no search, which is the boundary the in place splice has to find again.
- The join is explicit: the small part's tail points at the big part's first node.
- The close is explicit: the big part's tail points at nothing, or the answer inherits the old link.
- A node equal to the value belongs to the second part, which is what keeps the partition stable.
- Counting the small nodes first turns the partition into a placement problem, which costs memory and passes.
- A chain's order is what its links say, so reordering by position is a rewrite of links and never a move of values.
- Odd and even positions count from one, and each part is already in the order the walk meets it.
- The even head has to be saved before the first write, or the even chain is lost when the odd link is overwritten.
- The loop stops on the even pointer, so an odd count leaves the last odd node in the odd chain.
- The join is one write from the odd tail to the saved even head, and it is what makes the answer one chain.
- The last even node has to point at nothing, or the answer inherits the link it had.
- Reading the order into an array and relinking costs a pass and one reference per node for simpler index arithmetic.

## Complete source-order subtopic index

1. [Singly Linked List](notes/01-singly-linked-list.md). Locally reviewed teaching and code. Mapped technique: Node Traversal; Pointer Manipulation.
2. [Doubly Linked List](notes/02-doubly-linked-list.md). Locally reviewed teaching and code. Mapped technique: Previous-Next Pointer Updates.
3. [Circular Linked List](notes/03-circular-linked-list.md). Locally reviewed teaching and code. Mapped technique: Circular Traversal.
4. [Insertion](notes/04-insertion.md). Locally reviewed teaching and code. Mapped techniques: Head; Tail and Middle Pointer Updates.
5. [Deletion](notes/05-deletion.md). Locally reviewed teaching and code. Mapped technique: Previous-Current Pointer Tracking.
6. [Search Element](notes/06-search-element.md). Locally reviewed teaching and code. Mapped technique: Linear Traversal.
7. [Reverse Linked List](notes/07-reverse-linked-list.md). Locally reviewed teaching and code. Mapped technique: Three-Pointer Technique.
8. [Reverse Recursively](notes/08-reverse-recursively.md). Locally reviewed teaching and code. Mapped technique: Recursive Pointer Reversal.
9. [Find Middle](notes/09-find-middle.md). Locally reviewed teaching and code. Mapped technique: Slow-Fast Pointers.
10. [Detect Cycle](notes/10-detect-cycle.md). Locally reviewed teaching and code. Mapped technique: Floyd's Tortoise and Hare.
11. [Find Cycle Starting Point](notes/11-find-cycle-starting-point.md). Locally reviewed teaching and code. Mapped technique: Floyd's Cycle Detection.
12. [Remove Cycle](notes/12-remove-cycle.md). Locally reviewed teaching and code. Mapped technique: Cycle Detection + Pointer Updates.
13. [Merge Two Sorted Lists](notes/13-merge-two-sorted-lists.md). Locally reviewed teaching and code. Mapped technique: Two Pointers + Dummy Node.
14. [Merge K Sorted Lists](notes/14-merge-k-sorted-lists.md). Locally reviewed teaching and code. Mapped techniques: Min Heap; Divide and Conquer.
15. [Remove Nth Node From End](notes/15-remove-nth-node-from-end.md). Locally reviewed teaching and code. Mapped technique: Two Pointers With Gap.
16. [Find Intersection](notes/16-find-intersection.md). Locally reviewed teaching and code. Mapped techniques: Two-Pointer Switching; Length Alignment.
17. [Check Palindrome](notes/17-check-palindrome.md). Locally reviewed teaching and code. Mapped technique: Find Middle + Reverse Second Half.
18. [Reorder Linked List](notes/18-reorder-linked-list.md). Locally reviewed teaching and code. Mapped technique: Middle + Reverse + Merge.
19. [Reverse Nodes in K Groups](notes/19-reverse-nodes-in-k-groups.md). Locally reviewed teaching and code. Mapped techniques: Group Reversal; Pointer Rewiring.
20. [Rotate Linked List](notes/20-rotate-linked-list.md). Locally reviewed teaching and code. Mapped technique: Length Calculation + Circular Linking.
21. [Add Two Numbers](notes/21-add-two-numbers.md). Locally reviewed teaching and code. Mapped technique: Digit-by-Digit Addition + Carry.
22. [Sort Linked List](notes/22-sort-linked-list.md). Locally reviewed teaching and code. Mapped technique: Merge Sort.
23. [Flatten Linked List](notes/23-flatten-linked-list.md). Locally reviewed teaching and code. Mapped technique: Merge Sorted Lists / DFS.
24. [Clone Random Pointer List](notes/24-clone-random-pointer-list.md). Locally reviewed teaching and code. Mapped techniques: HashMap, Interleaving Nodes.
25. [Partition Linked List](notes/25-partition-linked-list.md). Locally reviewed teaching and code. Mapped technique: Two Dummy Lists.
26. [Odd-Even Linked List](notes/26-odd-even-linked-list.md). Locally reviewed teaching and code. Mapped technique: Pointer Rearrangement.
27. [LRU Cache](notes/27-lru-cache.md). Locally reviewed teaching and code. Mapped technique: HashMap + Doubly Linked List.

## Important algorithms and recognition

- A walk that only reads is the answer when the question is about the values in the list: size, sum, search, and the copy into an array.
- A walk that keeps the node before the current one is the shape of every removal, because a removal writes the predecessor's next reference.
- A save before a write is the shape of every insertion and every reversal, because the reference being overwritten is the only way to the rest of the chain.
- A dummy head removes the special case of a change at the front.
- A map stores nodes rather than values when a second structure has to keep the same objects in order, because the reference stays right while the node moves.
- Two sentinels turn the first and last entries into ordinary ones, so an unlink is the same four writes wherever the node sits.
- A cache evicts before it inserts, so the bound holds at every moment and not only after the call returns.
- Two references moving at different speeds, or with a fixed gap, answer the middle, the cycle and the nth from the end rows of this chapter.
- A second reference per node turns a removal into two saves and two writes at any position, which is what every cache and history row of this chapter needs.
- A walk on a circle counts its steps against the size, or stops when it comes back to the node it started from. Either way the stop is part of the answer, not a detail of the loop.
- A join writes the new node's next reference before the node before the place is repointed, which is what keeps the rest of the chain reachable.
- A sorted insert is the middle join with a comparison for the walk, which is why it costs the same two writes and a shorter walk.
- A walk that removes more than one node saves the successor before the unlink, because the local reference to the node leaving no longer reaches it afterwards.
- A dummy node in front of the head removes the special case where the reference to change is the list's own head rather than a node field.
- Reversing a range needs the node before the range and the node after it, so the reversed range is joined twice, and the range's old first node becomes its last.
- Reversing in groups measures each group first, so the short leftover is left in its order and an odd group is joined from its last node rather than its first.
- A sentinel node holding the target is appended for the length of one call, so the search loop needs no emptiness test; the node it stops on says whether the match was real, and the sentinel is taken off before the call returns.
- A sorted chain lets a search stop as soon as a value is larger than the target, which is the only early stop that is sound without a match.
- Reversing with calls reaches the last node first, and each frame then points its node back at the answer, so the cost is one visit and one write per node and a stack as deep as the chain.
- Reversing only the first k nodes keeps the rest attached: the k th node's next reference becomes the untouched rest, and a count of zero or one makes one call and writes nothing.
- Pairing from both ends with a recursion needs one shared cursor into the front of the chain, because a cursor moves in the direction a recursion cannot pass.
- The middle of a chain costs half the chain in slow steps and the whole chain in fast steps, needs no count and one reference of extra space.
- Counting the length first and then walking to the middle costs the whole chain and then the first half again, and needs no extra reference.
- The parity of the length comes free from where the fast reference ends: on nothing when the length is even, on the last node when it is odd.
- Detecting a cycle costs at most the tail plus one turn of the loop, and the chain is read twice when the loop's first node is wanted.
- Marking nodes and storing them in a set both answer in one pass and both cost one unit per node.
- The loop's length is counted by standing on the meeting node and walking round until it comes back.
- Finding the loop's entry costs the first phase plus the tail, and needs no storage at all.
- Marking nodes and storing them in a set both name the entry in one pass and cost one unit per node.
- The entry call answers nothing when the chain has no loop, and the tail call answers zero.
- Removing a loop costs the detection plus one walk round it, and writes exactly one reference.
- The entry route and the length route reach the same cut; the length route measures the loop first and walks further.
- A straight chain costs no write at all, which a caller has to handle rather than assume away.
- Merging costs one comparison per node taken and one write per node taken, plus one write for the survivor.
- The dummy costs exactly one extra write over choosing the head by hand, and removes the branch that chooses it.
- Two empty chains cost no write; one empty chain costs the single write that attaches the survivor.
- A k-way merge costs one poll and one push per value, plus k to seed the heap, and one write per node.
- The divide route costs one merge per node per round, so its comparisons grow with log k times the values.
- The sequential fold costs more than the divide route on three chains of three, and much more as k grows.
- A single chain comes back as itself, and no chains answer nothing.
- Setting the gap costs n plus one moves, and then both pointers move one step per node until the lead leaves.
- The two-pass route counts the length, then walks to the node before position length minus n.
- A chain of length L costs about two moves per node on both routes, and the gap route does it in one traversal.
- A single node chain with n equal to one answers nothing, and the empty answer is a normal answer.
- Alignment costs one count per chain, the difference advanced, and then one walk in step.
- Switching costs at most the total length walked by each pointer, with no count at all.
- Both routes answer nothing when the chains share no node, and switching still terminates.
- An empty chain answers nothing on both routes.
- The array route costs one move per value copied and one comparison per pair.
- The stack route costs one count of the chain, one push per node of the first half, and one move per comparison.
- The reversed half route costs one move per two nodes for the middle, one write per node of the second half for the reversal, and the same again to restore.
- A single node chain still pays two writes: one to reverse it and one to put it back.
- Two nodes that differ answer false on the first comparison, before any half is walked.
- The middle walk costs one move per two nodes.
- The cut costs one write.
- The reversal costs one write and one move per node of the back half.
- The merge costs two writes and two moves per pair.
- A single node or an empty chain is handed back with no moves and no writes.
- Two nodes cost three moves and four writes, because every step still happens.
- Counting a group costs k moves, and a failing count costs one more step than the nodes it found.
- Rewiring a group costs k moves and k writes, and the near end join costs one more write.
- A chain of n nodes in groups of k therefore costs about two passes in moves and one write per node plus one per group.
- The stack route touches each node once and holds k references, so it is fewer moves and more space.
- The recursion holds a frame per group and saves one move on the failing count.
- k of one returns the chain untouched with no moves and no writes, and a single node with k of three costs two moves and no writes.
- A rotation costs one move per node to count the chain and at most one more pass to walk to the new tail.
- A rotation costs exactly two writes, one to close the ring and one to cut it, whatever the length and whatever the shift.
- A shift that reduces to zero costs the count and no writes at all.
- Copying the values out costs about three writes per node, and three reversals cost about two per node.
- A negative shift is refused, and the chain comes back untouched with no moves and no writes.
- Adding two chains costs one move per digit read and two writes per node made, one for its digit and one for its link.
- The answer has as many nodes as the longer chain, or one more when a carry survives the last column.
- The array route costs four writes more than the loop on the lesson sum, because it writes the answer into cells before it writes any node.
- The recursion costs what the loop costs in reads and writes, and spends one frame of stack per digit.
- A chain that holds a digit outside zero to nine is refused, because the route is about digits and not about numbers.
- A merge sort makes one merge for every split, so a chain of n nodes makes n minus one cuts and the same number of merges.
- The split tree has log n levels, and every level walks the chain once, which is where n log n comes from.
- The top down route costs one cut and one write per node, plus one tail attach per merge.
- The bottom up route cuts at every width, so it makes more cuts and passes than the top down route.
- A chain that is already sorted costs the full sort, because the split does not look at the values.
- Sorting the values in an array and writing them back costs one copy out, one library sort and one copy back, and it does not sort the chain.
- A flatten visits every node once and walks each child run once more to find its tail, so time is the node count plus the child run lengths.
- The recursive route writes five links per splice and nothing for a node without a child.
- The stack route writes both links of every node, which is twelve prev writes and eleven next writes on the twelve node lesson chain.
- The collect route writes the same links plus the closing null, one more than the stack route.
- The extra space is the nesting depth for the recursion, or a heap stack, or a list of the order.
- A chain that nests deeper than the call stack allows needs the stack route, which is what it buys for its extra writes.
- A copy visits every node once and writes two links per node, one for next and one for random, which is ten writes on the five node lesson chain.
- The map route makes two passes, one to copy and remember and one to wire, and it costs one map entry per node.
- The interleaving route makes three passes and writes twenty five links, ten to weave, five for the random links and ten to split, with no table at all.
- The scan route writes the same ten links and makes eleven walks on five nodes, because each target costs a scan of the original.
- The extra space is one map entry per node, or one copy node per original and nothing else.
- A chain long enough that the table is the largest thing in memory is what the interleaving route is for.
- A partition visits every node once and writes two links per node plus two, which is eight writes on the six node lesson chain.
- The two dummy route makes one pass and remembers nothing beyond two dummy nodes and two tails.
- Counting first and placing makes three passes, writes six links and remembers one reference per node.
- Moving the values makes two passes, writes no link and writes one value per node, so the chain's shape is unchanged.
- The extra space is two nodes for the two dummy route, an array of references for the placing route and an array of values for the value route.
- A chain long enough that an array is the largest thing in memory is what the two dummy route is for.
- A reorder visits every node once and writes one link per node, which is seven writes on the seven node lesson chain.
- The two chain route makes one pass and remembers nothing beyond two pointers and the saved even head.
- Collecting by parity and relinking makes two passes, writes the same seven links and remembers one reference per node.
- Moving the values makes two passes, writes no link and writes one value per node, so the chain's shape is unchanged.
- The extra space is two pointers for the two chain route, an array of references for the relink route and an array of values for the value route.
- A chain long enough that an array is the largest thing in memory is what the two chain route is for.
- A reversal is one write per node: the current node's next reference is pointed at the node behind it, and the node in front is saved before that write.

## Related patterns and comparisons

- [Node Traversal and Pointer Manipulation](../patterns/node-traversal-and-pointer-manipulation.md) is the guide for the first lesson.
- [Previous-Next Pointer Updates](../patterns/previous-next-pointer-updates.md) is the guide for the second lesson.
- [Circular Traversal](../patterns/circular-traversal.md) is the guide for the third lesson.
- [Insertion Pointer Updates](../patterns/insertion-pointer-updates.md) is the guide for the fourth lesson.
- [Previous-Current Pointer Tracking](../patterns/previous-current-pointer-tracking.md) is the guide for the fifth lesson.
- [Linear Traversal](../patterns/linear-traversal.md) is the shared guide for the sixth lesson, reviewed for the first chapter and read here on a chain.
- [Three-Pointer Technique](../patterns/three-pointer-technique.md) is the guide for the seventh lesson, written for this row.
- [Recursive Pointer Reversal](../patterns/recursive-pointer-reversal.md) is the guide for the eighth lesson, written for this row.
- [Slow-Fast Pointers](../patterns/slow-fast-pointers.md) is the shared guide for the ninth lesson, written for the array form and read here on a chain.
- [Floyd's Tortoise and Hare](../patterns/floyd-tortoise-and-hare.md) is the guide created for the tenth lesson, written for the chain form and used again on a number sequence and on an array of indices.
- [Floyd's Cycle Detection](../patterns/floyd-cycle-detection.md) is the guide created for the eleventh lesson, written for the second phase that finds the loop's entry.
- [Cycle Detection + Pointer Updates](../patterns/cycle-detection-pointer-updates.md) is the guide created for the twelfth lesson, written for the write that ends the loop.
- [Two Pointers with a Dummy Node](../patterns/two-pointers-dummy-node.md) is the guide created for the thirteenth lesson, written for the placeholder that removes the first-node branch.
- [Bounded Displacement Frontier](../07-sorting-algorithms/patterns/bounded-displacement-frontier.md) is the shared guide for the min heap, read here with one head per chain, and [Divide and Conquer Analysis](../patterns/divide-and-conquer-analysis.md) is the shared guide for the halving; both were written for earlier rows and neither is created here.
- [Two Pointers with a Gap](../patterns/fixed-gap-two-pointers.md) is the guide created for the fifteenth lesson, written for the distance between two pointers that never changes.
- [Two Pointers that Switch](../patterns/two-pointer-switching.md) and [Length Alignment](../patterns/length-alignment.md) are the guides created for the sixteenth lesson, written for the two routes to the same join.
- [Find Middle and Reverse the Second Half](../patterns/find-middle-reverse-second-half.md) is the guide created for the seventeenth lesson, written for the only route that keeps nothing outside the chain.
- [Middle, Reverse, Merge](../patterns/middle-reverse-merge.md) is the guide created for the eighteenth lesson, written for the three steps that turn one chain into the reordered order.
- [Group Reversal](../patterns/group-reversal.md) is the guide created for the nineteenth lesson, written for the count that decides which runs are reversed.
- [Pointer Rewiring](../patterns/pointer-rewiring.md) is the second guide created for it, written for the write inside one run and the borrowed sentinel that joins it.
- [Length Calculation and Circular Linking](../patterns/length-circular-linking.md) is the guide created for the twentieth lesson, written for the count that makes the cut findable and the ring that makes the wrap free.
- [Digit Addition and Carry](../patterns/digit-addition-carry.md) is the guide created for the twenty first lesson, written for the one column at a time route and the carry that is its whole state.
- [Merge Sort](../patterns/merge-sort.md) is the guide created for the twenty second lesson, written for the split that finds the middle, the merge that takes the smaller front, and the tail attach that costs one write.
- [Merge Sorted Lists and Depth First Order](../patterns/merge-sorted-lists-dfs.md) is the guide created for the twenty third lesson, written for the splice that attaches a child run whole and for the merge that shares its order.
- [Earlier Value Complement](../patterns/earlier-value-complement.md) is the guide this lesson's HashMap technique already had, written for the remembered pair that answers a later question in one lookup.
- [Interleaving Nodes](../patterns/interleaving-nodes.md) is the guide created for the twenty fourth lesson, written for the copy hung inside the structure so the neighbour links carry the answer.
- [Two Dummy Lists](../patterns/two-dummy-lists.md) is the guide created for the twenty fifth lesson, written for the two heads and two tails that build a stable partition in one pass.
- [Pointer Rearrangement](../patterns/pointer-rearrangement.md) is the guide created for the twenty sixth lesson, written for the order that lives in the links and the references a walk has to hold before it overwrites them.
- [HashMap + Doubly Linked List](../patterns/hashmap-doubly-linked-list.md) is the guide created for the twenty seventh lesson, written for the map that finds a node and the list that orders it.
- [Why a walk needs a saved reference](explanations/list-walk-invariant.md) argues the order of writes that keeps a chain reachable.
- [What the lesson code promises](explanations/list-walk-contract.md) lists the calls, the counters and the refused input.
- [Five readings of one list](comparisons/list-walk-forms.md) puts the traversal, the array copy, the prepend, the insert and the reverse side by side.
- [Pruning](../patterns/pruning.md) is the guide for the search rows of the backtracking chapter and is not used here.
- [Two Pointers](../patterns/two-pointers.md) is the general form of the two references that later rows of this chapter use.

## Available Java implementations and tests

- [ListNode](src/main/java/atlas/sllist/ListNode.java) is the node the chapter uses: a value and a next reference.
- [SinglyList](src/main/java/atlas/sllist/SinglyList.java) walks and rewires a chain with size, sum, prepend, append, insert after, remove by value and reverse, and keeps the steps, the writes and the saves of a run.
- [ListOracle](src/main/java/atlas/sllist/ListOracle.java) answers the same calls over an array, which is the reference the list calls are checked against.
- [DeleteNode237](src/main/java/atlas/sllist/DeleteNode237.java), [MergeZeros2181](src/main/java/atlas/sllist/MergeZeros2181.java) and [RemoveNodes2487](src/main/java/atlas/sllist/RemoveNodes2487.java) solve problems 237, 2181 and 2487.
- [SinglyDemo](src/main/java/atlas/sllist/SinglyDemo.java) prints the first lesson's numbers and the official examples of the three problems.
- [DoublyNode](src/main/java/atlas/dlist/DoublyNode.java) is the node of the second lesson: a value, the node before it and the node after it.
- [DoublyList](src/main/java/atlas/dlist/DoublyList.java) links and unlinks nodes with add first, add last, insert after, insert before, remove node, remove by value and move to front, and keeps the steps, the saves and the writes of a run.
- [DoublyOracle](src/main/java/atlas/dlist/DoublyOracle.java) answers the same changes over an array, which is the reference the second lesson's list is checked against.
- [LruCache146](src/main/java/atlas/dlist/LruCache146.java), [BrowserHistory1472](src/main/java/atlas/dlist/BrowserHistory1472.java) and [LfuCache460](src/main/java/atlas/dlist/LfuCache460.java) solve problems 146, 1472 and 460.
- [DoublyDemo](src/main/java/atlas/dlist/DoublyDemo.java) prints the second lesson's numbers and the official examples of the three problems.
- [CircularNode](src/main/java/atlas/clist/CircularNode.java) is the node of the third lesson: a value and the next reference, which on the last node points back at the head.
- [CircularList](src/main/java/atlas/clist/CircularList.java) keeps one circle with add last, size, sum, insert after, remove after, rotate and the turn based removal, and keeps the steps and the writes of a run.
- [CircularOracle](src/main/java/atlas/clist/CircularOracle.java) answers the same changes over an array, which is the reference the third lesson's circle is checked against.
- [RotateList61](src/main/java/atlas/clist/RotateList61.java), [CircularArrayLoop457](src/main/java/atlas/clist/CircularArrayLoop457.java) and [SplitList725](src/main/java/atlas/clist/SplitList725.java) solve problems 61, 457 and 725.
- [CircularDemo](src/main/java/atlas/clist/CircularDemo.java) prints the third lesson's numbers and the official examples of the three problems.
- [InsNode](src/main/java/atlas/ilist/InsNode.java) is the node of the fourth lesson: a value and a next reference.
- [InsertList](src/main/java/atlas/ilist/InsertList.java) joins nodes at the head, at the tail through the tail reference and by walking, at a position, after a value and into a sorted list, and keeps the steps and the writes of a run.
- [InsertOracle](src/main/java/atlas/ilist/InsertOracle.java) answers the same calls over an array, which is the reference the fourth lesson's list is checked against.
- [MergeInBetween1669](src/main/java/atlas/ilist/MergeInBetween1669.java), [Flatten430](src/main/java/atlas/ilist/Flatten430.java) and [Skiplist1206](src/main/java/atlas/ilist/Skiplist1206.java) solve problems 1669, 430 and 1206, with [MultiNode](src/main/java/atlas/ilist/MultiNode.java) as the node of the second.
- [InsertDemo](src/main/java/atlas/ilist/InsertDemo.java) prints the fourth lesson's numbers and the official examples of the three problems.
- [DelNode](src/main/java/atlas/dellist/DelNode.java) is the node of the fifth lesson: a value and a next reference.
- [DeleteList](src/main/java/atlas/dellist/DeleteList.java) removes the first node, the first match of a value, every match of a value, the node at a position and a run of duplicates, and keeps the steps, the writes and the saved references of a run.
- [DeleteOracle](src/main/java/atlas/dellist/DeleteOracle.java) answers the same calls over an array, which is the reference the fifth lesson's list is checked against.
- [DeleteNodes3217](src/main/java/atlas/dellist/DeleteNodes3217.java), [RemoveZeroSum1171](src/main/java/atlas/dellist/RemoveZeroSum1171.java) and [RemoveNth19](src/main/java/atlas/dellist/RemoveNth19.java) solve problems 3217, 1171 and 19.
- [DeleteDemo](src/main/java/atlas/dellist/DeleteDemo.java) prints the fifth lesson's numbers and the official examples of the three problems.
- [SelNode](src/main/java/atlas/sellist/SelNode.java) is the node of the sixth lesson: a value and a next reference.
- [SearchList](src/main/java/atlas/sellist/SearchList.java) answers the first match, presence, a count, the last match, a match from a start, a sorted match, the smallest and the largest position and a sentinel match, and keeps the visits and the comparisons of a run.
- [SearchOracle](src/main/java/atlas/sellist/SearchOracle.java) answers the same calls over an array, which is the reference the sixth lesson's chain is checked against.
- [LinkedComponents817](src/main/java/atlas/sellist/LinkedComponents817.java), [SwapNodes1721](src/main/java/atlas/sellist/SwapNodes1721.java) and [CriticalPoints2058](src/main/java/atlas/sellist/CriticalPoints2058.java) solve problems 817, 1721 and 2058.
- [SearchDemo](src/main/java/atlas/sellist/SearchDemo.java) prints the sixth lesson's numbers and the official examples of the three problems.
- [RevNode](src/main/java/atlas/revlist/RevNode.java) is the node of the seventh lesson: a value and a next reference.
- [ReverseList](src/main/java/atlas/revlist/ReverseList.java) reverses the whole chain, a range of positions and groups of a size, answers the form that moves values, and keeps the visits, the link writes and the value writes of a run.
- [ReverseOracle](src/main/java/atlas/revlist/ReverseOracle.java) answers the same calls over an array, which is the reference the seventh lesson's chain is checked against.
- [ReverseEvenGroups2074](src/main/java/atlas/revlist/ReverseEvenGroups2074.java), [MaxTwinSum2130](src/main/java/atlas/revlist/MaxTwinSum2130.java) and [DoubleIt2816](src/main/java/atlas/revlist/DoubleIt2816.java) solve problems 2074, 2130 and 2816.
- [ReverseDemo](src/main/java/atlas/revlist/ReverseDemo.java) prints the seventh lesson's numbers and the official examples of the three problems.
- [RecNode](src/main/java/atlas/reclist/RecNode.java) is the node of the eighth lesson: a value and a next reference.
- [RecursiveReverse](src/main/java/atlas/reclist/RecursiveReverse.java) reverses the whole chain with calls, reverses with an accumulator, reverses only the first k nodes, and keeps the calls, the writes and the deepest stack of a run.
- [RecursiveOracle](src/main/java/atlas/reclist/RecursiveOracle.java) answers the same calls over an array, which is the reference the eighth lesson's chain is checked against.
- [AddTwoNumbers2](src/main/java/atlas/reclist/AddTwoNumbers2.java), [ReorderList143](src/main/java/atlas/reclist/ReorderList143.java) and [FlattenTree114](src/main/java/atlas/reclist/FlattenTree114.java) solve problems 2, 143 and 114.
- [RecursiveDemo](src/main/java/atlas/reclist/RecursiveDemo.java) prints the eighth lesson's numbers and the official examples of the three problems.
- [MidNode](src/main/java/atlas/midlist/MidNode.java) is the node of the ninth lesson: a value and a next reference.
- [MiddleFinder](src/main/java/atlas/midlist/MiddleFinder.java) finds the middle, the first middle, the length, the parity and the split of a chain, and keeps the slow steps, the fast steps, the tests and the widest gap of a run.
- [MiddleOracle](src/main/java/atlas/midlist/MiddleOracle.java) answers the same questions over an array, which is the reference the ninth lesson's chain is checked against.
- [SortedListToBst109](src/main/java/atlas/midlist/SortedListToBst109.java), [OddEvenList328](src/main/java/atlas/midlist/OddEvenList328.java) and [PartitionList86](src/main/java/atlas/midlist/PartitionList86.java) solve problems 109, 328 and 86.
- [MiddleDemo](src/main/java/atlas/midlist/MiddleDemo.java) prints the ninth lesson's numbers and the official examples of the three problems.
- [CycNode](src/main/java/atlas/cyc/CycNode.java) is the node of the tenth lesson: a value and a next reference.
- [CycNodeArray](src/main/java/atlas/cyc/CycNodeArray.java) builds a chain from values and joins its last node to any position, which is how every looped chain in the lesson is made.
- [FloydDetector](src/main/java/atlas/cyc/FloydDetector.java) answers whether a chain loops, where the loop's first node is and how long the loop is, and keeps the tortoise steps, the hare steps and the tests of a run.
- [CycleOracle](src/main/java/atlas/cyc/CycleOracle.java) answers the same questions from the values and the position that was joined, which is the reference the tenth lesson's walk is checked against.
- [HappyNumber202](src/main/java/atlas/cyc/HappyNumber202.java), [ArrayNesting565](src/main/java/atlas/cyc/ArrayNesting565.java) and [SetMismatch645](src/main/java/atlas/cyc/SetMismatch645.java) solve problems 202, 565 and 645.
- [CycleDemo](src/main/java/atlas/cyc/CycleDemo.java) prints the tenth lesson's numbers and the official examples of the three problems.
- [EntryNode](src/main/java/atlas/cycstart/EntryNode.java) is the node of the eleventh lesson: a value and a next reference.
- [EntryNodeArray](src/main/java/atlas/cycstart/EntryNodeArray.java) builds a chain and joins its last node to any position.
- [CycleFinder](src/main/java/atlas/cycstart/CycleFinder.java) answers whether a chain loops, where the loop's first node is, how long the loop is and how long the tail is, and keeps the tortoise steps, the hare steps, the tests and the second phase's steps.
- [CycleOracle](src/main/java/atlas/cycstart/CycleOracle.java) answers the same questions from the values and the joined position.
- [ReinitPermutation1806](src/main/java/atlas/cycstart/ReinitPermutation1806.java) and [MaxInvitations2127](src/main/java/atlas/cycstart/MaxInvitations2127.java) solve problems 1806 and 2127.
- [EntryDemo](src/main/java/atlas/cycstart/EntryDemo.java) prints the eleventh lesson's numbers and the official examples of the two problems.
- [RmNode](src/main/java/atlas/cycremove/RmNode.java) is the node of the twelfth lesson: a value and a next reference.
- [RmNodeArray](src/main/java/atlas/cycremove/RmNodeArray.java) builds a chain and joins its last node to any position.
- [LoopRemover](src/main/java/atlas/cycremove/LoopRemover.java) detects a loop, finds its entry and its length, and removes it by either route while counting the writes it made.
- [LoopOracle](src/main/java/atlas/cycremove/LoopOracle.java) answers the same questions from the values and the joined position.
- [CopyRandom138](src/main/java/atlas/cycremove/CopyRandom138.java) and [InsertGcd2807](src/main/java/atlas/cycremove/InsertGcd2807.java) solve problems 138 and 2807.
- [MergeDemo](src/main/java/atlas/mergetwo/MergeDemo.java) prints the twelfth lesson's numbers and the official examples of the two problems.
- [MgNode](src/main/java/atlas/mergetwo/MgNode.java) is the node of the thirteenth lesson: a value and a next reference.
- [MgNodeArray](src/main/java/atlas/mergetwo/MgNodeArray.java) builds a chain from values and reads one back into an array.
- [SortedMerger](src/main/java/atlas/mergetwo/SortedMerger.java) merges two sorted chains three ways and counts the comparisons and the writes it made.
- [MergeOracle](src/main/java/atlas/mergetwo/MergeOracle.java) merges the values of two chains over arrays, which is the reference the merge is checked against.
- [NextGreater1019](src/main/java/atlas/mergetwo/NextGreater1019.java) and [SpiralMatrix2326](src/main/java/atlas/mergetwo/SpiralMatrix2326.java) solve problems 1019 and 2326.
- [MergeKDemo](src/main/java/atlas/mergek/MergeKDemo.java) prints the thirteenth lesson's numbers and the official examples of the two problems.
- [KNode](src/main/java/atlas/mergek/KNode.java) is the node of the fourteenth lesson: a value and a next reference.
- [KNodeArray](src/main/java/atlas/mergek/KNodeArray.java) builds one chain from values and a set of chains from several arrays.
- [KWayMerger](src/main/java/atlas/mergek/KWayMerger.java) merges any number of chains by a heap of heads, by halving, and by the one-at-a-time fold, counting polls, pushes, comparisons and writes.
- [MergeKOracle](src/main/java/atlas/mergek/MergeKOracle.java) sorts every value, which is the reference the three routes are checked against.
- [SmallestRange632](src/main/java/atlas/mergek/SmallestRange632.java) and [KthSmallestSum1439](src/main/java/atlas/mergek/KthSmallestSum1439.java) solve problems 632 and 1439.
- [MergeKDemo](src/main/java/atlas/mergek/MergeKDemo.java) prints the fourteenth lesson's numbers and the official examples of the two problems.
- [RemoveNDemo](src/main/java/atlas/removen/RemoveNDemo.java) prints the fifteenth lesson's numbers and the official examples of the two problems.
- [RNode](src/main/java/atlas/removen/RNode.java) is the node of the fifteenth lesson: a value and a next reference.
- [RNodeList](src/main/java/atlas/removen/RNodeList.java) builds a chain from values and reads one back into an array.
- [GapRemover](src/main/java/atlas/removen/GapRemover.java) removes the n th node from the end by two passes, by a gap of n plus one, and by copying the values out, counting moves, writes and passes.
- [RemoveNOracle](src/main/java/atlas/removen/RemoveNOracle.java) drops the same position from an array, which is the reference the three routes are checked against.
- [MaxSatisfied1052](src/main/java/atlas/removen/MaxSatisfied1052.java) and [MinSwaps2134](src/main/java/atlas/removen/MinSwaps2134.java) solve problems 1052 and 2134.
- [FindIntersectionDemo](src/main/java/atlas/intersect/FindIntersectionDemo.java) prints the sixteenth lesson's numbers and the official examples of the two problems.
- [INode](src/main/java/atlas/intersect/INode.java) is the node of the sixteenth lesson: a value and a next reference.
- [INodeList](src/main/java/atlas/intersect/INodeList.java) builds chains from values, including two chains that share a tail.
- [IntersectionFinder](src/main/java/atlas/intersect/IntersectionFinder.java) finds the first shared node by alignment and by switching, counting moves, comparisons and switches.
- [IntersectionOracle](src/main/java/atlas/intersect/IntersectionOracle.java) records every node of one chain and walks the other, which is the reference both routes are checked against.
- [AddStrings415](src/main/java/atlas/intersect/AddStrings415.java) and [BackspaceCompare844](src/main/java/atlas/intersect/BackspaceCompare844.java) solve problems 415 and 844.
- [CheckPalindromeDemo](src/main/java/atlas/palindrome/CheckPalindromeDemo.java) prints the seventeenth lesson's numbers and the official examples of the two problems.
- [PNode](src/main/java/atlas/palindrome/PNode.java) is the node of the seventeenth lesson: a value and a next reference.
- [PNodeList](src/main/java/atlas/palindrome/PNodeList.java) builds chains from values and reads them back as values.
- [PalindromeChecker](src/main/java/atlas/palindrome/PalindromeChecker.java) answers the question three ways, counting moves, writes and comparisons.
- [PalindromeOracle](src/main/java/atlas/palindrome/PalindromeOracle.java) compares an array of values from both ends, which is the reference the routes are checked against.
- [ReverseVowels345](src/main/java/atlas/palindrome/ReverseVowels345.java) and [PalindromePartition131](src/main/java/atlas/palindrome/PalindromePartition131.java) solve problems 345 and 131.
- [ReorderDemo](src/main/java/atlas/reorder/ReorderDemo.java) prints the eighteenth lesson's numbers and the official examples of the two problems.
- [RNode](src/main/java/atlas/reorder/RNode.java) is the node of the eighteenth lesson: a value and a next reference.
- [RNodeList](src/main/java/atlas/reorder/RNodeList.java) builds chains from values and reads them back.
- [Reorderer](src/main/java/atlas/reorder/Reorderer.java) reorders three ways, counting moves and writes.
- [ReorderOracle](src/main/java/atlas/reorder/ReorderOracle.java) computes the expected order from the values alone.
- [Shuffle1470](src/main/java/atlas/reorder/Shuffle1470.java) and [ReverseWords557](src/main/java/atlas/reorder/ReverseWords557.java) solve problems 1470 and 557.
- [KGroupDemo](src/main/java/atlas/kgroup/KGroupDemo.java) prints the nineteenth lesson's numbers and the official examples of the two problems.
- [KNode](src/main/java/atlas/kgroup/KNode.java) is the node of the nineteenth lesson: a value and a next reference.
- [KNodeList](src/main/java/atlas/kgroup/KNodeList.java) builds chains from values and reads them back.
- [KGroupReverser](src/main/java/atlas/kgroup/KGroupReverser.java) reverses every full group of k three ways, counting moves, writes and groups.
- [KGroupOracle](src/main/java/atlas/kgroup/KGroupOracle.java) reverses the groups of an array of values, which is the reference the three routes are checked against.
- [ReverseOnlyLetters917](src/main/java/atlas/kgroup/ReverseOnlyLetters917.java) and [ShuffleString1528](src/main/java/atlas/kgroup/ShuffleString1528.java) solve problems 917 and 1528.
- [RotateDemo](src/main/java/atlas/rotatelist/RotateDemo.java) prints the twentieth lesson's numbers and the official examples of the two problems.
- [TNode](src/main/java/atlas/rotatelist/TNode.java) is the node of the twentieth lesson: a value and a next reference.
- [TNodeList](src/main/java/atlas/rotatelist/TNodeList.java) builds chains from values and reads them back.
- [Rotator](src/main/java/atlas/rotatelist/Rotator.java) rotates three ways, by the ring and the cut, by copying the values out, and by three reversals, counting moves, writes and passes.
- [RotateOracle](src/main/java/atlas/rotatelist/RotateOracle.java) rotates an array of values, which is the reference the three routes are checked against.
- [Similarity2946](src/main/java/atlas/rotatelist/Similarity2946.java) and [VisitedSectors1560](src/main/java/atlas/rotatelist/VisitedSectors1560.java) solve problems 2946 and 1560.
- [AddDemo](src/main/java/atlas/addtwo/AddDemo.java) prints the twenty first lesson's numbers and the official examples of the two problems.
- [DigitNode](src/main/java/atlas/addtwo/DigitNode.java) is the node of the twenty first lesson: a digit and a next reference.
- [DigitChain](src/main/java/atlas/addtwo/DigitChain.java) builds chains from digits and reads them back.
- [Adder](src/main/java/atlas/addtwo/Adder.java) adds three ways, with a carry loop, by copying into arrays, and by recursion, counting moves, writes and passes.
- [AddOracle](src/main/java/atlas/addtwo/AddOracle.java) adds two digit arrays, which is the reference the three routes are checked against.
- [PlusOne66](src/main/java/atlas/addtwo/PlusOne66.java) and [AddBinary67](src/main/java/atlas/addtwo/AddBinary67.java) solve problems 66 and 67.
- [SortDemo](src/main/java/atlas/sortlist/SortDemo.java) prints the twenty second lesson's numbers and the official examples of the two problems.
- [SortNode](src/main/java/atlas/sortlist/SortNode.java) is the node of the twenty second lesson: a value and a next reference.
- [SortChain](src/main/java/atlas/sortlist/SortChain.java) builds chains from values and reads them back.
- [ChainSorter](src/main/java/atlas/sortlist/ChainSorter.java) sorts three ways, by cutting and recursing, by joining runs by width, and by sorting the values apart, counting moves, writes, splits and merges.
- [SortOracle](src/main/java/atlas/sortlist/SortOracle.java) sorts a copy of the values, which is the reference the three routes are checked against.
- [SortByBits1356](src/main/java/atlas/sortlist/SortByBits1356.java) and [SeatMoves2037](src/main/java/atlas/sortlist/SeatMoves2037.java) solve problems 1356 and 2037.
- [FlattenDemo](src/main/java/atlas/flatten/FlattenDemo.java) prints the twenty third lesson's numbers and the official examples of the two problems.
- [FlatNode](src/main/java/atlas/flatten/FlatNode.java) is the node of the twenty third lesson: a value, a next reference, a prev reference and a child reference.
- [FlatList](src/main/java/atlas/flatten/FlatList.java) builds multilevel chains and checks the prev links and the child links.
- [FlattenRoutes](src/main/java/atlas/flatten/FlattenRoutes.java) flattens three ways, by recursing into each child run, by keeping the return points on a stack, and by collecting the order and relinking, and shows the level by level order that is not the answer.
- [FlattenOracle](src/main/java/atlas/flatten/FlattenOracle.java) reads the depth first order from the chain without touching a link, which is the reference the three routes are checked against.
- [Branch](src/main/java/atlas/flatten/Branch.java), [RootToLeaf1022](src/main/java/atlas/flatten/RootToLeaf1022.java) and [PathSum112](src/main/java/atlas/flatten/PathSum112.java) are the two way node and the solutions to problems 1022 and 112.
- [CloneDemo](src/main/java/atlas/clone/CloneDemo.java) prints the twenty fourth lesson's numbers and the official examples of the two problems.
- [RandomNode](src/main/java/atlas/clone/RandomNode.java) is the node of the twenty fourth lesson: a value, a next reference and a random reference.
- [RandomList](src/main/java/atlas/clone/RandomList.java) builds chains from values and random indices, reads their shape back, and checks that a copy shares no node and keeps its random links inside itself.
- [CloneRoutes](src/main/java/atlas/clone/CloneRoutes.java) copies three ways, by a map of pairs, by interleaving the copies and splitting them, and by scanning the original for each random target, and counts the passes, the writes and what it remembers.
- [CloneOracle](src/main/java/atlas/clone/CloneOracle.java) reads the expected shape from the original without touching a link, which is the reference the three routes are checked against.
- [RemoveElements203](src/main/java/atlas/clone/RemoveElements203.java) and [ListInTree1367](src/main/java/atlas/clone/ListInTree1367.java) solve problems 203 and 1367 over [ListNode](src/main/java/atlas/clone/ListNode.java) and [TreeNode](src/main/java/atlas/clone/TreeNode.java).
- [PartitionDemo](src/main/java/atlas/partition/PartitionDemo.java) prints the twenty fifth lesson's numbers and the official examples of the two problems.
- [ListNode](src/main/java/atlas/partition/ListNode.java) and [Chains](src/main/java/atlas/partition/Chains.java) are the node of the twenty fifth lesson and the helpers that build chains, read them back and check that a chain is partitioned and stable.
- [PartitionRoutes](src/main/java/atlas/partition/PartitionRoutes.java) partitions three ways, by two dummies and two tails, by counting first and placing every node in an array, and by moving the values, and counts the passes, the link writes, the value writes and what it remembers.
- [PartitionOracle](src/main/java/atlas/partition/PartitionOracle.java) reads the stable partition from the chain without touching a link, which is the reference the three routes are checked against.
- [NextNode](src/main/java/atlas/partition/NextNode.java) and [PopulateNext117](src/main/java/atlas/partition/PopulateNext117.java) are the node of problem 117 and its constant space solution, and [ListRandom382](src/main/java/atlas/partition/ListRandom382.java) solves problem 382 by reservoir sampling.
- [OddEvenDemo](src/main/java/atlas/oddeven/OddEvenDemo.java) prints the twenty sixth lesson's numbers and the official examples of the two problems.
- [LruDemo](src/main/java/atlas/lrucache/LruDemo.java) prints the twenty seventh lesson's calls, the three routes' counts on a nine call script and on a two hundred call script, and the official examples of the two problems.
- [CacheNode](src/main/java/atlas/lrucache/CacheNode.java) and [RecencyList](src/main/java/atlas/lrucache/RecencyList.java) are the cache's node and its doubly linked list of sentinels, with an integrity check that walks both directions.
- [LruCache](src/main/java/atlas/lrucache/LruCache.java) is the cache itself, a map from key to node plus the recency list, and [LruRoutes](src/main/java/atlas/lrucache/LruRoutes.java) measures the three routes, the map and two way list, the map and an array of keys, and the map and a singly linked list.
- [LruOracle](src/main/java/atlas/lrucache/LruOracle.java) reads the answers and the recency order from a library map that keeps its own access order, which is the reference every route is checked against.
- [Q1797](src/main/java/atlas/lrucache/Q1797.java) solves the token problem with a map of expiries and a heap of them, and [Q2353](src/main/java/atlas/lrucache/Q2353.java) solves the rating problem with a map and one sorted set per cuisine.
- [LruTest](src/test/java/atlas/lrucache/LruTest.java) checks the three routes against the order read from a library map, the counts on the lesson and on the two hundred call script, the capacity rules, the eviction order and two hundred random scripts. [LruPracticeTest](src/test/java/atlas/lrucache/LruPracticeTest.java) checks the official examples of both problems, the expiry boundary, the tie break, and random sequences against a reference.
- [ListNode](src/main/java/atlas/oddeven/ListNode.java) and [Chains](src/main/java/atlas/oddeven/Chains.java) are the node of the twenty sixth lesson and the helpers that build chains, read them back and compare them.
- [OddEvenRoutes](src/main/java/atlas/oddeven/OddEvenRoutes.java) reorders three ways, by two chains walked at once, by collecting the nodes by parity and relinking, and by moving the values, and counts the passes, the link writes, the value writes and what it remembers.
- [OddEvenOracle](src/main/java/atlas/oddeven/OddEvenOracle.java) reads the odd then even order from the chain without touching a link, which is the reference the three routes are checked against.
- [Q1670](src/main/java/atlas/oddeven/Q1670.java) solves problem 1670 with two deques, and [TNode](src/main/java/atlas/oddeven/TNode.java) and [Forest1110](src/main/java/atlas/oddeven/Forest1110.java) solve problem 1110 by cutting the named nodes out of the tree.

[SinglyListTest](src/test/java/atlas/sllist/SinglyListTest.java) checks the counters of every call on the lesson lists, the empty list, the refused insert and the agreement with the array oracle on 200 random lists. [SinglyPracticeTest](src/test/java/atlas/sllist/SinglyPracticeTest.java) checks the official examples of the three problems, the delete problem against every position on 100 random lists, the merge problem against an array walk on 100 random lists, and the remove problem against a scan to the right on 100 random lists. [DoublyListTest](src/test/java/atlas/dlist/DoublyListTest.java) checks the counters of every call on the second lesson's lists, the single node list and the empty list, the refused null node and the agreement with the array oracle on six families of two hundred random lists. [DoublyPracticeTest](src/test/java/atlas/dlist/DoublyPracticeTest.java) checks the official examples of 146, 1472 and 460, a lookup that refreshes the order, an update that does not grow the cache, a visit that clears the forward history, the tie break of the frequency cache and a cache of capacity zero. [CircularListTest](src/test/java/atlas/clist/CircularListTest.java) checks the counters of every call on the third lesson's circles, the single node circle and the empty circle, the refused empty removal and the agreement with the array oracle on six families of two hundred random circles. [CircularPracticeTest](src/test/java/atlas/clist/CircularPracticeTest.java) checks the official examples of 61, 457 and 725, a rotation whose shift is a multiple of the size, a walk that changes direction, a cycle of length one and a split into more parts than nodes. [InsertListTest](src/test/java/atlas/ilist/InsertListTest.java) checks the counters of every call on the fourth lesson's lists, the empty list, both refusals and the agreement with the array oracle on five families of two hundred random calls. [InsertPracticeTest](src/test/java/atlas/ilist/InsertPracticeTest.java) checks the official examples of 1669, 430 and 1206, a splice at the first position, a child of a child, duplicates in the skiplist and five hundred searches after five hundred inserts. [DeleteListTest](src/test/java/atlas/dellist/DeleteListTest.java) checks the counters of every call on the fifth lesson's lists, the empty list, both refusals and the agreement with the array oracle on five families of two hundred random calls. [DeletePracticeTest](src/test/java/atlas/dellist/DeletePracticeTest.java) checks the official examples of 3217, 1171 and 19, a removal of the head, a removal of the only node and a zero sum run that begins at the head. [SearchListTest](src/test/java/atlas/sellist/SearchListTest.java) checks the counters of every call on the sixth lesson's chains, the empty list, the refused start, the sentinel's restored chain and the agreement with the array oracle on five families of two hundred random calls. [SearchPracticeTest](src/test/java/atlas/sellist/SearchPracticeTest.java) checks the official examples of 817, 1721 and 2058, a swap of the two ends, a swap of the middle with itself and a monotone chain with no critical point. [ReverseListTest](src/test/java/atlas/revlist/ReverseListTest.java) checks the counters of every call on the seventh lesson's chains, the empty and single node chains, the refused ranges, the reversal of a reversal and the agreement with the array oracle on three hundred random chains. [ReversePracticeTest](src/test/java/atlas/revlist/ReversePracticeTest.java) checks the official examples of 2074, 2130 and 2816, a chain restored by the twin sum, a run of six nines that grows the chain and random agreement with the array on four hundred chains. [RecursiveReverseTest](src/test/java/atlas/reclist/RecursiveReverseTest.java) checks the calls, the writes and the deepest stack of every form on the eighth lesson's chains, the empty and single node chains, the first k form at zero, one, two, the whole chain and past the end, the refusal of a negative count, the reversal of a reversal and the agreement with the array oracle on three hundred random chains. [RecursivePracticeTest](src/test/java/atlas/reclist/RecursivePracticeTest.java) checks the official examples of 2, 143 and 114, a carry that grows the answer, an odd and an even reorder, an empty and a single node tree and random agreement with the array references on four hundred chains and trees. [MiddleFinderTest](src/test/java/atlas/midlist/MiddleFinderTest.java) checks the counters of every call on the ninth lesson's chain, the middle of every length from zero to six, both middles, the parity, the split, the widest gap, the refusal of nothing and the agreement with the array oracle on four hundred random chains. [MiddlePracticeTest](src/test/java/atlas/midlist/MiddlePracticeTest.java) checks the official examples of 109, 328 and 86, a balanced tree at every length up to thirty three, a search tree in order, and random agreement with the array references on three hundred chains each. [FloydDetectorTest](src/test/java/atlas/cyc/FloydDetectorTest.java) checks the counters of every call on the tenth lesson's chain, every loop position on every length from one to twelve, the empty and the single node chain, the loop's first node and its length, and the agreement with the value-and-position reference on three hundred random chains. [CyclePracticeTest](src/test/java/atlas/cyc/CyclePracticeTest.java) checks the official examples of 202, 565 and 645, the square sum, a chain of indices read as loops, the signs of a broken set, and random agreement with a set, an explicit walk and a count array. [CycleFinderTest](src/test/java/atlas/cycstart/CycleFinderTest.java) checks the counters of both phases on the eleventh lesson's chain, every loop position on every length from one to ten, the empty and the single node chain, the tail's length as the second phase's step count, and the agreement with the value-and-position reference. [EntryPracticeTest](src/test/java/atlas/cycstart/EntryPracticeTest.java) checks the official examples of 1806 and 2127, that the shuffle returns exactly at the reported step and not before, that a two cycle takes its chains and a longer cycle does not, and that the favorite array is unchanged. [LoopRemoverTest](src/test/java/atlas/cycremove/LoopRemoverTest.java) checks the write count and the chain after removal at every loop position on the twelfth lesson's chain, that both routes cut the same reference and leave the same chain, that the length route walks further, the single node loop, the empty chain and the repeated value chain. [RemovePracticeTest](src/test/java/atlas/cycremove/RemovePracticeTest.java) checks the official examples of 138 and 2807, that no copy shares a node with the original, the random reference of a single node, the divisor arithmetic and the unchanged ends of an inserted chain. [MergeTwoTest](src/test/java/atlas/mergetwo/MergeTwoTest.java) checks the write and comparison counts on the thirteenth lesson's chains, the stable order of equal values, the empty cases, that the answer reuses the input nodes, that all three routes agree with each other and with the reference on two hundred random pairs. [MergePracticeTest](src/test/java/atlas/mergetwo/MergePracticeTest.java) checks both official examples of 1019 and 2326, the descending and single node cases, a single row, a single column and a square, and two hundred random shapes against a walk over shrinking boundaries written differently. [MergeKTest](src/test/java/atlas/mergek/MergeKTest.java) checks the poll, push and write counts of the heap route, the comparison and write counts of the divide and sequential routes, the single chain, the empty chains inside a set, the empty set, the order of equal values, that the heap route relinks its inputs, and that all three routes agree with the sorted value reference on two hundred random sets. [MergeKPracticeTest](src/test/java/atlas/mergek/MergeKPracticeTest.java) checks both official examples of 632 and 1439, a single list, negative values, the smallest sum, and random agreement with a scan of every candidate range and with every combination of row values. [RemoveNTest](src/test/java/atlas/removen/RemoveNTest.java) checks the moves, writes and passes of the two chain routes and the value route, the head, the tail, a single node, a chain of duplicates, a two node chain, and that all three routes agree with the array reference on two hundred random chains. [RemoveNPracticeTest](src/test/java/atlas/removen/RemoveNPracticeTest.java) checks both official examples of 1052 and 2134, the degenerate days and arrays, and random agreement with a reference that tries every window. [IntersectTest](src/test/java/atlas/intersect/IntersectTest.java) checks the moves, comparisons and switches of both routes, the equal-length case, the no-join case, an empty chain, a chain against itself, a shared tail of one node, and that both routes agree with the identity set on two hundred random pairs. [IntersectPracticeTest](src/test/java/atlas/intersect/IntersectPracticeTest.java) checks both official examples of each problem, a carry past the end, backspaces that run past the start, and two hundred random pairs against big integer addition and against a rebuilt string. [PalindromeTest](src/test/java/atlas/palindrome/PalindromeTest.java) checks the moves, writes and comparisons of all three routes, the even chain, the broken chain, the single node, the restore and that all three agree with the array reference on two hundred random chains. [PalindromePracticeTest](src/test/java/atlas/palindrome/PalindromePracticeTest.java) checks both official examples of each problem, a string with no vowels, a string of one repeated letter, and two hundred random strings against a reversed vowel list and against every cut mask. [ReorderTest](src/test/java/atlas/reorder/ReorderTest.java) checks the moves and writes of all three routes, both parities, the single node, the empty chain, the two node case, agreement with the value reference on two hundred random chains, and that the node count never changes. [ReorderPracticeTest](src/test/java/atlas/reorder/ReorderPracticeTest.java) checks every official example, the shortest cases, and two hundred random arrays and sentences against a reference for each. [KGroupTest](src/test/java/atlas/kgroup/KGroupTest.java) checks the moves, writes and groups of all three routes, the short tail, k of one, the single node, agreement with the value reference on two hundred random chains, and that the node count never changes. [KGroupPracticeTest](src/test/java/atlas/kgroup/KGroupPracticeTest.java) checks every official example of each problem, a string with no letters, the identity and reversed orders, and two hundred random strings and permutations against a reference for each. [RotateTest](src/test/java/atlas/rotatelist/RotateTest.java) checks the moves, writes and passes of all three routes, the shift of one, the shift equal to the length, a shift larger than the length, a shift of zero, the single node, the refused negative shift, agreement with the value reference on two hundred random chains, and that the node count never changes. [RotatePracticeTest](src/test/java/atlas/rotatelist/RotatePracticeTest.java) checks every official example of each problem, a shift that is a multiple of the row length, a single round in each direction, and two hundred random shapes and marathons against a reference for each. [AddTwoTest](src/test/java/atlas/addtwo/AddTwoTest.java) checks the moves, writes and passes of all three routes, the carry that makes a new node, the unequal lengths, the zero sum, that no route changes its inputs, and agreement with the array oracle on two hundred random sums. [AddTwoPracticeTest](src/test/java/atlas/addtwo/AddTwoPracticeTest.java) checks every official example of each problem, the all nines case, a ten thousand bit sum, and two hundred random arrays and pairs against a reference for each. [SortTest](src/test/java/atlas/sortlist/SortTest.java) checks the moves, writes, splits and merges of all three routes, the already sorted and reversed chains, the single node and the empty chain, duplicates, that the node count never changes, and agreement with the library sort on two hundred random chains. [SortPracticeTest](src/test/java/atlas/sortlist/SortPracticeTest.java) checks every official example of each problem, the one value and duplicate cases, and two hundred random arrays and pairs against a reference for each. [FlattenTest](src/test/java/atlas/flatten/FlattenTest.java) checks the three routes against the order read without touching a link, the write counts on the lesson chain, the prev links and the child links after every route, that the node count never changes, the empty and single node cases, that the level by level order differs, and two hundred random multilevel chains on all three routes. [FlattenPracticeTest](src/test/java/atlas/flatten/FlattenPracticeTest.java) checks every official example of each problem and two hundred random trees against a reference for each. [CloneTest](src/test/java/atlas/clone/CloneTest.java) checks the three routes against the shape read without touching a link, the passes, writes and remembered pairs on the lesson chain, that no copy node is an original node, that every random link stays inside the copy, that the original is unchanged after the interleaving route, the empty and single node cases, and two hundred random chains on all three routes. [ClonePracticeTest](src/test/java/atlas/clone/ClonePracticeTest.java) checks every official example of each problem and two hundred random cases against a filter and against a brute force walk. [PartitionTest](src/test/java/atlas/partition/PartitionTest.java) checks the three routes against the stable partition read without touching a link, the passes, link writes, value writes and remembered counts on the lesson chain, that the two dummy route reuses its nodes, that a node equal to the value goes to the second part, that the value route leaves the links where they were, the empty and one part cases, and two hundred random chains on all three routes. [PartitionPracticeTest](src/test/java/atlas/partition/PartitionPracticeTest.java) checks every official example of each problem, two hundred random trees against a breadth first read of the levels, and the fairness of the random draw within a tolerance. [OddEvenTest](src/test/java/atlas/oddeven/OddEvenTest.java) checks the three routes against the order read without touching a link, the passes, link writes, value writes and remembered counts on the lesson chain, that the two chain route reuses its nodes, the odd and even counts, the short chains and two hundred random chains on all three routes. [OddEvenPracticeTest](src/test/java/atlas/oddeven/OddEvenPracticeTest.java) checks the official example of the queue problem against a list reference over forty random operation sequences, and the two official examples of the forest problem plus sixty random trees against the roots a collected reference finds.

Run the tests with `mvn -q -f 14-linked-list/pom.xml test` or, without Maven, `javac` the sources and run the JUnit console per module, and run the first lesson's demo with `java -cp 14-linked-list/target/classes atlas.sllist.SinglyDemo` the second lesson's with `java -cp 14-linked-list/target/classes atlas.dlist.DoublyDemo` the third lesson's with `java -cp 14-linked-list/target/classes atlas.clist.CircularDemo` the fourth lesson's with `java -cp 14-linked-list/target/classes atlas.ilist.InsertDemo` the fifth lesson's with `java -cp 14-linked-list/target/classes atlas.dellist.DeleteDemo` the sixth lesson's with `java -cp 14-linked-list/target/classes atlas.sellist.SearchDemo` the seventh lesson's with `java -cp 14-linked-list/target/classes atlas.revlist.ReverseDemo` the eighth lesson's with `java -cp 14-linked-list/target/classes atlas.reclist.RecursiveDemo` the ninth lesson's with `java -cp 14-linked-list/target/classes atlas.midlist.MiddleDemo` the tenth lesson's with `java -cp 14-linked-list/target/classes atlas.cyc.CycleDemo` the eleventh lesson's with `java -cp 14-linked-list/target/classes atlas.cycstart.EntryDemo` the twelfth lesson's with `java -cp 14-linked-list/target/classes atlas.mergetwo.MergeDemo` the thirteenth lesson's with `java -cp 14-linked-list/target/classes atlas.mergek.MergeKDemo`, the fourteenth lesson's with `java -cp 14-linked-list/target/classes atlas.mergek.MergeKDemo`, the fifteenth lesson's with `java -cp 14-linked-list/target/classes atlas.removen.RemoveNDemo`, or the sixteenth lesson's with `java -cp 14-linked-list/target/classes atlas.intersect.FindIntersectionDemo`, or the seventeenth lesson's with `java -cp 14-linked-list/target/classes atlas.palindrome.CheckPalindromeDemo`, or the eighteenth lesson's with `java -cp 14-linked-list/target/classes atlas.reorder.ReorderDemo`, or the nineteenth lesson's with `java -cp 14-linked-list/target/classes atlas.kgroup.KGroupDemo`, or the twentieth lesson's with `java -cp 14-linked-list/target/classes atlas.rotatelist.RotateDemo`, or the twenty first lesson's with `java -cp 14-linked-list/target/classes atlas.addtwo.AddDemo`, or the twenty second lesson's with `java -cp 14-linked-list/target/classes atlas.sortlist.SortDemo`, or the twenty third lesson's with `java -cp 14-linked-list/target/classes atlas.flatten.FlattenDemo`, or the twenty fourth lesson's with `java -cp 14-linked-list/target/classes atlas.clone.CloneDemo`, or the twenty fifth lesson's with `java -cp 14-linked-list/target/classes atlas.partition.PartitionDemo`, or the twenty sixth lesson's with `java -cp 14-linked-list/target/classes atlas.oddeven.OddEvenDemo`. Use Java 17.
The twenty seventh lesson's demo runs the same way, with `java -cp 14-linked-list/target/classes atlas.lrucache.LruDemo`.

## Available diagrams

- [Singly Linked List](diagrams/01-singly-linked-list.mmd) is the main diagram of the first lesson, and [the invariant](diagrams/list-walk-invariant.mmd), [the contract](diagrams/list-walk-contract.mmd), [the five readings](diagrams/list-walk-forms.mmd), [the ledger](diagrams/list-walk-ledger.mmd) and [the practice route](diagrams/list-walk-practice.mmd) cover the rest of it.
- [237](diagrams/list-walk-solution-237.mmd), [2181](diagrams/list-walk-solution-2181.mmd) and [2487](diagrams/list-walk-solution-2487.mmd) are the first lesson's three solution diagrams.
- [Doubly Linked List](diagrams/02-doubly-linked-list.mmd) is the main diagram of the second lesson, and [the invariant](diagrams/list-links-invariant.mmd), [the contract](diagrams/list-links-contract.mmd), [the five readings](diagrams/list-links-forms.mmd), [the ledger](diagrams/list-links-ledger.mmd) and [the practice route](diagrams/list-links-practice.mmd) cover the rest of it.
- [146](diagrams/list-links-solution-146.mmd), [1472](diagrams/list-links-solution-1472.mmd) and [460](diagrams/list-links-solution-460.mmd) are the second lesson's three solution diagrams.
- [Circular Linked List](diagrams/03-circular-linked-list.mmd) is the main diagram of the third lesson, and [the invariant](diagrams/circle-walk-invariant.mmd), [the contract](diagrams/circle-walk-contract.mmd), [the five readings](diagrams/circle-walk-forms.mmd), [the ledger](diagrams/circle-walk-ledger.mmd) and [the practice route](diagrams/circle-walk-practice.mmd) cover the rest of it.
- [61](diagrams/circle-walk-solution-61.mmd), [457](diagrams/circle-walk-solution-457.mmd) and [725](diagrams/circle-walk-solution-725.mmd) are the third lesson's three solution diagrams.
- [Insertion](diagrams/04-insertion.mmd) is the main diagram of the fourth lesson, and [the invariant](diagrams/insert-invariant.mmd), [the contract](diagrams/insert-contract.mmd), [the five readings](diagrams/insert-forms.mmd), [the ledger](diagrams/insert-ledger.mmd) and [the practice route](diagrams/insert-practice.mmd) cover the rest of it.
- [1669](diagrams/insert-solution-1669.mmd), [430](diagrams/insert-solution-430.mmd) and [1206](diagrams/insert-solution-1206.mmd) are the fourth lesson's three solution diagrams.
- [Deletion](diagrams/05-deletion.mmd) is the main diagram of the fifth lesson, and [the invariant](diagrams/del-invariant.mmd), [the contract](diagrams/del-contract.mmd), [the five readings](diagrams/del-forms.mmd), [the ledger](diagrams/del-ledger.mmd) and [the practice route](diagrams/del-practice.mmd) cover the rest of it.
- [3217](diagrams/del-solution-3217.mmd), [1171](diagrams/del-solution-1171.mmd) and [19](diagrams/del-solution-19.mmd) are the fifth lesson's three solution diagrams.
- [Search Element](diagrams/06-search-element.mmd) is the main diagram of the sixth lesson, and [the invariant](diagrams/sel-invariant.mmd), [the contract](diagrams/sel-contract.mmd), [the six readings](diagrams/sel-forms.mmd), [the ledger](diagrams/sel-ledger.mmd) and [the practice route](diagrams/sel-practice.mmd) cover the rest of it.
- [817](diagrams/sel-solution-817.mmd), [1721](diagrams/sel-solution-1721.mmd) and [2058](diagrams/sel-solution-2058.mmd) are the sixth lesson's three solution diagrams.
- [Reverse Linked List](diagrams/07-reverse-linked-list.mmd) is the main diagram of the seventh lesson, and [the invariant](diagrams/rev-invariant.mmd), [the contract](diagrams/rev-contract.mmd), [the four forms](diagrams/rev-forms.mmd), [the ledger](diagrams/rev-ledger.mmd) and [the practice route](diagrams/rev-practice.mmd) cover the rest of it.
- [2074](diagrams/rev-solution-2074.mmd), [2130](diagrams/rev-solution-2130.mmd) and [2816](diagrams/rev-solution-2816.mmd) are the seventh lesson's three solution diagrams.
- [Reverse Recursively](diagrams/08-reverse-recursively.mmd) is the main diagram of the eighth lesson, and [the invariant](diagrams/rec-invariant.mmd), [the contract](diagrams/rec-contract.mmd), [the forms](diagrams/rec-forms.mmd), [the ledger](diagrams/rec-ledger.mmd) and [the practice route](diagrams/rec-practice.mmd) cover the rest of it.
- [2](diagrams/rec-solution-2.mmd), [143](diagrams/rec-solution-143.mmd) and [114](diagrams/rec-solution-114.mmd) are the eighth lesson's three solution diagrams.
- [Find Middle](diagrams/09-find-middle.mmd) is the main diagram of the ninth lesson, and [the invariant](diagrams/mid-invariant.mmd), [the contract](diagrams/mid-contract.mmd), [the forms](diagrams/mid-forms.mmd), [the ledger](diagrams/mid-ledger.mmd) and [the practice route](diagrams/mid-practice.mmd) cover the rest of it.
- [109](diagrams/mid-solution-109.mmd), [328](diagrams/mid-solution-328.mmd) and [86](diagrams/mid-solution-86.mmd) are the ninth lesson's three solution diagrams.
- [Detect Cycle](diagrams/10-detect-cycle.mmd) is the main diagram of the tenth lesson, and [the invariant](diagrams/cyc-invariant.mmd), [the contract](diagrams/cyc-contract.mmd), [the forms](diagrams/cyc-forms.mmd), [the ledger](diagrams/cyc-ledger.mmd) and [the practice route](diagrams/cyc-practice.mmd) cover the rest of it.
- [202](diagrams/cyc-solution-202.mmd), [565](diagrams/cyc-solution-565.mmd) and [645](diagrams/cyc-solution-645.mmd) are the tenth lesson's three solution diagrams.
- [Find Cycle Starting Point](diagrams/11-find-cycle-starting-point.mmd) is the main diagram of the eleventh lesson, and [the invariant](diagrams/ent-invariant.mmd), [the contract](diagrams/ent-contract.mmd), [the forms](diagrams/ent-forms.mmd), [the ledger](diagrams/ent-ledger.mmd) and [the practice route](diagrams/ent-practice.mmd) cover the rest of it.
- [1806](diagrams/ent-solution-1806.mmd) and [2127](diagrams/ent-solution-2127.mmd) are the eleventh lesson's two solution diagrams.
- [Remove Cycle](diagrams/12-remove-cycle.mmd) is the main diagram of the twelfth lesson, and [the invariant](diagrams/rm-invariant.mmd), [the contract](diagrams/rm-contract.mmd), [the forms](diagrams/rm-forms.mmd), [the ledger](diagrams/rm-ledger.mmd) and [the practice route](diagrams/rm-practice.mmd) cover the rest of it.
- [138](diagrams/rm-solution-138.mmd) and [2807](diagrams/rm-solution-2807.mmd) are the twelfth lesson's two solution diagrams.
- [Merge Two Sorted Lists](diagrams/13-merge-two-sorted-lists.mmd) is the main diagram of the thirteenth lesson, and [the invariant](diagrams/mg-invariant.mmd), [the contract](diagrams/mg-contract.mmd), [the forms](diagrams/mg-forms.mmd), [the ledger](diagrams/mg-ledger.mmd) and [the practice route](diagrams/mg-practice.mmd) cover the rest of it.
- [1019](diagrams/mg-solution-1019.mmd) and [2326](diagrams/mg-solution-2326.mmd) are the thirteenth lesson's two solution diagrams.
- [Merge K Sorted Lists](diagrams/14-merge-k-sorted-lists.mmd) is the main diagram of the fourteenth lesson, and [the heap](diagrams/mk-heap.mmd), [the halving](diagrams/mk-divide.mmd), [the contract](diagrams/mk-contract.mmd), [the forms](diagrams/mk-compare.mmd), [the ledger](diagrams/mk-ledger.mmd) and [the practice route](diagrams/mk-practice.mmd) cover the rest of it.
- [632](diagrams/mk-solution-632.mmd) and [1439](diagrams/mk-solution-1439.mmd) are the fourteenth lesson's two solution diagrams.
- [Remove Nth Node From End](diagrams/15-remove-nth-node-from-end.mmd) is the main diagram of the fifteenth lesson, and [the two passes](diagrams/rn-twopass.mmd), [the contract](diagrams/rn-contract.mmd), [the forms](diagrams/rn-compare.mmd), [the ledger](diagrams/rn-ledger.mmd) and [the practice route](diagrams/rn-practice.mmd) cover the rest of it.
- [1052](diagrams/rn-solution-1052.mmd) and [2134](diagrams/rn-solution-2134.mmd) are the fifteenth lesson's two solution diagrams.
- [Find Intersection](diagrams/16-find-intersection.mmd) is the main diagram of the sixteenth lesson, and [the switch](diagrams/fi-switch.mmd), [the alignment](diagrams/fi-align.mmd), [the forms](diagrams/fi-compare.mmd), [the ledger](diagrams/fi-ledger.mmd) and [the practice route](diagrams/fi-practice.mmd) cover the rest of it.
- [415](diagrams/fi-solution-415.mmd) and [844](diagrams/fi-solution-844.mmd) are the sixteenth lesson's two solution diagrams.
- [Check Palindrome](diagrams/17-check-palindrome.mmd) is the main diagram of the seventeenth lesson, and [the half](diagrams/cp-half.mmd), [the storage](diagrams/cp-space.mmd), [the forms](diagrams/cp-compare.mmd), [the ledger](diagrams/cp-ledger.mmd) and [the practice](diagrams/cp-practice.mmd) cover the rest of it.
- [345](diagrams/cp-solution-345.mmd) and [131](diagrams/cp-solution-131.mmd) are the seventeenth lesson's two solution diagrams.
- [Reorder Linked List](diagrams/18-reorder-linked-list.mmd) is the main diagram of the eighteenth lesson, and [the half](diagrams/ro-half.mmd), [the merge](diagrams/ro-merge.mmd), [the forms](diagrams/ro-compare.mmd), [the ledger](diagrams/ro-ledger.mmd) and [the practice](diagrams/ro-practice.mmd) cover the rest of it.
- [1470](diagrams/ro-solution-1470.mmd) and [557](diagrams/ro-solution-557.mmd) are the eighteenth lesson's two solution diagrams.
- [Reverse Nodes in K Groups](diagrams/19-reverse-nodes-in-k-groups.mmd) is the main diagram of the nineteenth lesson, and [the group](diagrams/kg-group.mmd), [the rewiring](diagrams/kg-rewire.mmd), [the forms](diagrams/kg-forms.mmd), [the ledger](diagrams/kg-ledger.mmd) and [the practice](diagrams/kg-practice.mmd) cover the rest of it.
- [917](diagrams/kg-solution-917.mmd) and [1528](diagrams/kg-solution-1528.mmd) are the nineteenth lesson's two solution diagrams.
- [Rotate Linked List](diagrams/20-rotate-linked-list.mmd) is the main diagram of the twentieth lesson, and [the length](diagrams/rt-length.mmd), [the circle](diagrams/rt-circle.mmd), [the forms](diagrams/rt-forms.mmd), [the ledger](diagrams/rt-ledger.mmd) and [the practice](diagrams/rt-practice.mmd) cover the rest of it.
- [2946](diagrams/rt-solution-2946.mmd) and [1560](diagrams/rt-solution-1560.mmd) are the twentieth lesson's two solution diagrams.
- [Add Two Numbers](diagrams/21-add-two-numbers.mmd) is the main diagram of the twenty first lesson, and [the carry](diagrams/at-carry.mmd), [the unequal chains](diagrams/at-align.mmd), [the forms](diagrams/at-routes.mmd), [the ledger](diagrams/at-ledger.mmd) and [the practice](diagrams/at-practice.mmd) cover the rest of it.
- [66](diagrams/at-solution-66.mmd) and [67](diagrams/at-solution-67.mmd) are the twenty first lesson's two solution diagrams.
- [Sort Linked List](diagrams/22-sort-linked-list.mmd) is the main diagram of the twenty second lesson, and [the split](diagrams/sl-split.mmd), [the merge](diagrams/sl-merge.mmd), [the forms](diagrams/sl-forms.mmd), [the ledger](diagrams/sl-ledger.mmd) and [the practice](diagrams/sl-practice.mmd) cover the rest of it.
- [1356](diagrams/sl-solution-1356.mmd) and [2037](diagrams/sl-solution-2037.mmd) are the twenty second lesson's two solution diagrams.
- [Flatten Linked List](diagrams/23-flatten-linked-list.mmd) is the main diagram of the twenty third lesson, and [the splice](diagrams/fl-route.mmd), [the stack](diagrams/fl-stack.mmd), [the forms](diagrams/fl-forms.mmd), [the ledger](diagrams/fl-ledger.mmd) and [the practice](diagrams/fl-practice.mmd) cover the rest of it.
- [1022](diagrams/fl-solution-1022.mmd) and [112](diagrams/fl-solution-112.mmd) are the twenty third lesson's two solution diagrams.
- [Clone Random Pointer List](diagrams/24-clone-random-pointer-list.mmd) is the main diagram of the twenty fourth lesson, and [the map route](diagrams/cl-route.mmd), [the interleaving route](diagrams/cl-interleave.mmd), [the three routes](diagrams/cl-forms.mmd), [the ledger](diagrams/cl-ledger.mmd) and [the practice](diagrams/cl-practice.mmd) cover the rest of it.
- [203](diagrams/cl-solution-203.mmd) and [1367](diagrams/cl-solution-1367.mmd) are the twenty fourth lesson's two solution diagrams.
- [Partition Linked List](diagrams/25-partition-linked-list.mmd) is the main diagram of the twenty fifth lesson, and [the two dummies](diagrams/pt-route.mmd), [counting first](diagrams/pt-place.mmd), [the three routes](diagrams/pt-forms.mmd), [the ledger](diagrams/pt-ledger.mmd) and [the practice](diagrams/pt-practice.mmd) cover the rest of it.
- [117](diagrams/pt-solution-117.mmd) and [382](diagrams/pt-solution-382.mmd) are the twenty fifth lesson's two solution diagrams.
- [Odd-Even Linked List](diagrams/26-odd-even-linked-list.mmd) is the main diagram of the twenty sixth lesson, and [the two chains](diagrams/oe-route.mmd), [reading first](diagrams/oe-relink.mmd), [the three routes](diagrams/oe-forms.mmd), [the ledger](diagrams/oe-ledger.mmd) and [the practice](diagrams/oe-practice.mmd) cover the rest of it.
- [1670](diagrams/oe-solution-1670.mmd) and [1110](diagrams/oe-solution-1110.mmd) are the twenty sixth lesson's two solution diagrams.
- [LRU Cache](diagrams/27-lru-cache.mmd) is the main diagram of the twenty seventh lesson, and [why the map alone cannot answer](diagrams/lru-map.mmd), [moving and evicting](diagrams/lru-move.mmd), [the three routes](diagrams/lru-forms.mmd), [the ledger](diagrams/lru-ledger.mmd) and [the practice](diagrams/lru-practice.mmd) cover the rest of it.
- [1797](diagrams/lru-solution-1797.mmd) and [2353](diagrams/lru-solution-2353.mmd) are the twenty seventh lesson's two solution diagrams.

## Practice by difficulty

The [first practice route](problem-sets/list-walk-practice.md) has three Medium problems and says why there is no Easy one: Medium [237, Delete Node in a Linked List](solutions/delete-node-in-a-linked-list-237.md) removes a node when only that node is given, Medium [2181, Merge Nodes in Between Zeros](solutions/merge-nodes-in-between-zeros-2181.md) walks the list and builds a shorter one, and Medium [2487, Remove Nodes From Linked List](solutions/remove-nodes-from-linked-list-2487.md) reverses twice to turn a question about the right into a question about the left. The page says where each one fits the row and that no online verdict is claimed.

The [second practice route](problem-sets/list-links-practice.md) has two Medium problems and one Hard, and says why there is no Easy one: Medium [146, LRU Cache](solutions/lru-cache-146.md) keeps a cache in order of use, Medium [1472, Design Browser History](solutions/design-browser-history-1472.md) cuts the forward chain on a visit, and Hard [460, LFU Cache](solutions/lfu-cache-460.md) keeps a bucket per frequency and tracks the smallest frequency in use. The page says where each one fits the row and that no online verdict is claimed.

The [third practice route](problem-sets/circle-walk-practice.md) has three Medium problems and says why there is no Easy one: Medium [61, Rotate List](solutions/rotate-list-61.md) joins the last node to the head and cuts the circle at the new tail, Medium [457, Circular Array Loop](solutions/circular-array-loop-457.md) walks computed jumps in one direction, and Medium [725, Split Linked List in Parts](solutions/split-linked-list-in-parts-725.md) counts the length before it cuts. The page says where each one fits the row and that no online verdict is claimed.

The [fourth practice route](problem-sets/insert-practice.md) has two Medium problems and one Hard, and says why there is no Easy one: Medium [1669, Merge In Between Linked Lists](solutions/merge-in-between-linked-lists-1669.md) joins a whole list into the middle of another, Medium [430, Flatten a Multilevel Doubly Linked List](solutions/flatten-a-multilevel-doubly-linked-list-430.md) splices a child chain between a node and its successor, and Hard [1206, Design Skiplist](solutions/design-skiplist-1206.md) joins a value into every layer of a skiplist. The page says where each one fits the row and that no online verdict is claimed.

The [fifth practice route](problem-sets/del-practice.md) has three Medium problems and says where each fits the row: Medium [3217, Delete Nodes From Linked List Present in Array](solutions/delete-nodes-from-linked-list-present-in-array-3217.md) filters a chain with a presence table and a dummy node, Medium [1171, Remove Zero Sum Consecutive Nodes from Linked List](solutions/remove-zero-sum-consecutive-nodes-from-linked-list-1171.md) finds the stretch to remove with prefix sums and a last occurrence map and fits weakly, and Medium [19, Remove Nth Node From End of List](solutions/remove-nth-node-from-end-of-list-19.md) removes the node a distance from the end with a gap between two pointers in one pass. The page says where each one fits the row and that no online verdict is claimed.

The [sixth practice route](problem-sets/sel-practice.md) has three Medium problems and says why no Easy one is free: Medium [817, Linked List Components](solutions/linked-list-components-817.md) counts runs of wanted values with a membership set, Medium [1721, Swapping Nodes in a Linked List](solutions/swapping-nodes-in-a-linked-list-1721.md) finds the kth node from both ends with a gap between two pointers and fits weakly, and Medium [2058, Find the Minimum and Maximum Number of Nodes Between Critical Points](solutions/find-the-minimum-and-maximum-number-of-nodes-between-critical-points-2058.md) compares each node with both neighbours. The page says where each one fits the row and that no online verdict is claimed.

The [seventh practice route](problem-sets/rev-practice.md) has three Medium problems and says why no Easy one is free: Medium [2074, Reverse Nodes in Even Length Groups](solutions/reverse-nodes-in-even-length-groups-2074.md) reverses groups of growing size and joins each one back, Medium [2130, Maximum Twin Sum of a Linked List](solutions/maximum-twin-sum-of-a-linked-list-2130.md) reverses the second half of a chain to pair its ends and reverses it back, and Medium [2816, Double a Number Represented as a Linked List](solutions/double-a-number-represented-as-a-linked-list-2816.md) reverses a chain to carry through its digits and reverses it again. The page says where each one fits the row and that no online verdict is claimed.

The [eighth practice route](problem-sets/rec-practice.md) has three Medium problems and says why no Easy one is free: Medium [2, Add Two Numbers](solutions/add-two-numbers-2.md) adds the digits of two chains and carries the carry back up the calls, Medium [143, Reorder List](solutions/reorder-list-143.md) pairs the ends of a chain from one shared front cursor, and Medium [114, Flatten Binary Tree to Linked List](solutions/flatten-binary-tree-to-linked-list-114.md) flattens a tree into a chain by answering the last node of what it built. The page says where each one fits the row and that no online verdict is claimed.

The [ninth practice route](problem-sets/mid-practice.md) has three Medium problems and says why no Easy one is free: Medium [109, Convert Sorted List to Binary Search Tree](solutions/convert-sorted-list-to-binary-search-tree-109.md) uses the middle as the shape of a balanced tree, Medium [328, Odd Even Linked List](solutions/odd-even-linked-list-328.md) sends alternate nodes to two chains in one pass, and Medium [86, Partition List](solutions/partition-list-86.md) sends nodes to two chains by value. The page says where each one fits the row and that no online verdict is claimed.

The [tenth practice route](problem-sets/cyc-practice.md) has two Easy problems and one Medium: Easy [202, Happy Number](solutions/happy-number-202.md) walks a number sequence with the row's two rates, Medium [565, Array Nesting](solutions/array-nesting-565.md) reads an array of indices as a family of loops and keeps the longest, and Easy [645, Set Mismatch](solutions/set-mismatch-645.md) marks seats inside its own input. The page says where each one fits the row and that no online verdict is claimed.

The [eleventh practice route](problem-sets/entry-practice.md) has two problems and says why there is no third: Medium [1806, Minimum Number of Operations to Reinitialize a Permutation](solutions/minimum-number-of-operations-to-reinitialize-a-permutation-1806.md) reads a fixed shuffle as a walk that returns to its start, and Hard [2127, Maximum Employees to Be Invited to a Meeting](solutions/maximum-employees-to-be-invited-to-a-meeting-2127.md) reads a favorite array as a functional graph whose cycles decide the table. The page says plainly that both fit the cycle structure rather than the entry call, because the problems that ask for the entry itself are already used.

The [twelfth practice route](problem-sets/rm-practice.md) has two Medium problems and says why: Medium [138, Copy List with Random Pointer](solutions/copy-list-with-random-pointer-138.md) rebuilds every next and random reference on new nodes, and Medium [2807, Insert Greatest Common Divisors in Linked List](solutions/insert-greatest-common-divisors-in-linked-list-2807.md) inserts a node between every pair of neighbours. Neither removes a loop, which the page states, because that problem is not on LeetCode and the four problems about loops are already used.

The [thirteenth practice route](problem-sets/mg-practice.md) has two Medium problems and says why they are not merges: Medium [1019, Next Greater Node In Linked List](solutions/next-greater-node-in-linked-list-1019.md) answers every position from a stack of waiting indices, and Medium [2326, Spiral Matrix IV](solutions/spiral-matrix-iv-2326.md) walks the chain into a shrinking spiral. Every problem whose answer is a merge of two sorted chains is already used in one or both repositories, which the page lists, so the picks exercise the walking half of the row.

The [fourteenth practice route](problem-sets/mk-practice.md) has two Hard problems and says why: Hard [632, Smallest Range Covering Elements from K Lists](solutions/smallest-range-covering-elements-from-k-lists-632.md) turns the frontier of one head per list into the narrowest covering range, and Hard [1439, Find the Kth Smallest Sum of a Matrix With Sorted Rows](solutions/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows-1439.md) merges sums instead of nodes and keeps only k of them. 23 is the row itself and is already used in both repositories, and the other k-way merge problems are used here, so both picks are Hards from outside the linked-list topic.

The [fifteenth practice route](problem-sets/rn-practice.md) has two Medium problems and says why they are windows and not chains: Medium [1052, Grumpy Bookstore Owner](solutions/grumpy-bookstore-owner-1052.md) slides a window of exactly the given length and keeps the best gain over the calm total, and Medium [2134, Minimum Swaps to Group All 1's Together II](solutions/minimum-swaps-to-group-all-1s-together-ii-2134.md) slides a window as long as the count of ones around a circle. 19 is the row itself and is already used here, and every other problem that removes a node by position on a chain is used in one or both repositories, so both picks hold the same fixed distance on an array instead.

The [sixteenth practice route](problem-sets/fi-practice.md) has two Easy problems and says why they are strings and not chains: Easy [415, Add Strings](solutions/add-strings-415.md) reads two numbers of different lengths from their last digits with one pointer each, and Easy [844, Backspace String Compare](solutions/backspace-string-compare-844.md) reads both strings from the end and skips the backspaces, so the two effective lengths are compared without building either. 160 is the row itself and is already used in the handbook, and the free-and-unused list for the linked-list topic holds nothing left of this shape, so both picks align two sequences of different lengths instead.

The [seventeenth practice route](problem-sets/cp-practice.md) has one Easy and one Medium problem and says plainly that neither walks a chain: Easy [345, Reverse Vowels of a String](solutions/reverse-vowels-of-a-string-345.md) closes two pointers in from both ends and swaps only the vowels, which is the row's mirror walk with a filter, and Medium [131, Palindrome Partitioning](solutions/palindrome-partitioning-131.md) keeps a cut only where the piece is a palindrome, which is the row's comparison used as a filter. 234 is the row itself and is already used in the handbook, and the free-and-unused list for the linked-list topic holds nothing left of this shape, so both picks keep the mirror and change the structure.

The [eighteenth practice route](problem-sets/ro-practice.md) has two Easy problems and says plainly that neither cuts a chain: Easy [1470, Shuffle the Array](solutions/shuffle-the-array-1470.md) interleaves two halves of one array, which is the row's merge step, and Easy [557, Reverse Words in a String III](solutions/reverse-words-in-a-string-iii-557.md) reverses each word where it stands, which is the row's reversal applied to one segment at a time. 143 is the row itself and this chapter already holds it by the recursion lesson's unwind, so no practice slot is spent on it, and the free-and-unused list for the linked-list topic holds nothing left of this shape.

The [nineteenth practice route](problem-sets/kg-practice.md) has two Easy problems and says plainly that neither groups a chain: Easy [917, Reverse Only Letters](solutions/reverse-only-letters-917.md) reverses only the letters of a string, which is the row's rule that only some members of a sequence move, and Easy [1528, Shuffle String](solutions/shuffle-string-1528.md) writes every character at the position its index names, which is the row's rewiring done from a map. 25 is the row itself and the handbook already holds it, so no practice slot is spent on it, and the free-and-unused list for this topic holds nothing left that cuts a chain into groups of k.

The [twentieth practice route](problem-sets/rt-practice.md) has two Easy problems and says plainly that neither rotates a chain: Easy [2946, Matrix Similarity After Cyclic Shifts](solutions/matrix-similarity-after-cyclic-shifts-2946.md) reduces a shift by a row's length and compares cells by position, and Easy [1560, Most Visited Sector in a Circular Track](solutions/most-visited-sector-in-a-circular-track-1560.md) walks a ring of numbered sectors and counts visits. 61 is the row itself and this chapter already holds it, so no practice slot is spent on it, and the free-and-unused list for this topic holds nothing left that rotates a chain in place.
The [twenty first practice route](problem-sets/at-practice.md) has one Easy and one Medium problem and says plainly that neither walks a chain: Easy [66, Plus One](solutions/plus-one-66.md) carries one left through an array of digits and grows the answer when every digit is a nine, and Medium [67, Add Binary](solutions/add-binary-67.md) adds two bit strings from their right ends and reverses the digits it appends. 2 is the row itself and this chapter already holds it, so no practice slot is spent on it, and the free-and-unused list for this topic holds nothing left that adds digits along a chain.
The [twenty second practice route](problem-sets/sl-practice.md) has two Easy problems and says plainly that neither sorts a chain: Easy [1356, Sort Integers by The Number of 1 Bits](solutions/sort-integers-by-the-number-of-1-bits-1356.md) sorts by a computed key with a value tie break, which is the merge's tie rule written as a problem, and Easy [2037, Minimum Number of Moves to Seat Everyone](solutions/minimum-number-of-moves-to-seat-everyone-2037.md) sorts two sequences and pairs them by position, which is the merge's comparison walk without the relinking. 148 is the row itself and is already held at the top level and in the two pointers chapter, so no practice slot is spent on it.
The [twenty third practice route](problem-sets/fl-practice.md) has two Easy problems and says plainly that neither flattens a chain: Easy [1022, Sum of Root To Leaf Binary Numbers](solutions/sum-of-root-to-leaf-binary-numbers-1022.md) carries a number down the descent and reads it at the leaf, which is the carry the splice needs, and Easy [112, Path Sum](solutions/path-sum-112.md) carries what is left of a target and tests it at the leaf. The multilevel flatten is the row itself and is already held in the chapter's solution set, so no practice slot is spent on it.
The [twenty fourth practice route](problem-sets/cl-practice.md) has one Easy and one Medium problem and says plainly that neither clones a random chain: Easy [203, Remove Linked List Elements](solutions/remove-linked-list-elements-203.md) removes every node holding a value with a dummy node in front, which is the node before the one being read, and Medium [1367, Linked List in Binary Tree](solutions/linked-list-in-binary-tree-1367.md) asks whether a chain appears down a tree, which is a walk that keeps how much of the chain is unmatched. The random pointer copy is the row itself and is already held in the chapter's solution set, so no practice slot is spent on it.
The [twenty fifth practice route](problem-sets/pt-practice.md) has two Medium problems and says plainly that neither partitions a chain: [117, Populating Next Right Pointers in Each Node II](solutions/populating-next-right-pointers-in-each-node-ii-117.md) fills each level's next pointers from the level above with a dummy node holding the next level's head, which is the same dummy idea the row uses twice, and [382, Linked List Random Node](solutions/linked-list-random-node-382.md) draws a value from a chain with every node equally likely by walking it once and counting. The partition is the row itself and is already held in the chapter's solution set, so no practice slot is spent on it.
The [twenty sixth practice route](problem-sets/oe-practice.md) has two Medium problems and says plainly that neither reorders a chain: [1670, Design Front Middle Back Queue](solutions/design-front-middle-back-queue-1670.md) keeps two deques whose sizes stay within one of each other so the middle is always at an end, and [1110, Delete Nodes And Return Forest](solutions/delete-nodes-and-return-forest-1110.md) clears a parent's link to a deleted node and promotes that node's children to roots. The odd even reorder is the row itself and is already held in the chapter's solution set, so no practice slot is spent on it.
The [twenty seventh practice route](problem-sets/lru-practice.md) has two Medium problems and says plainly that neither is a cache: [1797, Design Authentication Manager](solutions/design-authentication-manager-1797.md) keeps a map from token to expiry and a heap ordered by expiry, and [2353, Design a Food Rating System](solutions/design-a-food-rating-system-2353.md) keeps a map from dish to cuisine and rating and one sorted set per cuisine. The least recently used cache is the row itself and is already held in the chapter's solution set, so no practice slot is spent on it.

## Recommended learning order

1. Read [Singly Linked List](notes/01-singly-linked-list.md) and draw the five node list three, one, four, one, five with its last next reference pointing at nothing.
2. Size it and sum it by hand, and check that each costs five steps and no write.
3. Prepend nine, then append six, and note that one of them walks and the other does not.
4. Insert eight after the head on paper, and write the two lines in the order that keeps the rest of the chain reachable.
5. Remove one and check that four steps and two writes are the whole cost.
6. Reverse the list by hand with two references, then check the five steps, five saves and five writes.
7. Read [why a walk needs a saved reference](explanations/list-walk-invariant.md) and [what the lesson code promises](explanations/list-walk-contract.md).
8. Then read [Node Traversal and Pointer Manipulation](../patterns/node-traversal-and-pointer-manipulation.md) and solve 237, 2181 and 2487.
9. Read [Doubly Linked List](notes/02-doubly-linked-list.md) and draw three, one, four with both ends closed.
10. Insert eight after the head on paper and write the four fields in the order that keeps both neighbours true.
11. Remove the tail, then move a node to the front, and check that neither costs a step.
12. Read [why both directions have to agree](explanations/list-links-invariant.md) and [what the lesson code promises](explanations/list-links-contract.md), then solve 146, 1472 and 460.
13. Read [Circular Linked List](notes/03-circular-linked-list.md) and close the list three, one, four into a circle by pointing the last next reference at the head.
14. Walk it twice with a counter and check that the walk has to stop itself, then insert six after the last node and remove the node after the head.
15. Rotate the circle by two by hand and note that only the head reference is written.
16. Read [why a circle needs a size](explanations/circle-walk-invariant.md) and [what the lesson code promises](explanations/circle-walk-contract.md), then solve 61, 457 and 725.
17. Read [Insertion](notes/04-insertion.md) and build the list three, one, four with three tail joins, noting that the first join writes no node field.
18. Join five at the head and six at the tail, then join eight at the tail by walking, and compare the counters.
19. Join seven at position two and write down which reference is written first, then join two after the four.
20. Read [why the order of the writes matters](explanations/insert-invariant.md) and [what the lesson code promises](explanations/insert-contract.md), then solve 1669, 430 and 1206.
21. Read [Deletion](notes/05-deletion.md) and remove the first node of the list three, one, four, one, five, noting that the write is the list's own head and that no node is visited.
22. Remove the value four and then every one, and compare the steps, the writes and the saved references.
23. Remove position zero and position three on a fresh copy, and write down why the count stops on the node before the place.
24. Read [why the node before the place is the whole safety](explanations/del-invariant.md) and [what the lesson code promises](explanations/del-contract.md), then solve 3217, 1171 and 19.
25. Read [Search Element](notes/06-search-element.md) and find the value four on the chain three, one, four, one, five, noting that the two nodes after it are never read.
26. Search for a value that is not there, then count a value that appears twice, and compare the visits.
27. Search the sorted chain one, two, four, seven, nine for five and write down why the walk may stop before the end.
28. Read [why a walk is the whole answer](explanations/sel-invariant.md) and [what the lesson code promises](explanations/sel-contract.md), then solve 817, 1721 and 2058.
29. Read [Reverse Linked List](notes/07-reverse-linked-list.md) and reverse the chain three, one, four, one, five, writing down what is saved before every write.
30. Reverse positions two to five on a fresh chain and write down what the two joins cost.
31. Reverse in groups of two, then groups of one, and compare the visits and the writes.
32. Read [why the loop keeps three references](explanations/rev-invariant.md) and [what the lesson code promises](explanations/rev-contract.md), then solve 2074, 2130 and 2816.
33. Read [Reverse Recursively](notes/08-reverse-recursively.md) and reverse the chain three, one, four, one, five by hand, writing down what each frame does on the way back.
34. Write the accumulator form beside it and count the calls and the writes of both.
35. Reverse only the first two nodes and check that the rest of the chain is still attached where it was.
36. Read [why the recursion holds its place](explanations/rec-invariant.md) and [what the lesson code promises](explanations/rec-contract.md), then solve 2, 143 and 114.
37. Read [Find Middle](notes/09-find-middle.md) and find the middle of three, one, four, one, five by hand with one reference moving twice as fast as the other.
38. Count the slow steps, the fast steps and the tests of the fast reference, then count what a walk to the length and back would cost.
39. Cut the chain at the middle with one write and check what the two halves are.
40. Read [why slow is the middle](explanations/mid-invariant.md) and [what the lesson code promises](explanations/mid-contract.md), then solve 109, 328 and 86.
41. Read [Detect Cycle](notes/10-detect-cycle.md) and decide by hand whether three, one, four, one, five ends when its last node points at the second node.
42. Count the tortoise steps, the hare steps and the tests of the hare on both chains, then find the loop's first node and its length without marking anything.
43. Read [why the two rates must meet](explanations/cyc-invariant.md) and [what the lesson code promises](explanations/cyc-contract.md), then solve 202, 565 and 645.
44. Read [Find Cycle Starting Point](notes/11-find-cycle-starting-point.md) and decide by hand where the loop starts on three, two, zero, minus four with the last node pointing at the second node.
45. Count the second phase's steps and compare them with the tail's length, then measure the loop.
46. Read [why the two walks meet at the entry](explanations/entry-invariant.md) and [what the entry call promises](explanations/entry-contract.md), then solve 1806 and 2127.
47. Read [Remove Cycle](notes/12-remove-cycle.md) and remove the loop on three, two, zero, minus four by hand, deciding which single reference to change.
48. Count the writes and the walk steps for both routes, then check the chain reads in order afterwards.
49. Read [why one write is enough](explanations/rm-invariant.md) and [what the removal promises](explanations/rm-contract.md), then solve 138 and 2807.
50. Read [Merge Two Sorted Lists](notes/13-merge-two-sorted-lists.md) and merge one, two, four with one, three, four by hand, deciding what the first write attaches to.
51. Count the comparisons and the writes, then count them again with the first node chosen by hand.
52. Read [why the prefix stays merged](explanations/mg-invariant.md) and [what the merge promises](explanations/mg-contract.md), then solve 1019 and 2326.
53. Read [Merge K Sorted Lists](notes/14-merge-k-sorted-lists.md) and merge three short chains by hand with a heap of one head per chain.
54. Count the polls, the pushes and the writes, then count the comparisons for the halving and for the one-at-a-time fold.
55. Read [why the frontier holds the minimum](explanations/mk-invariant.md) and [what the merge promises](explanations/mk-contract.md), then solve 632 and 1439.
56. Read [Remove Nth Node From End](notes/15-remove-nth-node-from-end.md) and remove the third node from the end of a chain of nine by hand with a gap of four.
57. Count the moves, the writes and the passes, then do the same removal with two passes and compare.
58. Read [why the gap holds the answer](explanations/rn-invariant.md) and [what the removal promises](explanations/rn-contract.md), then solve 1052 and 2134.
59. Read [Find Intersection](notes/16-find-intersection.md) and find the join of two chains of seven and five nodes by hand, both ways.
60. Count the moves and the comparisons for each route, then repeat on two chains of equal length.
61. Read [why switching meets at the join](explanations/fi-switch.md) and [what alignment promises](explanations/fi-align.md), then solve 415 and 844.
62. Read [Check Palindrome](notes/17-check-palindrome.md) and check the seven node chain by hand all three ways.
63. Count the moves, writes and comparisons for each route, then repeat on the six node chain and on a chain that differs in the middle.
64. Read [why reversing the second half is enough](explanations/cp-half.md) and [what each route keeps](explanations/cp-space.md), then solve 345 and 131.
66. Read [Reorder Linked List](notes/18-reorder-linked-list.md) and reorder the five node chain by hand, three steps at a time.
67. Count the moves and the writes for the split, the array and the stack route, then repeat on a chain of four nodes.
68. Read [why the back half is reversed](explanations/ro-half.md) and [the merge that cannot lose a node](explanations/ro-merge.md), then solve 1470 and 557.
69. Read [Reverse Nodes in K Groups](notes/19-reverse-nodes-in-k-groups.md) and reverse the eight node chain by hand in groups of three.
70. Count the moves and the writes for the in place, the stack and the recursion route, then repeat on the same chain with k of two and k of eight.
71. Read [why a group is counted first](explanations/kg-group.md) and [the sentinel that joins a group](explanations/kg-rewire.md), then solve 917 and 1528.
72. Read [Rotate Linked List](notes/20-rotate-linked-list.md) and rotate the seven node chain by three by hand, ring and cut.
73. Count the moves and the writes for the circular, the array and the three reversal route, then repeat with a shift of one and a shift of seven.
74. Read [why the length comes first](explanations/rt-length.md) and [the circle and the cut](explanations/rt-circle.md), then solve 2946 and 1560.
75. Read [Add Two Numbers](notes/21-add-two-numbers.md) and add three hundred and forty two and four hundred and sixty five by hand, column by column with the carry.
76. Count the moves and the writes for the carry loop, the array route and the recursion, then repeat on ninety nine plus one and on one plus nine nine nine.
77. Read [the carry, column by column](explanations/at-carry.md) and [unequal chains and the last carry](explanations/at-align.md), then solve 66 and 67.
78. Read [Sort Linked List](notes/22-sort-linked-list.md) and sort the seven value chain by hand, cutting at the middle and merging the runs.
79. Count the moves, writes, splits and merges for the top down, the bottom up and the value array route, then repeat on an already sorted chain and a reversed one.
80. Read [finding the middle](explanations/sl-split.md) and [merging two sorted runs](explanations/sl-merge.md), then solve 1356 and 2037.
81. Read [Flatten Linked List](notes/23-flatten-linked-list.md) and flatten the twelve node lesson chain by hand, splicing each child run in and carrying on after its tail.
82. Count the writes for the recursive, the stack and the collect route, then check that the level by level walk gives a different order on the same chain.
83. Read [the splice](explanations/fl-route.md) and [the stack](explanations/fl-stack.md), then solve 1022 and 112.
84. Read [Clone Random Pointer List](notes/24-clone-random-pointer-list.md) and copy the five node lesson chain by hand, wiring each random link to the copy of its target.
85. Count the passes and the writes for the map route, the interleaving route and the scan route on the same chain.
86. Read [the map route](explanations/cl-route.md) and [the interleaving route](explanations/cl-interleave.md), then solve 203 and 1367.
87. Read [Partition Linked List](notes/25-partition-linked-list.md) and partition the six node lesson chain by hand, attaching each node to one of two tails.
88. Count the passes and the writes for the two dummy route, the count then place route and the value route on the same chain.
89. Read [the two dummies](explanations/pt-route.md) and [counting first](explanations/pt-place.md), then solve 117 and 382.
90. Read [Odd-Even Linked List](notes/26-odd-even-linked-list.md) and reorder the seven node lesson chain by hand, walking an odd pointer and an even pointer together.
91. Count the passes and the writes for the two chain route, the collect then relink route and the value route on the same chain, and check the odd count case.
92. Read [the two chains](explanations/oe-route.md) and [reading first](explanations/oe-relink.md), then solve 1670 and 1110.
97. Afterward, move to the next chapter: this one is complete.
94. Read [LRU Cache](notes/27-lru-cache.md) and run the nine call lesson by hand, moving the node on every read and evicting the tail on the two writes that find the cache full.
95. Count the lookups and the writes for the two way route, the array route and the one way route on the same nine calls, then on the two hundred call script, and see which route's comparisons grow with the capacity.
96. Read [why the map alone cannot answer](explanations/lru-map.md) and [moving a node](explanations/lru-move.md), then solve 1797 and 2353.

## Common mistakes

- Writing a node's next reference before saving it, which loses the rest of the chain and leaves no error to see until the list is walked.
- Walking to a value instead of to the node before it, which leaves a removal with nothing to write.
- Forgetting that the head itself may be the node to remove, which needs a new head rather than a write behind it.
- Treating an empty list as a mistake instead of a case every call has to answer.
- Building a result in the input chain when the result is shorter, which mixes two lists that share nodes.
- Writing one neighbour of a doubly linked node before reading the other, which leaves the chain true in one direction and broken in the other.
- Forgetting that the head and the tail are fields of the list as well as nodes, so a change at an end writes the list and not only a node.
- Walking a circle with the same loop that walks a straight list, which never ends.
- Removing the only node of a circle without clearing the head, which leaves the list pointing at a node that points at itself.
- Rotating by the raw shift instead of the shift modulo the size, which walks a full circle for nothing.
- Rewiring on the way down instead of on the way back, which points a node at the node it came from before the rest of the chain has been reversed.
- Leaving the old head's next reference in place after the reversal, which puts a two node cycle at the tail.
- Counting on a tail call to save the stack in Java, where every frame is kept whether or not the call is the last thing the method does.
- Letting the first k form run past the end of the chain, which turns a short chain into an error instead of reversing it.
- Reading the fast reference's next reference without testing the fast reference first, which throws on a chain of even length.
- Forgetting that an even length has two middles, so the answer differs from the one the caller expected.
- Using a walk that counts the length and then calling it a one-pass answer, which reads the first half twice.
- Cutting the chain at the middle and forgetting to clear the middle's next reference, which leaves the two halves joined.
- Comparing values instead of nodes, which reports a loop where two different nodes hold the same number.
- Following the hare's next reference without testing the hare first, which throws instead of answering on a chain that ends.
- Treating the meeting node as the loop's first node, which it usually is not.
- Running the two-rate walk on a successor that can grow without bound, where no meeting is guaranteed and the loop never stops.
- Treating the meeting node as the loop's first node, which is the mistake this row exists to correct.
- Advancing the two references at different rates in the second phase, which breaks the equal distance claim.
- Counting the tail separately when the second phase's step count already is the tail's length.
- Running the second phase when the first phase never met, where there is nothing to return.
- Cutting the reference that leads into the entry instead of the one that closes the loop, which throws the tail away.
- Writing on a straight chain, which changes correct data for no reason.
- Assuming the loop is gone because detection reported one: the write is the repair and has to be checked.
- Expecting removal to free nodes, which it does not do.
- Forgetting the survivor link, which truncates the answer at the shorter chain.
- Advancing both pointers instead of only the one a node was taken from.
- Comparing with < instead of <=, which still sorts but loses the stable order of equal values.
- Returning the dummy or the tail instead of dummy.next.
- Pushing every node into the heap up front, which turns a k-node frontier into an N-node heap.
- Forgetting to push the polled chain's successor, which drops the rest of that chain.
- Using a max heap, or comparing only the two smallest heads instead of the heap's minimum.
- Assuming the heap route keeps equal values in their chains' order, which it does not promise.
- Advancing the lead n steps instead of n plus one, which leaves the trail on the node to drop.
- Moving only one pointer inside the loop, which changes the gap while the loop runs.
- Forgetting the dummy, which forces a separate branch when the head is the node to drop.
- Copying the next node's value over the node to drop, which cannot remove the last node.
- Counting distinct values instead of nodes, so a chain of duplicates answers the wrong node.
- Comparing values instead of nodes, which answers the first equal value rather than the first shared node.
- Advancing the longer chain by the wrong difference, which leaves the pointers one step apart for the whole walk.
- Switching only one pointer, which breaks the equal-total-distance argument.
- Treating null as an error instead of a legal position, so the walk stops early.
- Walking a chain that has a loop, which never ends.
- Advancing the fast pointer without testing its next reference, which reads past the end of an even chain.
- Stopping the slow pointer one node early, which leaves the middle node in both halves.
- Reversing the first half instead of the second, which compares the wrong pairs.
- Forgetting the restore and handing back a chain whose second half is reversed.
- Skipping the middle node on an odd length to save a comparison, which adds a special case.
- Comparing a chain with a copy of itself, which answers true for any chain.
- Merging without saving both next references, which loses the rest of one half.
- Merging before cutting, which leaves the last front node pointing into the back half and turns the chain into a loop.
- Cutting at the middle instead of after it, which drops the middle node from both halves.
- Reversing the front half instead of the back half, which produces the mirror of the answer.
- Counting the chain to find the middle when two speeds find it in one walk.
- Walking the result without a bound to check it, when a loop does not answer wrong but never answers.
- Reversing the tail because it was reached, instead of counting it first, which changes an order the question asked to keep.
- Counting k nodes from the group's first node rather than from the node before it, which reverses one node too many.
- Starting the behind reference on nothing instead of on the node after the group, which needs a second write to join the far end.
- Pointing the node before the group at the group's old first node instead of its new one, which cuts the group out of the chain.
- Moving on to the next group before writing the near end join, which leaves the chain pointing back into a group it has already turned.
- Forgetting the dummy node, so the first group needs a branch of its own to find the new head.
- Running the recursion without a base case that returns the short tail unchanged, which reverses it on the way back.
- Walking to the cut without counting the chain, which lands on the wrong node when the shift is larger than the length.
- Cutting before closing the ring, which loses the nodes that should come back at the front.
- Closing the ring and forgetting to cut it, which leaves a chain that never ends.
- Walking length minus shift steps instead of length minus shift minus one, which cuts one node too late.
- Reducing the shift after the ring is closed instead of before, which makes the walk start from the wrong place.
- Ending the loop when the shorter chain ends, which drops the rest of the longer one.
- Forgetting the carry in the loop condition, which loses the leading digit of a sum that grows.
- Writing the whole sum into the node instead of its last digit, which puts a two digit number where a digit belongs.
- Taking the carry as the sum minus ten instead of the sum divided by ten, which hides the reason it is the carry.
- Adding the numbers as numbers, which works on the small examples and fails on a long chain.
- Building the answer in the order it is read and forgetting that the chain already reads least significant digit first, which returns the sum backwards.
- Reserving a leading zero and leaving it in the answer, which is the array route's trimming step forgotten.
- Splitting at the wrong node, which leaves one half empty and recurses forever.
- Forgetting to cut the chain, so the halves are not separate and the merge never ends.
- Advancing both runs after taking one node, which drops a node.
- Attaching the rest of a spent run one node at a time, which costs writes and buys nothing.
- Taking the right node on a tie, which sorts correctly and orders equal values wrongly.
- Rebuilding nodes instead of relinking them, which turns a sort into a copy.
- Writing the values back in the order they were read, which returns the chain unchanged.
- Splicing before the child run is flattened, so the tail joined is the run's head.
- Joining the node to the child but not the child's tail to the next, which cuts the rest of the chain off.
- Leaving the child link in place, so the answer looks flat while a level still hangs off it.
- Walking into the child without saving the next node, which loses the rest of the run.
- Popping the stack when the run still has a next node, which skips the rest of the run.
- Walking level by level, which gives a flat chain in the wrong order.
- Rebuilding nodes instead of splicing them, which copies the chain.
- Wiring a random link to the original's target instead of that target's copy, which looks right and shares nodes.
- Wiring the random links during the copy walk, when the target may not be copied yet.
- Stepping into a copy while weaving, so the walk treats copies as originals and the chain doubles again.
- Splitting without reading the copy's next first, which loses the rest of the chain.
- Leaving the chain woven, so the original carries a copy after every node.
- Finding a random target by scanning for its position, which is correct and quadratic.
- Copying the values into new nodes but pointing the random links at the original nodes, which fails the disjointness check.
- Forgetting the join, so the answer is the first part with the second one lost.
- Forgetting to close the second part, so its last node still points at whatever followed it.
- Attaching to the dummy instead of the tail, which overwrites the head and loses nodes.
- Moving a tail on a node that was not attached, so a later node is written twice.
- Sending a node equal to the value to the first part, which breaks the stable order the problem asks for.
- Sorting the chain, which answers a different question and loses the order inside each part.
- Partitioning in place and searching for the boundary again after every move.
- Overwriting a link before saving what it pointed at, which loses the rest of the chain.
- Forgetting to save the even head, so the even chain is lost at the first write.
- Stopping the loop on the odd pointer, so an odd count leaves the last odd node unlinked.
- Forgetting the join, so the even chain is unreachable from the answer's head.
- Forgetting to close the answer, so the last even node points back into the chain.
- Assuming the two parts are the same length, which breaks on an odd count.
- Storing values in the map instead of nodes, which forces a scan of the list on every read.
- Forgetting to remove an evicted node's key from the map, which leaves a key that can never be found and never be evicted again.
- Adding to the map before evicting, which lets the cache hold one entry more than its capacity.
- Treating an expiry at the current time as still alive, which is the boundary the token problem turns on.
- Sorting a rating set by rating alone, which answers a tie by insertion order instead of by name.
- Moving the values instead of the links, which answers the same order and leaves the nodes where they were.
- Building the answer from new nodes when the question only asks for a different order.
- Rotating left when the question says right, which produces the mirror order.
- Repointing the node before the place before the new node's next reference is written, which loses the rest of the chain with no error.
- Forgetting to move the tail reference when the join is at the end, which makes the next tail join write into the middle of the list.
- Walking past the node before the place, which leaves an insert at the wrong position with the right number of writes.
- Unlinking a node before saving its successor, which loses the rest of the chain when the walk has to continue.
- Removing a value from the head without the separate branch or a dummy node, which leaves the list's head pointing at the node that left.
- Forgetting to move the tail reference when the last node leaves, which leaves the next tail join writing into a node that is no longer in the list.
- Stopping a search early on a chain that is not in order, which answers a position that is too small or no match where there is one.
- Moving the walk forward by two, which skips the node that holds the answer and breaks the invariant as quietly as a wrong stop.
- Leaving the sentinel on the chain, which changes the size and puts a node after the tail that no caller expects.
- Repointing the current node before saving the node after it, which loses the rest of the chain and raises no error.
- Joining a reversed range at one end only, which leaves its tail pointing into the reversed part and loses every node after it.
- Taking the first node of an unreversed group as the place to join from, which cuts off the nodes that follow it.

## Related topics and limits

The chapter is about chains of references, not about memory layout. It does not cover the cache behaviour of an array against a list, and it does not cover the language level questions of ownership that some languages add to a reference. Both are outside the source row and are named here so that a reader does not expect them.

## Final revision checklist

- The node holds a value and a next reference, and the last next reference is nothing.
- A traversal costs one step per node and writes nothing.
- A prepend costs one write and no step; an append costs a walk to the last node and one write.
- An insert after a node saves one reference and writes two fields, in that order.
- A removal writes the predecessor's next reference once per removed node.
- A reverse costs one step, one save and one write per node.
- The empty list is answered by every call and costs nothing.
- The lesson calls agree with an array reference on 200 random lists.
- The three practice problems are checked against an independent method, and the page says where the check shares an idea with the solution.
- A doubly linked node knows both neighbours, and both ends point nowhere.
- An insertion writes four fields after one save; a removal writes two fields after two saves.
- A move to the front costs six writes and no step; moving the node already at the head costs nothing.
- The second lesson's calls agree with an array reference on six families of two hundred random lists.
- A circle's last next reference points at the head, so every walk is stopped by the size or by the start node.
- An insert after the last node writes two fields; a removal after the head writes one; a removal of the only node empties the list in one write.
- A rotation writes one field and walks size minus shift steps; a shift that is a multiple of the size costs nothing.
- The third lesson's calls agree with an array reference on six families of two hundred random circles.
- A join writes the new node's next reference before the node before the place is repointed.
- A head join costs one write and no walk; a tail join costs one write if the list keeps its last node, and a walk if it does not.
- A middle join costs a walk to the node before the place and then two writes.
- The fourth lesson's calls agree with an array reference on five families of two hundred random calls.
- A removal writes the reference that points at the node leaving, and that reference is the list's own head when the node is first.
- A walk that removes more than one node saves the successor before the unlink.
- The first match costs one write and no saved reference; every match costs one write and one saved reference per removal.
- The fifth lesson's calls agree with an array reference on five families of two hundred random calls.
- A search that may stop early costs the position of the match plus one visit, and an absent value costs the whole chain.
- A count or a last match costs the whole chain, because a later node can change the answer.
- A search from a start visits the skipped nodes and does not compare them, which is where the two counters differ.
- A sentinel search costs one visit more than the ordinary walk when nothing matches, and the chain is unchanged after it.
- The sixth lesson's calls agree with an array reference on five families of two hundred random calls.
- A whole-chain reversal costs one visit and one write per node, and reversing it again returns the chain it started as.
- A reversed range costs the walk to its start, one write per node and two joins.
- Groups cost a measure before every reversal, so groups of one cost twice the length in visits and change nothing.
- The form that moves values writes no link and leaves every node in place, which is a different answer for any other reference into the chain.
- The seventh lesson's calls agree with an array reference on five families of two hundred random rounds.
- A whole-chain reversal by recursion costs five calls, eight writes and a stack five frames deep on the five node chain, and the last node writes nothing.
- The accumulator form costs six calls, five writes and a stack six frames deep, because it walks into the empty chain before it stops.
- The first k form costs one call and no write for a count of zero or one, two calls and two writes for two nodes, and reverses the whole chain when the count is larger.
- The eighth lesson's calls agree with an array reference on five families of two hundred random rounds.
- The middle of three, one, four, one, five costs two slow steps, four fast steps and three tests of the fast reference, and answers the four.
- The middle of every chain from zero to six nodes is checked, and a chain of four answers the third node where the first-middle form answers the second.
- The split changes exactly one link and leaves three, one, four and one, five.
- The ninth lesson's calls agree with an array reference on three hundred random chains with three answers each.
- The straight chain three, one, four, one, five answers no after two tortoise steps, four hare steps and five tests of the hare.
- The same chain looped at its second node answers yes after four tortoise steps and eight hare steps, finds the one as the loop's first node and measures four.
- A loop at each of the five positions reports start values three, one, four, one and five with lengths five, four, three, two and one.
- The tenth lesson's walk agrees with the value-and-position reference on three hundred random chains, four answers each.
- The straight chain three, two, zero, minus four answers no after two tortoise steps, four hare steps and three tests.
- The same chain looped at its second node answers yes after three tortoise steps and six hare steps and returns the two as the entry after one second-phase step.
- A loop at the head, the third node and the last node gives second-phase counts of zero, two and three and loop lengths of four, two and one.
- The eleventh lesson's walk agrees with the value-and-position reference on three hundred random chains, four answers each.
- A loop at any of the four positions on three, two, zero, minus four is removed with one write and three walk steps and leaves the four values in order.
- The entry route costs three walk steps where the length route costs seven on the loop at the second node.
- A straight chain costs no write and answers nothing.
- The twelfth lesson's answers agree with the value-and-position reference on two hundred random chains, five answers each.
- One, two, four and one, three, four merge with five comparisons and six writes through the dummy.
- The same merge writes five with the head chosen by hand and five recursively.
- Two empty chains cost no write and one empty chain costs exactly one.
- All three routes agree with the array reference on two hundred random pairs of sorted chains.
- Three chains of three take nine polls, nine pushes and nine writes through the heap.
- The same chains take twelve comparisons by halving and thirteen by the one-at-a-time fold.
- A single chain comes back as itself and empty chains inside a set are skipped.
- All three routes agree with the sorted value reference on two hundred random sets of chains.
- The gap route on nine nodes takes sixteen moves and one pass, and the two-pass route fifteen moves and two passes.
- The head, the tail and a single node need no branch because the dummy carries them.
- The value route writes one node per survivor and leaves the input untouched.
- All three routes agree with the array reference on two hundred random chains.
- Both routes answer the node holding seven on the lesson chains, at eighteen moves each.
- Switching costs eleven comparisons there against three for alignment, and four moves against twelve on equal lengths.
- Both routes answer nothing when the chains share no node, and switching terminates with two switches.
- Both routes agree with the identity set on two hundred random pairs.
- All three routes agree with the array reference on two hundred random chains.
- The array route answers the seven node chain in seven moves and three comparisons, and the stack route in fourteen moves and three comparisons.
- The reversed half route answers it in twenty-two moves, eight writes and four comparisons, and the restore puts the chain back.
- The reversed half route costs three comparisons on an even chain, and three writes without the restore.
- A single node costs two writes, and a broken chain answers false on the third comparison.
- All three routes agree with the value reference on two hundred random chains.
- The split route answers the five node chain in ten moves and seven writes, and the even chain in eight moves and seven writes.
- The array route answers it in ten moves and five writes, and the stack route in twelve moves and five writes.
- A single node and an empty chain cost nothing, and two nodes cost three moves and four writes.
- The node count after reordering equals the count before it on every chain tried.
- All three routes agree with the value reference on two hundred random chains, and the count never changes.
- The in place route answers the eight node chain with k of three in fifteen moves and eight writes, and reverses two groups.
- The stack route answers it in eight moves and seven writes, and the recursion in fourteen moves and eight writes.
- The same chain with k of two costs seventeen moves and twelve writes and reverses four groups; with k of eight it costs seventeen moves and nine writes and reverses one.
- A five node chain with k of three keeps its last two nodes in order, for nine moves and four writes.
- k of one costs nothing, a single node costs two moves and no writes, and a tail shorter than k is never written.
- All three rotation routes agree with the value reference on two hundred random chains, and the count never changes.
- The circular route rotates the seven node chain by three in nine moves and two writes, with one count pass.
- The array route costs fourteen moves and twenty one writes, and the three reversal route twenty five moves and nineteen writes.
- A shift of one costs eleven moves and two writes, a shift of seven six moves and no writes, and a shift of nine ten moves and two writes.
- A shift of zero, a single node and a refused negative shift all cost nothing.
- Two nodes and a shift of one cost one move and two writes.
- Three hundred and forty two plus four hundred and sixty five costs six moves, six writes and one pass on the carry loop.
- The array route costs ten writes and four passes on the same sum, and the recursion six writes and one pass.
- Ninety nine plus one costs three moves and six writes, the third node being the carry.
- A missing digit on the shorter chain reads as a zero, and the answer has as many nodes as the longer chain.
- A carry after the last column makes one more node, and no route leaves a leading zero in the answer.
- All three routes agree with the array oracle on two hundred random sums, and none of them changes its inputs.
- 66 walks left through the nines and grows the array when every digit is a nine, and 67 keeps the same carry in base two.
- The seven value lesson chain sorts in twenty three moves, twenty five writes, six splits and six merges.
- The bottom up route costs forty four moves, thirty eight writes, ten splits and seven merges on the same chain.
- The value array route costs fourteen moves and seven writes and makes no cut at all.
- An already sorted chain of four costs six moves and ten writes, and a reversed chain of five eleven moves and thirteen writes.
- A single node and an empty chain cost nothing, and duplicates come back in the order they arrived.
- All three routes agree with the library sort on two hundred random chains, and the node count never changes.
- 1356 sorts by set bit count with a value tie break, and 2037 sorts both arrays and pairs them by position.
- The twelve node lesson chain flattens to one two seven eight eleven twelve nine ten three four five six.
- The recursive route costs ten writes, the stack route twenty five and the collect route twenty six.
- The level by level order is one two three seven four eight five nine eleven six ten twelve, which is not the answer.
- The prev links hold and no child link survives after any of the three routes.
- The node count is twelve before and twelve after, and the empty and single node chains are handled.
- All three routes agree with the order read without touching a link on two hundred random multilevel chains.
- 1022 sums the path numbers and 112 answers whether a path adds to a target, and both read their state at a leaf.
- The five node lesson chain reads 7:-1 13:0 11:4 10:2 1:0, four random links and one empty one.
- The map route costs two passes and ten writes and remembers five pairs.
- The interleaving route costs three passes and twenty five writes and remembers nothing.
- The scan route costs eleven passes and ten writes and is quadratic in the chain length.
- No copy node is an original node and no random link of the copy leaves the copy, on any route.
- The original reads as it did before the interleaving route split the chains apart.
- All three routes agree with the shape read without touching a link on two hundred random chains.
- 203 removes every matching node with a dummy in front, and 1367 answers whether a chain runs down a tree.
- The six node lesson chain partitions to one, two, two, four, three, five.
- The two dummy route costs one pass and eight link writes and remembers nothing.
- Counting first and placing costs three passes, six link writes and six remembered references.
- Moving the values costs two passes and six value writes and no link write.
- A node equal to the value goes to the second part, and the order inside each part is the original order.
- The node count never changes and no node is copied, and an empty chain, an all small chain and an all big chain are all answered.
- All three routes agree with the stable partition read without touching a link on two hundred random chains.
- 117 wires each level's next pointers with a dummy node, and 382 draws every node with equal chance in one walk.
- The seven node lesson chain reorders to two, three, six, seven, one, five, four.
- The two chain route costs one pass and seven link writes and remembers nothing.
- Collecting by parity and relinking costs two passes, seven link writes and seven remembered references.
- Moving the values costs two passes and seven value writes and no link write.
- An odd count gives the first part one more node, and the join still holds.
- The node count never changes and the head is the same node, so nothing was copied.
- All three routes agree with the order read without touching a link on two hundred random chains.
- 1670 answers every position in constant time with two balanced halves, and 1110 cuts the named nodes out and returns the roots.
- The nine call lesson against a cache of two answers one, minus one, minus one, three and four.
- The two way route costs fifteen hash lookups and thirty eight pointer writes and no comparisons.
- The array route costs twelve array writes and six comparisons and holds two references beyond the map.
- The one way route costs nineteen writes and ten comparisons, because a singly linked node cannot be unlinked without a walk.
- On two hundred calls the two way route compares nothing at capacities four, eight and sixteen while the scanning routes compare more as the capacity grows.
- The cache never exceeds its capacity, every key in the map is reachable in the list, and the list agrees with itself in both directions.
- A write of an existing key refreshes it and evicts nothing, and the entry evicted is the least recent one rather than the smallest key.
- 1797 purges before every call and ignores a renew of a dead token, and 2353 removes before it adds and breaks a tie by name.
