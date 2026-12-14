# Binary Search Trees: every left value below, every right above

[Repository root](../README.md) | Exact source inventory

## What this topic covers

A search tree is the trees chapter's shape with one rule added: every value in a node's left subtree is smaller than the node, and every value in its right subtree is larger. That single rule is what turns a structure you can walk into a structure you can search, because it lets a question throw away a whole subtree at each step.

The chapter moves in a fixed order. The first row states the rule and the two readings of it, the cheap one over children and the correct one over intervals. The next four rows use the rule to search, to insert, to delete and to find the two extremes, which is the whole of the structure's maintenance. Validation, the kth value in both directions, the floor and the ceiling, and the successor and predecessor follow, and each of them is the rule read in one direction.

The second half is about rebuilding and about the rule as a decision. The lowest common ancestor, the two-sum pair, the iterator, the swapped pair and the tree built back from its preorder all lean on the ordered walk. The last rows turn a sorted array into a tree, balance one, find the largest search tree inside an arbitrary tree, and sum a range by pruning the sides the rule rules out.

The first row's lesson inserts seven values and reads every consequence off the result: the walk in order gives twenty through eighty, the tree is two levels tall, the two extremes take four steps between them, a value takes three steps to find or to miss, and both readings accept the tree. A second shape, built from a level-order array rather than by insertion, passes the cheap reading and fails the bounded one at a six that sits outside the interval between ten and fifteen. A third shape repeats the root's value and fails both readings. The second row spends the rule: asking for forty compares fifty, thirty and forty in three steps, asking for forty-five compares the same three values and misses in three, the rank of fifty is three after three nodes are asked, the window from thirty-five to sixty-five answers forty, fifty and sixty after five visits, and two halves of the tree merge into thirty, forty, fifty, sixty, seventy and eighty. The third row inserts instead of searching: the seven lesson values take ten comparisons to build, ninety and ten each cost three and grow the height to three, a duplicate changes nothing, and the same seven values make a chain of height six from a sorted stream but a tree of height two from a mixed one. The fourth row removes instead of adding: a leaf is one link cleared in three comparisons, a node with two children is replaced by its successor and the successor removed in its turn, the root changes to sixty when it is removed, the predecessor gives another valid tree with a root of forty, and a value that is not there changes nothing. The fifth row reads the two ends instead of the whole tree: the smallest and the largest of the lesson tree cost two edges each, a sorted stream makes the smallest value the root so that end is free while the largest is six edges away, and an empty tree has neither end. The sixth row turns the rule into a test: a shape of five nodes passes the cheap reading and is refused by the bounded one at a six that lies outside the interval between ten and fifteen, the ordered walk refuses the same shape one visit sooner at a descent from ten to six, a repeated value is refused because the interval is open, and an empty shape is a search tree because it holds nothing that could break the rule. The seventh row spends the order as a position: the kth smallest value is the kth value the walk emits, so on the lesson tree the first value costs one visit and three pushes, the third costs three visits, and the seventh costs the whole tree, while reading the tree and sorting it costs seven visits for the same answer. A k of zero is refused before anything is read and a k larger than the tree only after the walk runs out. The eighth row reads the same order from the other end: the mirror walk that visits right, node and left emits the values decreasing, so on the lesson tree the largest value costs one visit and three pushes and the kth largest costs k visits, while on a chain from one to seven the largest value is seven pushes away and the smallest is free. The decreasing order is also the order in which the sums of larger values are built, so the same walk answers the running total of the practice problem. The ninth row asks about a neighbour instead of a position: the floor of a value is the largest value not above it and the ceiling the smallest not below it, and one descent answers both by keeping the best candidate seen so far. On the lesson tree the floor of forty-five is forty and its ceiling fifty, both after three comparisons along the same path, forty and ninety have one end missing, and an empty tree has neither. The tenth row asks for a neighbour by name: the successor of a value is the leftmost value of its right subtree when it has one, and otherwise the last ancestor the descent went left from. On the lesson tree the successor of fifty is sixty after two comparisons, the successor of forty is fifty after three, the largest value has none, a value that is not in the tree has no neighbour, and an empty tree has neither. The eleventh row asks for the neighbour on the other side: the predecessor of a value is the largest value of its left subtree when it has one, and otherwise the last ancestor the descent went right from. On the lesson tree the predecessor of fifty is forty after two comparisons, the predecessor of forty is thirty after three, the smallest value has none, and a value that is not in the tree has no neighbour even though the ordered walk names the value just below it. The twelfth row asks about two values at once: the lowest common ancestor is the deepest node whose subtree holds both, and the rule decides it at each node, because a pair that is entirely below the node goes left, a pair entirely above goes right, and the node where the pair parts is the answer. On the lesson tree twenty and forty answer thirty after two comparisons, twenty and seventy answer fifty after one, a pair that includes fifty stops at the root, and two values that both lie beyond the same leaf have no ancestor at all. The thirteenth row asks for two values that add to a target: the walk in order hands the question to two pointers, because it reads the values sorted, so the smallest and the largest are compared and each comparison drops one end. On the lesson tree a target of one hundred is answered by the two ends after a single move, sixty is answered after five, ninety-five has no pair and costs six, and every one of those targets reads all seven values first. A set of the values already read answers the same question without the order and stops as soon as a complement arrives, which is four reads for sixty and all seven for the target with no pair. The fourteenth row turns the walk into an iterator: the loop over a stack is cut into a constructor, a hasNext and a next, and the stack holds the pending left edge so its top is always the next value. On the lesson tree the construction pushes fifty, thirty and twenty, the fourth call pushes the left edge of the right subtree and grows the stack to two, and seven values cost seven pushes and seven pops with the pending count never passing three. The eager form reads all seven before the first value, which is the trade the row sets out. The fifteenth row repairs a tree instead of reading it: two values have been exchanged, and the order in order shows them as descents, so on the lesson tree the exchange of twenty and sixty makes the order sixty, thirty, forty, fifty, twenty, seventy and eighty, with two descents after six comparisons, while a chain of three values with its neighbours exchanged breaks the order once and needs two comparisons. The first descent names the larger value and the last names the smaller, which is why both ends are kept, and exchanging them gives back twenty through eighty. The sixteenth row builds a tree from its preorder instead of reading one: the first value is the root, and one upper bound decides where each subtree ends, so on the lesson sequence of seven values the build reads each value once, makes fifteen calls and thirteen comparisons, and gives back twenty through eighty. An insertion build answers the same question with ten comparisons on that balanced shape but twenty one on a chain of seven values, which is the trade the row sets out. The seventeenth row builds a tree from values that are already in order: the middle of each range becomes the node, so the two halves differ by at most one and the tree is balanced by construction. On the judge's array of five values the build makes eleven calls, reads each value once and returns a tree of height three, and the lower middle and the upper middle give two different trees that the judge accepts equally. The list form cannot index into the middle, so the count gives the shape and a cursor fills the values in order. The eighteenth row balances a tree instead of building one from an array: it reads the tree in order, which gives the values sorted, and rebuilds from the middle of that order, so the chain of seven values falls from height seven to height three while the chapter's lesson tree, already balanced, keeps its shape and its height. The old shape is thrown away, which costs the whole order in space and is the trade the row sets out against rotating the links. The nineteenth row finds the largest search tree inside a binary tree: whether a subtree is one is decided by its children, so the walk goes from the leaves up and each node reports whether its subtree is a search tree, how many nodes it holds, and its smallest and largest values. On the row's lesson tree of six nodes the largest search subtree holds three nodes and sums to fourteen, and the chapter's own lesson tree is a search tree whole, at seven nodes and a sum of 350. The twentieth row adds the values of a search tree that fall inside a range, and the whole reading is one comparison per side: a node below the low end rules out its whole left subtree because every value there is smaller, and a node above the high end rules out its right one. On the chapter's lesson tree the range 30 to 60 sums to 180 after six visits and prunes two subtrees, while the full walk over the same tree needs seven visits for the same sum; a range of 10 to 90 visits all seven and prunes nothing, and a range of 100 to 200 sums nothing after three visits and prunes three. A chain of seven values with the range 6 to 7 shows what pruning does not buy: it prunes five subtrees and still visits every node, because a chain has no side to skip. The practice is 230, the kth smallest value found by counting the left subtree instead of walking, and 96, the number of shapes a range allows; both are free on the judge, and 938, the row's own problem, was already published by the sixth row. DFS + BST Pruning is new to the atlas, so the row writes patterns/dfs-bst-pruning.md with a compiled template. All of that is locally reviewed here. All twenty source rows are finished, which closes chapter 19.

## Why it matters and where it appears

The rule shows up wherever a lookup has to be cheaper than a scan: a database index, a file system's directory tree, a symbol table, an ordered map, a range query, an autocomplete list that needs its neighbours. It also shows up in interviews far more often than the plain tree, because the rule turns a general walk into a decision.

The cost profile is the reason the rule exists. A balanced search tree answers a lookup in the logarithm of its size, and the same values inserted in sorted order make a chain that answers in linear time. Most of this chapter is about which side to take, and about the order the rule guarantees once the sides are right.

## Prerequisites

Read the [trees](../18-trees/README.md) chapter for the node, the walk in order and the height, the [recursion](../12-recursion/README.md) chapter for a function that calls itself on a smaller input, and the [searching algorithms](../06-searching-algorithms/README.md) chapter for the halving idea this structure makes concrete. This lesson needs the idea that a comparison can discard a part of the input.

## Fundamental concepts and terminology

