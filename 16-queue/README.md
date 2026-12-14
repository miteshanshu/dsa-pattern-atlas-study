# Queues: the first thing in is the first thing out

[Repository root](../README.md) | Exact source inventory

## What this topic covers

A queue keeps a sequence with one rule: the value that went in first is the value that comes out first. A stack works at one end and a queue works at two, so the chapter's whole question is what the other end costs, because an arrival and a departure never touch the same cell.

This chapter starts with the source's Queue Implementation row and its two techniques, Array and Linked List. The same four calls can be kept two ways. An array with a head index, a tail index and a size writes an offer at the tail and reads a poll at the head, with both indices wrapping by a modulo so the cells earlier polls freed are the cells later offers fill, and a full block doubles and copies the values in queue order into a re-headed block. A chain with a head and a tail appends a node for an offer and moves the head for a poll, so nothing is ever copied and the tail has to be cleared when the last value leaves. On the lesson, offers of four, eight and fifteen, a peek, one poll and an offer of sixteen, both forms peek four, poll four and peek eight, and both report four offers, one poll, no moves and a peak size of three, while the block is four cells holding three values. The second row takes the four calls that use the queue and pins down what each one answers: an offer says whether the value was taken, a poll answers the oldest value, a peek answers it without removing it, and an empty queue refuses the last two instead of answering a sentinel. Its bounded ring refuses a full offer rather than growing, so the capacity is a real ceiling, and on its lesson of four accepted offers, one refusal, four polls and two peeks the answers are five, five, nine, then two and seven, with a peak size of three. The third row makes the reuse the subject: the block is a ring, every index move is a modulo, and the head, the tail and the size keep the queue readable even though its values sit out of order in the block. Its lesson fills four cells, refuses the fifth offer, polls twice, writes into the cell the first poll freed and wraps the tail to zero once, and its three index moves are the next cell, a step of k and the forward distance. The fourth row opens the second end: a deque writes and reads at both ends, so a front write moves the head back, a back removal moves the tail back, and a full deque refuses a write at either end. Its lesson fills four cells from both ends, refuses the fifth back write, answers the rear, reuses the freed cell and ends with the head and the tail on the same cell while the deque is full. The fifth row changes the rule the chapter has been keeping: the value that leaves first is the smallest or the largest, not the oldest, and a heap keeps that promise by ordering one cell instead of all of them. Its two techniques are the same block read in opposite directions, so a min heap and a max heap share the sift up, the sift down and the doubling growth, and differ only in which way the comparison points. Its lesson takes six values into a block of four cells, doubles the block at the fifth offer, answers one at the min root and nine at the max root, drains in both orders and counts four sifts up against three. The sixth row has no container of its own: it has two stacks, and a stack answers the wrong end. Its answer is to let one stack take every offer and to turn it over into the second stack only when that second stack is empty, so the oldest value reaches the top. The cost is amortised rather than constant: one poll can move every waiting value, and no value crosses twice, so the transfers over a run are bounded by the offers. Its lesson offers three values, turns them over on the first poll, offers a fourth and drains the rest, with four offers, four polls, one peek and four transfers. The seventh row takes the stack away as well: only queue operations are allowed, and a queue hands out the oldest value while a stack needs the newest. Its answer is rotation, which takes the value at the front and puts it at the back once per place, so `size - 1` rotations bring the newest value to the front. A push is one enqueue, a pop pays those rotations, and a peek pays one more to put the value back. The cost is not amortised: the same value is moved again by every later removal, so a single pop is linear and a run of removals is quadratic. Its lesson pushes three values into a two-cell queue, peeks the top for three rotations, drains 3, 2, 1, pushes 4 and 5, drains again, and counts five pushes, five pops, one peek and seven rotations against four moves for the two-queue variant. The eighth row turns the whole line around. A stack gives out the last value it took, so draining the line onto a stack and pouring it back reverses it, and recursion does the same with no second container because the work happens on the way back up the calls. Both ways dequeue every value once and enqueue it once, so both cost two passes; the difference is where the values wait, in a stack of `n` cells or in `n` call frames. Its lesson reverses `1 2 3 4 5` both ways, reads `5 4 3 2 1` twice, and counts ten enqueues and five dequeues with a peak of five. The ninth row stops moving values and starts making them. A binary string's children are its own text with `0` or `1` appended, so seeding a line with `1` and appending the two children of every value it takes produces the binary numbers in numeric order, level by level. The order is guaranteed by the family tree rather than by a comparison: every child is longer than its parent, so it lands behind everything already waiting. Its lesson produces six numbers, `1` to `110`, with thirteen enqueues and six dequeues, and seven values still waiting. The tenth row turns the queue into a stream: one character arrives at a time, and after each arrival the answer is the first character seen so far that has not repeated. Two structures do the work, a frequency array of twenty-six slots that never forgets and a line of arrivals whose front is trimmed while its count is above one, because a character that has repeated can never be the answer again. Its lesson feeds `a a b c b d` into a line of two cells and answers `a # b b c c`, with six arrivals, three trims, three characters still waiting and two characters that reached a count of two. The eleventh row keeps the line but opens both of its ends. A window of fixed width slides across the array, and a line of indexes whose values fall from front to back keeps the largest value of the window at the front: the back drops every value a new arrival has beaten, and the front drops the index that has left the window. Its lesson sweeps `1 3 -1 -3 5 3 6 7` with a width of three and answers `3 3 5 5 6 7` from eight offers and seven drops, and a second sweep of `5 4 3 2 1` with a width of two answers `5 4 3 2` while the front expires three times. The twelfth row asks the same question the other way round. The line now holds indexes whose values rise from front to back, so the front is the smallest value of the window: the back drops every value a new arrival has beaten, and the front drops the index the window has left behind. Its lesson sweeps the same `1 3 -1 -3 5 3 6 7` with a width of three and answers `-1 -3 -3 -3 3 3` from eight offers, four drops and one expiry, and a second sweep of `1 2 3 4 5` with a width of two answers `1 2 3 4` while the front expires three times. The eighteenth row puts a cost of nothing or one on every road, so the frontier becomes a deque: a free road puts its node at the front and stays in the same layer, and a paid road puts it at the back and starts the next. Its lesson settles six nodes over seven roads at costs `0 0 0 1 1 2` in the order `0 1 2 4 3 5`, with three front pushes, four back pushes, seven pops and one stale entry, and a plain sweep over the same roads agrees with every cost. The nineteenth row walks a ring instead of a line: every stop gives petrol and the leg leaving it costs petrol, so the question is which stop to start from so the tank never runs dry. Its lesson settles four stops of petrol `4 6 7 4` against cost `6 5 3 5` at start `1`, from two starts, four steps and one reset in the greedy pass, and from five offers, one drop and a peak window of four in the queue form. The twentieth row puts several sorted runs side by side: the heap holds one entry per run, ordered by the head each run's cursor stands on, so the smallest head is at the root. Its lesson merges runs of three, three, three and two numbers into `0 1 2 3 4 5 6 7 8 9 10`, from eleven offers, eleven polls, twenty-nine comparisons and a heap that never holds more than four runs. All nineteen lessons are locally reviewed here. The remaining source row is unfinished.

## Why it matters and where it appears

A queue is the shape of anything that has to be handled in the order it arrived: the jobs waiting for a printer, the requests waiting for a server, the nodes of a breadth first search, the characters of a stream, and the tasks a scheduler holds in priority order. It is also the container behind the whole family of window and traversal rows later in this chapter, where a queue or a deque holds exactly the values that are still candidates.

The cost profile is wider than the stack's, because two ends are in play. The array form pays one write per offer, one read per poll and a copy at each growth; the chain form pays an allocation and two link writes per offer and one link write per poll, and never copies.

## Prerequisites

Read the [stacks](../15-stack/README.md) chapter and the first rows of [arrays](../04-arrays/README.md) and [linked lists](../14-linked-list/README.md). This lesson needs the index and the size of a block for the array form, the head and the tail references of a chain for the other, and the reading of a growth as a copy of every value into a larger block. Later lessons add a modulo, two ends that both move, a deque, and the priority order that turns a queue into a heap.

## Fundamental concepts and terminology

- A queue holds values in the order they arrived and releases them in the same order.
- Two ends are in play: an offer writes at the back and a poll reads at the front, so an arrival and a departure never touch the same cell.
- Peek reads the front without removing it, and an empty queue has no front to read.
- The array form keeps a head index, a tail index and a size, because the two indices alone cannot tell a full block from an empty one.
- A modulo turns the block into a ring, so the cells that polls freed are the cells the next offers fill.
- A growth doubles the block, copies the values in queue order and re-heads the queue at index zero, which is the only cost that depends on what is held.
- The chain form keeps a head for the next value out and a tail for where the next node goes, so an offer appends and a poll moves one reference.
- Clearing the tail on the last poll is what stops a later offer from appending to a node nothing can reach.
- The peak size is the largest the queue ever held, which is not the block's capacity and not the size at the end.
- First in, first out is the whole rule. Every later row in the chapter is that rule applied to a different kind of waiting work.
- An offer answers whether the value was taken, a poll answers the oldest value, and a peek answers it without removing it, which is the whole contract of the three calls.
- An empty queue refuses a poll and a peek, because a sentinel answer cannot be told apart from real data.
- A bounded ring refuses a full offer instead of growing, so the capacity is a ceiling the caller can rely on and a refusal is an answer rather than an error.
- The accepted offers, the refusals, the polls, the peeks and the peak size are five different numbers, and a queue that merges any two of them is describing something that did not happen.
- A lap counter is what ends a rotation: when a full lap passes with no match, nobody left in the line wants what is on top.
- A ring uses the block modulo its length, so the cell after the last one is the first one and no value is ever shifted.
- The tail of a ring is the head plus the size, taken modulo the length, which is the invariant the whole class rests on.
- The forward distance between two cells is the difference plus the length, taken modulo the length, because the walk may have to wrap.
- A wrap is a moment rather than a state: it happens when the tail passes from the last cell to the first, and it is worth counting.
- A deque writes and reads at both ends, so it has four moves rather than two, and each end owns one index.
- A front write moves the head back before it writes, and a back write writes at the free cell before it moves, because the two indices point at different things.
- Moving an index back is the subtraction plus the length taken modulo the length, because the block's first cell has no cell before it.
- A full deque can have the head and the tail on the same cell, which is why the size is the only thing that tells full from empty.
- A level walk reads the queue's size at the top of each pass, because at that moment the queue holds exactly one row.
- The children queued during a pass belong to the row after it, which is why the rows come out in depth order without a sort.
- A tree needs no mark, because it offers each node one way in, so the only boundary a level walk keeps is the row's width.
- A walk can start from many cells at once: queue every source before the first pass and the first ring to arrive is the nearest one.
- On a grid each pass is one step of distance, so the passes that reach something new are the answer.
- A cell left unreached is what turns a number of minutes into `-1`, which is a different answer rather than a slow one.
- A distance in an unweighted graph is a number of roads, so the layer a node comes out in is its distance and the frontier moves out one step at a time.
- A node's first arrival is its fewest roads, which is why its distance is written once, when it is queued, and never lowered afterwards.
- One predecessor per node is enough to rebuild a path, because each predecessor is one road closer and the chain ends at the start.
- A path holds one node more than the distance it belongs to, and a node never reached has no path at all rather than an empty one.
- A schedule is a replay of a clock over work, and the clock counts ticks of work done rather than passes of the container.
- A line with a quantum gives every waiting job a turn before any job gets a second one, so no job is starved by a long one.
- A priority queue orders work by a key rather than by an arrival, so the most urgent item is the root whatever its age.
- A tie needs a second key that never changes, such as the label, or two runs of the same jobs can report different orders.

## Complete source-order subtopic index

