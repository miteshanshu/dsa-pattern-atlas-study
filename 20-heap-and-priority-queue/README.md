# Heap & Priority Queue: the smallest value at the front, and nothing else in order

[Repository root](../README.md) | Source inventory

## What this topic covers

This chapter reads the heap, which is the structure that answers one question well: what is the smallest value right now. The tree is complete, so an array holds it with no gaps, and the rule is one comparison per edge, every parent no larger than either of its children. The chapter follows the source's twenty one rows in order, from the invariant itself through insertion, deletion, the bottom-up build and the sort, and then the problems that read the front of the heap: the kth largest, the k closest, the merge of many sorted streams, the median of a stream, and the schedules that are greedy over a heap.

The first row states the invariant and the repair that keeps it. The lesson array is the chapter's lesson tree written in level order, 50, 30, 70, 20, 40, 60, 80, and it breaks the rule at index 1 because 30 sits under 50. One repair from the root makes four comparisons and two swaps and gives 30, 20, 70, 50, 40, 60, 80, which is still not a heap, because the value that reached index 1 is 20 and its parent is 30. An array with a single break is repaired whole: 30, 10, 20, 40, 50 becomes 10, 30, 20, 40, 50 in one swap. A value that walks two levels costs two swaps, and a repair on an array that is already a heap makes no swap at all, which is what makes the same method safe on every node. The practice is 2336, which keeps the values that came back in a heap, and 1962, which keeps the piles in a heap of the largest. Heap Invariant and Heapify are new to the atlas, so the row writes patterns/heap-invariant-and-heapify.md with a compiled template. The second row reads the same structure in the other direction: a max heap is the same array with one word changed, every parent no smaller than its children, so the largest value sits at the front and nothing about the shape or the indexes moves. The same lesson array, 50, 30, 70, 20, 40, 60, 80, breaks the max rule at index 2 because its parent is 50 and it holds 70, while it broke the min rule at index 1, and one repair from the root makes four comparisons and two swaps and gives 70, 30, 80, 20, 40, 60, 50, which is still not a heap. A single break is repaired whole in one swap, a value that walks two levels costs two swaps, and a repair on a max heap makes none. The practice is 1338, which keeps the counts of the values in a max heap, and 1405, which keeps the letters left in one; both are free and both are Medium. The third row adds a value instead of repairing an array: the new value goes into the next free slot, which is always a leaf, and walks up while its parent is larger. The seven lesson values pushed one at a time cost no comparison for the first, one per level for the rest, and the smallest possible value walks every level of a heap of seven in three comparisons and three swaps. An equal parent stops the walk one swap early, because the rule allows equal values, and the array grows by doubling when it fills, which keeps the average push constant. The practice is 2208, which halves the largest value until half the total is gone, and 3264, which multiplies the smallest value k times and needs the index to travel with it; both are free, one Medium and one Easy. Sift Up is new to the atlas, so the row writes patterns/sift-up.md with a compiled template. The fourth row takes a value away instead of adding one: the smallest value leaves from index zero, the last value fills the hole so the tree stays complete with one fewer node, and that value walks down because it can only be too large for its new place. Emptying the heap the third row built gives 20, 30, 40, 50, 60, 70 and 80 in order, with four comparisons and two swaps for the first two removals and nothing at all for the last two, and a pair needs no comparison because a node with no children is already in order. The practice is 2542, which keeps k values and drops the smallest, and 857, which keeps k qualities and drops the largest; both are free, one Medium and one Hard. Sift Down is new to the atlas, so the row writes patterns/sift-down.md with a compiled template. The fifth row builds a heap from an array instead of adding to one: the second half of the array holds only leaves, so repairing the nodes before it from the last to the first meets only subtrees that are already heaps, and one pass is enough. Seven values need three repairs, and the descending array 80, 70, 60, 50, 40, 30, 20 and the mixed 50, 30, 70, 20, 40, 60, 80 both cost eight comparisons and four swaps, because the work depends on the shape and not on the order of the values. A second build of the same array makes six comparisons and no swap, a single value needs no repair, and on a thousand random values the build makes 1878 comparisons and 741 swaps where pushing every value makes 2244 and 1249. The practice is 1054, which builds a heap of counts, and 2406, which builds a heap of end times; both are free and both are Medium. Bottom-Up Heapify is new to the atlas, so the row writes patterns/bottom-up-heapify.md with a compiled template. The sixth row sorts an array with the structure instead of asking it questions: a max heap is built over the whole array, and then the top value is swapped to the last place of the heap and the root is repaired over the shorter heap, which puts one more value in its final place each time. The descending array 80, 70, 60, 50, 40, 30, 20 is already a max heap, so its build makes six comparisons and no swap and its extraction makes twelve comparisons and eleven swaps; the mixed array costs eight and four to build and ten and eleven to extract, and the ascending array costs the most of the three at twenty one comparisons and sixteen swaps, because it is a min heap and its values travel furthest. On a thousand random values the build makes 1928 comparisons and 787 swaps and the extraction 15030 and 8360, which is 16958 comparisons in all, under twice the count times its logarithm at 19931. The practice is 1636, which orders the distinct values by count, and 692, which takes the k most frequent words; both are free, one Easy and one Medium. Heap Sort is new to the atlas, so the row writes patterns/heap-sort.md with a compiled template. The seventh row asks for one value instead of the whole order: the kth largest is the smallest of the k largest values, so a min heap of exactly k values answers it at its root, and a partition answers it without a heap by keeping only the side of the pivot that holds the wanted place. On the six-value lesson array 3, 2, 1, 5, 6, 4 with a k of two the heap answers 5 in seven comparisons and three swaps where the partition answers 5 in twelve and seven, and a k of one makes no swap at all in the heap because the largest value only ever replaces the root. On a thousand random values with a k of ten the answer is 9859 and the heap makes 1194 comparisons and 83 swaps where the partition makes 2574 and 997, which is the reading a tiny k favours. The practice is 1471, which selects the centre of the array and then keeps the k strongest values, and 2099, which keeps the k largest values with the places they came from; both are free, one Medium and one Easy. Min Heap of Size K and Quickselect are new to the atlas, so the row writes patterns/kth-largest-selection.md with a compiled template. The eighth row is the seventh with every comparison turned round: the kth smallest is the largest of the k smallest values, so a max heap of exactly k values answers it at its root, and the partition reading does not change at all. On the six-value lesson array 3, 2, 1, 5, 6, 4 with a k of two the heap answers 2 in six comparisons and one swap where the partition answers 2 in eleven and seven, a k of one makes no swap in the heap, and a k of six fills the heap before it can drop anything. On a thousand random values with a k of ten the answer is 110 and the heap makes 1214 comparisons and 101 swaps where the partition makes 2571 and 1546. The practice is 378, which reads a sorted matrix as a stream and keeps the k smallest values, and 462, which selects the median and adds the distances to it; both are free and both are Medium. Max Heap of Size K is new to the atlas, so the row writes patterns/max-heap-of-size-k.md with a compiled template, and Quickselect reuses the guide the row before it wrote. The ninth row asks which values appear most often, so it counts first and orders the counts second. A min heap of size k over the counts keeps the k strongest and drops the rest at one comparison each, and a bucket array indexed by count places every value at the address of its own count and needs no comparison at all. On the lesson array 1, 1, 1, 2, 2, 3 with a k of two both readings answer 1 and 2, the heap in two comparisons and five moves and the buckets in five moves, and a tie between counts puts the smaller value first in both. On a thousand values drawn from two hundred with a k of ten the heap makes 339 comparisons and 111 moves where the buckets make 207 moves and no comparison, and both answer with the same ten values. The practice is 1481, which removes the cheapest whole counts from a bucket array, and 2190, which counts the values that follow a key and keeps the largest count; both are free, one Medium and one Easy. Frequency Map + Heap and Bucket Sorting are new to the atlas, so the row writes patterns/top-k-by-frequency.md with a compiled template. The tenth row asks for the k nearest points, which are the k smallest distances, so a max heap of exactly k points answers it with the furthest keeper at its root and a partition answers it by keeping only the near side. On the three lesson points with squared distances 10, 8 and 50 the nearest is the second, and both readings choose it: the heap in two comparisons and two swaps and the partition in four and three. Equal distances keep the earlier point, because a later point with the same distance is not nearer than the root. On a thousand random points with a k of ten the heap makes 1270 comparisons and 185 swaps where the partition makes 1451 and 443. The practice is 1642, which promises the ladders to the largest climbs in a min heap, and 630, which drops the longest course from a max heap when the total passes the last day; both are free, one Medium and one Hard, and both use the reading with a key that is not a distance. Bounded Max Heap is new to the atlas, so the row writes patterns/bounded-max-heap.md with a compiled template, and Quickselect reuses the guide the seventh row wrote. The eleventh row merges many sorted lists, and because every list is already sorted the smallest value not yet taken is the front of one of them, so a min heap holds one cursor per list and takes each value in one read. On the three lesson lists 1, 4, 7 and 2, 5, 8 and 3, 6, 9 the merge comes out as 1 to 9 in fifteen comparisons and nine heap steps, a single list costs no comparison at all, four lists with two of them empty cost three comparisons, and two lists with repeated values keep every repeat. On a thousand values in eight lists of 125 the heap makes 4005 comparisons where merging two at a time touches 4375 values, and the gap grows with the number of lists. The practice is 21, which merges two linked lists by relinking them, and 313, which reads one sorted stream per prime; both are free, one Easy and one Medium. Min Heap + K-Way Merge is new to the atlas, so the row writes patterns/k-way-merge-by-heap.md with a compiled template. The twelfth row merges sorted arrays that are all in memory, so it can keep one cursor per array in a min heap or merge the arrays in pairs round by round. On the three lesson arrays 1, 4, 7 and 2, 5, 8 and 3, 6, 9 the heap costs fifteen comparisons and nine heap steps and the tournament costs thirteen, a single array costs neither reading a comparison, and two arrays with repeated values keep every repeat. On a thousand values in eight arrays of 125 the heap makes 3948 comparisons and the tournament 2985, because a value is compared once per round rather than once per heap level, which is what separates this row from the eleventh. The practice is 88, which fills the room at the end of the first array from the back, and 373, which reads one sorted stream per place of the first array; both are free, one Easy and one Medium. Min Heap already has a guide, so the row reuses patterns/one-head-per-source.md from chapter 07 and writes no guide of its own. The thirteenth row keeps the median of a stream with two heaps facing each other: a max heap of the smaller half and a min heap of the larger half, balanced to differ by one at most, so the median is a front or the mean of the two fronts. Five ascending adds cost eleven pushes and six moves and five descending adds cost seven and two, while a single sorted array shifts ten places on the descending run and none on the ascending one. On a thousand random values the heaps made 2002 pushes and 1002 moves where the sorted array shifted 247703 places, and both readings agreed on the median after every add. The practice is 295, the median after every add, and 1882, which keeps free servers and busy servers in two heaps; both are free, one Hard and one Medium. Two Heaps is new to the atlas, so the row writes patterns/two-heaps-facing.md with a compiled template. The fourteenth row slides a window over a stream, so one value enters and one leaves on every step, and a heap cannot lose a value from its middle: the value that leaves is marked as delayed and thrown away only when it reaches a front. On the lesson window of 1, 3, -1, -3, 5, 3, 6, 7 with a window of three the medians are 1, -1, -1, 3, 5 and 6, with twelve pushes, four moves and four skips, and the window of one skips on every removal. On a thousand values with a window of fifty the heaps made 1976 pushes, 976 moves and 279 skips, and every median matched the sorted slice of the same window. The trap of the row is that the two halves must be counted without their own marks, or the median is read from the wrong side of the middle. The practice is 480, the sliding median itself, and 1172, which keeps stacks with room and stacks holding plates in two heaps; both are free and both are Hard. Two Heaps + Lazy Deletion already has a guide, so the row reuses patterns/two-heaps-lazy-deletion.md from chapter 10 and writes no guide of its own. The fifteenth row rearranges a string so that no two neighbours are equal, and the whole problem is the most frequent character: a max heap takes it each round, holds it out of the next round so it cannot be placed twice in a row, and the arrangement is refused when a count passes the ceiling of half. On the lesson strings aab arranges as aba in three pops, one push and one hold, vvvlo as vlvov in five, two and two, aaab is refused before any placement, and a thousand characters over twenty six letters cost 1000 pops, 974 pushes and 974 holds. The second reading needs no heap at all: it lays the characters out by count into the even places and then the odd places, and both readings give the same text on every input. The practice is 767, the rearrangement itself, and 984, which keeps three letters from standing together; both are free and both are Medium. Max Heap + Greedy is new to the atlas, so the row writes patterns/max-heap-greedy-refill.md with a compiled template. The sixteenth row schedules tasks under a cooldown: the most frequent task decides the length, a max heap with a cooldown queue places the most frequent allowed task each interval and idles only when the queue is the only thing left, and the length can also be read off the counts as the largest count minus one times the cooldown plus one, plus one for every task that shares that count. Three As and three Bs with a cooldown of two take eight intervals and idle twice, the same tasks with a cooldown of three take ten, five copies of one task with a cooldown of two take thirteen, and a thousand tasks over twenty six letters with a cooldown of seven take 1000 intervals with no idle and 974 waits. The practice is 621, the schedule itself, and 1953, which stops a run when one project outruns the rest; both are free and both are Medium. Max Heap + Cooldown Queue and Frequency Greedy are both new to the atlas, so the row writes patterns/max-heap-cooldown-queue.md and patterns/frequency-greedy.md with compiled templates. The seventeenth row joins ropes at the least total cost, and the whole reading is that the two shortest ropes are joined first: an early join pays for its rope again, so short ropes go deepest. On the lesson ropes 4, 3, 2 and 6 the joins are 2 plus 3, then 4 plus 5, then 6 plus 9, which costs 29; 1 to 5 costs 33, the uneven ropes 8, 4, 6 and 12 cost 58, two equal ropes cost 10, and a thousand ropes cost 484711 in 999 joins with 1998 pops and 998 pushes. The second reading needs no heap: sort once, keep the unjoined ropes and the joined ropes in two increasing queues, and take the two shortest from their fronts, which charges the same total. The practice is 3066, which joins the two smallest values each operation, and 2233, which raises the smallest value; both are free and both are Medium, and the connect-ropes problem itself is premium. Min Heap + Greedy is new to the atlas, so the row writes patterns/min-heap-greedy-merge.md with a compiled template. The eighteenth row sorts an array in which every value is at most k places from where it belongs, and the whole reading is the window: once the reader has seen k plus one values, nothing further ahead can be smaller than the smallest of them, so a min heap of that size always has the next output at its front. On the lesson values 3, 4, 2, 6, 5 and 8 with a k of two the window never holds more than three values and the output is 2 to 8 in order, while the insertion reading, which never walks back more than k places, made 7 comparisons and 3 swaps. On a thousand values with a k of fifty the window held 51 values, the heap made 1000 pops and 1000 pushes, and the insertion reading made 9864 comparisons and 8868 swaps. The practice is 264, which writes out a heap frontier in order, and 1353, which attends the event that ends soonest; both are free and both are Medium. Min Heap of Size K+1 is new to the atlas, so the row writes patterns/min-heap-of-size-k-plus-one.md with a compiled template. The nineteenth row finds the narrowest range that holds one number from every list, and the whole reading is a heap of the list heads with a running maximum: the range from the heap front to the largest head reached always covers every list, so each round measures it and then advances the list that holds the front. On the lesson lists the answer is 20 to 24, reached in 9 pops and 11 pushes, and five lists of two hundred values gave a width of 2 under both readings. The second reading needs no heap: pair every number with its list, sort the pairs, and slide a window that covers all the lists. The practice is 2462, which hires the cheaper end of the candidates, and 1942, which frees chairs and takes the smallest; both are free and both are Medium. Min Heap + Running Maximum is new to the atlas, so the row writes patterns/min-heap-running-maximum.md with a compiled template. The twentieth row funds at most k projects, where a project needs some capital to start and adds its profit once it is finished, and the whole reading is a sort by the capital needed with a max heap of the profits that are affordable. The sort makes the affordable projects a prefix, the pointer pushes each project exactly once, the heap front is the largest profit in that prefix, and funding it can only make more projects affordable, so the reading never reconsiders a project. On the lesson cases the capital goes from 0 to 4 in two rounds and from 0 to 6 in three, and a thousand projects with 200 rounds end at 8948 after 1000 pushes and 200 pops. The second reading needs no heap: each round it scans every project for the best affordable one that has not been funded, which on the thousand-project run looked at 200000 projects. The practice is 1383, which sorts by efficiency and keeps the k largest speeds, and 2402, which sorts by start time and keeps free rooms and busy rooms in two heaps; both are free and both are Hard. Sorting + Max Heap is new to the atlas, so the row writes patterns/sorting-max-heap.md with a compiled template. The twenty-first row counts how many rooms a list of meetings needs, and the whole reading is a sort by start with a min heap of the times the rooms in use become free. Every room whose end has been reached is freed before the next meeting starts, so the size of the heap is the rooms busy at that moment and the largest size is the answer; an end at or before a start frees the room, which is why two meetings that touch share one room. On the lesson cases three overlapping meetings need 2 rooms with 3 pushes and 1 pop, and a thousand meetings need 26 rooms with 1000 pushes and 993 pops. The second reading needs no heap: the starts and the ends are sorted apart and swept with two pointers, which looked at 1993 starts and ends on the thousand-meeting run. The practice is 1851, which answers each query with the smallest interval still open, and 1094, which drops passengers before they board at the same place; both are free, one Hard and one Medium. Min Heap + Interval Sorting is new to the atlas, so the row writes patterns/min-heap-interval-sorting.md with a compiled template. All of that is locally reviewed here, and chapter 20 is complete: all twenty one of its source rows are locally reviewed.