- A search tree is a binary tree where every value in a node's left subtree is smaller than the node.
- The same rule on the other side: every value in a node's right subtree is larger than the node.
- The rule is an invariant, so it holds at every node, not only at the root.
- A value equal to a node belongs on neither side, so a search tree keeps one place per value.
- The walk in order reads a search tree sorted, which is the rule seen as a sequence.
- A search follows one side per step, so its cost is the height of the tree.
- A search's path is the values it compared, and a miss ends where the value would have been inserted.
- An insert follows the same path as a search and hangs the new node on the empty reference where the search stopped.
- A new node always arrives as a leaf, so an insert moves nothing that is already in the tree.
- The arrival order decides the shape: a sorted stream builds a chain and a mixed stream keeps the tree shallow.
- A removal has three cases: a leaf clears one link, a node with one child lifts that child, and a node with two children is replaced.
- The successor is the smallest value of the right subtree, and the predecessor the largest value of the left subtree.
- The smallest value is the end of the left edge and the largest the end of the right edge.
- An end costs the length of its edge, so a root that is itself an end costs nothing on that side.
- The two ends of one tree can cost very different amounts, because the shape decides each edge.
- A rank counts the values smaller than a value, and a subtree's size answers for all of them at once.
- A range enters only the subtrees its two bounds allow, so the sides the bounds rule out are never read.
- Two search trees are merged by reading each order and then merging the two sorted lists.
- The smallest value sits at the end of the left edges and the largest at the end of the right ones.
- The cheap reading compares a node with its two children, and it accepts shapes that break the rule.
- The bounded reading carries an open interval down from the root, and it accepts only the rule.
- An interval's floor is the largest value seen on the way right, and its ceiling the smallest seen on the way left.
- A level-order array with holes is how a judge prints a shape, and it is read in the queue form.
- The slot form keeps a hole's position, so the children of slot `i` stay at `2i + 1` and `2i + 2`.
- A sorted insertion order builds a chain, whose height is one less than its size.
- A balanced search tree keeps its height near the logarithm of its size, which is the cost it promises.
- Deleting a node with two children replaces it with its successor, which keeps the order.
- Trimming keeps the values inside a window and the relative order of what remains.
- A range sum prunes the subtree that the window rules out entirely.
- The interval of a node is the range its ancestors allow, and it narrows by one end at every step down.
- The interval is open at both ends, so a repeated value is refused rather than placed.
- The walk in order of a valid shape increases, so a descent in that walk is proof that the shape is not a search tree.
- The kth smallest value is the kth value the walk in order emits, so a position in the order is a position in the sorted values.
- A visit is one value emitted and a push is one node remembered, and the kth value costs k visits plus the pushes of the paths it enters.
- The stack of the loop holds the ancestors whose own value has not been emitted, deepest first.
- The mirror walk reads right, node and left, so it emits the values decreasing and its first visit is the largest.
- The kth largest value is the kth visit of the mirror walk, and the shape decides which of the two walks is cheap.
- A running total over the decreasing order gives every value the sum of everything larger than it.
- The floor of a value is the largest value not above it and the ceiling the smallest not below it, and one descent keeps both candidates.
- A missing floor or ceiling is reported as missing, because a placeholder compares like a real value.
- An exact match is both the floor and the ceiling of itself, so the descent can stop there.
- The successor of a value is the leftmost value of its right subtree, or the lowest ancestor on whose left it lies.
- The predecessor is the mirror, and the two together are the neighbours of a value in the order.
- A value that is not in the tree has no successor and no predecessor, because neither is defined for it.
- The lowest common ancestor of two values is the deepest node whose subtree holds both of them.
- The rule decides a pair at one node: both smaller goes left, both larger goes right, and the node where they part is the answer.
- A node counts as a descendant of itself, so a pair that includes the node stops there.
- Two search paths share a prefix, and its last value is the same ancestor, at the cost of both paths.
- The walk in order reads a search tree's values sorted, so a pair question on the tree is the two-pointer question of a sorted array.
- A sum that is too small can only grow, so the smallest value is dropped; a sum that is too large can only shrink, so the largest is dropped.
- A set of the values already read answers the pair question without the order, and it stops as soon as a complement arrives.
- The walk in order is a loop over a stack that holds the pending left edge, so an iterator is that loop stopped between two values.
- The top of the stack is the smallest value not yet emitted, and the stack is never taller than the tree.
- A value seen without being consumed is one remembered reference, and every later call has to respect it.
- The predecessor is the mirror of the successor: the largest value of the left subtree, or the last ancestor the descent went right from.
- A descent that records its best candidate answers a neighbour question even where the value is absent, while the ordered walk answers for the position instead.

## Complete source-order subtopic index

1. [BST Properties](notes/01-bst-properties.md). Locally reviewed teaching and code. Mapped technique: [Ordering Invariant](../patterns/ordering-invariant.md).
2. [Search in BST](notes/02-search-in-bst.md). Locally reviewed teaching and code. Mapped technique: [Ordered Traversal](../patterns/ordered-traversal.md).
3. [Insert in BST](notes/03-insert-in-bst.md). Locally reviewed teaching and code. Mapped technique: [Recursive / Iterative Search](../patterns/recursive-iterative-search.md).
4. [Delete in BST](notes/04-delete-in-bst.md). Locally reviewed teaching and code. Mapped technique: [Successor/Predecessor Replacement](../patterns/successor-predecessor-replacement.md).
5. [Find Minimum and Maximum](notes/05-find-minimum-and-maximum.md). Locally reviewed teaching and code. Mapped technique: [Extreme-Branch Traversal](../patterns/extreme-branch-traversal.md).
6. [Validate BST](notes/06-validate-bst.md). Locally reviewed teaching and code. Mapped techniques: [Lower-Upper Bound Recursion](../patterns/lower-upper-bound-recursion.md); [Inorder Traversal](../patterns/inorder-traversal.md).
7. [Kth Smallest Element](notes/07-kth-smallest-element.md). Locally reviewed teaching and code. Mapped technique: [Inorder Traversal](../patterns/inorder-traversal.md).
8. [Kth Largest Element](notes/08-kth-largest-element.md). Locally reviewed teaching and code. Mapped technique: [Reverse Inorder Traversal](../patterns/reverse-inorder-traversal.md).
9. [Floor and Ceil](notes/09-floor-and-ceil.md). Locally reviewed teaching and code. Mapped technique: [Ordered Search](../patterns/ordered-search.md).
10. [Inorder Successor](notes/10-inorder-successor.md). Locally reviewed teaching and code. Mapped technique: [Ancestor Tracking](../patterns/ancestor-tracking.md).
11. [Inorder Predecessor](notes/11-inorder-predecessor.md). Locally reviewed teaching and code. Mapped technique: [Left Subtree / Ancestor Tracking](../patterns/predecessor-routes.md).
12. [Lowest Common Ancestor](notes/12-lowest-common-ancestor.md). Locally reviewed teaching and code. Mapped technique: [BST Ordering](../patterns/bst-ordering.md).
13. [Two Sum in BST](notes/13-two-sum-in-bst.md). Locally reviewed teaching and code. Mapped techniques: [Inorder + Two Pointers](../patterns/inorder-two-pointers.md); [HashSet](../patterns/hash-set-membership.md).
14. [BST Iterator](notes/14-bst-iterator.md). Locally reviewed teaching and code. Mapped technique: [Controlled Stack-Based Inorder](../patterns/controlled-stack-inorder.md).
15. [Recover Swapped BST](notes/15-recover-swapped-bst.md). Locally reviewed teaching and code. Mapped technique: [Inorder Inversion Detection](../patterns/inorder-inversion-detection.md).
16. [Construct BST From Preorder](notes/16-construct-bst-from-preorder.md). Locally reviewed teaching and code. Mapped technique: [Upper-Bound Recursion](../patterns/upper-bound-recursion.md).
17. [Sorted Array to BST](notes/17-sorted-array-to-bst.md). Locally reviewed teaching and code. Mapped technique: [Divide and Conquer](../patterns/divide-and-conquer-analysis.md).
18. [Balance BST](notes/18-balance-bst.md). Locally reviewed teaching and code. Mapped technique: [Inorder + Balanced Reconstruction](../patterns/inorder-balanced-reconstruction.md).
19. [Largest BST in Binary Tree](notes/19-largest-bst-in-binary-tree.md). Locally reviewed teaching and code. Mapped technique: [Postorder Tree DP](../patterns/postorder-tree-dp.md).
20. [Range Sum of BST](notes/20-range-sum-of-bst.md). Locally reviewed teaching and code. Mapped technique: [DFS + BST Pruning](../patterns/dfs-bst-pruning.md).

## Important algorithms and recognition

- The rule is stated over subtrees, so a check that only compares a node with its children is the wrong check.
- The correct check carries an open interval, and the interval is created by the walk rather than stored in the tree.
- A search, an insert and the two extremes all descend one side at a time, so all four cost the height.
- The walk in order costs one visit per node and answers every question about the sorted sequence.
- A question about the kth value, a successor or a neighbour is a question about that order, not about the shape.
- A hit and a miss at the same depth cost the same, because both end after the last comparison.
- An insert and a miss compare the same nodes, so they cost the same.
- A duplicate belongs on neither side, so the insert stops on the node that holds it.
- A loop rewires the empty link it found and a recursion returns the rewritten subtree.
- A removal rewrites the link that pointed at the removed node, which is why the recursion returns a subtree.
- Neither end reads the other side of the tree, which is why the extremes are the cheapest question a search tree answers.
- An empty tree has no end, so the question is refused rather than answered with a placeholder.
- A range or a rank is cheaper than a full walk because it skips the subtrees the bounds exclude.
- Deleting a node with two children needs a replacement that keeps the order, and the successor is that replacement.
- A window or a range turns the rule into a decision that skips a subtree entirely.
- An array with holes has two readings, and the source decides which one is meant.
- A sorted insertion order makes a chain, so the height is the first thing to ask about any search tree.
- The order promised by the rule is the cheapest test of it: an unsorted walk in order is proof that the shape is wrong.
- A value outside its interval is refused at the node itself, so nothing below it is read.
- The bounded reading and the ordered reading refuse the same shapes, and they differ only in what they carry down.
- Two values exchanged far apart in the order break it twice, so both breaks are needed to name the pair.
- A walk that stops at the kth value costs k visits instead of the size of the tree, which is why the order is kept rather than rebuilt.
- Reading every value and sorting it answers the same position question for the price of the whole tree.
- A pair question on a search tree is a two-pointer question on its order, because the walk already returns the values sorted.
- The mirror of a position question is the same walk with the two sides exchanged, so it costs the same k visits.
- A sum of larger values is a running total over the decreasing order, not a search for each value.
- When there is no tree, the kth largest has to be maintained rather than read, and k values are enough to maintain.
- A neighbour question keeps the best candidate rather than the node the search ends on, because the search ends on a leaf.
- The candidate changes only when the search moves towards the target, so each question has one place where its answer changes.
- A sorted array answers the same two boundaries by halving, and the floor boundary is also the insert position.
- The ancestor that answers a successor is the last one the descent went left from, so one pass records it.
- A right subtree answers the other case, and its leftmost value costs one edge below the node.
- An ancestor is only useful where it is met, so it is carried down the recursion rather than stored on the nodes.
- The two neighbour questions are one descent with the record kept on opposite sides, so the predecessor costs what the successor costs.
- An absent value splits the two readings: the descent has no neighbour to report and the walk has a position.
- A pair question is decided at one node, so the descent costs the depth of the answer rather than the size of the tree.
- Without the ordering rule the same question needs a report from both children, which visits every node.
- A descent that runs out of nodes answers nothing, because no node then holds both values.
- The order a search tree's walk produces is the cheapest sorting a pair question can be given, because it costs one visit per node.
- The ordered form reads every node before the pointers start, so its reads do not depend on the target and only its moves do.
- Two iterators over the order, one from each end, answer the same question with the height of the tree in space instead of the whole list.
- An iterator costs one push and one pop per value over the whole walk, so the average of one call is constant.
- The eager form and the iterator emit the same order, and they differ in when the work happens and what they keep.
- Neither form survives a change to the tree between two values, because the stack or the list describes a tree that no longer exists.
- A search tree promises where a whole subtree stands, so one comparison can rule a subtree out without entering it.
- A range walk returns early on the side the rule rules out, which is what makes it cheaper than a full traversal on a balanced tree.
- On a chain the rule has no side to skip, so pruning saves prunes and not visits.
- The same rule that prunes a range walk decides which side holds the kth value, and counts the shapes a range allows.