1. [Queue Implementation](notes/01-queue-implementation.md). Locally reviewed teaching and code. Mapped techniques: [Array](../patterns/array.md); [Linked List](../patterns/linked-list.md).
2. [Enqueue & Dequeue](notes/02-enqueue-and-dequeue.md). Locally reviewed teaching and code. Mapped technique: [FIFO Operations](../patterns/fifo-operations.md).
3. [Circular Queue](notes/03-circular-queue.md). Locally reviewed teaching and code. Mapped technique: [Modular Indexing](../patterns/modular-indexing.md).
4. [Deque](notes/04-deque.md). Locally reviewed teaching and code. Mapped technique: [Double-Ended Operations](../patterns/double-ended-operations.md).
5. [Priority Queue](notes/05-priority-queue.md). Locally reviewed teaching and code. Mapped techniques: [Min Heap](../07-sorting-algorithms/patterns/bounded-displacement-frontier.md); [Max Heap](../patterns/max-heap.md).
6. [Queue Using Stacks](notes/06-queue-using-stacks.md). Locally reviewed teaching and code. Mapped technique: [Two-Stack Amortised Method](../patterns/two-stack-amortised-method.md).
7. [Stack Using Queues](notes/07-stack-using-queues.md). Locally reviewed teaching and code. Mapped technique: [Queue Rotation](../patterns/queue-rotation.md).
8. [Reverse Queue](notes/08-reverse-queue.md). Locally reviewed teaching and code. Mapped techniques: [Stack Reversal Order](../patterns/stack-reversal-order.md); [Recursion](../patterns/recursion.md).
9. [Generate Binary Numbers](notes/09-generate-binary-numbers.md). Locally reviewed teaching and code. Mapped technique: [Queue-Based BFS Generation](../patterns/queue-based-bfs-generation.md).
10. [First Non-Repeating Character in Stream](notes/10-first-non-repeating-character-in-stream.md). Locally reviewed teaching and code. Mapped technique: [Queue + Frequency Array](../patterns/queue-plus-frequency-array.md).
11. [Sliding Window Maximum](notes/11-sliding-window-maximum.md). Locally reviewed teaching and code. Mapped technique: [Monotonic Deque](../patterns/monotonic-deque-window.md).
12. [Sliding Window Minimum](notes/12-sliding-window-minimum.md). Locally reviewed teaching and code. Mapped technique: [Monotonic Deque](../patterns/monotonic-deque-window.md).
13. [Breadth-First Search](notes/13-breadth-first-search.md). Locally reviewed teaching and code. Mapped technique: [Queue-Based Graph Traversal](../patterns/queue-based-graph-traversal.md).
14. [Level Order Traversal](notes/14-level-order-traversal.md). Locally reviewed teaching and code. Mapped technique: [BFS](../patterns/breadth-first-search.md).
15. [Rotting Oranges](notes/15-rotting-oranges.md). Locally reviewed teaching and code. Mapped technique: [Multi-Source BFS](../patterns/multi-source-bfs.md).
16. [Shortest Path in Unweighted Graph](notes/16-shortest-path-in-unweighted-graph.md). Locally reviewed teaching and code. Mapped technique: [BFS](../patterns/breadth-first-search.md).
17. [Task Scheduling](notes/17-task-scheduling.md). Locally reviewed teaching and code. Mapped techniques: [Queue Simulation](../patterns/queue-simulation.md); [Priority Queue](../patterns/priority-queue.md).
18. [0-1 BFS](notes/18-0-1-bfs.md). Locally reviewed teaching and code. Mapped technique: [Zero-One BFS](../patterns/zero-one-bfs.md).
19. [Circular Tour / Gas Station](notes/19-circular-tour-gas-station.md). Locally reviewed teaching and code. Mapped techniques: [Greedy](../patterns/stock-positive-rises-greedy.md); [Queue-Based Simulation](../patterns/queue-based-simulation.md).
20. [K-Way Processing](notes/20-k-way-processing.md). Locally reviewed teaching and code. Mapped technique: [Priority Queue](../patterns/priority-queue.md).

## Important algorithms and recognition

- Two ends move and neither has to shift the other, so the answer is a queue whenever work has to be handled in arrival order.
- An index that wraps by a modulo is how a fixed block holds a queue without wasting the front of it.
- A size kept beside the two indices is how the same block tells full from empty.
- A chain with a tail reference appends without walking, which is the only reason a linked queue is constant time.
- Two queues compared front to front is how an order of turns is replayed without rescanning a string.
- Two deques split at the middle is how a queue gains a third end and keeps every operation constant time.
- The array form's cost is one write per offer and a copy at each growth; the chain form's cost is two link writes per offer and one per poll and never a copy.
- A bounded queue answers a full offer with a refusal, which is how a fixed ceiling is enforced without an exception.
- A window of recent values is a queue whose front is dropped as soon as it falls out of the window, so the size is the answer.
- A rotation with a lap counter is how a simulation of a line ends: a full lap with no match means no one left can be served.
- A fixed ring refuses rather than growing, so its capacity is a ceiling and a poll costs the same however long the queue has been running.
- The rear of a ring is the cell before the tail, which is the head plus the size minus one, taken modulo the length.
- Two open ends mean four moves, and each one is one index step plus one read or write, so neither end is cheaper than the other.
- A sift walks one path of the tree, so an offer and a poll cost the logarithm of the size rather than the size.
- A heap's block is not sorted, so a reader who needs the second value out has to poll twice.
- Keeping the k smallest values is a max heap problem, because the value to throw away is the largest of the kept ones.
- A ladder budget is a min heap of the climbs already paid with ladders, so the smallest of them can be handed to the bricks.
- A queue built from two stacks is the standard case of amortised analysis: the worst call is linear and the average call is constant.
- An empty giving stack is the signal to refill, and a partly full one is the reason not to.
- A stack that removes a pattern as soon as it forms has the same accounting, because each value is pushed once and popped at most once.
- A rotation is one dequeue followed by one enqueue, so it is the queue's own two calls in a fixed order.
- Rotating `size` times restores the line, which is why the count is `size - 1` for a removal and `size` for a read.
- A two-queue stack moves the same work to the push, draining the full queue behind the new value, and the totals match on a full drain.
- A reversal by stack is two drains: one into the stack and one back into the line.
- A reversal by recursion is a dequeue, a smaller call, and an enqueue after it returns.
- A memo turns a recursion that reaches the same case from two branches into one pass per case.
- Generation with a line is breadth-first order: take the front, write it, append its children.
- A stack on the same family tree would follow one branch to the end instead of walking levels.
- A count that comes from a smaller count, as in the bits problem, is the same idea without a container.
- A frequency array of twenty-six slots turns a letter into a counter in one subtraction, so the counts never need hashing.
- Trimming the front while its count is above one keeps the line holding candidates only, and the work stays linear over the whole stream.
- An empty line after trimming means nothing is unique, which is answered with a marker rather than with a stale character.
- Offering an index drops the smaller values behind it, which keeps the line's values decreasing from front to back.
- Expiring checks only the front, because indexes are appended in increasing order, so at most one leaves per shift.
- Reading the front after both steps gives the largest value of the window in one array read.
- For a window minimum the same steps apply with the comparison reversed, so the front is the smallest value.
- Which end of the line carries the answer follows from the order of its values, not from the container.
- A removal at the back is found from the size rather than from a stored index, so it costs one subtraction and one modulo.
- A line where a participant who is not finished returns at the back is a deque simulation, because the front is served and the back receives.
- A priority queue releases the extreme value first, so its order is a rule rather than an arrival time.
- A heap stores a complete tree in a block, so the parent of index i is (i - 1) / 2 and its children are 2i + 1 and 2i + 2.
- A heap orders one cell, not all of them: the root is in its final place and everything below it is ordered only against its own parent.
- An offer writes at the end of the block and sifts up, and a poll takes the root, moves the last value into it and sifts down.
- A min heap and a max heap are the same block with one comparison reversed, which is why the two classes differ in one line each.
- Two stacks make a queue when one takes every offer and the other gives every departure, and a value is in exactly one of them.
- The giving stack is refilled only when it is empty, because a refill on a partly full stack would put newer values on top of older ones.
- A refill drains the whole taking stack, which reverses it and leaves the oldest value on top.
- The cost is amortised: one poll can move every waiting value, and no value crosses twice, so the transfers over a run are bounded by the offers.
- A queue hands out the oldest value and a stack needs the newest, so a stack built on a queue has to walk the newest value from the back to the front.
- A rotation takes the front value and puts it at the back, and `size - 1` of them bring the newest value forward with the rest still in order.
- A read rotates the same way and then puts the value back, which costs one rotation more than a removal and leaves the line unchanged.
- The cost is a split rather than an amortised one: a push is constant, a pop is linear in the worst case, and a run of removals is quadratic because the same value moves again on every later call.
- A stack gives out the last value it took, so draining a line onto a stack and pouring it back reverses the line.
- Recursion reverses the same way without a second container, because the enqueue happens after the smaller call returns and the first value taken is the last one put back.
- Both ways move every value once out of the line and once back in, so the counts match and only the waiting place differs.
- The call stack is the recursion's memory, so a deep line needs deep frames, which a loop or a stack avoids.
- A queue hands values out in arrival order, so appending a value's children behind it produces a level-by-level walk of its family tree.
- A binary string's children are its text with `0` and then `1` appended, which keeps the numeric order inside every level.
- The loop stops at the count rather than at an empty line, because the line always holds the next level.
- The line holds one level plus the next, so its space is the width of two levels rather than the whole count.
- A stream is answered by keeping two structures: the counts of everything seen so far, and the order of arrivals.
- A character that has repeated can never be the answer again, so it is trimmed from the front of the line and never reconsidered.
- The front of the line after trimming is the oldest character that has appeared exactly once, which is the answer.
- Each character is enqueued once and dequeued at most once, so trimming costs no more than the arrivals themselves.
- A sliding window keeps a line of indexes whose values fall from front to back, so the front is the window's largest value.
- The back of the line drops every value that a newer, larger arrival has beaten, and the front drops the index that has left the window.
- Each index enters once and leaves once, so the whole sweep is linear even though one arrival can drop several indexes.
- Reversing the comparison turns the same line into a window minimum: values rise from front to back and the front is the smallest value.
- The two rows share every step but one, which is why the guide is reused rather than rewritten.
- A walk of a graph is the queue at its plainest: the frontier is queued and the oldest city comes out first, so the walk spreads one layer at a time.
- Marking a city when it is queued rather than when it is taken is what keeps each city in the queue once.
- The first distance a city receives is its shortest, because every city nearer the start has already been taken.
- Reading a queue's size before taking anything is how one row of a tree is separated from the next, with no marker.
- Taking exactly that many nodes and queueing their children behind them keeps the next row waiting when the pass ends.
- Reading the rows back to front answers a bottom-up question, and reducing each row answers a per-row extreme, from the same walk.
- Queueing every source before the first pass makes a cell's distance its distance to the nearest source, with no comparing.
- A grid's four neighbours are the whole of its edges, so one pass of the queue is one step of distance.
- Counting the passes that reach something new, and checking what is left at the end, is what separates a number of minutes from `-1`.
- A graph whose roads have no length is measured by the layer a node is reached in, so the walk that spreads evenly is the one that measures.
- Writing a node's distance when it is queued rather than when it is taken is what makes the first arrival the shortest one.
- A predecessor written at the same moment as the distance is the whole of a path, and reading it back costs one step per road.
- A stack reaches the same nodes as a queue but not the same distances, which is why a depth-first walk is not a shortest path.
- Relaxing every node against its neighbours until nothing changes finds the same distances with no frontier at all, which is what makes it a good check.
- The ticks in a schedule always add up to the total burst of the jobs, whatever order the container chooses, so the makespan is the order's only signature.
- A finish time minus a job's burst is its waiting time, which is how fairness and urgency are compared on the same set of jobs.
- A line's offers are its jobs plus its requeues, and its polls are its completions plus the same requeues, which is the arithmetic that checks a replay.
- A run to completion with no preemption is a sort of the jobs in hand, so a heap is only needed when the work keeps arriving.
- A road that costs nothing keeps its node in the same layer, and a road that costs one starts the next, so the frontier needs both of its ends.
- A deque that takes a free step at the front and a paid step at the back holds two costs at once, which is why its pops never fall back.
- Marking a node when it is taken rather than when it is pushed is what lets a later free road lower a distance that was already queued.
- A walk with two costs is linear in the roads, and a heap is only needed when a step can cost more than one.
- A prefix of a ring that runs dry cannot be part of a tour, so the candidate start moves past the stop that broke it.
- A window that keeps its items in a queue and its balance beside them slides by dropping the front, which restores the balance without replaying the stops.
- The net of the whole ring decides first: a negative total means no start exists, whatever the pass does.
- A heap of run indexes ordered by each run's head merges sorted runs by taking the smallest head, and one entry per run is enough.
- A tie between two equal heads needs the run's own index as a second key, which is what makes the merge stable.
- A run whose cursor is spent is never offered, so the largest int never reaches the root.

## Related patterns and comparisons