## Why it matters and where it appears

A heap is the structure behind a priority queue, and a priority queue is what a scheduler, a shortest path and a merge of many streams are built on. It is also the cheapest way to keep the k largest values of a stream, because a heap of k values throws away everything that cannot be in the answer. The invariant is worth knowing on its own: it is the smallest promise a tree can make that still lets a value be found without a search.

## Prerequisites

- The array form of a complete tree: index i has its children at 2i+1 and 2i+2 and its parent at (i-1)/2.
- The comparison of two values, which the whole chapter is written in.
- The height of a complete tree, which is the logarithm of its count.
- The exchange argument, which is how the greedy readings of this chapter are proved.

## Fundamental concepts and terminology

| Term | What it means |
| --- | --- |
| Heap invariant | every parent is no larger than either of its children |
| Complete tree | every level is full except the last, which fills from the left |
| Sift down | a repair that walks a value from a node towards the leaves |
| Sift up | a repair that walks a value from a node towards the root |
| Heapify | repairing one node, or repairing every node from the bottom up |
| Priority queue | a heap used through an interface that only offers the front |
| Max heap | the same array with every parent no smaller than its children |
| Mirror | the reading of a max heap as a min heap with the comparisons turned round |
| Sift up | a repair that walks a value from a node towards the root |
| Growth | the copy of the array into twice the room, which keeps the average push constant |
| Sift down | a repair that walks a value from a node towards the leaves |
| Heap sort | a heap built once and then emptied, which gives the values in order |
| Bottom-up build | repairing every node that has a child, from the last to the first |
| Leaf | a node with no children, which is a heap of one |
| Extraction | the swap of the top with the last value of the heap, then one repair down the root |
| Sorted tail | the values the extraction has placed, which the heap never reads again |
| Bounded heap | a heap that holds only the k values worth keeping, so its root is the kth of them |
| Partition | the rearrangement that puts a pivot where it belongs in sorted order |
| Bounded max heap | a heap that holds the k smallest values, so its root is the kth smallest |
| Median | the value at the middle place of the sorted order, which is the cheapest meeting point |
| Frequency map | a map from value to how often it appears, which is what a counting question works on |
| Bucket array | an array indexed by count, which orders whole counts without comparing them |
| Key | the number a bounded heap compares, which need not be the value itself |
| Squared distance | the sum of the squared coordinates, which orders points as the distance does |
| Cursor | the place in a sorted list that its front comes from |
| Stream | one sorted list read from its front, which is what a k-way merge joins |
| Tournament | the merge of arrays in pairs, which halves their number every round |
| Two heaps facing | a max heap of the smaller half and a min heap of the larger half |
| Delayed removal | a mark left in a heap for a value that has left the window |
| Hold | a character kept out of the next round so it cannot be placed twice in a row |
| Cooldown | the intervals a task must sit out before it can run again |
| Cooldown queue | the tasks waiting out a cooldown, released when their interval comes |
| Join cost | what two items cost to join, which is their sum |
| Joined queue | the joins so far, which stay increasing because a sum is never smaller than its parts |
| Window | the next k plus one values, which hold everything that could still come next |
| Bounded insertion | an insertion sort that never walks back more than k places |
| Running maximum | the largest head any list has reached, which is the top of the range |
| Covering window | a slice of the sorted values that holds at least one value from every list |
| Affordable | a project whose required capital is no larger than the capital in hand |
| Round | one project funded, which is one pop from the heap |
| Pointer | the place in the capital-sorted order that the reading has reached |
| Peak | the largest number of intervals in progress at one moment |
| Sweep | walking sorted starts and ends with two pointers |
| Boundary | a moment where one interval ends and another starts |