## Related patterns and comparisons

- [Ordering Invariant](../patterns/ordering-invariant.md) is the guide this row writes, for the rule, its two readings and the array forms.
- [Ordered Traversal](../patterns/ordered-traversal.md) is the guide the second row writes, for the descent, the path, the rank, the range and the merge.
- [Recursive / Iterative Search](../patterns/recursive-iterative-search.md) is the guide the third row writes, for the two forms of the descent and what each one rewires.
- [Successor/Predecessor Replacement](../patterns/successor-predecessor-replacement.md) is the guide the fourth row writes, for the three cases of removal and the two replacements.
- [Extreme-Branch Traversal](../patterns/extreme-branch-traversal.md) is the guide the fifth row writes, for the two edges and what they cost.
- [Lower-Upper Bound Recursion](../patterns/lower-upper-bound-recursion.md) is the guide the sixth row writes, for the interval that travels down and the questions it answers.
- [Inorder Traversal](../patterns/inorder-traversal.md) is the guide the sixth row writes, for the ordered walk as a test and as a search, and the seventh row reuses it for the walk as a position.
- [Reverse Inorder Traversal](../patterns/reverse-inorder-traversal.md) is the guide the eighth row writes, for the mirror walk, the position from the top and the running total.
- [Ordered Search](../patterns/ordered-search.md) is the guide the ninth row writes, for the descent, the floor and the ceiling, and the two boundaries of a range.
- [Ancestor Tracking](../patterns/ancestor-tracking.md) is the guide the tenth row writes, for the record kept on the way down and the values carried to a node's descendants.
- [Left Subtree / Ancestor Tracking](../patterns/predecessor-routes.md) is the guide the eleventh row writes, for the mirror case, the record kept on the way right and the two readings of an absent value.
- [BST Ordering](../patterns/bst-ordering.md) is the guide the twelfth row writes, for the rule as a decision, the three arrangements of a pair and the descent that stops where they part.
- [Inorder + Two Pointers](../patterns/inorder-two-pointers.md) is the guide the thirteenth row writes, for the walk that produces the order and the two ends that consume it.
- [HashSet membership](../patterns/hash-set-membership.md) is the guide the thirteenth row reuses, for the set that answers whether a complement has already been read.
- [Controlled Stack-Based Inorder](../patterns/controlled-stack-inorder.md) is the guide the fourteenth row writes, for the walk cut into a constructor, a hasNext and a next.
- [Inorder Inversion Detection](../patterns/inorder-inversion-detection.md) is the guide the fifteenth row writes, for the pass that remembers one value and keeps the first and last descent.
- [Upper-Bound Recursion](../patterns/upper-bound-recursion.md) is the guide the sixteenth row writes, for the build that reads a preorder once with one bound and a pointer.
- [Divide and Conquer](../patterns/divide-and-conquer-analysis.md) is the guide the seventeenth row reuses, for the split that halves the range and recurses on both sides.
- [Inorder + Balanced Reconstruction](../patterns/inorder-balanced-reconstruction.md) is the guide the eighteenth row writes, for the walk that collects the order and the middle that rebuilds it.
- [Postorder Tree DP](../patterns/postorder-tree-dp.md) is the guide the nineteenth row writes, for the report a node sends up once its two children have answered.
- [DFS + BST Pruning](../patterns/dfs-bst-pruning.md) is the guide the twentieth row writes, for the walk that skips the subtrees the ordering rule rules out.
- [Tree Shape Vocabulary](../patterns/tree-shape-vocabulary.md) is the guide the previous chapter wrote, for the words this chapter assumes.
- [Recursive DFS](../patterns/recursive-dfs.md) is the shape every walk in this chapter uses.
- [Binary Search Sorted Space](../patterns/binary-search-sorted-space.md) is the array version of the halving this structure performs on a shape.
- [Iterative Depth-First Search](../patterns/iterative-depth-first-search.md) is the form the iterator row of this chapter builds on.

## Available Java implementations and tests