- [Array](../patterns/array.md) is the guide for this row's first technique, written for the block, the index and the growth that the ring reuses.
- [Linked List](../patterns/linked-list.md) is the guide for its second technique, written for the chain whose head and tail make both ends constant time.
- [Stacks](../15-stack/README.md) is the chapter before this one, where the same two implementations release values in the reverse order instead.
- [Modular Indexing](../patterns/modular-indexing.md) is the guide the third row's technique already has, and it is where the wrap this row uses is written down.
- [FIFO Operations](../patterns/fifo-operations.md) is the guide this row created, written for the four calls, their answers, the refusal a bounded queue gives, and the counts that keep accepted offers apart from refused ones.
- [Double-Ended Operations](../patterns/double-ended-operations.md) is the guide the fourth row created, written for the four moves, the two orders of their steps, and the refusal a bounded deque gives at either end.
- [Min Heap](../07-sorting-algorithms/patterns/bounded-displacement-frontier.md) is the guide this row reuses for its first technique, written in the sorting chapter for a bounded frontier of candidates that a min heap keeps complete.
- [Max Heap](../patterns/max-heap.md) is the guide the fifth row created, written for the reversed comparison, the two sifts read the other way, the doubling growth and the k smallest use.
- [Two-Stack Amortised Method](../patterns/two-stack-amortised-method.md) is the guide the sixth row created, written for the inbox and outbox rule, the refill, the transfer bound and the amortised argument.
- [Monotonic Deque](../patterns/monotonic-deque-window.md) is the guide the eleventh row reuses and the twelfth row reuses again, written for the earlier sliding-window rows and applied here to the smallest value in a fixed window.
- [Queue + Frequency Array](../patterns/queue-plus-frequency-array.md) is the guide the tenth row created, written for the two structures, the front trimming, the empty case and the linear total.
- [Queue-Based BFS Generation](../patterns/queue-based-bfs-generation.md) is the guide the ninth row created, written for the seed, the appended children, the level order and the stopping rule.
- [Queue-Based Graph Traversal](../patterns/queue-based-graph-traversal.md) is the guide the thirteenth row created, written for the frontier, the mark at the enqueue, the layer order and the `-1` a city no route leads to keeps.
- [Breadth-First Search](../patterns/breadth-first-search.md) is the guide the fourteenth row created, written for the width read at the top of a pass, the row taken whole and the boundary a tree needs no mark for.
- [Breadth-First Search](../patterns/breadth-first-search.md) is the guide the sixteenth row reuses for its one technique, and this row applies it to the distance a node keeps and to the path behind that distance.
- [Queue Simulation](../patterns/queue-simulation.md) is the guide the seventeenth row creates for its first technique, written for the slice, the requeue and the clock that counts work rather than passes.
- [Priority Queue](../patterns/priority-queue.md) is the guide the seventeenth row creates for its second technique, written for the key, the heap invariant and the tie that a second key settles.
- [Multi-Source BFS](../patterns/multi-source-bfs.md) is the guide the fifteenth row created, written for the sources queued together, the pass that is one minute and the `-1` a walled-off cell forces.
- [Recursion](../patterns/recursion.md) is the guide the eighth row created, written for the base case, the smaller call, the work on the way back and the depth cost.
- [Queue Rotation](../patterns/queue-rotation.md) is the guide the seventh row reused from the stack chapter, written for the `n - 1` rule, the cost split and the reveal-a-line use, and its template implementation is the same rotation this row's pop makes.
- [Zero-One BFS](../patterns/zero-one-bfs.md) is the guide the eighteenth row creates for its one technique, written for the two ends of the deque, the two costs it holds and the reason the first pop of a node is final.
- [Greedy](../patterns/stock-positive-rises-greedy.md) is the guide the nineteenth row reuses for its first technique, written in an earlier chapter for a running total that only ever moves forward, and applied here to the tank that moves the start.
- [Queue-Based Simulation](../patterns/queue-based-simulation.md) is the guide the nineteenth row creates for its second technique, written for the window, its balance and the drop that slides it.
- [Priority Queue](../patterns/priority-queue.md) is the guide the twentieth row reuses for its one technique, written for the key, the heap invariant and the tie that a second key settles, and applied here to one head per run.

## Available Java implementations and tests

- [QueueDemo](src/main/java/atlas/atqueue/QueueDemo.java) prints the lesson's offers, peeks and polls in both forms, the counts each one reports, the block's capacity and size, and the official examples of the two problems.
- [ArrayQueue](src/main/java/atlas/atqueue/ArrayQueue.java) is the ring, with a head index, a tail index, a size, a doubling growth that re-heads, and counts of its offers, polls and peak size.
- [NodeQueue](src/main/java/atlas/atqueue/NodeQueue.java) is the chain, with a head to poll from and a tail to offer at, and the same counts.
- [QueueStats](src/main/java/atlas/atqueue/QueueStats.java) is what one queue did: offers, polls, moves between ends and the peak size.
- [QueueOracle](src/main/java/atlas/atqueue/QueueOracle.java) keeps the lesson's answers and the front, middle and back model of the first problem in a plain list, which is the reference both forms are checked against.
- [Q1670](src/main/java/atlas/atqueue/Q1670.java) answers the front middle back queue with two deques and one balance rule, and [Q649](src/main/java/atlas/atqueue/Q649.java) answers the senate vote with two queues of positions.
- [FifoQueue](src/main/java/atlas/atfifo/FifoQueue.java) is the bounded ring of the second row, where an offer answers whether the value was taken, an empty poll or peek refuses, and the counts keep accepted offers apart from refusals. [FifoStats](src/main/java/atlas/atfifo/FifoStats.java) is what one run did, and [FifoOracle](src/main/java/atlas/atfifo/FifoOracle.java) is the same four calls read from a library deque.
- [Q933](src/main/java/atlas/atfifo/Q933.java) answers the recent calls counter with a queue of the times inside the window, and [Q1700](src/main/java/atlas/atfifo/Q1700.java) serves the lunch line with a queue and a lap counter. [FifoDemo](src/main/java/atlas/atfifo/FifoDemo.java) prints the second row's script, its refusals and the official examples of both problems.
- [FifoOpsTest](src/test/java/atlas/atfifo/FifoOpsTest.java) checks the bounded ring on the lesson, the refusals at both ends, the cell reuse after a wrap, the five counts and hundreds of random scripts against a plain deque, and [FifoPracticeTest](src/test/java/atlas/atfifo/FifoPracticeTest.java) checks the official examples of both problems and random cases against a window and a preference count.
- [CircularQueue](src/main/java/atlas/atring/CircularQueue.java) is the ring of the third row, with a head, a tail, a size, a refusal when full and a count of the wraps. [RingIndex](src/main/java/atlas/atring/RingIndex.java) is the three index moves, [RingStats](src/main/java/atlas/atring/RingStats.java) is what one ring did, and [RingOracle](src/main/java/atlas/atring/RingOracle.java) is the same calls read from a library deque.
- [Q622](src/main/java/atlas/atring/Q622.java) answers the circular queue class with a head and a size, and [Q1823](src/main/java/atlas/atring/Q1823.java) answers the circular game by rotating a queue of friends. [RingDemo](src/main/java/atlas/atring/RingDemo.java) prints the third row's index trace, its counts and the official examples of both problems.
- [RingQueueTest](src/test/java/atlas/atring/RingQueueTest.java) checks the ring on the lesson, the wrap and its count, the three index moves, the refusals at both ends and hundreds of random scripts against a plain deque, and [RingPracticeTest](src/test/java/atlas/atring/RingPracticeTest.java) checks the official examples of both problems and random cases against a list and the recurrence.
- [QueueImplementationTest](src/test/java/atlas/atqueue/QueueImplementationTest.java) checks both forms against a plain deque on the lesson and on random scripts, the ring's wrap, the growth and re-heading, the order out, the peak size and the empty refusals. [QueuePracticeTest](src/test/java/atlas/atqueue/QueuePracticeTest.java) checks the official examples of both problems and random cases against a list model and a round by round simulation.

- [RingDeque](src/main/java/atlas/atdeque/RingDeque.java) is the deque of the fourth row, with a head, a tail, a size, a front write that moves the head back, a back write that moves the tail on and a refusal when full. [DequeStats](src/main/java/atlas/atdeque/DequeStats.java) is what one deque did, and [DequeOracle](src/main/java/atlas/atdeque/DequeOracle.java) is the same calls read from a library deque.
- [Q641](src/main/java/atlas/atdeque/Q641.java) answers the circular deque class with a head and a size, and [Q2073](src/main/java/atlas/atdeque/Q2073.java) answers the ticket line with a queue of positions. [DequeDemo](src/main/java/atlas/atdeque/DequeDemo.java) prints the fourth row's trace, its refusals, its counts and the official examples of both problems.
- [DequeRingTest](src/test/java/atlas/atdeque/DequeRingTest.java) checks the deque on the lesson, both ends, the wrap, the refusals and hundreds of random scripts against a library deque, and [DequePracticeTest](src/test/java/atlas/atdeque/DequePracticeTest.java) checks the official examples of both problems and random cases against a plain deque and a slow count.

- [MinHeap](src/main/java/atlas/atheap/MinHeap.java) is the heap of the fifth row, with a block, a size, a sift up, a sift down, a doubling growth and the counts of what it did, and [MaxHeap](src/main/java/atlas/atheap/MaxHeap.java) is the same block with every comparison reversed. [HeapStats](src/main/java/atlas/atheap/HeapStats.java) is what one heap did, and [HeapOracle](src/main/java/atlas/atheap/HeapOracle.java) is the same calls read from the library's priority queue.
- [Q2558](src/main/java/atlas/atheap/Q2558.java) answers the gift piles with a max heap, and [Q1642](src/main/java/atlas/atheap/Q1642.java) answers the ladder budget with a min heap of the climbs the ladders pay for. [HeapDemo](src/main/java/atlas/atheap/HeapDemo.java) prints the fifth row's trace, both roots, both drains, the counts and the official examples of both problems.
- [HeapOpsTest](src/test/java/atlas/atheap/HeapOpsTest.java) checks the lesson on both heaps, the growth and its count, both sifts, the refusals, the heap property after every offer and hundreds of random scripts against the library queue, and [HeapPracticeTest](src/test/java/atlas/atheap/HeapPracticeTest.java) checks the official examples of both problems and random cases against a slow simulation and a budget check.

- [IntStack](src/main/java/atlas/attwostack/IntStack.java) is the stack of the sixth row, with a block, a size, a push, a pop, a peek and a doubling growth, and [StackStats](src/main/java/atlas/attwostack/StackStats.java) is what one stack did. [StackQueue](src/main/java/atlas/attwostack/StackQueue.java) is the queue built from two of them, with the inbox, the outbox, the refill and the transfer count, and [StackQueueOracle](src/main/java/atlas/attwostack/StackQueueOracle.java) is the same calls read from a library deque.
- [TwoStackQueue](src/main/java/atlas/attwostack/TwoStackQueue.java) is the same queue written as a class with push, pop, peek and empty, and [Q1003](src/main/java/atlas/attwostack/Q1003.java) and [Q2696](src/main/java/atlas/attwostack/Q2696.java) answer the two practice problems with a single stack each. [StackQueueDemo](src/main/java/atlas/attwostack/StackQueueDemo.java) prints the sixth row's trace, the transfer count, both stack counts and the official examples of both problems.
- [StackQueueTest](src/test/java/atlas/attwostack/StackQueueTest.java) checks the lesson, the once-per-value transfer bound, the refill rule, the empty refusals, the growth and hundreds of random scripts against a library deque, and [StackQueuePracticeTest](src/test/java/atlas/attwostack/StackQueuePracticeTest.java) checks the official examples of both problems and random cases against slow removals.

- [IntQueue](src/main/java/atlas/atrotate/IntQueue.java) is the ring line of the seventh row, with a head, a size, an enqueue, a dequeue, a rotate and a doubling growth, and [RotationStats](src/main/java/atlas/atrotate/RotationStats.java) is what one rotating stack did. [RotatingStack](src/main/java/atlas/atrotate/RotatingStack.java) is the stack built on it, with the `size - 1` rotation on a pop and the restoring rotation on a peek, and [RotatingStackOracle](src/main/java/atlas/atrotate/RotatingStackOracle.java) is the same calls read from a library deque.
- [PairQueueStack](src/main/java/atlas/atrotate/PairQueueStack.java) is the two-queue variant, which drains the full queue behind every push and counts the moves, and [Q636](src/main/java/atlas/atrotate/Q636.java) and [Q1957](src/main/java/atlas/atrotate/Q1957.java) answer the two practice problems with a stack of frames and a block of survivors. [RotatingStackDemo](src/main/java/atlas/atrotate/RotatingStackDemo.java) prints the seventh row's trace, the rotation count, the two-queue comparison and the official examples of both problems.
- [RotatingStackTest](src/test/java/atlas/atrotate/RotatingStackTest.java) checks the lesson, the triangular drain count, the restoring peek, the empty refusals, the growth and hundreds of random scripts against a library deque, and [RotatingStackPracticeTest](src/test/java/atlas/atrotate/RotatingStackPracticeTest.java) checks the official examples of both problems and the recursive frame case.