## Complete source-order subtopic index

1. [Min Heap](notes/01-min-heap.md). Locally reviewed teaching and code. Mapped technique: [Heap Invariant and Heapify](../patterns/heap-invariant-and-heapify.md); [Heap Invariant](../patterns/heap-invariant-and-heapify.md); [Heapify](../patterns/heap-invariant-and-heapify.md).
2. [Max Heap](notes/02-max-heap.md). Locally reviewed teaching and code. Mapped technique: [Heap Invariant and Heapify](../patterns/heap-invariant-and-heapify.md); [Heap Invariant](../patterns/heap-invariant-and-heapify.md); [Heapify](../patterns/heap-invariant-and-heapify.md).
3. [Heap Insertion](notes/03-heap-insertion.md). Locally reviewed teaching and code. Mapped technique: [Sift Up](../patterns/sift-up.md).
4. [Heap Deletion](notes/04-heap-deletion.md). Locally reviewed teaching and code. Mapped technique: [Sift Down](../patterns/sift-down.md).
5. [Build Heap](notes/05-build-heap.md). Locally reviewed teaching and code. Mapped technique: [Bottom-Up Heapify](../patterns/bottom-up-heapify.md).
6. [Heap Sort](notes/06-heap-sort.md). Locally reviewed teaching and code. Mapped technique: [Heap Sort](../patterns/heap-sort.md).
7. [Kth Largest Element](notes/07-kth-largest-element.md). Locally reviewed teaching and code. Mapped technique: [Kth Largest Selection](../patterns/kth-largest-selection.md); [Kth Largest Selection](../patterns/kth-largest-selection.md).
8. [Kth Smallest Element](notes/08-kth-smallest-element.md). Locally reviewed teaching and code. Mapped technique: [Max Heap of Size K](../patterns/max-heap-of-size-k.md); [Kth Largest Selection](../patterns/kth-largest-selection.md).
9. [Top K Frequent Elements](notes/09-top-k-frequent-elements.md). Locally reviewed teaching and code. Mapped technique: [Top K by Frequency](../patterns/top-k-by-frequency.md); [Top K by Frequency](../patterns/top-k-by-frequency.md).
10. [K Closest Points](notes/10-k-closest-points.md). Locally reviewed teaching and code. Mapped technique: [Bounded Max Heap](../patterns/bounded-max-heap.md); [Kth Largest Selection](../patterns/kth-largest-selection.md).
11. [Merge K Sorted Lists](notes/11-merge-k-sorted-lists.md). Locally reviewed teaching and code. Mapped technique: [Min Heap + K-Way Merge](../patterns/k-way-merge-by-heap.md).
12. [Merge K Sorted Arrays](notes/12-merge-k-sorted-arrays.md). Locally reviewed teaching and code. Mapped technique: [Min Heap](../07-sorting-algorithms/patterns/one-head-per-source.md).
13. [Find Median From Data Stream](notes/13-find-median-from-data-stream.md). Locally reviewed teaching and code. Mapped technique: [Two Heaps](../patterns/two-heaps-facing.md).
14. [Sliding Window Median](notes/14-sliding-window-median.md). Locally reviewed teaching and code. Mapped technique: [Two Heaps + Lazy Deletion](../patterns/two-heaps-lazy-deletion.md).
15. [Reorganise String](notes/15-reorganise-string.md). Locally reviewed teaching and code. Mapped technique: [Max Heap + Greedy](../patterns/max-heap-greedy-refill.md).
16. [Task Scheduler](notes/16-task-scheduler.md). Locally reviewed teaching and code. Mapped techniques: [Max Heap + Cooldown Queue](../patterns/max-heap-cooldown-queue.md) and [Frequency Greedy](../patterns/frequency-greedy.md).
17. [Minimum Cost to Connect Ropes](notes/17-minimum-cost-to-connect-ropes.md). Locally reviewed teaching and code. Mapped technique: [Min Heap + Greedy](../patterns/min-heap-greedy-merge.md).
18. [Sort K-Sorted Array](notes/18-sort-k-sorted-array.md). Locally reviewed teaching and code. Mapped technique: [Min Heap of Size K+1](../patterns/min-heap-of-size-k-plus-one.md).
19. [Smallest Range Covering K Lists](notes/19-smallest-range-covering-k-lists.md). Locally reviewed teaching and code. Mapped technique: [Min Heap + Running Maximum](../patterns/min-heap-running-maximum.md).
20. [IPO / Project Selection](notes/20-ipo-project-selection.md). Locally reviewed teaching and code. Mapped technique: [Sorting + Max Heap](../patterns/sorting-max-heap.md).
21. [Meeting Rooms II](notes/21-meeting-rooms-ii.md). Locally reviewed teaching and code. Mapped technique: [Min Heap + Interval Sorting](../patterns/min-heap-interval-sorting.md).

## Important algorithms and recognition

- The rule is one comparison per edge, so a parent is compared with its children and never with its sibling.
- A repair walks one path, so it costs the height and it touches nothing else.
- A repair on a heap changes nothing, which is what makes the bottom-up build one pass over half the array.
- The front of the heap is the answer to every question this chapter asks, and the rest of the array is not in order.
- A heap of k values answers the k largest by throwing away every value that cannot be in the answer.
- Two heaps facing each other keep a stream split around its median.
- A heap of the fronts of many sorted streams merges them without sorting anything again.
- The direction of the rule decides which end is constant and which end costs a scan.
- The shape of a complete tree does not depend on the direction, so the indexes are shared.
- The k largest values are kept in a min heap of k, because the smallest of those k is the one to beat.
- A new value is always a leaf, so only its path to the root can break the rule.
- An equal parent is already in order, so the walk stops on equality rather than on being strictly smaller.
- A push costs the logarithm of the count, and the doubling of the array keeps the average constant.
- A removal fills the hole at the root with the last value, which is the only way to keep the shape.
- The value that fills the root can only be too large, so a removal never needs the walk up.
- Emptying a heap costs the count times the logarithm and gives the values in order.
- The nodes after the middle of the array are leaves, so the build starts at the middle minus one.
- The build runs backwards so that every repair meets subtrees that are already heaps.
- The build's total work is bounded by the count, and the gap over pushing every value grows with the count.
- An extraction puts the largest value of the heap in its final place, so the sort needs no second array.
- The heap shrinks by one on every extraction, and the values placed at the back are never read again.
- A max heap sorts from smallest to largest and a min heap from largest to smallest, which is one comparison apart.
- The order of the input changes the build and the extraction, but neither order leaves the logarithm bound.
- The kth largest value is the smallest of the k largest, so a bounded heap is a min heap.
- A value no larger than the root of a bounded heap cannot belong to the answer, so it costs one comparison.
- A partition tells which side holds the wanted place, and only that side is partitioned again.
- A small k favours the bounded heap, and one answer from an array in memory favours the partition.
- The kth smallest value is the largest of the k smallest, so its bounded heap is a max heap.
- The kth largest and the kth smallest differ by one comparison and nothing else.
- The median is a selection, because the middle place is known before any value is compared.
- Moving every value to the median costs the sum of the distances, which no other target beats.
- A counting question works on the counts, so the order of the input carries no information.
- A count is a small whole number bounded by the length, so it can be an index instead of a comparison.
- The bucket reading trades one slot per possible count for the comparisons the heap pays.
- A removal problem takes a value whole or not at all, because a partial value leaves the count of distinct values unchanged.
- A question about the k nearest is a question about the k smallest distances, so its bounded heap is a max heap.
- The key of a bounded heap can be a climb or a length, and only the comparison changes.
- A partition promises which items are in the answer, not the order inside it.
- A later item with a key equal to the root is not better, so it is dropped and the earlier item stays.