- [BstNode](src/main/java/atlas/atbst/BstNode.java) is the node every row of this chapter shares: one value and two references, with a slot builder and a queue builder for shapes that insertion cannot produce.
- [BstEngine](src/main/java/atlas/atbst/BstEngine.java) is the row's reading of a tree: insert, search, the two extremes, the walk in order, the cheap reading, the bounded reading, the first node outside its interval and the inversions of the order, with the steps and visits each one costs. [BstDemo](src/main/java/atlas/atbst/BstDemo.java) prints the lesson's counters and the counters of the two wrong shapes.
- [BstSearch](src/main/java/atlas/atbst/BstSearch.java) is the second row's reading: the descent with its path, the same descent as a recursion, the rank, the range and the merge of two orders. [SearchDemo](src/main/java/atlas/atbst/SearchDemo.java) prints the lesson's paths, its ranks, its windows and the merged order.
- [BstInsert](src/main/java/atlas/atbst/BstInsert.java) is the third row's reading: the insert as a loop and as a recursion, a stream builder, and the path that says where a value would hang. [InsertDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/InsertDemo.java) prints the lesson's comparisons, the two heights a stream can build and the duplicate case.
- [BstDelete](src/main/java/atlas/atbst/BstDelete.java) is the fourth row's reading: the removal with the successor, the same removal with the predecessor, the two neighbour queries and the counters. [DeleteDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/DeleteDemo.java) prints the three cases, the two roots and the edges.
- [BstExtreme](src/main/java/atlas/atbst/BstExtreme.java) is the fifth row's reading: the two ends as loops and as recursions, the two edges and their counters. [ExtremeDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/ExtremeDemo.java) prints the lesson's ends, the chain's two costs and the refused empty tree.
- [BstValidate](src/main/java/atlas/atbst/BstValidate.java) is the sixth row's reading: the bounded reading and the ordered reading, each as a recursion, the ordered reading again as a loop over an explicit stack, the two violation messages and the visits each one costs. [ValidateDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/ValidateDemo.java) prints the lesson's visits, the wrong shape's two refusals and the answers of both problems.
- [Q938](src/main/java/atlas/atbst/Q938.java) adds the values inside a range and reads only the sides the range allows, and [Q99](src/main/java/atlas/atbst/Q99.java) exchanges the two values that break the order without moving a link.
- [BstKth](src/main/java/atlas/atbst/BstKth.java) is the seventh row's reading: the kth value as a loop over a stack and as a recursion with a counter, the first k values, the same value found by sorting, and the visits and pushes each one costs. [KthDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/KthDemo.java) prints the lesson's positions, the chain's two costs and the refusals.
- [BstLargest](src/main/java/atlas/atbst/BstLargest.java) is the eighth row's reading: the kth largest value as a mirror loop and as a recursion, the first k values of the decreasing order, the same value found by sorting, and the visits and pushes each one costs. [LargestDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/LargestDemo.java) prints the lesson's positions, the chain's two costs and the refusals.
- [BstFloorCeil](src/main/java/atlas/atbst/BstFloorCeil.java) is the ninth row's reading: the floor and the ceiling as loops and as recursions, the pair of one target, and the steps and the path each one costs. [FloorDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/FloorDemo.java) prints the lesson's four targets, the missing ends and the pair of an empty tree.
- [BstSuccessor](src/main/java/atlas/atbst/BstSuccessor.java) is the tenth row's reading: the successor and the predecessor as one descent with a record, the pair of one value, and the steps and the path each one costs. [SuccessorDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/SuccessorDemo.java) prints the lesson's five values, the two missing neighbours and the empty tree.
- [Q744](src/main/java/atlas/atbst/Q744.java) finds the smallest letter greater than a target with a wrap, and [Q1315](src/main/java/atlas/atbst/Q1315.java) adds the values whose grandparent is even by carrying two levels down.
- [BstPredecessor](src/main/java/atlas/atbst/BstPredecessor.java) is the eleventh row's reading: the predecessor as one descent with a record and as a recursion, the ordered walk that answers the position instead, and the steps and visits each one costs. [PredecessorDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/PredecessorDemo.java) prints the lesson's five values, the walk's answers for the same five, the empty tree and the routes of two values.
- [Q414](src/main/java/atlas/atbst/Q414.java) finds the third distinct maximum by keeping three places, and [Q1475](src/main/java/atlas/atbst/Q1475.java) gives every price the first discount to its right with a stack.
- [BstLca](src/main/java/atlas/atbst/BstLca.java) is the twelfth row's reading: the ancestor as one descent and as a recursion, the same answer taken from the two search paths, and the steps and the path each one costs. [LcaDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/LcaDemo.java) prints the lesson's five pairs, the paths route, the absent pair and the empty tree.
- [Q235](src/main/java/atlas/atbst/Q235.java) descends the side the pair shares and returns the node where it parts, and [Q236](src/main/java/atlas/atbst/Q236.java) answers the general tree's version by collecting the two reports from below.
- [BstTwoSum](src/main/java/atlas/atbst/BstTwoSum.java) is the thirteenth row's reading: the pair from the walk and two pointers, the same question from a set of the values read, and the reads and moves each one costs. [TwoSumDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/TwoSumDemo.java) prints the lesson's four targets by both forms, the two routes and the empty tree.
- [Q167](src/main/java/atlas/atbst/Q167.java) answers the pair on a sorted array with two positions, and [Q1](src/main/java/atlas/atbst/Q1.java) answers it on an unsorted array with a map from value to index.
- [BstIterator](src/main/java/atlas/atbst/BstIterator.java) is the fourteenth row's reading: the iterator over one stack with its pushes, pops and pending count, and the eager form that reads the whole order first. [IteratorDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/IteratorDemo.java) prints the lesson's seven values with their counts, the eager form, the empty tree and the chain.
- [BstSwaps](src/main/java/atlas/atbst/BstSwaps.java) is the fifteenth row's reading: one pass with a remembered value, the two references that keep the first and last descent, the array form that answers by position, and the rebuild with the two values exchanged. [SwapDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/SwapDemo.java) prints the lesson's broken order and its repair, the near pair, the empty tree and the array form.
- [Q98](src/main/java/atlas/atbst/Q98.java) judges the tree by the order rather than by bounds, and [Q501](src/main/java/atlas/atbst/Q501.java) counts runs of equal values with the same remembered value.
- [BstPreorder](src/main/java/atlas/atbst/BstPreorder.java) is the sixteenth row's reading: one pointer, one upper bound, the calls and comparisons the build makes, and the insertion build that answers the same question by walking a path. [PreorderDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/PreorderDemo.java) prints the lesson's build, the chain, the empty sequence and both practice examples.
- [Q1008](src/main/java/atlas/atbst/Q1008.java) builds a search tree from one order with a bound, and [Q105](src/main/java/atlas/atbst/Q105.java) builds any tree from two orders with a count.
- [BstBalanced](src/main/java/atlas/atbst/BstBalanced.java) is the seventeenth row's reading: the lower and upper middle builds with their calls and nodes, the height and balance checks, and the list form that fills values from a cursor. [BalancedDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/BalancedDemo.java) prints both middles, the seven-value case, the list form and both practice examples.
- [Q108](src/main/java/atlas/atbst/Q108.java) builds a balanced tree from a sorted array, and [Q109](src/main/java/atlas/atbst/Q109.java) builds the same from a sorted list by filling the shape in order.
- [BstRebalance](src/main/java/atlas/atbst/BstRebalance.java) is the eighteenth row's reading: the order collected from a tree, the rebuild from its middle, and the nodes and calls each pass costs. [RebalanceDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/RebalanceDemo.java) prints the chain before and after, the lesson tree that keeps its shape, the empty tree and both practice examples.
- [Q1382](src/main/java/atlas/atbst/Q1382.java) balances a search tree by rebuilding its order, and [Q889](src/main/java/atlas/atbst/Q889.java) rebuilds a tree from two orders that are not sorted.
- [BstSubtree](src/main/java/atlas/atbst/BstSubtree.java) is the nineteenth row's reading: the report a node sends up, the largest search subtree by count and by sum, and the visits the walk makes. [SubtreeDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/SubtreeDemo.java) prints the lesson tree, the chapter tree, the single value, the empty tree, the negative values and both practice examples.
- [Q1373](src/main/java/atlas/atbst/Q1373.java) keeps the largest sum of a search subtree, and [Q968](src/main/java/atlas/atbst/Q968.java) keeps a coverage state instead of a range.
- [BstRange](src/main/java/atlas/atbst/BstRange.java) is the twentieth row's reading: the range walk with its visits and prunes, and the full walk it is compared against. [RangeDemo](../19-binary-search-trees-bst/src/main/java/atlas/atbst/RangeDemo.java) prints the lesson tree, the range that covers everything, the range that covers nothing, the single value, the empty tree, the chain and both practice readings.
- [Q230](src/main/java/atlas/atbst/Q230.java) finds the kth smallest value by counting the left subtree instead of walking, and [Q96](src/main/java/atlas/atbst/Q96.java) counts the shapes a range allows.
- [Q173](src/main/java/atlas/atbst/Q173.java) is the judge's iterator over the same stack, and [Q284](src/main/java/atlas/atbst/Q284.java) wraps an iterator so that its next value can be seen before it is consumed.
- [Q34](src/main/java/atlas/atbst/Q34.java) finds the first and last position of a value with two boundaries, and [Q35](src/main/java/atlas/atbst/Q35.java) finds the position where a value belongs.
- [Q1038](src/main/java/atlas/atbst/Q1038.java) turns every value into itself plus the sum of the larger values with one running total, and [Q703](src/main/java/atlas/atbst/Q703.java) keeps the kth largest of a stream in a heap of k values.
- [Q653](src/main/java/atlas/atbst/Q653.java) answers a pair question with two pointers on the order, and [Q897](src/main/java/atlas/atbst/Q897.java) rewrites the shape so that the order runs down one chain.
- [Q671](src/main/java/atlas/atbst/Q671.java) finds the smallest value above the root of a special tree, and [Q654](src/main/java/atlas/atbst/Q654.java) builds the tree whose every root is the largest value of its range.
- [Q450](src/main/java/atlas/atbst/Q450.java) removes one key and returns the root, and [Q2196](src/main/java/atlas/atbst/Q2196.java) builds a tree from the links a list of descriptions names.
- [Q701](src/main/java/atlas/atbst/Q701.java) inserts one value and returns the root, and [Q1569](src/main/java/atlas/atbst/Q1569.java) counts the orders that build the same tree from the first value's split.
- [Q700](src/main/java/atlas/atbst/Q700.java) returns the node a search stops on, with its subtree, and [Q1305](src/main/java/atlas/atbst/Q1305.java) reads two trees in order and merges the two lists.
- [Q530](src/main/java/atlas/atbst/Q530.java) keeps the previous value of the ordered walk and remembers the smallest gap, and [Q669](src/main/java/atlas/atbst/Q669.java) keeps the values inside a window by taking the subtree that answers for each value outside it.
- [IteratorTest](src/test/java/atlas/atbst/IteratorTest.java) checks the lesson's first three calls and their pushes, pops and pending counts, the rest of the sequence, the pushes against the size on three hundred random trees, the lazy and eager forms against each other, the eager form's reads before the first value, the empty tree, the chain, a single node, the refused call at the end and the pending count against the height, and [IteratorPracticeTest](src/test/java/atlas/atbst/IteratorPracticeTest.java) checks the official examples of both problems, the judge's iterator against the order on two hundred random trees, the peeking iterator against a cursor on two hundred random sequences, an empty source and a single value.
- [SubtreeTest](src/test/java/atlas/atbst/SubtreeTest.java) checks the lesson tree's three-node answer and its visits, the chapter tree that is a search tree whole, one value, the empty tree, the negative values, a leaf that makes its parent a search tree, the visits against the node count on a hundred random shapes and the largest subtree against a brute force on two hundred random shapes, and [SubtreePracticeTest](src/test/java/atlas/atbst/SubtreePracticeTest.java) checks the official examples of both problems, the empty and single cases, the sum reading against the engine on two hundred random shapes, a chain's cameras and the camera reading against a brute force over every set of cameras on small trees.
- [RebalanceTest](src/test/java/atlas/atbst/RebalanceTest.java) checks the chain that falls from height seven to three, the order it keeps and the counts of both passes, the lesson tree that keeps its shape, the empty tree, one value, a repeated value, the order and the balance on two hundred random trees, the smallest possible height on every count up to thirty one and the reset between two rebalances, and [RebalancePracticeTest](src/test/java/atlas/atbst/RebalancePracticeTest.java) checks the official examples of both problems, the empty trees, the balance reading on two hundred random trees and the two-order reading on two hundred random trees.
- [BalancedTest](src/test/java/atlas/atbst/BalancedTest.java) checks the lesson's two middles and their orders, the calls and nodes, the seven-value case where both middles agree, the empty array, one value, the balance and height on two hundred random arrays and the list form against the upper middle, and [BalancedPracticeTest](src/test/java/atlas/atbst/BalancedPracticeTest.java) checks the official examples of both problems, the empty and single cases, the array reading against the engine on two hundred random arrays, the list reading against the engine and the list reading against the array on two hundred random values.
- [PreorderTest](src/test/java/atlas/atbst/PreorderTest.java) checks the lesson's two orders and its calls and comparisons, the insertion build's comparisons on the lesson tree and on a chain, the empty sequence, one value, a repeated value that lands on the left, the round trip on two hundred random trees and the reset between two builds, and [PreorderPracticeTest](src/test/java/atlas/atbst/PreorderPracticeTest.java) checks the official examples of both problems, the bound reading against the insertion build on two hundred random sequences, the two-order reading on two hundred random trees, one value and two empty orders.
- [SwapTest](src/test/java/atlas/atbst/SwapTest.java) checks the lesson's order and its two descents, the pair the two ends name, the repair, the near pair that breaks the order once, the clean tree that refuses to name a pair, the empty tree, the array form against the walk on two hundred random trees, the array repair and the exchange that keeps the shape, and [SwapPracticeTest](src/test/java/atlas/atbst/SwapPracticeTest.java) checks the official examples of both problems, the trap trees whose local pairs all look right, the empty tree, the validation reading against the bounds reading on two hundred random shapes, the lesson's modes, two modes that tie and a repeated value.
- [TwoSumTest](src/test/java/atlas/atbst/TwoSumTest.java) checks the lesson's three pairs and their reads and moves, the target with no pair, the order the walk builds, the set's four counts, the two forms against each other on three hundred random trees, the whole-tree read of the ordered form, the early stop of the set, the printed routes, a single node and the empty tree, and [TwoSumPracticeTest](src/test/java/atlas/atbst/TwoSumPracticeTest.java) checks the official examples of both problems, the sorted pair against a brute force on two hundred random arrays, the unsorted pair against a brute force on two hundred random arrays, the missing pair in both, and the first index of a repeated value.
- [LcaTest](src/test/java/atlas/atbst/LcaTest.java) checks the lesson's five pairs and their steps and paths, the pair that includes the node, the recursion against the loop on three hundred random trees, the paths route against the descent on three hundred random trees, the answer as an ancestor of both values, an absent pair, the empty tree, the step count against the path and the printed routes, and [LcaPracticeTest](src/test/java/atlas/atbst/LcaPracticeTest.java) checks the official examples of both problems, the search tree's answer against the paths route on two hundred random trees, the general tree's answer against a brute force on two hundred random shapes, a chain, the root as one of the values, and the one value a general tree reports when the other is absent.
- [PredecessorTest](src/test/java/atlas/atbst/PredecessorTest.java) checks the lesson's five values and their steps and paths, both cases of the predecessor, the recursion against the loop on two hundred random trees, the ordered walk that answers an absent value's position, the smallest value, the empty tree, the step count against the path, and [PredecessorPracticeTest](src/test/java/atlas/atbst/PredecessorPracticeTest.java) checks the official examples of both problems, the duplicates, the third maximum against a sorted set on two hundred random arrays, the prices against a brute force on two hundred random arrays, and a chain of equal prices.
- [SuccessorTest](src/test/java/atlas/atbst/SuccessorTest.java) checks the lesson's five values and their steps and paths, both cases of the successor, the mirror predecessor, an absent value, the empty tree, the neighbours against the order on three hundred random trees, the step count against the path and the printed pair, and [SuccessorPracticeTest](src/test/java/atlas/atbst/SuccessorPracticeTest.java) checks the official examples of both problems, the wrap, the letters against a linear scan on two hundred random arrays, a tree without an even grandparent, the grandparent sum against a brute force on two hundred random trees, and a chain of even values.
- [FloorTest](src/test/java/atlas/atbst/FloorTest.java) checks the lesson's four targets and their steps and paths, the exact value, the two missing ends, the recursion against the loop on two hundred random trees, an empty tree, the neighbours against the sorted order on three hundred random trees, the step count against the path and the printed pair, and [FloorPracticeTest](src/test/java/atlas/atbst/FloorPracticeTest.java) checks the official examples of both problems, an absent value, the range against a linear scan on two hundred random arrays, the insert position against the count of smaller values on two hundred random arrays, the empty array and the ends, and the duplicates.
- [LargestTest](src/test/java/atlas/atbst/LargestTest.java) checks the lesson's three positions and their visits and pushes, the recursion against the loop on every position, the first k values of the decreasing order, the sort against the walk, the refusals, a chain that costs what it emits, the bounds on the pushes, and the agreement of all three forms with the sorted order on three hundred random trees, and [LargestPracticeTest](src/test/java/atlas/atbst/LargestPracticeTest.java) checks the official examples of both problems, the running total against the sum of the larger values on two hundred random trees, the stream against a sorted list on two hundred random streams, and the duplicates.
- [KthTest](src/test/java/atlas/atbst/KthTest.java) checks the lesson's three positions and their visits and pushes, the recursion against the loop on every position, the first k values, the sort against the walk, the refusals, a chain that costs what it emits, the bounds on the pushes, a single node and an empty tree, and the agreement of all three forms with the sorted order on three hundred random trees, and [KthPracticeTest](src/test/java/atlas/atbst/KthPracticeTest.java) checks the official examples of both problems, a target outside every pair, the pair against a brute force on two hundred random trees, the chain's order and its missing left children on two hundred random trees, and a single node.
- [ValidateTest](src/test/java/atlas/atbst/ValidateTest.java) checks the lesson's three readings and their visits, the shape the cheap reading accepts and the bounded reading refuses, both violation messages, the repeated value, a single node and an empty shape, the agreement of the three readings with the sorted order on three hundred random shapes, and a chain of three hundred nodes walked without pending calls, and [ValidatePracticeTest](src/test/java/atlas/atbst/ValidatePracticeTest.java) checks the official examples of both problems, the nodes each range sum reads, a range outside every value, the sum against a brute force on two hundred random trees, and the recovery of two exchanged values against the sorted order and the original shape on two hundred random trees.
- [ExtremeTest](src/test/java/atlas/atbst/ExtremeTest.java) checks the lesson's two edges, the recursion against the loop, a chain with one free end, a root that is an end, the refused empty tree, a single node, and the agreement of both ends with the sorted order on three hundred random trees, and [ExtremePracticeTest](src/test/java/atlas/atbst/ExtremePracticeTest.java) checks the official examples of both problems, their edges, and the second minimum against a brute force on special trees.
- [DeleteTest](src/test/java/atlas/atbst/DeleteTest.java) checks the three cases, the root replacement, the predecessor variant, a missing value, the two neighbour queries, a single node and an empty tree, and the order and validity of two hundred random trees deleted value by value, and [DeletePracticeTest](src/test/java/atlas/atbst/DeletePracticeTest.java) checks the official examples of both problems, their edges, and the removal against the filtered order on two hundred random trees.
- [InsertTest](src/test/java/atlas/atbst/InsertTest.java) checks the lesson's comparisons and paths, the height each insert adds, the agreement of the recursion with the loop, the chain a sorted stream builds, the mixed stream, the duplicate, an empty tree, and the order and validity of three hundred random streams, and [InsertPracticeTest](src/test/java/atlas/atbst/InsertPracticeTest.java) checks the official examples of both problems, their edges, and the count against a brute force over every order of up to six values.
- [SearchTest](src/test/java/atlas/atbst/SearchTest.java) checks the lesson's paths and counts, the agreement of the recursion with the loop on every value, the rank, the three windows, the merge, an empty tree and a single node, and the agreement of the rank and the range with the sorted order on three hundred random trees, and [SearchPracticeTest](src/test/java/atlas/atbst/SearchPracticeTest.java) checks the official examples of both problems, their edges, the duplicates, and the agreement of the merge with the sorted union on two hundred random pairs of trees.
- [BstTest](src/test/java/atlas/atbst/BstTest.java) checks the lesson's order and counts, its two readings, the cost of a search, the wrong shape the cheap reading accepts, the repeated value both readings refuse, a single node and an empty tree, the two builders, and the agreement of the bounded reading with the sorted order on three hundred random trees, and [BstPracticeTest](src/test/java/atlas/atbst/BstPracticeTest.java) checks the official examples of both problems, their edges, and the agreement of the trim with the filtered order on two hundred random trees.