- [RingLine](src/main/java/atlas/atreverse/RingLine.java) is the line of the eighth row, with a head, a size, an enqueue, a dequeue and a doubling growth, and [LineStats](src/main/java/atlas/atreverse/LineStats.java) is what one line did. [StackReversal](src/main/java/atlas/atreverse/StackReversal.java) reverses a line with a stack and counts its pushes and pops, and [RecursiveReversal](src/main/java/atlas/atreverse/RecursiveReversal.java) reverses it by recursion and records the deepest call.
- [Q486](src/main/java/atlas/atreverse/Q486.java) answers the game problem with a memoised range recursion, and [Q91](src/main/java/atlas/atreverse/Q91.java) counts readings with a memoised index recursion. [ReverseDemo](src/main/java/atlas/atreverse/ReverseDemo.java) prints both reversals with their counters and the official examples of both problems.
- [ReverseTest](src/test/java/atlas/atreverse/ReverseTest.java) checks the lesson both ways, the twice-reverses rule, the empty and single cases, the growth and hundreds of random lines against each other, and [ReversePracticeTest](src/test/java/atlas/atreverse/ReversePracticeTest.java) checks the official examples of both problems.

- [IndexRing](src/main/java/atlas/atmin/IndexRing.java) is the double-ended line of indexes of the twelfth row, [RisingQueue](src/main/java/atlas/atmin/RisingQueue.java) keeps its values increasing, and [MinStats](src/main/java/atlas/atmin/MinStats.java) is what one sweep did. [WindowMin](src/main/java/atlas/atmin/WindowMin.java) is the sweep itself, and [WindowMinOracle](src/main/java/atlas/atmin/WindowMinOracle.java) is the same minima taken by scanning every window.
- [Q1984](src/main/java/atlas/atmin/Q1984.java) sorts the scores and slides a window of `k`, and [Q2379](src/main/java/atlas/atmin/Q2379.java) counts white blocks in a sliding window. [MinDemo](src/main/java/atlas/atmin/MinDemo.java) prints both sweeps with their counters, the oracle's minima and the official examples of both problems.
- [WindowMinTest](src/test/java/atlas/atmin/WindowMinTest.java) checks both sweeps, the width of one, the whole width, the agreement with the scanning oracle, the property that every answer is its window's smallest value, the two ends of the ring and the refusals, and [MinPracticeTest](src/test/java/atlas/atmin/MinPracticeTest.java) checks the official examples of both problems, a repeated score and a row where every block is white.
- [WalkQueue](src/main/java/atlas/atbfs/WalkQueue.java) is the ring frontier of the thirteenth row, with an offer, a poll, an emptiness test and counts of its offers, polls and peak, [WalkStats](src/main/java/atlas/atbfs/WalkStats.java) is what one walk did, and [Graph](src/main/java/atlas/atbfs/Graph.java) is the undirected graph held as one adjacency array, with its degrees and its neighbours. [Walk](src/main/java/atlas/atbfs/Walk.java) is what one walk found, [BreadthFirst](src/main/java/atlas/atbfs/BreadthFirst.java) is the walk itself, and [BreadthFirstOracle](src/main/java/atlas/atbfs/BreadthFirstOracle.java) is the same distances found by relaxing every road until nothing changes.
- [Q2492](src/main/java/atlas/atbfs/Q2492.java) walks out from city 1 and keeps the smallest road it meets, and [Q1466](src/main/java/atlas/atbfs/Q1466.java) walks out from city 0 and counts the roads pointing away. [BfsDemo](src/main/java/atlas/atbfs/BfsDemo.java) prints both walks with their counters, the oracle's distances and the official examples of both problems.
- [BreadthFirstTest](src/test/java/atlas/atbfs/BreadthFirstTest.java) checks both walks, the single city, the chain, the agreement with the relaxation oracle on a hundred and fifty random graphs, the road order of the neighbours, the refusals and the ring, and [BfsPracticeTest](src/test/java/atlas/atbfs/BfsPracticeTest.java) checks the official examples of both problems, a group reached only through another city, an outward chain, an inward chain and the refusals.
- [TreeNode](src/main/java/atlas/atlevel/TreeNode.java) is the node of the fourteenth row, with a value and at most two children and a builder that reads a level-order list, [NodeQueue](src/main/java/atlas/atlevel/NodeQueue.java) is its ring of nodes, with a doubling growth and counts of its offers, polls and peak, and [LevelStats](src/main/java/atlas/atlevel/LevelStats.java) is what one walk did.
- [LevelWalk](src/main/java/atlas/atlevel/LevelWalk.java) is the walk itself, reading the width at the top of each pass, and [LevelWalkOracle](src/main/java/atlas/atlevel/LevelWalkOracle.java) is the same rows found by descending and dropping each value into its depth. [Q107](src/main/java/atlas/atlevel/Q107.java) answers the rows from the leaves up, [Q515](src/main/java/atlas/atlevel/Q515.java) keeps the largest value of each row, and [LevelDemo](src/main/java/atlas/atlevel/LevelDemo.java) prints the lesson, the single node, the leaning tree, the empty tree and the official examples of both problems.
- [LevelWalkTest](src/test/java/atlas/atlevel/LevelWalkTest.java) checks the lesson's rows and counters, the single node, the empty tree, the leaning tree, the agreement with the depth oracle on random trees, that every value appears once in its own row, and the queue's refusals, and [LevelPracticeTest](src/test/java/atlas/atlevel/LevelPracticeTest.java) checks the official examples of both problems, a tree of negative values, a single node, a chain and the empty tree.
- [Grid](src/main/java/atlas/atmulti/Grid.java) is the grid of the fifteenth row, with its rows, its columns and the four neighbours of a cell, [IntQueue](src/main/java/atlas/atmulti/IntQueue.java) is its ring of cell indexes, with a doubling growth and counts of its offers, polls and peak, and [RottingStats](src/main/java/atlas/atmulti/RottingStats.java) is what one walk did.
- [Rotting](src/main/java/atlas/atmulti/Rotting.java) is the walk itself, queueing every rotten cell before the first pass, and [RottingOracle](src/main/java/atlas/atmulti/RottingOracle.java) is the same minutes found by relaxing every fresh cell until nothing changes. [Q1162](src/main/java/atlas/atmulti/Q1162.java) queues every land cell and answers the last layer of water, [Q934](src/main/java/atlas/atmulti/Q934.java) floods one island and counts the water to the other, and [MultiDemo](src/main/java/atlas/atmulti/MultiDemo.java) prints the lesson, the walled-off grid, the two grids with nothing to do and the official examples of both problems.
- [RottingWalkTest](src/test/java/atlas/atmulti/RottingWalkTest.java) checks the lesson's minutes and counters, the walled-off grid, the grids with no fresh or no rotten cells, a single row and a single column, the agreement with the relaxation oracle on a hundred and fifty random grids, the queue's growth and its empty poll, and the refusals, and [MultiPracticeTest](src/test/java/atlas/atmulti/MultiPracticeTest.java) checks the official examples of both problems, an all-land and an all-water grid, a single cell, two islands that touch the same water cell, a diagonal pair and the refusals.
- [Roads](src/main/java/atlas/atpath/Roads.java) is the graph of the sixteenth row, held as one neighbour block built from a list of roads, with a degree and a neighbour read and the refusals its constructor makes, [PathQueue](src/main/java/atlas/atpath/PathQueue.java) is its ring of node indexes with a doubling growth and counts of its offers, polls and peak, and [PathStats](src/main/java/atlas/atpath/PathStats.java) is what one walk did: enqueues, dequeues, edges read, layers, the widest layer and the nodes reached.
- [ShortestPath](src/main/java/atlas/atpath/ShortestPath.java) is the walk itself, writing a distance and a predecessor as each node is queued, [Walk](src/main/java/atlas/atpath/Walk.java) is what it found, with the distance, the path and the order out, and [PathOracle](src/main/java/atlas/atpath/PathOracle.java) is the same distances found by relaxing every node until nothing changes. [Q1926](src/main/java/atlas/atpath/Q1926.java) walks a maze to its nearest border cell, [Q433](src/main/java/atlas/atpath/Q433.java) counts the one-letter changes between two genes, and [PathDemo](src/main/java/atlas/atpath/PathDemo.java) prints the lesson's distances, order, counters and paths, the walk from the node with no road, and the official examples of both problems.
- [ShortestPathTest](src/test/java/atlas/atpath/ShortestPathTest.java) checks the lesson's distances, order, counters and paths, the start with no road, one road each way, a ring where the shorter route wins, a chain of one node per layer, the agreement with the relaxation oracle on a hundred and fifty random graphs, the queue's growth and its empty poll, and the refusals, and [PathPracticeTest](src/test/java/atlas/atpath/PathPracticeTest.java) checks the official examples of both problems, an entrance that is not an exit, a maze cut in two, an empty bank, a bank without the end gene, a start equal to the end, a bank needing four changes, and the refusals of both.
- [Job](src/main/java/atlas/attask/Job.java) is one unit of work of the seventeenth row, with a label, a burst and a priority, and the refusals its constructor makes, [TaskQueue](src/main/java/atlas/attask/TaskQueue.java) is the ring of job labels with a doubling growth and counts of its offers, polls and peak, [TaskHeap](src/main/java/atlas/attask/TaskHeap.java) is the priority queue, a binary heap of job labels ordered by priority and then label, with a sift up, a sift down, a peek and the counts of what it did, and [TaskStats](src/main/java/atlas/attask/TaskStats.java) is what one schedule did: ticks, offers, polls, requeues, completions and the peak size.
- [RoundRobin](src/main/java/atlas/attask/RoundRobin.java) is the line's schedule, taking the oldest job for one quantum and sending the rest of its work to the back, [UrgentFirst](src/main/java/atlas/attask/UrgentFirst.java) is the priority schedule, taking the smallest key and running it to its end, [Schedule](src/main/java/atlas/attask/Schedule.java) is what either produced, with the order, the finish times and the counters, and [ScheduleOracle](src/main/java/atlas/attask/ScheduleOracle.java) is the same two schedules replayed on a plain list and a plain scan. [Q2582](src/main/java/atlas/attask/Q2582.java) replays a pillow along a line, [Q1834](src/main/java/atlas/attask/Q1834.java) runs a single-threaded CPU over arriving tasks, and [TaskDemo](src/main/java/atlas/attask/TaskDemo.java) prints the lesson's two schedules, the counters and the official examples of both problems.
- [TaskScheduleTest](src/test/java/atlas/attask/TaskScheduleTest.java) checks the lesson's order, finish times and counters in both forms, a quantum of one, a quantum past every burst, the tie on equal priorities, the empty schedule, the heap's drain order and its refusals, the agreement of both schedules with the oracle on a hundred and fifty random sets of jobs, and the refusals of the arguments, and [TaskPracticeTest](src/test/java/atlas/attask/TaskPracticeTest.java) checks the official examples of both problems, the turns at both ends of a line, a tie on cost, a task that is never interrupted, a short task that arrives first, a long idle gap, and the refusals of both.
- [IndexDeque](src/main/java/atlas/atmono/IndexDeque.java) is the double-ended line of indexes of the eleventh row, with a push at the back, a removal from each end and a doubling growth, [MonotoneQueue](src/main/java/atlas/atmono/MonotoneQueue.java) keeps its values decreasing, and [WindowStats](src/main/java/atlas/atmono/WindowStats.java) is what one sweep did. [WindowMax](src/main/java/atlas/atmono/WindowMax.java) is the sweep itself, with the offer, the expiry and the answer, and [WindowMaxOracle](src/main/java/atlas/atmono/WindowMaxOracle.java) is the same maxima taken by scanning every window.
- [Q853](src/main/java/atlas/atmono/Q853.java) sorts the cars and counts the groups that start, and [Q1695](src/main/java/atlas/atmono/Q1695.java) slides a window of distinct values with a running sum. [WindowDemo](src/main/java/atlas/atmono/WindowDemo.java) prints both sweeps with their counters, the oracle's maxima and the official examples of both problems.
- [WindowMaxTest](src/test/java/atlas/atmono/WindowMaxTest.java) checks both sweeps, the width of one, the whole width, the agreement with the scanning oracle, the property that every answer is its window's largest value, the two ends of the line and the refusals, and [WindowPracticeTest](src/test/java/atlas/atmono/WindowPracticeTest.java) checks the official examples of both problems, a car that catches up and one that does not, and an array where every value repeats.
- [CharQueue](src/main/java/atlas/atfreq/CharQueue.java) is the character line of the tenth row, with a head, a size, an enqueue, a dequeue and a doubling growth, [CountTable](src/main/java/atlas/atfreq/CountTable.java) is the twenty-six slot table with its bump and repeat counters, and [StreamStats](src/main/java/atlas/atfreq/StreamStats.java) is what one stream run did. [FirstUnique](src/main/java/atlas/atfreq/FirstUnique.java) is the engine itself, with the bump, the enqueue and the front trimming, and [FirstUniqueOracle](src/main/java/atlas/atfreq/FirstUniqueOracle.java) is the same answers written by recounting the whole stream.
- [Q2351](src/main/java/atlas/atfreq/Q2351.java) returns the first letter whose count reaches two, and [Q2287](src/main/java/atlas/atfreq/Q2287.java) takes the smallest share of the letters the target needs. [StreamDemo](src/main/java/atlas/atfreq/StreamDemo.java) prints the six answers, the counters, the oracle's answers and the official examples of both problems.
- [FirstUniqueTest](src/test/java/atlas/atfreq/FirstUniqueTest.java) checks the lesson, the single character, the agreement with the recounting oracle, the property that the answer is the first unrepeated character, the growth, the refusals and the counters, and [StreamPracticeTest](src/test/java/atlas/atfreq/StreamPracticeTest.java) checks the official examples of both problems, a string with no repeat and a target letter missing from the source.
- [TextLine](src/main/java/atlas/atgen/TextLine.java) is the string line of the ninth row, with a head, a size, an enqueue, a dequeue and a doubling growth, and [GenStats](src/main/java/atlas/atgen/GenStats.java) is what one run did. [BinaryGenerator](src/main/java/atlas/atgen/BinaryGenerator.java) is the generator itself, with the seed, the children and the stopping rule, and [BinaryGeneratorOracle](src/main/java/atlas/atgen/BinaryGeneratorOracle.java) is the same numbers written from the integers.
- [Q752](src/main/java/atlas/atgen/Q752.java) walks lock states one level at a time with a seen set, and [Q338](src/main/java/atlas/atgen/Q338.java) fills the counts upward from half of each number. [BinaryDemo](src/main/java/atlas/atgen/BinaryDemo.java) prints the six numbers, the counters, the pending count and the official examples of both problems.
- [BinaryGeneratorTest](src/test/java/atlas/atgen/BinaryGeneratorTest.java) checks the lesson, the one-number case, the agreement with the integers on hundreds of counts, the parent property, the growth and the refusals, and [BinaryPracticeTest](src/test/java/atlas/atgen/BinaryPracticeTest.java) checks the official examples of both problems, the blocked start and the already-open target.