## Related patterns and comparisons

- [Min Heap with a Running Maximum](../patterns/min-heap-running-maximum.md) is the guide the nineteenth row writes, for the range measured from the front to the largest head.
- [Min Heap of Size K Plus One](../patterns/min-heap-of-size-k-plus-one.md) is the guide the eighteenth row writes, for the window that holds the next values.
- [Min Heap with a Greedy Merge](../patterns/min-heap-greedy-merge.md) is the guide the seventeenth row writes, for the two shortest items joined first.
- [Max Heap with a Cooldown Queue](../patterns/max-heap-cooldown-queue.md) is the guide the sixteenth row writes, for the most frequent item run now and queued until its cooldown ends.
- [Frequency Greedy](../patterns/frequency-greedy.md) is the second guide the sixteenth row writes, for the length read off the largest count alone.
- [Max Heap with a Greedy Refill](../patterns/max-heap-greedy-refill.md) is the guide the fifteenth row writes, for the most frequent item taken first and held for one round.
- [Two Heaps Facing Each Other](../patterns/two-heaps-facing.md) is the guide the thirteenth row writes, for the max heap and min heap that hold the two halves of a stream.
- [K-Way Merge by Heap](../patterns/k-way-merge-by-heap.md) is the guide the eleventh row writes, for one cursor per sorted list in a min heap.
- [Bounded Max Heap](../patterns/bounded-max-heap.md) is the guide the tenth row writes, for the heap that keeps the k smallest of any key.
- [Top K by Frequency](../patterns/top-k-by-frequency.md) is the guide the ninth row writes, for the frequency map, the bounded heap over counts and the bucket array.
- [Max Heap of Size K](../patterns/max-heap-of-size-k.md) is the guide the eighth row writes, for the mirror heap that answers the kth smallest.
- [Kth Largest Selection](../patterns/kth-largest-selection.md) is the guide the seventh row writes, for the bounded heap and the partition that answer the same question.
- [Heap Sort](../patterns/heap-sort.md) is the guide the sixth row writes, for the build and the extraction that sort an array in place.
- [Heap Invariant and Heapify](../patterns/heap-invariant-and-heapify.md) is the guide the first row writes and the second row reuses, for the rule, the array indexes and the repair down a path.
- [Bottom-Up Heapify](../patterns/bottom-up-heapify.md) is the guide the fifth row writes, for the one pass that turns an array into a heap.
- [Sift Down](../patterns/sift-down.md) is the guide the fourth row writes, for the walk that carries the last value down from the root.
- [Sift Up](../patterns/sift-up.md) is the guide the third row writes, for the walk that carries a new value up to its place.
- [Ordering Invariant](../patterns/ordering-invariant.md) is the search-tree rule of the previous chapter, which orders every pair where a heap orders only the edges.
- [Ordered Traversal](../patterns/ordered-traversal.md) is the walk that reads a search tree sorted, which a heap does not offer.
- [Recursive DFS](../patterns/recursive-dfs.md) is the shape the previous chapter's walks use, and a heap needs none of it.
- [Binary Search Sorted Space](../patterns/binary-search-sorted-space.md) is the other way to find a value in order, which a heap replaces when the values keep changing.

## Available Java implementations and tests

- [MinHeap](src/main/java/atlas/athp/MinHeap.java) is the first row's reading: the array form, the invariant check with its first break, and the repair with its comparisons and swaps. [HeapDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/HeapDemo.java) prints the lesson array, the array that is already a heap, the array with one break, the value that walks two levels, a leaf, the indexes and both practice readings.
- [Q2336](src/main/java/atlas/athp/Q2336.java) keeps the values that came back in a min heap, and [Q1962](src/main/java/atlas/athp/Q1962.java) keeps the piles in a heap of the largest.
- [MaxHeap](src/main/java/atlas/athp/MaxHeap.java) is the second row's reading: the same array with the comparisons turned round, the check for a parent smaller than its child, and the repair that moves the largest of three. [MaxHeapDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/MaxHeapDemo.java) prints the lesson array in the other direction, the array that is already a max heap, the single break, the value that walks two levels and both practice readings.
- [Q1338](src/main/java/atlas/athp/Q1338.java) keeps the counts of the values in a max heap, and [Q1405](src/main/java/atlas/athp/Q1405.java) keeps the letters left in one.
- [HeapInsert](src/main/java/atlas/athp/HeapInsert.java) is the third row's reading: a heap that grows one value at a time, with the walk up and its comparisons and swaps. [InsertDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/InsertDemo.java) prints the seven pushes, the smallest push, the equal push and both practice readings.
- [Q2208](src/main/java/atlas/athp/Q2208.java) halves the largest value until half the total is gone, and [Q3264](src/main/java/atlas/athp/Q3264.java) multiplies the smallest value k times with its index carried along.
- [HeapDelete](src/main/java/atlas/athp/HeapDelete.java) is the fourth row's reading: a heap that gives its front away, with the removal and its counts. [DeleteDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/DeleteDemo.java) prints the emptying of the heap the third row built, the pair, the single value and both practice readings.
- [Q2542](src/main/java/atlas/athp/Q2542.java) keeps the k largest first values in a heap that drops its smallest, and [Q857](src/main/java/atlas/athp/Q857.java) keeps the k smallest qualities in one that drops its largest.
- [HeapBuild](src/main/java/atlas/athp/HeapBuild.java) is the fifth row's reading: the bottom-up build with its repairs, comparisons and swaps, and the first index it repairs. [BuildDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/BuildDemo.java) prints the descending array, the mixed array, the single value, the empty array and both practice readings.
- [Q1054](src/main/java/atlas/athp/Q1054.java) builds a heap of the barcode counts, and [Q2406](src/main/java/atlas/athp/Q2406.java) builds a heap of the interval end times.
- [HeapSort](src/main/java/atlas/athp/HeapSort.java) is the sixth row's reading: the build and the extraction with their comparisons and swaps, and the first index it repairs. [SortDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/SortDemo.java) prints three orders of the seven values, the repeated values, the single value, the empty array, the thousand-value run and both practice readings.
- [Q1636](src/main/java/atlas/athp/Q1636.java) orders the distinct values by count in a heap, and [Q692](src/main/java/atlas/athp/Q692.java) takes the k most frequent words from one.
- [KthLargest](src/main/java/atlas/athp/KthLargest.java) is the seventh row's reading: the bounded heap and the partition, each with its comparisons and swaps. [SelectDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/SelectDemo.java) prints the lesson array at three values of k, the repeated values, the single value, the thousand-value run and both practice readings.
- [Q1471](src/main/java/atlas/athp/Q1471.java) selects the centre and keeps the k strongest values, and [Q2099](src/main/java/atlas/athp/Q2099.java) keeps the k largest values with their places.
- [KthSmallest](src/main/java/atlas/athp/KthSmallest.java) is the eighth row's reading: the bounded max heap and the partition, each with its comparisons and swaps. [SmallDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/SmallDemo.java) prints the lesson array at three values of k, the repeated values, the single value, the thousand-value run and both practice readings.
- [Q378](src/main/java/atlas/athp/Q378.java) reads a sorted matrix as a stream into a max heap of size k, and [Q462](src/main/java/atlas/athp/Q462.java) selects the median and adds the distances.
- [TopFrequent](src/main/java/atlas/athp/TopFrequent.java) is the ninth row's reading: the bounded heap over the counts and the bucket array, each with what it counted. [FreqDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/FreqDemo.java) prints three small arrays, the single value, the thousand-value run and both practice readings.
- [Q1481](src/main/java/atlas/athp/Q1481.java) removes the cheapest counts from a bucket array, and [Q2190](src/main/java/atlas/athp/Q2190.java) keeps the largest follower count.
- [KClosest](src/main/java/atlas/athp/KClosest.java) is the tenth row's reading: the bounded max heap over squared distances and the partition, each with its comparisons and swaps. [CloseDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/CloseDemo.java) prints the lesson points, the equal distances, the thousand-point run and both practice readings.
- [Q1642](src/main/java/atlas/athp/Q1642.java) promises the ladders to the largest climbs, and [Q630](src/main/java/atlas/athp/Q630.java) drops the longest course when the total passes the last day.
- [MergeK](src/main/java/atlas/athp/MergeK.java) is the eleventh row's reading: one cursor per list in a min heap, with the comparisons and heap steps it counted, and the pair merge beside it. [MergeDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/MergeDemo.java) prints the three lesson lists, the single list, the lists with empties, the repeated values, the empty input, the thousand-value run against the pair merge and both practice readings.
- [Q21](src/main/java/atlas/athp/Q21.java) merges two linked lists by relinking them, and [Q313](src/main/java/atlas/athp/Q313.java) reads one sorted stream per prime with a set against repeats.
- [MergeArrays](src/main/java/atlas/athp/MergeArrays.java) is the twelfth row's reading: the heap of cursor triples and the tournament of pairs, each with its comparisons and heap steps. [ArrayMergeDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/ArrayMergeDemo.java) prints the three lesson arrays, the single array, the arrays with empties, the repeated values, the empty input, the thousand-value run of both readings and both practice readings.
- [Q4](src/main/java/atlas/athp/Q4.java) walks the two fronts to the middle of the merged order, and [Q786](src/main/java/atlas/athp/Q786.java) keeps one stream of fractions per top place in a min heap.
- [MedianStream](src/main/java/atlas/athp/MedianStream.java) is the thirteenth row's reading: the max heap and min heap that hold the two halves, with the pushes and moves it counted, and the sorted array beside it with its shifts. [MedianDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/MedianDemo.java) prints the ascending run, the descending run, the single value, the repeated values, the thousand-value run of both readings and both practice readings.
- [Q295](src/main/java/atlas/athp/Q295.java) answers the median after every add, and [Q1882](src/main/java/atlas/athp/Q1882.java) keeps the free servers and the busy servers in two heaps.
- [WindowMedian](src/main/java/atlas/athp/WindowMedian.java) is the fourteenth row's reading: the two halves with the values that leave marked as delayed, and the pushes, moves and skips it counted. [WindowMedianDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/WindowMedianDemo.java) prints the lesson window, the single window, the window of one, the repeated values, the thousand-value run and both practice readings.
- [Q480](src/main/java/atlas/athp/Q480.java) answers the median of every window, and [Q1172](src/main/java/atlas/athp/Q1172.java) keeps the stacks with room and the non-empty stacks in two heaps.
- [CharRefill](src/main/java/atlas/athp/CharRefill.java) is the fifteenth row's reading: the max heap with a one round hold and the even places reading beside it, with the pops, pushes and holds it counted. [CharRefillDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/CharRefillDemo.java) prints the five lesson strings, the thousand-character run of both readings and both practice readings.
- [Q767](src/main/java/atlas/athp/Q767.java) rearranges a string, and [Q984](src/main/java/atlas/athp/Q984.java) builds a string of two letters with no three in a row.
- [CooldownPlanner](src/main/java/atlas/athp/CooldownPlanner.java) is the sixteenth row's reading: the max heap with a cooldown queue and the counts formula beside it, with the intervals, idles, pops, waits and releases it counted. [CooldownPlannerDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/CooldownPlannerDemo.java) prints the six lesson cases, the thousand-task run and both practice readings.
- [Q621](src/main/java/atlas/athp/Q621.java) schedules the tasks, and [Q1953](src/main/java/atlas/athp/Q1953.java) counts the weeks.
- [RopeMerge](src/main/java/atlas/athp/RopeMerge.java) is the seventeenth row's reading: the min heap that joins the two shortest and the sorted two-queue reading beside it, with the cost, joins, pops and pushes it counted. [RopeMergeDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/RopeMergeDemo.java) prints the five lesson cases, the thousand-rope run and both practice readings.
- [Q3066](src/main/java/atlas/athp/Q3066.java) joins the two smallest values until every value reaches a threshold, and [Q2233](src/main/java/atlas/athp/Q2233.java) raises the smallest value with a budget.
- [KSortedSort](src/main/java/atlas/athp/KSortedSort.java) is the eighteenth row's reading: the window of k plus one and the bounded insertion sort beside it, with the window size, pops, comparisons and swaps it counted. [KSortedSortDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/KSortedSortDemo.java) prints the five lesson cases, the thousand-value run and both practice readings.
- [Q264](src/main/java/atlas/athp/Q264.java) writes out a heap frontier in order, and [Q1353](src/main/java/atlas/athp/Q1353.java) attends the event that ends soonest.
- [RangeCover](src/main/java/atlas/athp/RangeCover.java) is the nineteenth row's reading: the heap of heads with a running maximum and the merge with a covering window beside it, with the pops, pushes and ranges it counted. [RangeCoverDemo](../20-heap-and-priority-queue/src/main/java/atlas/athp/RangeCoverDemo.java) prints the five lesson cases, the five-list run and both practice readings.
- [Q2462](src/main/java/atlas/athp/Q2462.java) hires the cheaper end of the candidates, and [Q1942](src/main/java/atlas/athp/Q1942.java) frees chairs and takes the smallest.