Run the tests with `mvn -q -f 19-binary-search-trees-bst/pom.xml test` or, without Maven, `javac` the sources and run the JUnit console per module, and run the lesson's demo with `java -cp 19-binary-search-trees-bst/target/classes atlas.atbst.BstDemo`. Use Java 17.

## Available diagrams

- [Range Sum of BST](diagrams/20-range-sum-of-bst.mmd) is the main diagram of the twentieth lesson, with [the decisions](diagrams/rs-report.mmd), [the cost](diagrams/rs-cost.mmd), [the forms](diagrams/rs-forms.mmd) and [the ledger](diagrams/rs-ledger.mmd), and [230](diagrams/rs-solution-230.mmd), [96](diagrams/rs-solution-96.mmd) and [the practice route](diagrams/rs-practice.mmd) cover its problems.
- [Largest BST in Binary Tree](diagrams/19-largest-bst-in-binary-tree.mmd) is the main diagram of the nineteenth lesson, with [the report](diagrams/lb-report.mmd), [the cost](diagrams/lb-cost.mmd), [the forms](diagrams/lb-forms.mmd) and [the ledger](diagrams/lb-ledger.mmd), and [1373](diagrams/lb-solution-1373.mmd), [968](diagrams/lb-solution-968.mmd) and [the practice route](diagrams/lb-practice.mmd) cover its problems.
- [Balance BST](diagrams/18-balance-bst.mmd) is the main diagram of the eighteenth lesson, with [the order](diagrams/rb-order.mmd), [the cost](diagrams/rb-cost.mmd), [the forms](diagrams/rb-forms.mmd) and [the ledger](diagrams/rb-ledger.mmd), and [1382](diagrams/rb-solution-1382.mmd), [889](diagrams/rb-solution-889.mmd) and [the practice route](diagrams/rb-practice.mmd) cover its problems.
- [Sorted Array to BST](diagrams/17-sorted-array-to-bst.mmd) is the main diagram of the seventeenth lesson, with [the middle](diagrams/bal-middle.mmd), [the cost](diagrams/bal-cost.mmd), [the forms](diagrams/bal-forms.mmd) and [the ledger](diagrams/bal-ledger.mmd), and [108](diagrams/bal-solution-108.mmd), [109](diagrams/bal-solution-109.mmd) and [the practice route](diagrams/bal-practice.mmd) cover its problems.
- [Construct BST From Preorder](diagrams/16-construct-bst-from-preorder.mmd) is the main diagram of the sixteenth lesson, with [the bound](diagrams/pre-bound.mmd), [the cost](diagrams/pre-cost.mmd), [the builds](diagrams/pre-builds.mmd) and [the ledger](diagrams/pre-ledger.mmd), and [1008](diagrams/pre-solution-1008.mmd), [105](diagrams/pre-solution-105.mmd) and [the practice route](diagrams/pre-practice.mmd) cover its problems.
- [Recover Swapped BST](diagrams/15-recover-swapped-bst.mmd) is the main diagram of the fifteenth lesson, with [the pass](diagrams/sw-pass.mmd), [the two ends](diagrams/sw-ends.mmd), [the readings](diagrams/sw-readings.mmd) and [the ledger](diagrams/sw-ledger.mmd), and [98](diagrams/sw-solution-98.mmd), [501](diagrams/sw-solution-501.mmd) and [the practice route](diagrams/sw-practice.mmd) cover its problems.
- [BST Iterator](diagrams/14-bst-iterator.mmd) is the main diagram of the fourteenth lesson, with [the stack](diagrams/it-stack.mmd), [the two forms](diagrams/it-lazy.mmd), [the readings](diagrams/it-forms.mmd) and [the ledger](diagrams/it-ledger.mmd), and [173](diagrams/it-solution-173.mmd), [284](diagrams/it-solution-284.mmd) and [the practice route](diagrams/it-practice.mmd) cover its problems.
- [Two Sum in BST](diagrams/13-two-sum-in-bst.mmd) is the main diagram of the thirteenth lesson, with [the two pointers](diagrams/ts-pointers.mmd), [the set](diagrams/ts-set.mmd), [the forms](diagrams/ts-forms.mmd) and [the ledger](diagrams/ts-ledger.mmd), and [167](diagrams/ts-solution-167.mmd), [1](diagrams/ts-solution-1.mmd) and [the practice route](diagrams/ts-practice.mmd) cover its problems.
- [Lowest Common Ancestor](diagrams/12-lowest-common-ancestor.mmd) is the main diagram of the twelfth lesson, with [the three cases](diagrams/lca-cases.mmd), [the two paths](diagrams/lca-paths.mmd), [the forms](diagrams/lca-forms.mmd) and [the ledger](diagrams/lca-ledger.mmd), and [235](diagrams/lca-solution-235.mmd), [236](diagrams/lca-solution-236.mmd) and [the practice route](diagrams/lca-practice.mmd) cover its problems.
- [Inorder Predecessor](diagrams/11-inorder-predecessor.mmd) is the main diagram of the eleventh lesson, with [the two cases](diagrams/pd-cases.mmd), [the walk](diagrams/pd-walk.mmd), [the forms](diagrams/pd-forms.mmd) and [the ledger](diagrams/pd-ledger.mmd), and [414](diagrams/pd-solution-414.mmd), [1475](diagrams/pd-solution-1475.mmd) and [the practice route](diagrams/pd-practice.mmd) cover its problems.
- [Inorder Successor](diagrams/10-inorder-successor.mmd) is the main diagram of the tenth lesson, with [the two cases](diagrams/sc-cases.mmd), [the ancestor](diagrams/sc-ancestor.mmd), [the forms](diagrams/sc-forms.mmd) and [the ledger](diagrams/sc-ledger.mmd), and [744](diagrams/sc-solution-744.mmd), [1315](diagrams/sc-solution-1315.mmd) and [the practice route](diagrams/sc-practice.mmd) cover its problems.
- [Floor and Ceil](diagrams/09-floor-and-ceil.mmd) is the main diagram of the ninth lesson, with [the candidate](diagrams/fc-candidates.mmd), [the two ends](diagrams/fc-ends.mmd), [the forms](diagrams/fc-forms.mmd) and [the ledger](diagrams/fc-ledger.mmd), and [34](diagrams/fc-solution-34.mmd), [35](diagrams/fc-solution-35.mmd) and [the practice route](diagrams/fc-practice.mmd) cover its problems.
- [Kth Largest Element](diagrams/08-kth-largest-element.mmd) is the main diagram of the eighth lesson, with [the mirror](diagrams/lg-order.mmd), [the cost](diagrams/lg-cost.mmd), [the forms](diagrams/lg-forms.mmd) and [the ledger](diagrams/lg-ledger.mmd), and [1038](diagrams/lg-solution-1038.mmd), [703](diagrams/lg-solution-703.mmd) and [the practice route](diagrams/lg-practice.mmd) cover its problems.
- [Kth Smallest Element](diagrams/07-kth-smallest-element.mmd) is the main diagram of the seventh lesson, with [the cost](diagrams/kth-cost.mmd), [the stack](diagrams/kth-stop.mmd), [the three forms](diagrams/kth-forms.mmd) and [the ledger](diagrams/kth-ledger.mmd), and [653](diagrams/kth-solution-653.mmd), [897](diagrams/kth-solution-897.mmd) and [the practice route](diagrams/kth-practice.mmd) cover its problems.
- [Validate BST](diagrams/06-validate-bst.mmd) is the main diagram of the sixth lesson, with [the interval](diagrams/val-bounds.mmd), [the order](diagrams/val-order.mmd), [the two readings](diagrams/val-forms.mmd) and [the ledger](diagrams/val-ledger.mmd), and [938](diagrams/val-solution-938.mmd), [99](diagrams/val-solution-99.mmd) and [the practice route](diagrams/val-practice.mmd) cover its problems.
- [Find Minimum and Maximum](diagrams/05-find-minimum-and-maximum.mmd) is the main diagram of the fifth lesson, with [the two edges](diagrams/ext-edges.mmd), [the chain](diagrams/ext-chain.mmd), [the two forms](diagrams/ext-forms.mmd) and [the ledger](diagrams/ext-ledger.mmd), and [671](diagrams/ext-solution-671.mmd), [654](diagrams/ext-solution-654.mmd) and [the practice route](diagrams/ext-practice.mmd) cover its problems.
- [Delete in BST](diagrams/04-delete-in-bst.mmd) is the main diagram of the fourth lesson, with [the three cases](diagrams/del-shapes.mmd), [the successor](diagrams/del-successor.mmd), [the two forms](diagrams/del-forms.mmd) and [the ledger](diagrams/del-ledger.mmd), and [450](diagrams/del-solution-450.mmd), [2196](diagrams/del-solution-2196.mmd) and [the practice route](diagrams/del-practice.mmd) cover its problems.
- [Insert in BST](diagrams/03-insert-in-bst.mmd) is the main diagram of the third lesson, with [the path](diagrams/ins-path.mmd), [the shape](diagrams/ins-shape.mmd), [the two forms](diagrams/ins-forms.mmd) and [the ledger](diagrams/ins-ledger.mmd), and [701](diagrams/ins-solution-701.mmd), [1569](diagrams/ins-solution-1569.mmd) and [the practice route](diagrams/ins-practice.mmd) cover its problems.
- [Search in BST](diagrams/02-search-in-bst.mmd) is the main diagram of the second lesson, with [the path](diagrams/sr-path.mmd), [the order](diagrams/sr-order.mmd), [the two forms](diagrams/sr-forms.mmd) and [the ledger](diagrams/sr-ledger.mmd), and [700](diagrams/sr-solution-700.mmd), [1305](diagrams/sr-solution-1305.mmd) and [the practice route](diagrams/sr-practice.mmd) cover its problems.
- [BST Properties](diagrams/01-bst-properties.mmd) is the main diagram of the first lesson, with [the two readings](diagrams/bp-local-global.mmd), [the interval](diagrams/bp-bounds.mmd), [the two array forms](diagrams/bp-forms.mmd) and [the ledger](diagrams/bp-ledger.mmd), and [530](diagrams/bp-solution-530.mmd), [669](diagrams/bp-solution-669.mmd) and [the practice route](diagrams/bp-practice.mmd) cover its problems.