- [WeightedRoads](src/main/java/atlas/atzerone/WeightedRoads.java) is the graph of the eighteenth row, held as one neighbour block built from a list of roads with a cost beside every road end, with a degree, a neighbour read and a cost read and the refusals its constructor makes, [ZeroOneDeque](src/main/java/atlas/atzerone/ZeroOneDeque.java) is its deque of node labels, with a push at each end, a doubling growth and counts of its front pushes, back pushes, pops and peak, and [ZeroOneStats](src/main/java/atlas/atzerone/ZeroOneStats.java) is what one walk did: front pushes, back pushes, pops, stale pops, free road ends, paid road ends and settled nodes.
- [ZeroOneBfs](src/main/java/atlas/atzerone/ZeroOneBfs.java) is the walk itself, pushing an improved node at the front for a free road and at the back for a paid one, [Route](src/main/java/atlas/atzerone/Route.java) is what it found, with the cost per node and the settling order, and [Relaxation](src/main/java/atlas/atzerone/Relaxation.java) is the same costs found by relaxing every road until a sweep changes nothing. [Q1368](src/main/java/atlas/atzerone/Q1368.java) charges nothing for a cell's own sign and one for the other three, [Q2290](src/main/java/atlas/atzerone/Q2290.java) charges the cell a move enters, and [ZeroOneDemo](src/main/java/atlas/atzerone/ZeroOneDemo.java) prints the lesson's costs, order and counters, the relaxation beside them and the official examples of both problems.
- [ZeroOneBfsTest](src/test/java/atlas/atzerone/ZeroOneBfsTest.java) checks the lesson's costs, order and counters, a free chain, an unreached node, a lone node, the agreement with the relaxation on two hundred random graphs, the rise of the settling order, the deque's growth and its empty pop, and the refusals, and [ZeroOnePracticeTest](src/test/java/atlas/atzerone/ZeroOnePracticeTest.java) checks the official examples of both problems, a single cell, a two by two board, a blocked corner and the refusals of both.

- [Tour](src/main/java/atlas/atgas/Tour.java) is the ring of the nineteenth row, with the petrol and the cost of every stop, the net of a stop and the refusals its constructor makes, [TourQueue](src/main/java/atlas/atgas/TourQueue.java) is its ring of stop indexes, with an offer, a poll, a peek, a doubling growth and counts of its offers, polls and peak, and [TourStats](src/main/java/atlas/atgas/TourStats.java) is what one tour did: starts, steps, resets, offers, polls and the peak window.
- [GreedyTour](src/main/java/atlas/atgas/GreedyTour.java) is the single pass, moving the start when the tank goes below zero, [SimulatedTour](src/main/java/atlas/atgas/SimulatedTour.java) is the window, offering each stop and dropping the front while the tank is dry, and [TourResult](src/main/java/atlas/atgas/TourResult.java) is what either found, with the start or minus one. [Q1184](src/main/java/atlas/atgas/Q1184.java) takes the shorter arc of a ring, [Q1326](src/main/java/atlas/atgas/Q1326.java) reaches forward over a garden, and [TourDemo](src/main/java/atlas/atgas/TourDemo.java) prints the lesson's two forms, the ring with no answer and the official examples of both problems.
- [GreedyTourTest](src/test/java/atlas/atgas/GreedyTourTest.java) checks the lesson's start and counters in both forms, a single stop, a blocked ring, a flat ring, two stops, the agreement of both forms on a thousand random rings with every found start walked by hand, the queue's growth and its empty poll, and the refusals, and [TourPracticeTest](src/test/java/atlas/atgas/TourPracticeTest.java) checks the official examples of both problems, a stop against itself, a wrapped pair, a longer ring, a garden of one unit, a reach over a gap, the agreement with a walked ring on a thousand random rings and with a slow reach on four hundred random gardens, and the refusals of both.

- [SortedRun](src/main/java/atlas/atkway/SortedRun.java) is one sorted run of the twentieth row, with a cursor that only moves forward, a head that answers the largest int when the run is spent, and the refusals its constructor makes, [RunHeap](src/main/java/atlas/atkway/RunHeap.java) is the heap of run indexes ordered by each run's head and then by the index, with a sift up, a sift down, a peek and a doubling growth, and [MergeStats](src/main/java/atlas/atkway/MergeStats.java) is what one merge did: offers, polls, comparisons and the peak heap.
- [KWayMerge](src/main/java/atlas/atkway/KWayMerge.java) is the merge itself, offering every run with a head and offering it again after each value, and [MergeOracle](src/main/java/atlas/atkway/MergeOracle.java) is the same answer found by collecting every value and sorting it. [Q1985](src/main/java/atlas/atkway/Q1985.java) keeps the k largest numbers in a heap of strings, [Q1705](src/main/java/atlas/atkway/Q1705.java) eats one apple a day from a heap keyed by the rot day, and [KWayDemo](src/main/java/atlas/atkway/KWayDemo.java) prints the lesson's merge, its counters, the oracle beside it and the official examples of both problems.
- [KWayMergeTest](src/test/java/atlas/atkway/KWayMergeTest.java) checks the lesson's merge and counters, no runs, an empty run inside the set, one run, duplicates across runs, the agreement with the sorting oracle on five hundred random sets, the heap's growth and its refusals, and the refusals of the runs and the arguments, and [KWayPracticeTest](src/test/java/atlas/atkway/KWayPracticeTest.java) checks the official examples of both problems, the largest and the smallest of a set, a number longer than a machine integer, a tree with no apples, a batch that rots at once, an apple eaten after the last growing day, the agreement of 1985 with sorting on three hundred random arrays and of 1705 with a day by day count on four hundred random trees, and the refusals of both.

Run the tests with `mvn -q -f 16-queue/pom.xml test` or, without Maven, `javac` the sources and run the JUnit console per module, and run the lesson's demo with `java -cp 16-queue/target/classes atlas.atqueue.QueueDemo`. Use Java 17.

## Available diagrams