Run the tests with `mvn -q -f 20-heap-and-priority-queue/pom.xml test` or, without Maven, `javac` the sources and run the JUnit console per module, and run the lesson's demo with `java -cp 20-heap-and-priority-queue/target/classes atlas.athp.HeapDemo`. Use Java 17.

## Available diagrams

- [Smallest Range Covering K Lists](diagrams/19-smallest-range-covering-k-lists.mmd) is the main diagram of the nineteenth lesson, with [the front and the maximum](diagrams/srg-window.mmd), [the merge and the window](diagrams/srg-sweep.mmd), [the forms](diagrams/srg-forms.mmd) and [the ledger](diagrams/srg-ledger.mmd), and [2462](diagrams/srg-solution-2462.mmd), [1942](diagrams/srg-solution-1942.mmd) and [the practice route](diagrams/srg-practice.mmd) cover its problems.
- [Sort K-Sorted Array](diagrams/18-sort-k-sorted-array.mmd) is the main diagram of the eighteenth lesson, with [the window](diagrams/ksa-window.mmd), [the insertion reading](diagrams/ksa-insertion.mmd), [the forms](diagrams/ksa-forms.mmd) and [the ledger](diagrams/ksa-ledger.mmd), and [264](diagrams/ksa-solution-264.mmd), [1353](diagrams/ksa-solution-1353.mmd) and [the practice route](diagrams/ksa-practice.mmd) cover its problems.
- [Minimum Cost to Connect Ropes](diagrams/17-minimum-cost-to-connect-ropes.mmd) is the main diagram of the seventeenth lesson, with [the cheapest pair](diagrams/rm-cheapest.mmd), [the queues](diagrams/rm-queues.mmd), [the forms](diagrams/rm-forms.mmd) and [the ledger](diagrams/rm-ledger.mmd), and [3066](diagrams/rm-solution-3066.mmd), [2233](diagrams/rm-solution-2233.mmd) and [the practice route](diagrams/rm-practice.mmd) cover its problems.
- [Task Scheduler](diagrams/16-task-scheduler.mmd) is the main diagram of the sixteenth lesson, with [the queue](diagrams/ts-queue.mmd), [the formula](diagrams/ts-formula.mmd), [the forms](diagrams/ts-forms.mmd) and [the ledger](diagrams/ts-ledger.mmd), and [621](diagrams/ts-solution-621.mmd), [1953](diagrams/ts-solution-1953.mmd) and [the practice route](diagrams/ts-practice.mmd) cover its problems.
- [Reorganise String](diagrams/15-reorganise-string.mmd) is the main diagram of the fifteenth lesson, with [the hold](diagrams/cr-hold.mmd), [the slots](diagrams/cr-slots.mmd), [the forms](diagrams/cr-forms.mmd) and [the ledger](diagrams/cr-ledger.mmd), and [767](diagrams/cr-solution-767.mmd), [984](diagrams/cr-solution-984.mmd) and [the practice route](diagrams/cr-practice.mmd) cover its problems.
- [Sliding Window Median](diagrams/14-sliding-window-median.mmd) is the main diagram of the fourteenth lesson, with [the delayed value](diagrams/wm-delayed.mmd), [the counts](diagrams/wm-counts.mmd), [the forms](diagrams/wm-forms.mmd) and [the ledger](diagrams/wm-ledger.mmd), and [480](diagrams/wm-solution-480.mmd), [1172](diagrams/wm-solution-1172.mmd) and [the practice route](diagrams/wm-practice.mmd) cover its problems.
- [Find Median From Data Stream](diagrams/13-find-median-from-data-stream.mmd) is the main diagram of the thirteenth lesson, with [the two heaps](diagrams/ms-two-heaps.mmd), [the sorted array](diagrams/ms-sorted-array.mmd), [the forms](diagrams/ms-forms.mmd) and [the ledger](diagrams/ms-ledger.mmd), and [295](diagrams/ms-solution-295.mmd), [1882](diagrams/ms-solution-1882.mmd) and [the practice route](diagrams/ms-practice.mmd) cover its problems.
- [Merge K Sorted Arrays](diagrams/12-merge-k-sorted-arrays.mmd) is the main diagram of the twelfth lesson, with [the cursors](diagrams/ma-heap.mmd), [the tournament](diagrams/ma-tournament.mmd), [the forms](diagrams/ma-forms.mmd) and [the ledger](diagrams/ma-ledger.mmd), and [4](diagrams/ma-solution-4.mmd), [786](diagrams/ma-solution-786.mmd) and [the practice route](diagrams/ma-practice.mmd) cover its problems.
- [Merge K Sorted Lists](diagrams/11-merge-k-sorted-lists.mmd) is the main diagram of the eleventh lesson, with [the cursors](diagrams/mk-cursors.mmd), [the pair rounds](diagrams/mk-pairwise.mmd), [the forms](diagrams/mk-forms.mmd) and [the ledger](diagrams/mk-ledger.mmd), and [21](diagrams/mk-solution-21.mmd), [313](diagrams/mk-solution-313.mmd) and [the practice route](diagrams/mk-practice.mmd) cover its problems.
- [K Closest Points](diagrams/10-k-closest-points.mmd) is the main diagram of the tenth lesson, with [the heap](diagrams/kc-heap.mmd), [the partition](diagrams/kc-partition.mmd), [the forms](diagrams/kc-forms.mmd) and [the ledger](diagrams/kc-ledger.mmd), and [1642](diagrams/kc-solution-1642.mmd), [630](diagrams/kc-solution-630.mmd) and [the practice route](diagrams/kc-practice.mmd) cover its problems.
- [Top K Frequent Elements](diagrams/09-top-k-frequent-elements.mmd) is the main diagram of the ninth lesson, with [the heap](diagrams/tf-heap.mmd), [the buckets](diagrams/tf-buckets.mmd), [the forms](diagrams/tf-forms.mmd) and [the ledger](diagrams/tf-ledger.mmd), and [1481](diagrams/tf-solution-1481.mmd), [2190](diagrams/tf-solution-2190.mmd) and [the practice route](diagrams/tf-practice.mmd) cover its problems.
- [Kth Smallest Element](diagrams/08-kth-smallest-element.mmd) is the main diagram of the eighth lesson, with [the max heap](diagrams/ks-maxheap.mmd), [the median](diagrams/ks-median.mmd), [the forms](diagrams/ks-forms.mmd) and [the ledger](diagrams/ks-ledger.mmd), and [378](diagrams/ks-solution-378.mmd), [462](diagrams/ks-solution-462.mmd) and [the practice route](diagrams/ks-practice.mmd) cover its problems.
- [Kth Largest Element](diagrams/07-kth-largest-element.mmd) is the main diagram of the seventh lesson, with [the bounded heap](diagrams/kl-heap.mmd), [the partition](diagrams/kl-partition.mmd), [the forms](diagrams/kl-forms.mmd) and [the ledger](diagrams/kl-ledger.mmd), and [1471](diagrams/kl-solution-1471.mmd), [2099](diagrams/kl-solution-2099.mmd) and [the practice route](diagrams/kl-practice.mmd) cover its problems.
- [Heap Sort](diagrams/06-heap-sort.mmd) is the main diagram of the sixth lesson, with [the two phases](diagrams/hs-two-phases.mmd), [the cost](diagrams/hs-cost.mmd), [the forms](diagrams/hs-forms.mmd) and [the ledger](diagrams/hs-ledger.mmd), and [1636](diagrams/hs-solution-1636.mmd), [692](diagrams/hs-solution-692.mmd) and [the practice route](diagrams/hs-practice.mmd) cover its problems.
- [Build Heap](diagrams/05-build-heap.mmd) is the main diagram of the fifth lesson, with [the half](diagrams/bh-half.mmd), [the cost](diagrams/bh-cost.mmd), [the forms](diagrams/bh-forms.mmd) and [the ledger](diagrams/bh-ledger.mmd), and [1054](diagrams/bh-solution-1054.mmd), [2406](diagrams/bh-solution-2406.mmd) and [the practice route](diagrams/bh-practice.mmd) cover its problems.
- [Heap Deletion](diagrams/04-heap-deletion.mmd) is the main diagram of the fourth lesson, with [the move](diagrams/dl-move.mmd), [the cost](diagrams/dl-cost.mmd), [the forms](diagrams/dl-forms.mmd) and [the ledger](diagrams/dl-ledger.mmd), and [2542](diagrams/dl-solution-2542.mmd), [857](diagrams/dl-solution-857.mmd) and [the practice route](diagrams/dl-practice.mmd) cover its problems.
- [Heap Insertion](diagrams/03-heap-insertion.mmd) is the main diagram of the third lesson, with [the walk up](diagrams/in-up.mmd), [the cost](diagrams/in-cost.mmd), [the forms](diagrams/in-forms.mmd) and [the ledger](diagrams/in-ledger.mmd), and [2208](diagrams/in-solution-2208.mmd), [3264](diagrams/in-solution-3264.mmd) and [the practice route](diagrams/in-practice.mmd) cover its problems.
- [Max Heap](diagrams/02-max-heap.mmd) is the main diagram of the second lesson, with [the mirror](diagrams/mx-mirror.mmd), [the repair](diagrams/mx-repair.mmd), [the forms](diagrams/mx-forms.mmd) and [the ledger](diagrams/mx-ledger.mmd), and [1338](diagrams/mx-solution-1338.mmd), [1405](diagrams/mx-solution-1405.mmd) and [the practice route](diagrams/mx-practice.mmd) cover its problems.
- [Min Heap](diagrams/01-min-heap.mmd) is the main diagram of the first lesson, with [the rule](diagrams/hp-invariant.mmd), [the repair](diagrams/hp-repair.mmd), [the forms](diagrams/hp-forms.mmd) and [the ledger](diagrams/hp-ledger.mmd), and [2336](diagrams/hp-solution-2336.mmd), [1962](diagrams/hp-solution-1962.mmd) and [the practice route](diagrams/hp-practice.mmd) cover its problems.