## Practice by difficulty

The [first practice route](problem-sets/bp-practice.md) has one Easy problem and one Medium: [530, Minimum Absolute Difference in BST](solutions/minimum-absolute-difference-in-bst-530.md) reads the closest pair from the ordered walk, and [669, Trim a Binary Search Tree](solutions/trim-a-binary-search-tree-669.md) keeps the values inside a window by taking the subtree that answers for each value outside it. Neither problem needs a general tree walk, so both practise the rule rather than the traversals the next rows teach.

The [second practice route](problem-sets/sr-practice.md) has one Easy problem and one Medium: [700, Search in a Binary Search Tree](solutions/search-in-a-binary-search-tree-700.md) returns the node a descent stops on, and [1305, All Elements in Two Binary Search Trees](solutions/all-elements-in-two-binary-search-trees-1305.md) reads two orders and merges them. Both are free on the judge, and both need the order the rule guarantees.

The [third practice route](problem-sets/ins-practice.md) has one Medium problem and one Hard: [701, Insert into a Binary Search Tree](solutions/insert-into-a-binary-search-tree-701.md) inserts one value and returns the root, and [1569, Number of Ways to Reorder Array to Get Same BST](solutions/number-of-ways-to-reorder-array-to-get-same-bst-1569.md) counts the orders that build one tree. Both are free on the judge, and the second depends on this row's fact that the arrival order decides the shape.

The [fourth practice route](problem-sets/del-practice.md) has two Medium problems: [450, Delete Node in a BST](solutions/delete-node-in-a-bst-450.md) removes a key with the three cases, and [2196, Create Binary Tree From Descriptions](solutions/create-binary-tree-from-descriptions-2196.md) builds a tree from the links it is given. Both are free on the judge, and the second shows the link work the first has to rewire.

The [fifth practice route](problem-sets/ext-practice.md) has one Easy problem and one Medium: [671, Second Minimum Node In a Binary Tree](solutions/second-minimum-node-in-a-binary-tree-671.md) finds the smallest value above the root, and [654, Maximum Binary Tree](solutions/maximum-binary-tree-654.md) takes the largest value of every range. Both are free on the judge, and the second shows the same extreme idea applied to an array.

The [twentieth practice route](problem-sets/rs-practice.md) has two Medium problems: [230, Kth Smallest Element in a BST](solutions/kth-smallest-element-in-a-bst-230.md) counts a subtree to pick a side, and [96, Unique Binary Search Trees](solutions/unique-binary-search-trees-96.md) counts the shapes a range allows. Both are free on the judge; the row's own problem, 938, was already published by the sixth row, so the route takes two readings of the same rule.

The [nineteenth practice route](problem-sets/lb-practice.md) has two Hard problems: [1373, Maximum Sum BST in Binary Tree](solutions/maximum-sum-bst-in-binary-tree-1373.md) keeps a sum in the report, and [968, Binary Tree Cameras](solutions/binary-tree-cameras-968.md) keeps a coverage state in it. Both are free on the judge; the row's own problem, 333, is premium, so the route takes the two free readings of the same postorder report.

The [eighteenth practice route](problem-sets/rb-practice.md) has two Medium problems: [1382, Balance a Binary Search Tree](solutions/balance-a-binary-search-tree-1382.md) rebuilds a tree from its own order, and [889, Construct Binary Tree from Preorder and Postorder Traversal](solutions/construct-binary-tree-from-preorder-and-postorder-traversal-889.md) rebuilds one from two orders that are not sorted at all. Both are free on the judge, and the pair is worth taking together because the second shows what the sorted order was worth.

The [seventeenth practice route](problem-sets/bal-practice.md) has one Easy problem and one Medium: [108, Convert Sorted Array to Binary Search Tree](solutions/convert-sorted-array-to-binary-search-tree-108.md) takes the middle by index, and [109, Convert Sorted List to Binary Search Tree](solutions/convert-sorted-list-to-binary-search-tree-109.md) builds the shape from the count because a list has no indexes. Both are free on the judge, and the pair is worth taking together because the second is the same split with the index taken away.

The [sixteenth practice route](problem-sets/pre-practice.md) has two Medium problems: [1008, Construct Binary Search Tree from Preorder Traversal](solutions/construct-binary-search-tree-from-preorder-traversal-1008.md) builds the tree with one upper bound, and [105, Construct Binary Tree from Preorder and Inorder Traversal](solutions/construct-binary-tree-from-preorder-and-inorder-traversal-105.md) builds any tree when a second order supplies the count. Both are free on the judge, and the pair is worth taking together because the second shows what the ordering rule was worth.

The [fifteenth practice route](problem-sets/sw-practice.md) has one Medium problem and one Easy: [98, Validate Binary Search Tree](solutions/validate-binary-search-tree-98.md) asks whether the order ever stops increasing, and [501, Find Mode in Binary Search Tree](solutions/find-mode-in-binary-search-tree-501.md) counts runs of equal values with the same pass. Both are free on the judge; the row's own problem, 99, was published by the sixth row, so the route takes the two neighbouring readings instead.

The [fourteenth practice route](problem-sets/it-practice.md) has two Medium problems: [173, Binary Search Tree Iterator](solutions/binary-search-tree-iterator-173.md) builds the row's own iterator over one stack, and [284, Peeking Iterator](solutions/peeking-iterator-284.md) adds a value seen before it is consumed. Both are free on the judge, and the pair is worth taking together because the second is the same design question one level up.