- [Queue Implementation](diagrams/01-queue-implementation.mmd) is the main diagram of the first lesson, and [the ring](diagrams/qu-array.mmd), [the chain](diagrams/qu-chain.mmd), [the two side by side](diagrams/qu-forms.mmd) and [the ledger](diagrams/qu-ledger.mmd) cover the rest of it.
- [1670](diagrams/qu-solution-1670.mmd) and [649](diagrams/qu-solution-649.mmd) are the first lesson's two solution diagrams, and [the practice route](diagrams/qu-practice.mmd) sketches what the two problems ask.
- [Circular Queue](diagrams/03-circular-queue.mmd) is the main diagram of the third lesson, with [the ring](diagrams/ri-ring.mmd), [the index moves](diagrams/ri-indices.mmd), [the three forms](diagrams/ri-forms.mmd) and [the ledger](diagrams/ri-ledger.mmd), and [622](diagrams/ri-solution-622.mmd), [1823](diagrams/ri-solution-1823.mmd) and [the practice route](diagrams/ri-practice.mmd) cover its problems.
- [Sliding Window Minimum](diagrams/12-sliding-window-minimum.mmd) is the main diagram of the twelfth lesson, with [the two ends of the rising line](diagrams/sw-min-line.mmd), [the increasing order](diagrams/sw-min-order.mmd), [the two forms](diagrams/sw-min-forms.mmd) and [the ledger](diagrams/sw-min-ledger.mmd), and [1984](diagrams/sw-min-solution-1984.mmd), [2379](diagrams/sw-min-solution-2379.mmd) and [the practice route](diagrams/sw-min-practice.mmd) cover its problems.
- [Breadth-First Search](diagrams/13-breadth-first-search.mmd) is the main diagram of the thirteenth lesson, with [the frontier](diagrams/bfs-frontier.mmd), [the mark at the enqueue](diagrams/bfs-marking.mmd), [the three walks](diagrams/bfs-forms.mmd) and [the ledger](diagrams/bfs-ledger.mmd), and [2492](diagrams/bfs-solution-2492.mmd), [1466](diagrams/bfs-solution-1466.mmd) and [the practice route](diagrams/bfs-practice.mmd) cover its problems.
- [Level Order Traversal](diagrams/14-level-order-traversal.mmd) is the main diagram of the fourteenth lesson, with [the width read first](diagrams/lo-levels.mmd), [the row boundary](diagrams/lo-boundary.mmd), [the three ways](diagrams/lo-forms.mmd) and [the ledger](diagrams/lo-ledger.mmd), and [107](diagrams/lo-solution-107.mmd), [515](diagrams/lo-solution-515.mmd) and [the practice route](diagrams/lo-practice.mmd) cover its problems.
- [Rotting Oranges](diagrams/15-rotting-oranges.mmd) is the main diagram of the fifteenth lesson, with [the sources queued together](diagrams/ms-sources.mmd), [one layer per minute](diagrams/ms-layers.mmd), [the three ways](diagrams/ms-forms.mmd) and [the ledger](diagrams/ms-ledger.mmd), and [1162](diagrams/ms-solution-1162.mmd), [934](diagrams/ms-solution-934.mmd) and [the practice route](diagrams/ms-practice.mmd) cover its problems.
- [Shortest Path in Unweighted Graph](diagrams/16-shortest-path-in-unweighted-graph.mmd) is the main diagram of the sixteenth lesson, with [the distances](diagrams/sp-distances.mmd), [the path behind them](diagrams/sp-path.mmd), [the three ways](diagrams/sp-forms.mmd) and [the ledger](diagrams/sp-ledger.mmd), and [1926](diagrams/sp-solution-1926.mmd), [433](diagrams/sp-solution-433.mmd) and [the practice route](diagrams/sp-practice.mmd) cover its problems.
- [Task Scheduling](diagrams/17-task-scheduling.mmd) is the main diagram of the seventeenth lesson, with [the line](diagrams/ts-round-robin.mmd), [the key](diagrams/ts-priority.mmd), [the three ways](diagrams/ts-forms.mmd) and [the ledger](diagrams/ts-ledger.mmd), and [2582](diagrams/ts-solution-2582.mmd), [1834](diagrams/ts-solution-1834.mmd) and [the practice route](diagrams/ts-practice.mmd) cover its problems.
- [0-1 BFS](diagrams/18-0-1-bfs.mmd) is the main diagram of the eighteenth lesson, with [the placement](diagrams/zob-deque.mmd), [the two costs](diagrams/zob-relax.mmd), [the three ways](diagrams/zob-forms.mmd) and [the ledger](diagrams/zob-ledger.mmd), and [1368](diagrams/zob-solution-1368.mmd), [2290](diagrams/zob-solution-2290.mmd) and [the practice route](diagrams/zob-practice.mmd) cover its problems.
- [Circular Tour / Gas Station](diagrams/19-circular-tour-gas-station.mmd) is the main diagram of the nineteenth lesson, with [the tank](diagrams/ct-greedy.mmd), [the window](diagrams/ct-window.mmd), [the three ways](diagrams/ct-forms.mmd) and [the ledger](diagrams/ct-ledger.mmd), and [1184](diagrams/ct-solution-1184.mmd), [1326](diagrams/ct-solution-1326.mmd) and [the practice route](diagrams/ct-practice.mmd) cover its problems.
- [K-Way Processing](diagrams/20-k-way-processing.mmd) is the main diagram of the twentieth lesson, with [the heap of heads](diagrams/kw-heap.mmd), [the cost](diagrams/kw-cost.mmd), [the three ways](diagrams/kw-forms.mmd) and [the ledger](diagrams/kw-ledger.mmd), and [1985](diagrams/kw-solution-1985.mmd), [1705](diagrams/kw-solution-1705.mmd) and [the practice route](diagrams/kw-practice.mmd) cover its problems.
- [Sliding Window Maximum](diagrams/11-sliding-window-maximum.mmd) is the main diagram of the eleventh lesson, with [the two ends of the line](diagrams/sw-line.mmd), [the decreasing order](diagrams/sw-order.mmd), [the two forms](diagrams/sw-forms.mmd) and [the ledger](diagrams/sw-ledger.mmd), and [853](diagrams/sw-solution-853.mmd), [1695](diagrams/sw-solution-1695.mmd) and [the practice route](diagrams/sw-practice.mmd) cover its problems.
- [First Non-Repeating Character in Stream](diagrams/10-first-non-repeating-character-in-stream.mmd) is the main diagram of the tenth lesson, with [the trimmed line](diagrams/fn-line.mmd), [the count table](diagrams/fn-counts.mmd), [the two forms](diagrams/fn-forms.mmd) and [the ledger](diagrams/fn-ledger.mmd), and [2351](diagrams/fn-solution-2351.mmd), [2287](diagrams/fn-solution-2287.mmd) and [the practice route](diagrams/fn-practice.mmd) cover its problems.
- [Generate Binary Numbers](diagrams/09-generate-binary-numbers.mmd) is the main diagram of the ninth lesson, with [the line and its children](diagrams/gb-line.mmd), [the levels](diagrams/gb-levels.mmd), [the two forms](diagrams/gb-forms.mmd) and [the ledger](diagrams/gb-ledger.mmd), and [752](diagrams/gb-solution-752.mmd), [338](diagrams/gb-solution-338.mmd) and [the practice route](diagrams/gb-practice.mmd) cover its problems.
- [Reverse Queue](diagrams/08-reverse-queue.mmd) is the main diagram of the eighth lesson, with [the stack way](diagrams/rv-stack.mmd), [the recursion way](diagrams/rv-recursion.mmd), [the three forms](diagrams/rv-forms.mmd) and [the ledger](diagrams/rv-ledger.mmd), and [486](diagrams/rv-solution-486.mmd), [91](diagrams/rv-solution-91.mmd) and [the practice route](diagrams/rv-practice.mmd) cover its problems.
- [Stack Using Queues](diagrams/07-stack-using-queues.mmd) is the main diagram of the seventh lesson, with [the rotation](diagrams/rs-rotation.mmd), [the cost](diagrams/rs-cost.mmd), [the three forms](diagrams/rs-forms.mmd) and [the ledger](diagrams/rs-ledger.mmd), and [636](diagrams/rs-solution-636.mmd), [1957](diagrams/rs-solution-1957.mmd) and [the practice route](diagrams/rs-practice.mmd) cover its problems.
- [Queue Using Stacks](diagrams/06-queue-using-stacks.mmd) is the main diagram of the sixth lesson, with [the two stacks](diagrams/tq-inbox.mmd), [the refill](diagrams/tq-transfer.mmd), [the three forms](diagrams/tq-forms.mmd) and [the ledger](diagrams/tq-ledger.mmd), and [1003](diagrams/tq-solution-1003.mmd), [2696](diagrams/tq-solution-2696.mmd) and [the practice route](diagrams/tq-practice.mmd) cover its problems.
- [Priority Queue](diagrams/05-priority-queue.mmd) is the main diagram of the fifth lesson, with [the min heap](diagrams/hp-min.mmd), [the max heap](diagrams/hp-max.mmd), [the three forms](diagrams/hp-forms.mmd) and [the ledger](diagrams/hp-ledger.mmd), and [2558](diagrams/hp-solution-2558.mmd), [1642](diagrams/hp-solution-1642.mmd) and [the practice route](diagrams/hp-practice.mmd) cover its problems.
- [Deque](diagrams/04-deque.mmd) is the main diagram of the fourth lesson, with [the ring](diagrams/dq-ring.mmd), [the two ends](diagrams/dq-ends.mmd), [the three forms](diagrams/dq-forms.mmd) and [the ledger](diagrams/dq-ledger.mmd), and [641](diagrams/dq-solution-641.mmd), [2073](diagrams/dq-solution-2073.mmd) and [the practice route](diagrams/dq-practice.mmd) cover its problems.
- [Enqueue & Dequeue](diagrams/02-enqueue-and-dequeue.mmd) is the main diagram of the second lesson, with [the contract](diagrams/fifo-contract.mmd), [the ring](diagrams/fifo-ring.mmd), [the two forms](diagrams/fifo-forms.mmd) and [the ledger](diagrams/fifo-ledger.mmd), and [933](diagrams/fifo-solution-933.mmd), [1700](diagrams/fifo-solution-1700.mmd) and [the practice route](diagrams/fifo-practice.mmd) cover its problems.

## Practice by difficulty

The [first practice route](problem-sets/qu-practice.md) has two Medium problems and says plainly that neither implements a queue from scratch: [1670, Design Front Middle Back Queue](solutions/design-front-middle-back-queue-1670.md) keeps a front half and a back half so the middle is a boundary, and [649, Dota2 Senate](solutions/dota2-senate-649.md) keeps one queue of positions per party so a round is two pops and one push. Queue implementation is the row itself, so no practice slot is spent on it.

The [second practice route](problem-sets/fifo-practice.md) also has two Easy problems: [933, Number of Recent Calls](solutions/number-of-recent-calls-933.md) keeps the times inside a three thousand unit window in a queue and answers its size, and [1700, Number of Students Unable to Eat Lunch](solutions/number-of-students-unable-to-eat-lunch-1700.md) rotates a line and stops when a full lap finds no match. Enqueue and dequeue are the row itself, so no practice slot is spent on them.

The [third practice route](problem-sets/ri-practice.md) has two Medium problems: [622, Design Circular Queue](solutions/design-circular-queue-622.md) asks for the ring itself as a class, and [1823, Find the Winner of the Circular Game](solutions/find-the-winner-of-the-circular-game-1823.md) replays a counting game around a circle of friends. The circular queue is the row itself, so no practice slot is spent on it.

The [fourth practice route](problem-sets/dq-practice.md) has one Medium and one Easy problem: [641, Design Circular Deque](solutions/design-circular-deque-641.md) asks for the deque itself as a class, and [2073, Time Needed to Buy Tickets](solutions/time-needed-to-buy-tickets-2073.md) replays a line whose survivors return at the back. The deque is the row itself, so no practice slot is spent on it.

The [fifth practice route](problem-sets/hp-practice.md) has one Easy and one Medium problem: [2558, Take Gifts From the Richest Pile](solutions/take-gifts-from-the-richest-pile-2558.md) reads a max heap once per second, and [1642, Furthest Building You Can Reach](solutions/furthest-building-you-can-reach-1642.md) keeps a min heap of the climbs the ladders pay for. The priority queue is the row itself, so no practice slot is spent on it.

The [sixth practice route](problem-sets/tq-practice.md) has one Medium and one Easy problem: [1003, Check If Word Is Valid After Substitutions](solutions/check-if-word-is-valid-after-substitutions-1003.md) removes `abc` from the top of a stack, and [2696, Minimum String Length After Removing Substrings](solutions/minimum-string-length-after-removing-substrings-2696.md) removes `AB` or `CD` the same way. The canonical two-stack queue problem, 232, is already solved in this repository's own problem sets, so these two practise the once-per-value accounting the row rests on instead.

The [seventh practice route](problem-sets/rs-practice.md) has one Medium and one Easy problem: [636, Exclusive Time of Functions](solutions/exclusive-time-of-functions-636.md) keeps the open calls on a stack and charges each gap to the top frame, and [1957, Delete Characters to Make Fancy String](solutions/delete-characters-to-make-fancy-string-1957.md) keeps a block of survivors and refuses a third equal letter. The canonical stack-from-queues problem, 225, is already solved in this repository's own stack chapter, so these two practise reading only the top of a container instead.

The [eighth practice route](problem-sets/rv-practice.md) has two Medium problems: [486, Predict the Winner](solutions/predict-the-winner-486.md) answers a range from a smaller range and remembers it, and [91, Decode Ways](solutions/decode-ways-91.md) counts readings from an index and remembers that. Both are recursions that would be exponential without a memo, which is the cost lesson the row's new guide states.

The [ninth practice route](problem-sets/gb-practice.md) has one Medium and one Easy problem: [752, Open the Lock](solutions/open-the-lock-752.md) walks lock states one turn at a time with a line and a seen set, and [338, Counting Bits](solutions/counting-bits-338.md) fills each count from half of the number. Both generate their values rather than searching for them with a comparison.

The [tenth practice route](problem-sets/fn-practice.md) has two Easy problems: [2351, First Letter to Appear Twice](solutions/first-letter-to-appear-twice-2351.md) stops at the first letter whose count reaches two, and [2287, Rearrange Characters to Make Target String](solutions/rearrange-characters-to-make-target-string-2287.md) takes the smallest share of the letters the target needs.

The [eleventh practice route](problem-sets/sw-practice.md) has two Medium problems: [853, Car Fleet](solutions/car-fleet-853.md) sorts the cars and counts the groups that start, and [1695, Maximum Erasure Value](solutions/maximum-erasure-value-1695.md) slides a window of distinct values with a running sum.

The [twelfth practice route](problem-sets/sw-min-practice.md) has two Easy problems: [1984, Minimum Difference Between Highest and Lowest of K Scores](solutions/minimum-difference-between-highest-and-lowest-of-k-scores-1984.md) sorts the scores and slides a window of `k`, and [2379, Minimum Recolors to Get K Consecutive Black Blocks](solutions/minimum-recolors-to-get-k-consecutive-black-blocks-2379.md) counts white blocks in a sliding window.

The [thirteenth practice route](problem-sets/bfs-practice.md) has two Medium problems: [2492, Minimum Score of a Path Between Two Cities](solutions/minimum-score-of-a-path-between-two-cities-2492.md) walks out from city 1 and keeps the smallest road in its group, and [1466, Reorder Routes to Make All Paths Lead to the City Zero](solutions/reorder-routes-to-make-all-paths-lead-to-the-city-zero-1466.md) walks out from the capital and counts the roads pointing away from it.

The [fourteenth practice route](problem-sets/lo-practice.md) has one Medium and one Easy problem: [107, Binary Tree Level Order Traversal II](solutions/binary-tree-level-order-traversal-ii-107.md) walks the rows and answers them from the leaves up, and [515, Find Largest Value in Each Tree Row](solutions/find-largest-value-in-each-tree-row-515.md) keeps the largest value of each row as it comes out.

The [fifteenth practice route](problem-sets/ms-practice.md) has two Medium problems: [1162, As Far from Land as Possible](solutions/as-far-from-land-as-possible-1162.md) queues every land cell and answers the last layer of water, and [934, Shortest Bridge](solutions/shortest-bridge-934.md) floods one island and counts the water between the two.