## Practice by difficulty

The chapter's own problems are listed in the source order above, and each row adds its practice route as it is written.

The [nineteenth practice route](problem-sets/srg-practice.md) has two Medium problems: [2462, Total Cost to Hire K Workers](solutions/total-cost-to-hire-k-workers-2462.md) hires the cheaper end of the candidates, and [1942, The Number of the Smallest Unoccupied Chair](solutions/the-number-of-the-smallest-unoccupied-chair-1942.md) frees chairs and takes the smallest. Both are free on the judge.

The [eighteenth practice route](problem-sets/ksa-practice.md) has two Medium problems: [264, Ugly Number II](solutions/ugly-number-ii-264.md) writes out a heap frontier in order, and [1353, Maximum Number of Events That Can Be Attended](solutions/maximum-number-of-events-that-can-be-attended-1353.md) attends the event that ends soonest. Both are free on the judge.

The [seventeenth practice route](problem-sets/rm-practice.md) has two Medium problems: [3066, Minimum Operations to Exceed Threshold Value II](solutions/minimum-operations-to-exceed-threshold-value-ii-3066.md) joins the two smallest values until every value reaches a threshold, and [2233, Maximum Product After K Increments](solutions/maximum-product-after-k-increments-2233.md) raises the smallest value with a budget. Both are free on the judge, and the connect-ropes problem itself is premium, which is why the route uses these two.

The [sixteenth practice route](problem-sets/ts-practice.md) has two Medium problems: [621, Task Scheduler](solutions/task-scheduler-621.md) schedules tasks under a cooldown, and [1953, Maximum Number of Weeks for Which You Can Work](solutions/maximum-number-of-weeks-for-which-you-can-work-1953.md) stops a run when one project outruns the rest. Both are free on the judge.

The [fifteenth practice route](problem-sets/cr-practice.md) has two Medium problems: [767, Reorganize String](solutions/reorganize-string-767.md) rearranges a string so no two neighbours are equal, and [984, String Without AAA or BBB](solutions/string-without-aaa-or-bbb-984.md) builds a string of two letters with no three in a row. Both are free on the judge.

The [fourteenth practice route](problem-sets/wm-practice.md) has two Hard problems: [480, Sliding Window Median](solutions/sliding-window-median-480.md) answers the median of every window, and [1172, Dinner Plate Stacks](solutions/dinner-plate-stacks-1172.md) keeps stacks with room and non-empty stacks in two heaps. Both are free on the judge.

The [thirteenth practice route](problem-sets/ms-practice.md) has one Hard and one Medium problem: [295, Find Median from Data Stream](solutions/find-median-from-data-stream-295.md) answers the median after every add, and [1882, Process Tasks Using Servers](solutions/process-tasks-using-servers-1882.md) keeps free and busy servers in two heaps. Both are free on the judge.

The [twelfth practice route](problem-sets/ma-practice.md) has one Hard and one Medium problem: [4, Median of Two Sorted Arrays](solutions/median-of-two-sorted-arrays-4.md) walks the two fronts only as far as the middle of the merged order, and [786, K-th Smallest Prime Fraction](solutions/k-th-smallest-prime-fraction-786.md) reads one sorted stream of fractions per top place. Both are free on the judge.

The [eleventh practice route](problem-sets/mk-practice.md) has one Easy and one Medium problem: [21, Merge Two Sorted Lists](solutions/merge-two-sorted-lists-21.md) relinks two sorted lists, and [313, Super Ugly Number](solutions/super-ugly-number-313.md) reads one sorted stream per prime. Both are free on the judge.

The [tenth practice route](problem-sets/kc-practice.md) has one Medium and one Hard problem: [1642, Furthest Building You Can Reach](solutions/furthest-building-you-can-reach-1642.md) promises the ladders to the largest climbs, and [630, Course Schedule III](solutions/course-schedule-iii-630.md) drops the longest course. Both are free on the judge.

The [ninth practice route](problem-sets/tf-practice.md) has one Medium and one Easy problem: [1481, Least Number of Unique Integers after K Removals](solutions/least-number-of-unique-integers-after-k-removals-1481.md) removes the cheapest whole counts, and [2190, Most Frequent Number Following Key In an Array](solutions/most-frequent-number-following-key-in-an-array-2190.md) keeps the largest follower count. Both are free on the judge.

The [eighth practice route](problem-sets/ks-practice.md) has two Medium problems: [378, Kth Smallest Element in a Sorted Matrix](solutions/kth-smallest-element-in-a-sorted-matrix-378.md) reads the matrix as a stream into a max heap of size k, and [462, Minimum Moves to Equal Array Elements II](solutions/minimum-moves-to-equal-array-elements-ii-462.md) selects the median and adds the distances. Both are free on the judge.

The [seventh practice route](problem-sets/kl-practice.md) has one Medium and one Easy problem: [1471, The k Strongest Values in an Array](solutions/the-k-strongest-values-in-an-array-1471.md) selects the centre and keeps the k strongest, and [2099, Find Subsequence of Length K With the Largest Sum](solutions/find-subsequence-of-length-k-with-the-largest-sum-2099.md) keeps the k largest values with their places. Both are free on the judge.

The [sixth practice route](problem-sets/hs-practice.md) has one Easy and one Medium problem: [1636, Sort Array by Increasing Frequency](solutions/sort-array-by-increasing-frequency-1636.md) orders the distinct values by count, and [692, Top K Frequent Words](solutions/top-k-frequent-words-692.md) takes the k most frequent words from a heap. Both are free on the judge.