The [thirteenth practice route](problem-sets/ts-practice.md) has one Medium problem and one Easy: [167, Two Sum II - Input Array Is Sorted](solutions/two-sum-ii-input-array-is-sorted-167.md) applies the two-pointer reading to the sorted order a walk produces, and [1, Two Sum](solutions/two-sum-1.md) answers the same question with a map when there is no order. Both are free on the judge; the row's own problem, 653, was published by the kth row, and 1214 and 1099 are premium, so the route takes the two readings into arrays.

The [twelfth practice route](problem-sets/lca-practice.md) has two Medium problems: [235, Lowest Common Ancestor of a Binary Search Tree](solutions/lowest-common-ancestor-of-a-binary-search-tree-235.md) descends the side the pair shares, and [236, Lowest Common Ancestor of a Binary Tree](solutions/lowest-common-ancestor-of-a-binary-tree-236.md) answers the same question with the rule taken away by collecting the two reports from below. Both are free on the judge, and the pair is worth taking together, because the second shows what the ordering rule is worth.

The [eleventh practice route](problem-sets/pd-practice.md) has two Easy problems: [414, Third Maximum Number](solutions/third-maximum-number-414.md) keeps three distinct places while one pass reads the array, and [1475, Final Prices With a Special Discount in a Shop](solutions/final-prices-with-a-special-discount-in-a-shop-1475.md) gives every price the first discount to its right with a stack. Both are free on the judge; the predecessor problems on a tree, 285 and 510, are premium and 1586 is premium too, so the route takes the neighbour idea into an array and adds the row's second half, a value's first smaller neighbour on the right.

The [tenth practice route](problem-sets/sc-practice.md) has one Easy problem and one Medium: [744, Find Smallest Letter Greater Than Target](solutions/find-smallest-letter-greater-than-target-744.md) finds the successor in a sorted array with a wrap, and [1315, Sum of Nodes with Even-Valued Grandparent](solutions/sum-of-nodes-with-even-valued-grandparent-1315.md) carries two ancestors down a walk. Both are free on the judge; the successor problems on a tree, 285 and 510, are premium, so the route takes the successor in an array and the ancestor half of the row.

The [ninth practice route](problem-sets/fc-practice.md) has one Medium problem and one Easy: [34, Find First and Last Position of Element in Sorted Array](solutions/find-first-and-last-position-of-element-in-sorted-array-34.md) finds the two boundaries of a value's range, and [35, Search Insert Position](solutions/search-insert-position-35.md) finds where a value belongs. Both are free on the judge; the closest-value problems on a tree, 270 and 272, are premium, so the route takes the same two boundaries in an array.

The [eighth practice route](problem-sets/lg-practice.md) has one Medium problem and one Easy: [1038, Binary Search Tree to Greater Sum Tree](solutions/binary-search-tree-to-greater-sum-tree-1038.md) turns every value into itself plus the sum of the larger values, and [703, Kth Largest Element in a Stream](solutions/kth-largest-element-in-a-stream-703.md) keeps the kth largest of a stream in a heap. Both are free on the judge, and the second shows the same position maintained without a tree.

The [seventh practice route](problem-sets/kth-practice.md) has two Easy problems: [653, Two Sum IV - Input is a BST](solutions/two-sum-iv-input-is-a-bst-653.md) answers a pair question with two pointers on the order, and [897, Increasing Order Search Tree](solutions/increasing-order-search-tree-897.md) rewrites the shape so that the order runs down one chain. Both are free on the judge, and the natural Medium for this row, 230, was already published by the trees chapter, so the route stays at the two shapes the walk itself teaches.

The [sixth practice route](problem-sets/val-practice.md) has one Easy problem and one Medium: [938, Range Sum of BST](solutions/range-sum-of-bst-938.md) adds the values inside a range and reads only the sides the range allows, and [99, Recover Binary Search Tree](solutions/recover-binary-search-tree-99.md) exchanges the two values that break the order. Both are free on the judge, and the second turns the row's ordered reading into a way of finding what is wrong.

## Recommended learning order

1. Read [BST Properties](notes/01-bst-properties.md) and draw the seven-value tree by hand, writing the interval beside every node.
2. Read [why the cheap check fails](explanations/bp-local-global.md) and [how the interval travels](explanations/bp-bounds.md), then work through the [ledger](worked-examples/bp-ledger.md) without looking at the counters.
3. Solve [530](solutions/minimum-absolute-difference-in-bst-530.md) and then [669](solutions/trim-a-binary-search-tree-669.md), saying for each node why it is kept, dropped or replaced by a subtree.
4. Read [Search in BST](notes/02-search-in-bst.md) and write the path of a search for every value of the seven-value tree.
5. Solve [700](solutions/search-in-a-binary-search-tree-700.md) and then [1305](solutions/all-elements-in-two-binary-search-trees-1305.md), saying for each node why it is compared or skipped.
6. Read [Insert in BST](notes/03-insert-in-bst.md) and build the seven-value tree twice, once in sorted order and once mixed, writing the height after every insert.
7. Solve [701](solutions/insert-into-a-binary-search-tree-701.md) and then [1569](solutions/number-of-ways-to-reorder-array-to-get-same-bst-1569.md), saying for each value why it goes left or right.
8. Read [Delete in BST](notes/04-delete-in-bst.md) and remove each value of the seven-value tree in turn, saying which case it is.
9. Solve [450](solutions/delete-node-in-a-bst-450.md) and then [2196](solutions/create-binary-tree-from-descriptions-2196.md), saying for each node which link it owns.
10. Read [Find Minimum and Maximum](notes/05-find-minimum-and-maximum.md) and write both edges of the seven-value tree and of the chain from one to seven.
11. Solve [671](solutions/second-minimum-node-in-a-binary-tree-671.md) and then [654](solutions/maximum-binary-tree-654.md), saying for each node which edge or which range it belongs to.
12. Read [Validate BST](notes/06-validate-bst.md) and write the interval of every node of the wrong shape, then walk it in order and name the descent.
13. Solve [938](solutions/range-sum-of-bst-938.md) and then [99](solutions/recover-binary-search-tree-99.md), saying for each node whether the bounds or the order decided it.
14. Read [Kth Smallest Element](notes/07-kth-smallest-element.md) and write the order of the lesson tree with the stack at every pop.
15. Solve [653](solutions/two-sum-iv-input-is-a-bst-653.md) and then [897](solutions/increasing-order-search-tree-897.md), saying for each value whether it is read or relinked.
16. Read [Kth Largest Element](notes/08-kth-largest-element.md) and write the decreasing order of the lesson tree with the stack at every pop.
17. Solve [1038](solutions/binary-search-tree-to-greater-sum-tree-1038.md) and then [703](solutions/kth-largest-element-in-a-stream-703.md), saying for each value whether it is read from a tree or maintained in a heap.
18. Read [Floor and Ceil](notes/09-floor-and-ceil.md) and write the candidate kept at every step for the four targets.
19. Solve [35](solutions/search-insert-position-35.md) and then [34](solutions/find-first-and-last-position-of-element-in-sorted-array-34.md), saying for each step which half the target rules out.
20. Read [Inorder Successor](notes/10-inorder-successor.md) and write the record kept at every step for the five lesson values.
21. Solve [744](solutions/find-smallest-letter-greater-than-target-744.md) and then [1315](solutions/sum-of-nodes-with-even-valued-grandparent-1315.md), saying for each node which ancestor decided it.
22. Read [Inorder Predecessor](notes/11-inorder-predecessor.md) and write the record kept at every step for the five lesson values, then say for forty-five why the descent has no neighbour while the walk has a position.
23. Solve [414](solutions/third-maximum-number-414.md) and then [1475](solutions/final-prices-with-a-special-discount-in-a-shop-1475.md), saying for each value which of the three places it lands in and which price discounts it.
24. Read [Lowest Common Ancestor](notes/12-lowest-common-ancestor.md) and decide the three arrangements of a pair at every node of the lesson tree.
25. Solve [235](solutions/lowest-common-ancestor-of-a-binary-search-tree-235.md) and then [236](solutions/lowest-common-ancestor-of-a-binary-tree-236.md), saying for each node whether the rule decided it or a child reported to it.
26. Read [Two Sum in BST](notes/13-two-sum-in-bst.md) and write the order of the lesson tree, then decide which end each of the four targets drops.
27. Solve [167](solutions/two-sum-ii-input-array-is-sorted-167.md) and then [1](solutions/two-sum-1.md), saying for each value whether the order or a remembered complement answered it.
28. Read [BST Iterator](notes/14-bst-iterator.md) and write the stack's contents after each of the first three values.
29. Solve [173](solutions/binary-search-tree-iterator-173.md) and then [284](solutions/peeking-iterator-284.md), saying for each call what it reads and what it remembers.
30. Read [Recover Swapped BST](notes/15-recover-swapped-bst.md) and write the order and its descents after the exchange.
31. Solve [98](solutions/validate-binary-search-tree-98.md) and then [501](solutions/find-mode-in-binary-search-tree-501.md), saying which comparison each one makes.
32. Read [Construct BST From Preorder](notes/16-construct-bst-from-preorder.md) and write the bound each call receives on the lesson sequence.
33. Solve [1008](solutions/construct-binary-search-tree-from-preorder-traversal-1008.md) and then [105](solutions/construct-binary-tree-from-preorder-and-inorder-traversal-105.md), saying what replaced the bound.
34. Read [Sorted Array to BST](notes/17-sorted-array-to-bst.md) and write the middle each range takes on the judge's array.
35. Solve [108](solutions/convert-sorted-array-to-binary-search-tree-108.md) and then [109](solutions/convert-sorted-list-to-binary-search-tree-109.md), saying what replaced the index.
36. Read [Balance BST](notes/18-balance-bst.md) and write the order and the height before and after the rebuild.
37. Solve [1382](solutions/balance-a-binary-search-tree-1382.md) and then [889](solutions/construct-binary-tree-from-preorder-and-postorder-traversal-889.md), saying what replaced the sorted order.
38. Read [Largest BST in Binary Tree](notes/19-largest-bst-in-binary-tree.md) and write the report each node sends up.
39. Solve [1373](solutions/maximum-sum-bst-in-binary-tree-1373.md) and then [968](solutions/binary-tree-cameras-968.md), saying what each report carries.
40. Read [Range Sum of BST](notes/20-range-sum-of-bst.md) and write the three cases of the range walk.
41. Solve [230](solutions/kth-smallest-element-in-a-bst-230.md) and then [96](solutions/unique-binary-search-trees-96.md), saying what each count replaces.

## Common mistakes