The [sixteenth practice route](problem-sets/sp-practice.md) has two Medium problems: [1926, Nearest Exit from Entrance in Maze](solutions/nearest-exit-from-entrance-in-maze-1926.md) walks a maze one ring per step to the nearest border cell, and [433, Minimum Genetic Mutation](solutions/minimum-genetic-mutation-433.md) counts the one-letter changes between two genes through a bank.

The [seventeenth practice route](problem-sets/ts-practice.md) has one Easy and one Medium problem: [2582, Pass the Pillow](solutions/pass-the-pillow-2582.md) replays a fixed line that turns at both ends, and [1834, Single-Threaded CPU](solutions/single-threaded-cpu-1834.md) keeps the arrived tasks in a priority queue keyed by cost.

The [eighteenth practice route](problem-sets/zob-practice.md) has two Hard problems: [1368, Minimum Cost to Make at Least One Valid Path in a Grid](solutions/minimum-cost-to-make-at-least-one-valid-path-in-a-grid-1368.md) changes a sign at a cost of one, and [2290, Minimum Obstacle Removal to Reach Corner](solutions/minimum-obstacle-removal-to-reach-corner-2290.md) removes an obstacle at a cost of one. The row's own walk is the technique, so both problems practise the two costs rather than the container.

The [nineteenth practice route](problem-sets/ct-practice.md) has one Easy and one Hard problem: [1184, Distance Between Bus Stops](solutions/distance-between-bus-stops-1184.md) takes the shorter of two arcs round a ring, and [1326, Minimum Number of Taps to Open to Water a Garden](solutions/minimum-number-of-taps-to-open-to-water-a-garden-1326.md) takes the furthest reach over the points already covered. The ring is the row itself, so 1184 practises the arc rather than the start, and 1326 practises the same forward reach the tank uses.

The [twentieth practice route](problem-sets/kw-practice.md) has two Medium problems: [1985, Find the Kth Largest Integer in the Array](solutions/find-the-kth-largest-integer-in-the-array-1985.md) keeps the k largest numbers as strings in a heap, and [1705, Maximum Number of Eaten Apples](solutions/maximum-number-of-eaten-apples-1705.md) eats from a heap keyed by the day each batch rots. Both are one entry per candidate rather than one entry per value.

## Recommended learning order

1. Read [Queue Implementation](notes/01-queue-implementation.md) and run the lesson by hand on both forms, counting the writes and the one growth.
2. Count what a hundred offers and a hundred polls cost each way, and say which form pays for what.
3. Read [the ring](explanations/qu-array.md) and [the chain](explanations/qu-chain.md), then solve 1670 and 649.
4. Read [Enqueue & Dequeue](notes/02-enqueue-and-dequeue.md) and run its script by hand, saying after every call what the queue answers and why.
5. Read [the contract](explanations/fifo-contract.md) and [the bounded ring](explanations/fifo-ring.md), then solve 933 and 1700.
6. Read [Circular Queue](notes/03-circular-queue.md) and run its script by hand, saying where the tail wraps and why the offer of `50` lands where it does.
7. Read [the ring](explanations/ri-ring.md) and [the index moves](explanations/ri-indices.md), then solve 622 and 1823.
8. Read [Deque](notes/04-deque.md) and run its script by hand, saying which index each write moves and in which order.
9. Read [the two ends](explanations/dq-ring.md) and [the front end and the back end](explanations/dq-ends.md), then solve 641 and 2073.
10. Read [Priority Queue](notes/05-priority-queue.md) and run its script by hand, saying where the block grows and which cell each offer lands in.
11. Read [the min heap](explanations/hp-min.md) and [the max heap](explanations/hp-max.md), then solve 2558 and 1642.
12. Read [Queue Using Stacks](notes/06-queue-using-stacks.md) and run its script by hand, saying after each call what each stack holds.
13. Read [the two stacks](explanations/tq-inbox.md) and [the transfer](explanations/tq-transfer.md), then solve 1003 and 2696.
14. Read [Stack Using Queues](notes/07-stack-using-queues.md) and say before each call how many rotations it needs and why.
15. Read [the rotation rule](explanations/rs-rotation.md) and [where the cost lands](explanations/rs-cost.md), then solve 636 and 1957.
16. Read [Reverse Queue](notes/08-reverse-queue.md) and reverse `1 2 3 4 5` both ways, saying where the values wait in each.
17. Read [the stack way](explanations/rv-stack.md) and [the recursion way](explanations/rv-recursion.md), then solve 486 and 91.
18. Read [Generate Binary Numbers](notes/09-generate-binary-numbers.md) and write the first six numbers by hand from the line, saying what each dequeue appends.
19. Read [the line and its children](explanations/gb-line.md) and [the levels](explanations/gb-levels.md), then solve 752 and 338.
20. Read [First Non-Repeating Character in Stream](notes/10-first-non-repeating-character-in-stream.md) and write its six answers by hand, saying which arrival empties the line.
21. Read [the trimmed line](explanations/fn-line.md) and [the count table](explanations/fn-counts.md), then solve 2351 and 2287.
22. Read [Sliding Window Maximum](notes/11-sliding-window-maximum.md) and write the six maxima by hand, saying which value drops which index.
23. Read [the two ends of the line](explanations/sw-line.md) and [the decreasing order](explanations/sw-order.md), then solve 853 and 1695.
24. Read [Sliding Window Minimum](notes/12-sliding-window-minimum.md) and write the six minima by hand, saying which value drops which index.
25. Read [the two ends of the rising line](explanations/sw-min-line.md) and [the increasing order](explanations/sw-min-order.md), then solve 1984 and 2379.
26. Read [Breadth-First Search](notes/13-breadth-first-search.md) and walk the seven-city lesson by hand, saying after each city which neighbours it queues and why.
27. Read [the frontier](explanations/bfs-frontier.md) and [the mark at the enqueue](explanations/bfs-marking.md), then solve 2492 and 1466.
28. Read [Level Order Traversal](notes/14-level-order-traversal.md) and write the seven-node lesson's three rows by hand, saying what the queue's size is at the top of each pass.
29. Read [the width read first](explanations/lo-levels.md) and [where one row ends](explanations/lo-boundary.md), then solve 107 and 515.
30. Read [Rotting Oranges](notes/15-rotting-oranges.md) and run the lesson by hand, saying which cells turn in the first minute and which in the second.
31. Read [the sources](explanations/ms-sources.md) and [one layer per minute](explanations/ms-layers.md), then solve 1162 and 934.
32. Read [Shortest Path in Unweighted Graph](notes/16-shortest-path-in-unweighted-graph.md) and write the lesson's distances and its order out by hand, saying which node queued each one.
33. Read [the distances](explanations/sp-distances.md) and [the path behind them](explanations/sp-path.md), then solve 1926 and 433.
34. Read [Task Scheduling](notes/17-task-scheduling.md) and write both of the lesson's schedules out by hand, saying which job runs in each pass and when each one finishes.
35. Read [the line that replays the clock](explanations/ts-round-robin.md) and [the order that is a key](explanations/ts-priority.md), then solve 2582 and 1834.
36. Read [0-1 BFS](notes/18-0-1-bfs.md) and walk the six-node lesson by hand, saying where each improved node goes and which pop is stale.
37. Read [where a step goes](explanations/zob-deque.md) and [the sweep that checks it](explanations/zob-relax.md), then solve 1368 and 2290.
38. Read [Circular Tour / Gas Station](notes/19-circular-tour-gas-station.md) and walk the four-stop lesson by hand in both forms, saying which stop the tank rules out and which stop the window drops.
39. Read [the tank that moves the start](explanations/ct-greedy.md) and [the window that slides](explanations/ct-window.md), then solve 1184 and 1326.
40. Read [K-Way Processing](notes/20-k-way-processing.md) and merge the four runs by hand, saying which run the heap takes from at each step.
41. Read [the heap of heads](explanations/kw-heap.md) and [what the merge costs](explanations/kw-cost.md), then solve 1985 and 1705.
42. Afterward, read the source row that this chapter still has to cover.

## Common mistakes

- Polling or peeking an empty queue, which has no front to read.
- Growing after the write instead of before it, which writes past the end of a full block.
- Forgetting the modulo on the tail, which walks off the block after one pass.
- Copying from index zero instead of from the head during a growth, which reorders the queue.
- Leaving the head where it was after a growth, so the values no longer start at the front.
- Reporting the block's capacity as the queue's size, which counts cells that were never written.
- Forgetting to clear the chain's tail on the last poll, which loses every value offered afterwards.
- Appending at the chain's head instead of its tail, which reverses the order.
- Answering a sentinel from an empty poll, which cannot be told apart from a value that was really in the queue.
- Growing a bounded queue on a refused offer, which turns its capacity into a suggestion.
- Writing at the size instead of at the head plus the size, which overwrites the front of the ring.
- Counting refused offers as accepted ones, which reports values that never entered the queue.
- Rotating a line without a lap counter, which loops forever when nobody left wants the sandwich on top.
- Writing at the size instead of at the tail on a ring, which overwrites the front once it has wrapped.
- Taking the remainder of a negative index, which stays negative in some languages and leaves the block.
- Subtracting two indices for a forward distance, which gives a negative answer whenever the walk has to wrap.
- Counting a wrap on every offer instead of only when the tail passes the last cell.
- Moving the head forward on a front write, which writes over the value that was already at the front.
- Writing before the head moves on a front write, which replaces the oldest value with the newest.
- Leaving the length out of the step back, which produces a negative index at the block's first cell.
- Reading the back at the tail rather than one cell behind it, which answers a value that is not in the deque.
- Treating equal indices as empty, which reports a full deque as empty.
- Sifting down with the larger child in a min heap, which leaves a larger value above a smaller one.
- Reversing the comparison in one sift of a max heap and not the other, which leaves the block half ordered.
- Copying a heap's growth in a different order, which breaks every parent-child pair at once.
- Reading a heap's block as sorted, which it never is: only the root is in its final place.
- Reporting the block's length as the size after a growth, which counts cells that were never written.
- Keeping the k smallest values in a min heap, which drops the wrong value.
- Refilling the giving stack while it still holds values, which puts newer values on top of older ones.
- Refilling only part of the taking stack, which leaves the oldest value buried.
- Reporting one stack's size as the queue's size, which ignores the values in the other stack.
- Refilling on every poll, which moves values more than once and loses the amortised bound.
- Claiming a constant worst case for a queue built from two stacks, which the one expensive poll contradicts.
- Rotating `size` times instead of `size - 1`, which restores the line and returns the oldest value.
- Rotating once and calling it a stack, which works for two values and fails for three.
- Reading with a rotation but not putting the value back, which turns a read into a removal.
- Paying the cost at both ends, rotating on the push and again on the pop, which doubles the work for nothing.
- Counting the removal as a rotation, which reports a move that never happened.
- Claiming an amortised bound for rotation, which the repeated moving of the same value contradicts.
- Pouring the stack back into a line that still holds values, which puts the reversed block behind them.
- Enqueuing before the recursive call instead of after it, which keeps the original order.
- A recursion with no base case, or one whose call is not smaller, which never stops.
- Counting the recursion depth after the call instead of before it, which reports the wrong maximum.
- Running a recursion as deep as a long line, when the call stack may not hold it.
- Writing a value down after appending its children, which mixes the levels.
- Appending children at the front of the line, which turns the walk into a depth-first one.
- Stopping when the line empties, which never happens while children keep being added.
- Generating children for a value past the count, which leaves more waiting than the answer needs.
- Sorting the answers afterwards, when the family order already gives them in numeric order.
- Trimming only the arriving character, which leaves an older repeated character at the front of the line.
- Reading the front before trimming, which reports a character that has already repeated.
- Forgetting the empty case, so a stream where everything repeats answers with a stale character.
- Resetting the counts between arrivals, which turns a linear stream into a recount at every step.
- Counting a character outside the alphabet in a wrapped slot, which silently corrupts another letter's count.
- Storing values in the line instead of indexes, which leaves no way to test the window's left edge.
- Dropping only one value behind a new index, which breaks the decreasing order the front depends on.
- Expiring more than the front, which can remove an index that is still inside the window.
- Reading the front before the expiry, which can report a value that has already left the window.
- Sorting or heaping the window when the line already keeps its maximum at the front.
- Keeping the previous row's falling order when the answer is a minimum, which puts the largest value at the front.
- Rebuilding each window instead of carrying a running count, which turns a linear pass into a square one.
- Forgetting that a `k` of one makes the gap zero, which the scores problem answers without a loop.
- Marking a city when it is taken rather than when it is queued, which lets the same city enter the queue twice.
- Forgetting to mark the start, so its own neighbours queue it again.
- Giving a neighbour the city's own distance instead of one more, which reports every city one road short.
- Using a stack where the question asks for the fewest roads, which follows one branch to its end.
- Reporting a city no route reaches as distance zero instead of `-1`.
- Reading a city's roads before taking it from the queue, which counts its roads twice.
- Reusing one mark array for a second walk, which hides every city the first walk reached.
- Testing the queue for emptiness inside a pass instead of looping the width read at its top, which merges every row into one list.
- Reading the width after the first take, which leaves the last node of each row for the next pass.
- Comparing a row's values against zero, which answers zero for a row of negative values.
- Answering a trailing empty row, because the walk ended on an empty row rather than on an empty queue.
- Walking from one rotten cell and calling it the answer, which measures the distance to that cell rather than to the nearest one.
- Counting the sources' pass as a minute, which reports every answer one too large.
- Answering the minutes even when a fresh cell was never reached, which hides the grid that can never be finished.
- Marking a cell when it is taken rather than when it is queued, so two rotten neighbours queue it twice.
- Lowering a distance that has already been written, which a queue never needs and which turns the walk into something slower.
- Writing a predecessor for a node that has already been seen, which replaces the shorter route with a longer one.
- Reading a path without reversing it, which lists it from the target back to the start.
- Using a stack for a shortest path, which reaches the same nodes at the wrong distances and looks correct on a small graph.
- Returning an empty path for a node that cannot be reached, which reads as a path of no nodes rather than as no path.
- Running a job by its whole burst under a quantum, which finishes the first job before anyone else has a turn.
- Requeuing a job that has just finished, which serves it twice and reports a completion that did not happen.
- Counting the passes as the clock, which is only right when every slice is a whole quantum.
- Sorting the whole block on every offer of a priority queue, which costs more than the heap and answers the same order.
- Leaving a tie to the heap's own arrangement, so the same jobs can come out in two different orders.