The [fifth practice route](problem-sets/bh-practice.md) has two Medium problems: [1054, Distant Barcodes](solutions/distant-barcodes-1054.md) builds a heap of the counts and takes two at a time, and [2406, Divide Intervals Into Minimum Number of Groups](solutions/divide-intervals-into-minimum-number-of-groups-2406.md) builds a heap of the end times. Both are free on the judge.

The [fourth practice route](problem-sets/dl-practice.md) has one Medium and one Hard problem: [2542, Maximum Subsequence Score](solutions/maximum-subsequence-score-2542.md) keeps the k largest first values, and [857, Minimum Cost to Hire K Workers](solutions/minimum-cost-to-hire-k-workers-857.md) keeps the k smallest qualities. Both are free on the judge.

The [third practice route](problem-sets/in-practice.md) has one Medium and one Easy problem: [2208, Minimum Operations to Halve Array Sum](solutions/minimum-operations-to-halve-array-sum-2208.md) halves the largest value each round, and [3264, Final Array State After K Multiplication Operations I](solutions/final-array-state-after-k-multiplication-operations-i-3264.md) multiplies the smallest value and carries its index. Both are free on the judge.

The [second practice route](problem-sets/mx-practice.md) has two Medium problems: [1338, Reduce Array Size to The Half](solutions/reduce-array-size-to-the-half-1338.md) keeps the counts of the values in a max heap, and [1405, Longest Happy String](solutions/longest-happy-string-1405.md) keeps the letters left in one. Both are free on the judge.

The [first practice route](problem-sets/hp-practice.md) has two Medium problems: [2336, Smallest Number in Infinite Set](solutions/smallest-number-in-infinite-set-2336.md) keeps a heap of the values that came back, and [1962, Remove Stones to Minimize the Total](solutions/remove-stones-to-minimize-the-total-1962.md) keeps a heap of the piles by size. Both are free on the judge, and neither was published by an earlier chapter.

## Recommended learning order

1. Read [Min Heap](notes/01-min-heap.md) and write the rule and the two indexes from memory.
2. Read [the rule the array keeps](explanations/hp-invariant.md) and check an array by hand.
3. Read [one repair down a path](explanations/hp-repair.md) and trace a value that walks two levels.
4. Solve [2336](solutions/smallest-number-in-infinite-set-2336.md) and then [1962](solutions/remove-stones-to-minimize-the-total-1962.md), saying what each heap holds.
5. Read [Max Heap](notes/02-max-heap.md) and write the rule and the check for both directions.
6. Solve [1338](solutions/reduce-array-size-to-the-half-1338.md) and then [1405](solutions/longest-happy-string-1405.md), saying what each heap holds.
7. Read [Heap Insertion](notes/03-heap-insertion.md) and write both walks, up and down, from memory.
8. Solve [2208](solutions/minimum-operations-to-halve-array-sum-2208.md) and then [3264](solutions/final-array-state-after-k-multiplication-operations-i-3264.md), saying what each heap is ordered by.
9. Read [Heap Deletion](notes/04-heap-deletion.md) and write the removal beside the push.
10. Solve [2542](solutions/maximum-subsequence-score-2542.md) and then [857](solutions/minimum-cost-to-hire-k-workers-857.md), saying which end of the heap leaves and why.
11. Read [Build Heap](notes/05-build-heap.md) and write the first index of the build for an array of nine values.
12. Solve [1054](solutions/distant-barcodes-1054.md) and then [2406](solutions/divide-intervals-into-minimum-number-of-groups-2406.md), saying what each heap holds.
13. Read [Heap Sort](notes/06-heap-sort.md) and write the extraction loop from memory.
14. Solve [1636](solutions/sort-array-by-increasing-frequency-1636.md) and then [692](solutions/top-k-frequent-words-692.md), saying what each heap ranks as larger.
15. Read [Kth Largest Element](notes/07-kth-largest-element.md) and write the bounded heap from memory.
16. Solve [1471](solutions/the-k-strongest-values-in-an-array-1471.md) and then [2099](solutions/find-subsequence-of-length-k-with-the-largest-sum-2099.md), saying what each heap is ordered by.
17. Read [Kth Smallest Element](notes/08-kth-smallest-element.md) and write the mirror heap from memory.
18. Solve [378](solutions/kth-smallest-element-in-a-sorted-matrix-378.md) and then [462](solutions/minimum-moves-to-equal-array-elements-ii-462.md), saying what each reading keeps.
19. Read [Top K Frequent Elements](notes/09-top-k-frequent-elements.md) and write the bucket reading from memory.
20. Solve [1481](solutions/least-number-of-unique-integers-after-k-removals-1481.md) and then [2190](solutions/most-frequent-number-following-key-in-an-array-2190.md), saying what each map holds.
21. Read [K Closest Points](notes/10-k-closest-points.md) and write the bounded heap from memory.
22. Solve [1642](solutions/furthest-building-you-can-reach-1642.md) and then [630](solutions/course-schedule-iii-630.md), saying what each heap holds and why.
23. Read [Merge K Sorted Lists](notes/11-merge-k-sorted-lists.md) and write the heap of cursors from memory.
24. Solve [21](solutions/merge-two-sorted-lists-21.md) and then [313](solutions/super-ugly-number-313.md), saying what each heap holds and why the set is needed.
25. Read [Merge K Sorted Arrays](notes/12-merge-k-sorted-arrays.md) and write both readings from memory.
26. Solve [4](solutions/median-of-two-sorted-arrays-4.md) and then [786](solutions/k-th-smallest-prime-fraction-786.md), saying why the first needs no heap and the second needs one.
27. Read [Find Median From Data Stream](notes/13-find-median-from-data-stream.md) and write the two heaps from memory.
28. Solve [295](solutions/find-median-from-data-stream-295.md) and then [1882](solutions/process-tasks-using-servers-1882.md), saying what each heap holds.
29. Read [Sliding Window Median](notes/14-sliding-window-median.md) and write the mark and the counts from memory.
30. Solve [480](solutions/sliding-window-median-480.md) and then [1172](solutions/dinner-plate-stacks-1172.md), saying what each heap holds.
31. Read [Reorganise String](notes/15-reorganise-string.md) and write the hold from memory.
32. Solve [767](solutions/reorganize-string-767.md) and then [984](solutions/string-without-aaa-or-bbb-984.md), saying what decides the next character.
33. Read [Task Scheduler](notes/16-task-scheduler.md) and write the queue and the formula from memory.
34. Solve [621](solutions/task-scheduler-621.md) and then [1953](solutions/maximum-number-of-weeks-for-which-you-can-work-1953.md), saying what stops each one.
35. Read [Minimum Cost to Connect Ropes](notes/17-minimum-cost-to-connect-ropes.md) and write the join loop from memory.
36. Solve [3066](solutions/minimum-operations-to-exceed-threshold-value-ii-3066.md) and then [2233](solutions/maximum-product-after-k-increments-2233.md), saying why the smallest value comes first in both.
37. Read [Sort K-Sorted Array](notes/18-sort-k-sorted-array.md) and write the window loop from memory.
38. Solve [264](solutions/ugly-number-ii-264.md) and then [1353](solutions/maximum-number-of-events-that-can-be-attended-1353.md), saying why the heap front is safe in both.
39. Read [Smallest Range Covering K Lists](notes/19-smallest-range-covering-k-lists.md) and write the measure and advance loop from memory.
40. Solve [2462](solutions/total-cost-to-hire-k-workers-2462.md) and then [1942](solutions/the-number-of-the-smallest-unoccupied-chair-1942.md), saying what each heap holds.
41. Afterward, read the twentieth source row this chapter still has to cover: IPO.

## Common mistakes