- Checking each node against its two children and calling the shape a search tree.
- Using a closed interval, which accepts a value equal to an ancestor.
- Reading a judge's level-order array in the slot form, which moves the values that hang below a hole.
- Building a wrong shape by insertion, which is impossible, because insertion always obeys the rule.
- Assuming the tree is balanced when the values arrived sorted.
- Searching both sides of a node when the rule has already ruled one out.
- Reporting the smallest gap from the values' parents instead of from their neighbours in order.
- Returning a node outside the window itself instead of the subtree that answers for it.
- Returning the last node a search visited instead of the node that matched.
- Descending both sides of a node when the rule has already named one.
- Counting a rank by visiting every value instead of adding a subtree's size.
- Building a test tree from a level-order array in the slot form, which turns a valid tree into a different shape.
- Inserting a duplicate instead of stopping on the node that already holds it.
- Returning the new node rather than the root from an insert.
- Assuming a stream of values builds a shallow tree, when a sorted stream builds a chain.
- Returning null for a value that is not in the tree, which drops the whole tree.
- Copying the successor's value without removing the successor, which leaves the value twice.
- Lifting one child of a two-child node, which puts a side on the wrong side of the other.
- Walking the whole tree to find one end, which costs the size instead of the edge.
- Returning a placeholder for an empty tree, which compares like a real value.
- Assuming the two ends cost the same, when a root that is an end makes that end free.
- Comparing a node with its two children only, which accepts a shape that breaks the rule above it.
- Using a closed interval, which accepts a repeated value.
- Reading both sides of a value outside a range, which costs the whole tree for a range question.
- Keeping only the first break of the order, which fails when the two exchanged values are far apart.
- Swapping the nodes of an exchanged pair rather than their values, which changes the structure.
- Reading the whole tree and sorting it when the walk can stop at the kth value.
- Counting a push as a visit, which reports more than the k values emitted.
- Searching the tree for each value of a pair question instead of walking it once.
- Letting the two pointers of a pair meet on the same node, which answers true for twice one value.
- Following the left child first when the question asks for a position from the top.
- Writing a running total before the larger values have been added, which loses them.
- Assuming the greater-sum tree is still a search tree, when its values have been turned around.
- Dropping the largest value of a heap instead of the smallest, which keeps the wrong end.
- Returning the node the search ended on instead of the last candidate, which is not the neighbour.
- Returning a placeholder for a missing floor or ceiling, which compares like a real value.
- Using the ceiling boundary as the first position of a range, which is one past the last occurrence.
- Halving with a middle that never moves, which loops forever on a range of two values.
- Returning the value below the node when it has a right subtree, which is the predecessor instead of the successor.
- Reporting the next value of a walk as the successor of a value that is not in the tree.
- Counting a node before its grandparent exists, which counts the top two levels.
- Storing ancestors on the nodes, which changes the tree for a question about the path.
- Taking the largest value of the left subtree when the node has a right subtree, which is the successor instead of the predecessor.
- Reporting the position an ordered walk would give a value that is not in the tree as its predecessor, when the neighbour question has no answer for it.
- Counting the walk's visits as the descent's steps, which are different numbers for the same value.
- Counting duplicates as separate maxima, which answers with a value that is not the third distinct one.
- Skipping an equal price while looking for a smaller one to the right, when the equal price is the first discount.

## Related topics and limits

- [Trees](../18-trees/README.md) is the chapter this one builds on, and every walk it taught is used here unchanged.
- Heap and priority queue is the next chapter, and it keeps a shape with a weaker rule: a parent is only compared with its children.
- Advanced tree data structures holds the balanced forms, the rotations and the self-adjusting trees, which these twenty rows do not reach.
- This chapter does not cover B-trees, skip lists or persistent search trees, because the source rows do not reach them.

## Final revision checklist

- The rule is about subtrees, and a check over children alone is not the rule.
- The bounded check carries an open interval, so a repeated value is refused.
- The walk in order reads a search tree sorted, and that order is the cheapest proof of the rule.
- On the first lesson the tree has seven nodes, a height of two and the order twenty through eighty.
- The two extremes cost four steps in total, and a search costs one step per level.
- The wrong shape built from `[10, 5, 15, null, null, 6, 20]` passes the cheap reading and fails at the six.
- 530 answers from neighbouring values in the order, and 669 answers by taking the subtree that stands in for a value outside the window.
- A search is one comparison per level, and its path is the list of compared values.
- On the second lesson forty takes three steps, forty-five misses in three, and the window from thirty-five to sixty-five answers three values after five visits.
- 700 returns the node a descent stops on, and 1305 merges two orders and keeps every duplicate.
- An insert is a search that fails, and it hangs the new node on the empty reference where the search stopped.
- On the third lesson the seven values take ten comparisons to build, ninety and ten cost three each, and a sorted stream of the same seven makes a chain of height six.
- 701 returns the root after one insert, and 1569 counts the orders that build the same tree.
- A removal has three cases, and only the two-child case needs a replacement.
- On the fourth lesson a leaf costs three comparisons, a two-child node three, the root four, and a missing value changes nothing.
- 450 removes a key with the successor, and 2196 builds a tree from the links a description names.
- The smallest value is the end of the left edge and the largest the end of the right edge, at one step per edge.
- On the fifth lesson each end costs two steps, and on a chain of seven the smallest costs nothing and the largest six.
- 671 looks just above the root of a special tree, and 654 takes the largest value of every range.
- A valid shape is read whole by every reading, and a wrong one stops at the first refusal.
- On the sixth lesson the wrong shape is refused after four visits by the bounds and after three by the order.
- 938 adds only the values inside the range, and 99 exchanges the two values that break the order.
- The kth value is the kth visit, so its cost is k visits and the pushes of the paths it enters.
- On the seventh lesson the first value costs one visit and three pushes, and the third costs three visits where a sort costs seven.
- 653 answers a pair with two pointers on the order, and 897 rewrites the order as a chain.
- The kth largest value is the kth visit of the mirror walk, and the shape decides which walk is cheap.
- On the eighth lesson the largest value costs one visit and three pushes, and on a chain it costs seven.
- 1038 adds the larger values with one running total, and 703 keeps the kth largest of a stream in a heap of k values.
- The floor is the last smaller candidate and the ceiling the last larger one, at one comparison per level.
- On the ninth lesson every target costs three comparisons, and ten and ninety each have one end missing.
- 34 finds the two boundaries of a range and 35 finds the position where a value belongs.
- The successor is below the node when it has a right subtree, and above it otherwise.
- On the tenth lesson the successor of fifty costs two steps and the successor of forty three.
- 744 wraps the successor of the largest letter to the first, and 1315 counts the nodes two levels under an even value.
- The predecessor is below the node when it has a left subtree, and above it otherwise, as the last ancestor the descent went right from.
- On the eleventh lesson the predecessor of fifty costs two steps and the predecessor of forty three, and the smallest value has none.
- The ordered walk answers an absent value where the descent cannot: forty-five has no predecessor but sits above forty.
- 414 keeps three distinct places and 1475 gives every price the first discount to its right.
- The lowest common ancestor is the deepest node whose subtree holds both values.
- On the twelfth lesson twenty and forty answer thirty after two steps, twenty and seventy answer fifty after one, and a pair that includes fifty stops at the root.
- 235 descends the side the pair shares, and 236 collects the two reports from below.
- The walk in order hands a pair question to two pointers, because it reads the values sorted.
- On the thirteenth lesson one hundred is answered after one move, sixty after five, and ninety-five has no pair and costs six.
- 167 uses the order and counts from one, and 1 uses a map and counts from zero.
- The walk in order is a stack of pending left edges, and the top is the next value.
- On the fourteenth lesson three pushes come before the first value, seven values cost seven pushes and seven pops, and the pending count never passes three.
- On the fifteenth lesson two descents name sixty and twenty, a chain of three values with its neighbours exchanged breaks the order once, and the repair gives back twenty through eighty.
- On the sixteenth lesson seven values make fifteen calls and thirteen comparisons, and the insertion build makes ten comparisons on the balanced shape and twenty one on a chain.
- On the seventeenth lesson five values make eleven calls and a tree of height three, and the lower and upper middles give two different trees that are both accepted.
- On the eighteenth lesson the chain of seven falls from height seven to height three, and the lesson tree keeps its shape and its height.
- On the nineteenth lesson six nodes make six visits, the largest search subtree holds three nodes and sums to fourteen, and the chapter tree is a search tree whole.
- On the twentieth lesson the range 30 to 60 sums to 180 after six visits and two prunes, the full walk needs seven, and a chain of seven prunes five subtrees and still visits every node.
- 173 stops the walk between values, and 284 remembers one value so that it can be seen twice.
- Descending both sides of a node when the rule has already decided which side holds the pair.
- Stopping at a node that holds only one of the two values, which is an ancestor of one of them.
- Treating a pair that includes the node as a case the rule cannot decide.
- Answering with the last node read when the walk runs out of nodes.
- Using the ordering descent on a tree that is not a search tree.
- Sorting the values again after the walk, which throws away the order the tree already gave.
- Taking both misplaced values from the first descent, which repairs neighbours in the order and fails on a pair that is far apart.
- Reading the number of descents as the number of exchanges, when two descents are still one exchange.
- Passing the parent's bound into the left call, which lets a larger value into the left subtree.
- Counting the recursive calls as the number of values, when the calls also count the empty slots.
- Copying the two halves of the range instead of passing two indexes, which makes the build quadratic.
- Comparing the finished tree's height with the balance rule and calling that balancing, when the split already guarantees it.
- Rebuilding by inserting the sorted values one at a time, which recreates the chain the rebuild was meant to remove.
- Claiming a rebuild keeps the nodes, when it makes every one of them again.
- Carrying a report up from a subtree that is not a search tree, which lets its values decide a parent that should have been refused.
- Testing every subtree on its own, which is the quadratic reading the postorder walk exists to replace.
- Skipping the side that can still hold the answer, which loses values instead of saving visits.
- Returning from a node inside the range, which drops the values the range still needs on both sides.
- Reading a prune as a visit saved, when on a chain the walk prunes five subtrees and still visits every node.
- Applying the range rule to a tree that is not a search tree, where the comparison proves nothing.
- Moving the wrong end of a pair, which walks away from the answer instead of towards it.
- Storing a value before asking for its complement, which pairs a value with itself.
- Reading the whole tree with a set when the pair is absent, and calling that cheaper than the ordered form.
- Pushing the popped node's left edge again, which walks the iterator backwards.
- Pushing only the right child, which skips every value below it.
- Forgetting the remembered value in hasNext, which reports the end of a peeking iterator one value early.
- Reading the tree into a list in the constructor when the caller asked for the height in space.