## Related topics and limits

- [Arrays](../04-arrays/README.md) is where the block and the index come from, and [linked lists](../14-linked-list/README.md) is where the chain and its references come from.
- [Stacks](../15-stack/README.md) use the same two implementations with the opposite release order, which is why the cheap end is the other one there.
- This chapter does not cover a lock free queue, a blocking queue, or a priority queue's heap internals in this row, because the source rows reach them later.

## Final revision checklist

- The queue's rule is first in, first out, and the two ends do different jobs.
- An offer on the array writes at the tail and a poll reads at the head, and both indices wrap by a modulo.
- A full array block doubles, copies the values in queue order and re-heads at index zero.
- The size is kept beside the two indices because they cannot tell full from empty.
- The chain's offer appends at the tail and its poll moves the head, and the last poll clears the tail.
- On the lesson both forms peek four, poll four and peek eight, with four offers, one poll and a peak of three.
- The block is four cells holding three values, and its capacity is not its size.
- 1670 keeps two halves with the front one longer by one when the total is odd, and 649 keeps one queue of positions per party.
- An offer answers whether the value was taken, and a bounded ring refuses a full offer instead of growing.
- An empty queue refuses a poll and a peek, and the counts keep accepted offers, refusals, polls, peeks and the peak apart.
- On the second lesson the answers are five, five, nine, then two and seven, with four accepted offers, one refusal, four polls, two peeks and a peak of three.
- 933 drops the times that fall out of its window, and 1700 rotates until a full lap finds no match.
- A ring's tail is the head plus the size modulo the length, and its rear is one cell before the tail.
- On the third lesson the tail wraps to zero at the fourth offer, the fifth is refused, and the offer after two polls reuses the cell the first poll freed.
- The three index moves are the next cell, a step of k and the forward distance, and the wrap count rises only when the tail passes the last cell.
- 622 keeps a head and a size and answers the rear with one modulo, and 1823 rotates a queue of friends by k minus one before removing the front.
- A deque has four moves, and each end owns one index: the head for the front and the tail for the back.
- A front write moves the head back first and a back write writes at the free cell first, because the two indices point at different things.
- On the fourth lesson four cells fill from both ends, the fifth back write is refused, the back removal answers two and the freed cell takes five.
- The counts are two front writes, three back writes, one removal at each end, one refusal and a peak of four, and the head and the tail sit on the same cell while the deque is full.
- 641 keeps a head and a size and answers both inserts with one modulo, and 2073 queues positions and returns a survivor to the back until the timed buyer is done.
- A priority queue releases the smallest or the largest value first, and a heap keeps that promise by ordering the root alone.
- The parent of index i is (i - 1) / 2, an offer sifts up from the end of the block and a poll sifts the last value down from the root.
- On the fifth lesson six values fill a block of four cells, the fifth offer doubles it to eight, the min root answers one and the max root answers nine.
- The min heap drains one, two, three, five, eight, nine and the max heap drains the reverse, with four sifts up against three and fifteen comparisons in each.
- 2558 polls the largest pile and offers its square root back, and 1642 keeps the ladder climbs in a min heap and pays the smallest with bricks.
- A queue built from two stacks keeps its arrivals in one and its departures in the other, and a value is in exactly one of them.
- The giving stack is refilled only when it is empty, and the refill drains the whole taking stack so the oldest value reaches the top.
- On the sixth lesson three offers fill the inbox, the first poll turns three values over, the offer of four goes to the empty inbox, and the transfer count ends at four for four values.
- The counts are four offers, four polls, one peek and four transfers, with four pushes and four pops in each stack.
- 1003 removes `abc` from the top of a stack, and 2696 removes `AB` or `CD`, and both push each letter once and pop it at most once.
- A stack built on one queue rotates `size - 1` times on a pop, and a read rotates once more to put the value back.
- On the seventh lesson the peek costs three rotations, the first pop two, the second one and the last none, so five calls move seven values.
- The two-queue variant answers the same script with four moves, because it pays at the push instead of at the removal.
- 636 charges each gap in the log to the frame on top of the stack, and 1957 refuses a letter when the last two kept letters equal it.
- No amortised claim is made for rotation: a single pop is linear and a run of removals is quadratic.
- A stack reversal is two drains, and a recursive reversal is a dequeue, a smaller call and an enqueue after it.
- On the eighth lesson both ways read `5 4 3 2 1` and both count ten enqueues and five dequeues with a peak of five.
- The recursion's deepest call is five frames for five values, which is the depth cost the guide names.
- 486 answers a range from a smaller range with a memo, and 91 counts readings from an index with a memo.
- A line seeded with `1` produces the binary numbers in order by appending `0` and `1` to every value it takes.
- On the ninth lesson six numbers come out of thirteen enqueues and six dequeues, with seven values still waiting and a peak of seven.
- 752 walks lock codes one turn at a time with a seen set, and 338 fills each count from half of the number.
- A stream keeps a frequency array for the counts and a line for the order, and trims the front while its count is above one.
- On the tenth lesson six arrivals answer `a # b b c c` from three trims, with three characters still waiting and a peak of three.
- 2351 stops at the first letter whose count reaches two, and 2287 takes the smallest share of the letters the target needs.
- A window keeps a line of indexes whose values fall from front to back, and its front is the window's largest value.
- On the eleventh lesson eight values with a width of three answer `3 3 5 5 6 7` from seven drops, and `5 4 3 2 1` with a width of two answers `5 4 3 2` from three expiries.
- 853 counts the cars whose arrival time is later than the group ahead, and 1695 slides a window of distinct values with a running sum.
- Reversing the line's comparison turns the window maximum into a window minimum, and every step stays the same.
- On the twelfth lesson eight values with a width of three answer `-1 -3 -3 -3 3 3` from four drops and one expiry, and `1 2 3 4 5` with a width of two answers `1 2 3 4` from three expiries.
- 1984 sorts the scores and slides a window of `k`, and 2379 counts white blocks in a sliding window.
- A walk queues the frontier, marks a city as it is queued and gives each neighbour one more than the distance of the city that found it.
- On the thirteenth lesson seven cities and six roads give `0 1 1 2 3 -1 -1` from five enqueues, five dequeues, ten roads read and four layers, and the walk from city `5` reaches only `5` and `6`.
- 2492 keeps the smallest road in city 1's group, and 1466 counts the roads that point away from the capital.
- A level walk reads the queue's size at the top of each pass, and that number is the width of the row about to come out.
- On the fourteenth lesson seven nodes answer `3`, `9 20` and `15 7` from five enqueues, five dequeues, three rows and a widest row of two.
- A single node answers one row, a leaning chain answers three rows of one value each, and an empty tree answers no rows.
- 107 answers the rows from the leaves up, and 515 keeps the largest value of each row, starting its comparison from the smallest `int`.
- A walk can start from every source at once, and the first ring to reach a cell is the nearest one.
- On the fifteenth lesson nine fresh cells and two rotten ones answer two minutes from two sources, eleven enqueues, eleven dequeues, three layers and a widest layer of five.
- A grid with a walled-off fresh cell answers `-1`, a grid with no fresh cell answers `0`, and a grid with no rotten cell answers `-1`.
- 1162 queues every land cell and answers the last layer of water, and 934 floods one island and counts the water to the other.
- A distance in an unweighted graph is the layer a node comes out in, and the first node to reach it is the one that measured it.
- On the sixteenth lesson eight nodes and seven roads give `0 1 2 2 1 2 3 -1` from seven enqueues, seven dequeues, fourteen edges read and four layers, the path to `6` is `0 4 5 6`, and the node with no road is never queued.
- A node's predecessor is written at the same moment as its distance, and the path is that chain read back from the target and reversed.
- 1926 walks a maze one ring per step and never counts its entrance as an exit, and 433 walks the bank one letter at a time and refuses at once when the end gene is not in it.
- A schedule replays a clock over work, and the ticks in it always add up to the total burst of the jobs.
- On the seventeenth lesson four jobs of five, three, one and two ticks answer the order `2 3 1 0` from the line at ticks 5, 7, 10 and 11, and the order `1 2 0 3` from the priority queue at ticks 3, 4, 9 and 11, both in eleven ticks.
- The line reads seven offers, seven polls, three requeues and a peak of four, and the priority queue reads four offers, four polls, no requeues and a peak of four.
- A quantum past every burst gives a plain first-in first-out order, and a quantum of one gives every job a turn between every pair of slices.
- 2582 replays a fixed line that turns at both ends, and 1834 keeps the arrived tasks in a priority queue keyed by cost and never interrupts one it has started.
- Pushing a free road at the back of the deque, which is a breadth-first walk and reports a distance that is too large.
- Marking a node or a cell as settled when it is queued, so a free road that arrives later is thrown away.
- Reading a distance when the node is pushed instead of when it is taken, which can report a cost that a free step would have lowered.
- Keeping the tank across a reset, which carries a deficit into a tour that has already started somewhere else.
- Dropping the front of the window without taking its net back out of the tank, which leaves the window and the balance disagreeing.
- Testing the window's width before its drops, which reports a tour that is not yet solvent.
- Storing values in the heap rather than run indexes, so the run a value came from is lost.
- Comparing two heads without the run's index, so equal values leave in an order the heap happens to hold.
- Offering a run whose cursor is spent, which puts the largest int at the root and stalls the merge.
- A road costs nothing or one, so the frontier is a deque: a free step joins the front and a paid step joins the back.
- The deque holds two costs at a time, which is why its pops never fall back and the first pop of a node is final.
- On the eighteenth lesson six nodes and seven roads give the costs `0 0 0 1 1 2` in the order `0 1 2 4 3 5`, from three front pushes, four back pushes, seven pops, one of them stale, six free road ends and eight paid ones.
- A node behind no road keeps the largest `int`, and a plain sweep over the same roads gives the same six costs.
- 1368 charges nothing for a sign's own direction and one for the other three, and 2290 charges the cell a move enters.
- A prefix of a ring that runs dry rules out every start inside it, so the candidate start moves to the stop after the one that broke the tank.
- On the nineteenth lesson four stops of petrol `4 6 7 4` against cost `6 5 3 5` answer start `1`, from two starts, four steps and one reset, and from five offers, one drop and a peak window of four.
- A ring whose nets total less than zero has no start, and a ring where every stop breaks even starts at the first stop.
- 1184 answers the shorter of an arc and the total less that arc, and 1326 answers the fewest reaches that carry the covered point to the end of the garden.
- A heap of run indexes ordered by each run's head merges sorted runs, with one entry per run and a logarithm of the runs per value.
- On the twentieth lesson four runs of three, three, three and two numbers merge to `0 1 2 3 4 5 6 7 8 9 10` from eleven offers, eleven polls, twenty-nine comparisons and a peak of four.
- A run with no head is never offered, and two equal heads leave in run order.
- 1985 keeps the k largest numbers in a heap compared by length then text, and 1705 eats from the batch that rots soonest.