- Comparing a node with only one of its children, which misses the smaller one.
- Continuing a repair from the node instead of from the child the value came from.
- Reading one repair as a build, when an array with several breaks needs one repair per node.
- Comparing two siblings, which the rule never does.
- Assuming a heap is sorted, which it is not.
- Treating the front of a heap as the answer to a question about the whole order.
- Writing the max heap as a second structure, when only the comparisons change.
- Storing negated values to get the other direction, which overflows on the smallest integer.
- Expecting a max heap to answer the smallest value in constant time, which it cannot.
- Comparing a new value with its sibling instead of its parent, which the rule never does.
- Stopping a walk up only when the parent is strictly smaller, which swaps an equal value for nothing.
- Copying the growing array without keeping the indexes, which moves every value and breaks the shape.
- Shifting every value left after a removal, which costs the count and breaks the shape.
- Leaving the hole at the root, which makes every child index wrong.
- Repairing upwards after a removal, which is the wrong direction for a value that can only be too large.
- Reading past the end of the array when the last removal empties the heap.
- Repairing a build from the root downwards, which meets subtrees that are not heaps yet.
- Starting a build at the last index instead of the last node with a child, which repairs leaves for nothing.
- Reading the middle as n/2 instead of n/2-1, which skips the last node that has a child.
- Claiming the build is much faster on small arrays, where the two readings cost the same.
- Extracting until the heap is empty instead of until one value is left, which repairs a heap of one for nothing.
- Repairing over the whole array instead of the shorter heap, which reads values that are already placed.
- Expecting a min heap to sort from smallest to largest, which gives the other order.
- Ranking a value the same way in an in-place sort and in a take-k reading, when the two need opposite rankings.
- Calling the sort stable, when two equal values can come out in either order.
- Keeping a max heap of size k for the kth largest, whose root is the largest kept value and not the answer.
- Dropping a value equal to the root of a bounded heap, when equal values count separately.
- Losing the place of a kept value when the answer has to keep the array's order.
- Forgetting that a partition rearranges the array the caller passed in.
- Taking the last value as a pivot on an array that is already sorted, which costs the count squared.
- Keeping a min heap for the kth smallest, which keeps the k largest values and answers the wrong question.
- Reading the kth smallest as the value at index k of the sorted array, when the places run from zero.
- Using the mean as the meeting point, which is right for squared distances and wrong for moves.
- Ordering the values before counting them, which does work the counts make unnecessary.
- Reading the bucket array from the bottom, which returns the rarest values instead of the most frequent.
- Removing part of a value in a removal problem, which leaves the count of distinct values unchanged.
- Bucketing a key that is not a small whole number, such as a sum or a distance.
- Keeping a min heap for the k nearest, whose root would be the nearest keeper and not the one that has to leave.
- Comparing the points instead of their distances, which orders by the wrong thing.
- Recomputing a distance on every comparison instead of once per point.
- Spending a ladder on the first climb instead of the largest one, which reaches less far.
- Pushing every value of every list into the heap, which costs the whole count times its logarithm.
- Keeping a max heap of the fronts, whose root would be the largest front instead of the next value.
- Forgetting to advance the cursor of the list the root came from, which repeats a value and loses another.
- Leaving an empty list in the heap, where it keeps offering a front that does not exist.
- Merging two lists at a time out of habit, when the number of lists is what the heap is for.
- Reaching the same number from two streams without a set, which counts it twice.
- Merging arrays in pairs without pairing them off, which costs the count times the number of arrays.
- Taking the middle of each array instead of the middle of the merged order, which is a different value.
- Keeping only one value when the total count is even, which loses the second of the two middle values.
- Keeping a heap for two arrays, where one comparison already settles the smaller front.
- Comparing fractions by dividing them, which rounds and orders close fractions wrongly.
- Making the smaller half a min heap, whose front is the value furthest from the middle.
- Letting the two counts drift by two, which buries the median inside a heap.
- Reading one front when the count is even, or two when it is odd.
- Keeping a sorted array for a long stream, where every add shifts the whole tail.
- Counting the marked values in the sizes of the two halves, which reads the median from the wrong side.
- Trying to remove a value from the middle of a heap instead of marking it.
- Marking a value without recording which half holds it, so the counts drift.
- Tidying the fronts after comparing a value with them, when a marked front answers the comparison itself.
- Putting the character just placed straight back into the heap, which lets it repeat.
- Comparing the largest count with the length instead of the ceiling of half.
- Reading the problem as no three in a row when it says no two, or the other way round.
- Taking the smaller count first in the two-letter problem, which lets the counts drift apart.
- Starting every fraction stream at the first place, when the smallest for a top place is at the last.

## Related topics and limits

- Advanced tree data structures holds the balanced search trees, which order every pair and are the opposite trade to a heap.
- The sorting chapter holds the comparison sorts, which the heap sort of this chapter reuses as a build and an extraction.
- The graph chapter holds the shortest path algorithms, whose priority queue is this structure.
- The chapter does not reach the indexed heap or the meldable heap, which are the forms that survive a deletion from the middle.

## Final revision checklist

- On the first lesson the lesson array breaks the rule at index 1, one repair makes four comparisons and two swaps, and the array is still not a heap afterwards.
- On the first lesson an array with one break is repaired in one swap, a value that walks two levels costs two swaps, and a repair on a heap makes none.
- On the first lesson a leaf costs no comparison and an empty array holds the rule.
- On the first lesson the practice readings answer 1, 2, 1 for the set and 12, 12, 5 and 17 for the piles.
- On the second lesson the lesson array breaks at index 2, one repair makes four comparisons and two swaps and leaves it broken, and a single break is repaired in one swap.
- On the second lesson the practice readings answer 2, 1 and 1 for the counts and ccaccbcc, aabaa and the empty string for the letters.
- On the third lesson the seven pushes end as 20, 30, 60, 50, 40, 70, 80, the first makes no comparison, and the smallest value walks three levels.
- On the third lesson an equal parent stops the walk one swap early, and the practice readings answer 3 and 3 for the halving and 8, 4, 6, 5, 6 for the multiplying.
- On the fourth lesson the heap of seven empties in order with four comparisons and two swaps for the first two removals and nothing for the last two.
- On the fourth lesson a pair needs no comparison, and the practice readings answer 12 and 30 for the score and 105, about 30.67 and 50 for the cost.
- On the fifth lesson seven values need three repairs, eight comparisons and four swaps, and a second build makes six comparisons and no swap.
- On the fifth lesson a thousand random values cost 1878 comparisons against 2244 for pushing every value, and the practice answers 3 groups for the five intervals and one for the four.
- On the sixth lesson the descending array builds with no swap, the ascending array costs the most of the three, and all three come out as 20, 30, 40, 50, 60, 70, 80.
- On the sixth lesson a thousand random values cost 16958 comparisons in all, under 19931, and the practice answers 3, 1, 1, 2, 2, 2 for the counts and i, love for the words.
- On the seventh lesson both readings answer 5 for a k of two, the heap in seven comparisons and the partition in twelve, and a k of one makes no swap in the heap.
- On the seventh lesson a thousand values with a k of ten cost 1194 comparisons in the heap against 2574 in the partition, and the practice answers 5 and 1 for the strongest and 3, 3 for the subsequence.
- On the eighth lesson both readings answer 2 for a k of two, the heap in six comparisons and the partition in eleven, and a k of six fills the heap before it drops anything.
- On the eighth lesson a thousand values with a k of ten cost 1214 comparisons in the heap against 2571 in the partition, and the practice answers 13 for the matrix and 16 moves for the four values.
- On the ninth lesson both readings answer 1 and 2 for the three counts, the heap in two comparisons and five moves and the buckets in five moves and none.
- On the ninth lesson a thousand values with a k of ten cost 339 comparisons in the heap against none in the buckets, and the practice answers 1 value left and 100 as the follower.
- On the tenth lesson both readings choose the second of the three lesson points, the heap in two comparisons and the partition in four, and equal distances keep the earlier point.
- On the tenth lesson a thousand points with a k of ten cost 1270 comparisons in the heap against 1451 in the partition, and the practice reaches building 4 and takes 3 courses.
- On the eleventh lesson the three lists of three merge to 1 to 9 in fifteen comparisons and nine heap steps, and a single list costs no comparison at all.
- On the eleventh lesson a thousand values in eight lists cost 4005 comparisons where the pair merges touch 4375 values, and the practice answers 1, 1, 2, 3, 4, 4 and 32.
- On the twelfth lesson the three arrays cost the heap fifteen comparisons and the tournament thirteen, and a single array costs neither reading a comparison.
- On the twelfth lesson a thousand values in eight arrays cost 3948 comparisons in the heap against 2985 in the tournament, and the practice answers 2 and 2.5 for the medians and 2 over 5 for the third fraction.
- On the thirteenth lesson the five ascending adds cost eleven pushes and six moves, and the thousand-value run cost 2002 pushes and 1002 moves against 247703 shifts.
- On the thirteenth lesson the practice answers 1, 1.5, 2, 2.5 and 3 for the finder and 2, 2, 0, 2, 1, 2 for the servers.
- On the fourteenth lesson the window of three answers 1, -1, -1, 3, 5, 6 with twelve pushes, four moves and four skips.
- On the fourteenth lesson a thousand values with a window of fifty cost 1976 pushes, 976 moves and 279 skips, and the practice answers the same medians and 2, 5, 4, 3, 1 for the plates.
- On the fifteenth lesson aab arranges as aba in three pops, one push and one hold, and aaab is refused before any placement.
- On the fifteenth lesson a thousand characters cost 1000 pops, 974 pushes and 974 holds, and the practice answers aba, an empty string and aabaa.
- On the sixteenth lesson three As and three Bs with a cooldown of two take eight intervals and idle twice, and with a cooldown of three take ten and idle four times.
- On the sixteenth lesson a thousand tasks over twenty six letters cost 1000 intervals with no idle and 974 waits, and the practice answers 8, 6 and 10 for the schedule and 6, 7, 15 and 1 for the weeks.
- On the seventeenth lesson the ropes 4, 3, 2 and 6 cost 29 with the joins 2 plus 3, 4 plus 5 and 6 plus 9, and the ropes 1 to 5 cost 33.
- On the seventeenth lesson a thousand ropes cost 484711 in 999 joins with 1998 pops and 998 pushes, and the practice answers 2 and 4 for the threshold and 20, 216 and 8 for the product.
- On the eighteenth lesson the values 3, 4, 2, 6, 5 and 8 with a k of two sort to 2 to 8 with a window of three, 6 pops and 6 pushes.
- On the eighteenth lesson a thousand values with a k of fifty use a window of 51, and the practice answers 12 and 1 for the ugly numbers and 3 and 4 for the events.
- On the nineteenth lesson the three lesson lists give 20 to 24 with 9 pops and 11 pushes, and five lists of two hundred values give a width of 2.
- On the nineteenth lesson the practice answers 11 and 4 for the hiring and 1 and 2 for the chairs.
- On the twentieth lesson the capital goes from 0 to 4 in two rounds with 3 pushes and 2 pops, and from 0 to 6 in three rounds, while the scan reading makes 6 and 9 looks.
- On the twentieth lesson a thousand projects with 200 rounds end at 8948 after 1000 pushes and 200 pops, and the practice answers 60, 68 and 72 for the team and 0 and 1 for the rooms.
- On the twenty-first lesson three overlapping meetings need 2 rooms with 3 pushes and 1 pop, and a pair that touches needs one room because the end frees before the start.
- On the twenty-first lesson a thousand meetings need 26 rooms with 1000 pushes and 993 pops against 1993 sweep moves, and the practice answers 3, 3, 1, 4 and 2, -1, 4, 6 for the intervals and false and true for the car.
