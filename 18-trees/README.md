# Trees: one node above, two below

[Repository root](../README.md) | Exact source inventory

## What this topic covers

A tree is the first structure in this atlas that branches. Every earlier chapter kept its items in a line, and a tree lets one node sit above two others, so a question can be asked about a part of the structure rather than about all of it. This chapter starts with the words that make such a question precise: root, parent, child, leaf, height and depth.

The chapter then moves in a fixed order. The first row fixes the vocabulary, and the second shows the two ways a binary tree is written down, as nodes with two links or as an array of positions. Three rows follow on the orders a walk can visit nodes in, preorder, inorder and postorder, each with its recursive form, its stack form and, for inorder, the threaded form that needs no stack at all. Level order and its zigzag variant come next, because a breadth-first walk is the tool every later row borrows.

The second half of the chapter is about measuring a tree rather than listing it: the deepest and the shallowest leaf, the diameter, whether the two halves stay balanced, the best path through any node, and the sums and paths from the root down to a leaf. From there the chapter asks about relations between nodes, the lowest common ancestor, the boundary, the columns a tree occupies and the views from four directions, then about comparing two trees, building one back from its traversals, flattening it, writing it out and reading it back, counting the nodes of a complete tree without visiting them all, threading it for a stack-free walk, and finally aggregating answers over subtrees with two states per node.

The first row's lesson builds one tree of six nodes and reads every word off it: one is the root, two and three are its children, four, five and six are leaves, the heights are two for the root, one for its children and zero for the leaves, and the depths add up to eight. A second reading from parent indices alone gives the same six nodes, three leaves and height of two. All of that is locally reviewed here. The second row writes one tree two ways: seven values fill seven slots with no gap, the round trip from slots to references and back keeps every slot, and a sparse tree of four slots and three values keeps its gap at slot two. All of that is locally reviewed here. The third row reads a node before its two subtrees, answering `1 2 4 5 3 6` on that same six-node tree from a recursion that reaches a depth of three and from a stack that pushes six nodes and never holds more than three. All of that is locally reviewed here. The fourth row reads the same tree left, node, right, answering `4 2 5 1 3 6` from the recursion, from a stack that never holds more than three nodes, and from a threaded walk that makes two threads and gives both back. All of that is locally reviewed here. The fifth row reads the same tree left, right, node, answering `4 5 2 6 3 1` from the recursion, from one stack that pushes every node twice and never holds more than five entries, and from two stacks that push six nodes each and hold at most two. All of that is locally reviewed here. The sixth row reads the same tree one level at a time, answering `[[1], [2, 3], [4, 5, 6]]` from a queue whose size is read before each level and from a queue that carries a marker between levels. All of that is locally reviewed here. The seventh row reads the same tree with every other level turned round, answering `[[1], [3, 2], [4, 5, 6]]` from a queue that reverses the odd levels and from a depth-first walk that puts an odd level's values at the front. All of that is locally reviewed here. The eighth row measures the same tree: its depth is three, from a recursion that asks each subtree and from a queue that counts three levels. All of that is locally reviewed here. The ninth row asks the opposite question of the eighth: the shortest path to a leaf is two on a five-node tree where the longest is three, found by a queue that stops at the first leaf and by a recursion whose one-child case keeps a single child from looking like a leaf. All of that is locally reviewed here. The tenth row walks the same tree once and keeps the best path on the way up: the diameter is four edges and the maximum path sum is seventeen, both from six visits. All of that is locally reviewed here. The eleventh row turns the same walk into a check: a subtree returns a height or a sentinel, so balance is decided once from the leaves up, and the same shape checks search order by returning the range each subtree covers. All of that is locally reviewed here. The twelfth row returns a small table from every subtree instead of one number: the robber's two states give a haul of seven, and the coin count carries one signed surplus that needs two moves on a three-node tree. All of that is locally reviewed here. The thirteenth row carries a state down the root-to-leaf walk instead: the lesson tree's paths sum to seven, eight and ten, so a target of eight is hit once, none of its three paths can be rearranged into a palindrome, and the widest gap between a value and one above it is five. All of that is locally reviewed here. The fourteenth row builds each path in one buffer instead: the lesson tree's three paths are listed in left to right order from six visits and three copies, and the directions to two of its nodes are read off the same walk. All of that is locally reviewed here. The fifteenth row asks where two downward paths meet: four and five answer two and four and six answer one, from six visits, and a parent map answers the same after mapping six nodes and taking six steps. All of that is locally reviewed here. The sixteenth row walks the outline of a tree in three parts: the left edge down, the leaves in order and the right edge up, so the six-node tree answers one, two, four, five, six, three from one left step, three leaves and one right step. All of that is locally reviewed here. The seventeenth row lays the tree out by column instead: a column travels down with every node, the lesson tree's values group into five columns from minus two to plus two, and the same positions answer how wide a level is and whether the tree is complete. All of that is locally reviewed here. The eighteenth row keeps one value per horizontal distance instead of every value: the lesson tree's top view is four, two, one, three, six, its bottom view replaces one with five, and both cost six visits. All of that is locally reviewed here. The nineteenth row reads the same walk from the other side: the last value met at each distance wins, so the lesson tree's bottom view is four, two, five, three, six, where five takes distance zero from one, from the same six visits and five distances. All of that is locally reviewed here. The twentieth row keeps one node from each level instead of every value: the lesson tree's left view is one, two, four and its right view is one, three, six, and the same two answers come from a level walk that reads the ends of each row and from a depth-first walk that records the first node it meets at each depth. All of that is locally reviewed here. The twenty-first row compares two subtrees at once instead of one tree at a time: the check pairs the left child of one side with the right child of the other, so the lesson tree answers false after a single pair while a seven-node mirror tree answers true after seven. All of that is locally reviewed here. The twenty-second row steps through two trees at once instead of one at a time: the walk holds one reference per tree and compares them in the same direction, so a copy of the six-node tree costs thirteen pairs while the same tree with one leaf changed answers false after eleven. All of that is locally reviewed here. The twenty-third row builds a tree back from two of its traversals: the root comes from the front of the preorder or the back of the postorder, its position in the inorder gives the two subtree sizes, and a map from value to position makes each split one lookup, so the five-value lesson costs five nodes and five lookups. All of that is locally reviewed here. The twenty-fourth row turns a tree into one right chain that keeps its preorder: a reverse preorder walk links each node to the tail in six visits, and an iterative loop that moves each left subtree under its own right end reaches the same chain in six steps with constant extra space. All of that is locally reviewed here. The twenty-fifth row writes a tree out and reads it back: a preorder with a marker for every empty child costs eleven tokens for the lesson's five values and reads back to the same shape, the level code trims its tail to the same eleven tokens, and a search tree needs no markers at all because its bounds rebuild it. All of that is locally reviewed here. The twenty-sixth row counts a complete tree without visiting every node: each visit compares the heights of the two sides, adds the perfect one from its height alone and descends into the other, so the six-node lesson costs three visits and a twelve-node tree four. All of that is locally reviewed here. The twenty-seventh row reads a tree in order with no stack at all: each node borrows the empty right reference of its left subtree's last node as a way home, so the fifteen-node lesson makes seven threads, gives all seven back and reads the order in twenty-two steps with two references of space. All of that is locally reviewed here. The twenty-eighth row carries a small answer up from every subtree instead of walking down again: three states decide the fewest cameras, and one sum per subtree decides the best split, so the lesson's six nodes need two cameras and their best split is eleven against ten. All of that is locally reviewed here, and the chapter's twenty-eight source rows are complete.

## Why it matters and where it appears

Trees appear wherever a structure has to be searched by halving it or by descending into parts: a file system, a parsed expression, a decision, an index, a heap, a trie, a scene graph. The words this row fixes are the ones every later chapter reuses, and the walks the next rows teach are the loops that make those structures usable.

The cost profile is the reason the chapter exists. A balanced tree answers a question in the logarithm of its size, and the same tree walked in the wrong order answers it in linear time or not at all. Most of the chapter is about choosing the walk that matches the question, and about the numbers a walk can carry while it descends.

## Prerequisites

Read the [programming fundamentals](../01-programming-fundamentals/README.md) chapter for references and objects, the [recursion](../12-recursion/README.md) chapter for a function that calls itself on a smaller input, and the [stack](../15-stack/README.md) and [queue](../16-queue/README.md) chapters for the two containers the later walks use. This lesson needs the idea of a node holding a value and up to two references, and the reading of a path as a sequence of edges.

## Fundamental concepts and terminology

- A node holds one value and up to two references, one to its left child and one to its right child.
- The root is the one node with nothing above it, and every other node has exactly one parent.
- A child is a node directly below another, and a leaf is a node with no children at all.
- The depth of a node counts the edges from the root down to it, so the root has depth zero.
- The height of a node counts the edges from it down to its deepest leaf, so a leaf has height zero.
- The height of a tree is the height of its root, which is also the largest depth in the tree.
- A subtree is a node together with everything below it, and it is itself a tree.
- A binary tree is a tree whose nodes have at most two children, and a level is the set of nodes at one depth.
- The pointer form stores one value and two references per node, and an empty reference means the child is missing.
- The array form stores one value per position, with the children of slot `i` at `2i + 1` and `2i + 2`.
- A gap in the array form keeps its slot, because the slot is what makes the later positions mean what they mean.
- Preorder records a node before its subtrees, so the order is node, then left, then right.
- A recursion keeps the pending nodes in call frames, and an explicit stack keeps them in one array, in the reverse of the order they were pushed.
- Inorder reads the left subtree, then the node, then the right subtree, which on a search tree is the sorted order.
- A threaded walk borrows the tree's empty right references to find its way back, and gives each one back before reading the node.
- Postorder reads both subtrees before the node, so a node's answer can depend on its children's answers.
- One stack can do it by pushing a node twice, with a flag that says whether the visit expands or records.
- Two stacks can do it by walking node, right, left and reversing the result.
- Level order reads a tree one level at a time, so a node's children are read after every node of its own level.
- A queue holds the children of the level just read, so its size at the start of a pass is that level's width.
- A zigzag walk reads every level in the same order and writes the odd ones backwards, so the direction comes from the level number.
- The depth of a tree is one plus the deeper of its two subtrees, or the number of levels a queue drains.
- The minimum depth is the level of the first leaf a queue meets, and a node with one child is not a leaf.
- A path between two nodes turns at one node, so its length is the two subtree heights added there.
- A bottom-up check returns a fact from every subtree, so no subtree is ever measured twice.
- A tree DP returns a table of states from every subtree, and the parent combines the tables instead of asking again.
- A depth-first walk can carry a running state down the path, so a leaf reads the finished sum, mask or bounds.
- A path is built by pushing a node before descending and popping it on the way back, so one buffer serves every path.
- The lowest shared ancestor is the first node whose two subtrees each hold one of the values, or the first shared value on two ancestor chains.
- The outline of a tree is its left edge down, its leaves in order and its right edge up, with leaves left to the leaf walk.
- A column travels down with each node, so a level walk can group the values by where they sit.
- A view from above keeps the first value met at each horizontal distance, because that node hides the ones below it.
- A view from below keeps the last value met at each distance, because that node is the deepest one there.
- A side view keeps the first or the last node of each level, so a level walk reads its two ends and a depth-first walk reads the first node it meets at each depth.
- A mirror check compares two subtrees at once and crosses their children, so left is compared with right at every level.
- A paired walk carries one reference per tree and moves them the same way, so the pair of positions is the state and a difference is caught where it happens.
- A build reads the root from one traversal and the two subtree sizes from the inorder, so a map from value to position makes each split one lookup.
- A flatten keeps the preorder and drops every left child, and the reverse preorder walk builds that chain from its end with one tail reference.
- A code writes a tree out in one walk with a marker per empty child, and reads it back by taking one token per step of the same walk.
- A complete tree's count comes from comparing the two heights at each node, because one side is always perfect and needs no visit.
- A threaded walk borrows each left subtree's empty right reference as a way back, so an inorder read costs two references rather than the height.
- A tree DP sends a few states or one aggregate up from every subtree, so each node is solved once and nothing below it is asked again.

## Complete source-order subtopic index

1. [Tree Terminology](notes/01-tree-terminology.md). Locally reviewed teaching and code. Mapped techniques: [Root](../patterns/tree-shape-vocabulary.md); [Parent](../patterns/tree-shape-vocabulary.md); [Child](../patterns/tree-shape-vocabulary.md); [Leaf](../patterns/tree-shape-vocabulary.md); [Height](../patterns/tree-shape-vocabulary.md); [Depth](../patterns/tree-shape-vocabulary.md).
2. [Binary Tree Representation](notes/02-binary-tree-representation.md). Locally reviewed teaching and code. Mapped techniques: [Nodes](../patterns/binary-tree-representation.md); [Pointers](../patterns/binary-tree-representation.md); [Array Representation](../patterns/binary-tree-representation.md).
3. [Preorder Traversal](notes/03-preorder-traversal.md). Locally reviewed teaching and code. Mapped techniques: [Recursive DFS](../patterns/recursive-dfs.md); [Iterative Stack](../patterns/iterative-depth-first-search.md).
4. [Inorder Traversal](notes/04-inorder-traversal.md). Locally reviewed teaching and code. Mapped techniques: [Recursive DFS](../patterns/recursive-dfs.md); [Iterative Stack](../patterns/iterative-depth-first-search.md); [Morris Traversal](../patterns/morris-traversal.md).
5. [Postorder Traversal](notes/05-postorder-traversal.md). Locally reviewed teaching and code. Mapped techniques: [Recursive DFS](../patterns/recursive-dfs.md); [One/Two Stack Approaches](../patterns/postorder-one-two-stacks.md).
6. [Level Order Traversal](notes/06-level-order-traversal.md). Locally reviewed teaching and code. Mapped technique: [BFS + Queue](../patterns/level-order-queue.md).
7. [Zigzag Traversal](notes/07-zigzag-traversal.md). Locally reviewed teaching and code. Mapped technique: [BFS + Direction Alternation](../patterns/zigzag-level-order.md).
8. [Maximum Depth](notes/08-maximum-depth.md). Locally reviewed teaching and code. Mapped techniques: [Recursive DFS](../patterns/recursive-dfs.md); [BFS](../patterns/breadth-first-search.md).
9. [Minimum Depth](notes/09-minimum-depth.md). Locally reviewed teaching and code. Mapped techniques: [BFS](../patterns/breadth-first-search.md); [Recursive DFS](../patterns/recursive-dfs.md).
10. [Diameter of Binary Tree](notes/10-diameter-of-binary-tree.md). Locally reviewed teaching and code. Mapped technique: [Postorder DFS + Height Tracking](../patterns/postorder-height-tracking.md).
11. [Check Balanced Tree](notes/11-check-balanced-tree.md). Locally reviewed teaching and code. Mapped technique: [Bottom-Up DFS](../patterns/bottom-up-dfs.md).
12. [Maximum Path Sum](notes/12-maximum-path-sum.md). Locally reviewed teaching and code. Mapped technique: [Tree DP + Postorder Traversal](../patterns/tree-dp-postorder.md).
13. [Root-to-Leaf Path Sum](notes/13-root-to-leaf-path-sum.md). Locally reviewed teaching and code. Mapped technique: [DFS + Running Sum](../patterns/dfs-running-sum.md).
14. [All Root-to-Leaf Paths](notes/14-all-root-to-leaf-paths.md). Locally reviewed teaching and code. Mapped technique: [DFS + Backtracking](../patterns/dfs-backtracking.md).
15. [Lowest Common Ancestor](notes/15-lowest-common-ancestor.md). Locally reviewed teaching and code. Mapped techniques: [Recursive DFS](../patterns/recursive-dfs.md); [Parent Mapping](../patterns/parent-mapping.md).
16. [Boundary Traversal](notes/16-boundary-traversal.md). Locally reviewed teaching and code. Mapped technique: [Left Boundary + Leaves + Right Boundary](../patterns/boundary-traversal.md).
17. [Vertical Order Traversal](notes/17-vertical-order-traversal.md). Locally reviewed teaching and code. Mapped technique: [BFS + Column Mapping](../patterns/bfs-column-mapping.md).
18. [Top View](notes/18-top-view.md). Locally reviewed teaching and code. Mapped technique: [BFS + Horizontal Distance](../patterns/bfs-horizontal-distance.md).
19. [Bottom View](notes/19-bottom-view.md). Locally reviewed teaching and code. Mapped technique: [BFS + Horizontal Distance](../patterns/bfs-horizontal-distance.md).
20. [Left and Right View](notes/20-left-and-right-view.md). Locally reviewed teaching and code. Mapped techniques: [Level Order](../patterns/level-order-rows.md); [DFS + Depth](../patterns/dfs-depth.md).
21. [Symmetric Tree](notes/21-symmetric-tree.md). Locally reviewed teaching and code. Mapped technique: [Mirror Recursion](../patterns/mirror-recursion.md).
22. [Identical Trees](notes/22-identical-trees.md). Locally reviewed teaching and code. Mapped technique: [Simultaneous DFS](../patterns/simultaneous-dfs.md).
23. [Construct Tree From Traversals](notes/23-construct-tree-from-traversals.md). Locally reviewed teaching and code. Mapped technique: [HashMap + Recursion](../patterns/hashmap-recursion.md).
24. [Flatten Binary Tree](notes/24-flatten-binary-tree.md). Locally reviewed teaching and code. Mapped techniques: [Reverse Preorder DFS](../patterns/reverse-preorder-dfs.md); [Iterative Rewiring](../patterns/iterative-rewiring.md).
25. [Serialize and Deserialize](notes/25-serialize-and-deserialize.md). Locally reviewed teaching and code. Mapped technique: [BFS/DFS Encoding](../patterns/bfs-dfs-encoding.md).
26. [Count Nodes in Complete Tree](notes/26-count-nodes-in-complete-tree.md). Locally reviewed teaching and code. Mapped technique: [Height Comparison + Recursion](../patterns/height-comparison-recursion.md).
27. [Morris Traversal](notes/27-morris-traversal.md). Locally reviewed teaching and code. Mapped technique: [Threaded Binary Tree Traversal](../patterns/threaded-binary-tree-traversal.md).
28. [Tree DP](notes/28-tree-dp.md). Locally reviewed teaching and code. Mapped techniques: [Include/Exclude States](../patterns/include-exclude-states.md); [Subtree Aggregation](../patterns/subtree-aggregation.md).

## Important algorithms and recognition

- Six words describe a tree, and one walk carrying its depth reads all of them: the nodes, the leaves and the height come out of the same visit.
- A leaf is decided by its own two links, not by where it sits, so a leaf can appear at any depth.
- Depth is counted on the way down and height on the way back up, which is why one walk can report both.
- A node cannot tell whether it is a left or a right child, so a question about a side has to be answered by the walk above it.
- The root is never a left child, and an empty tree has no root, no leaves and a height of minus one.
- A second reading of the same tree, from parent indices rather than from links, is the cheapest check that the first reading is right.
- Every later row in this chapter is a walk with one extra number or one extra container, which is why the vocabulary comes first.
- A tree is written either as references or as slots, and the two forms convert into each other in one walk.
- Converting from slots to references reads the array backwards, so a child is built before the parent that points at it.
- Converting from references to slots walks the tree and records each node at the index its position implies, then trims to the widest index used.
- The stack form of preorder pushes the right child before the left, because the stack hands back the last one pushed.
- The recursion's depth is the height of the tree, and the stack's largest size is the widest frontier the walk ever has.
- The stack form of inorder pushes the left spine and pops only when there is no left child left to visit.
- The threaded form costs two references whatever the tree looks like, and leaves the tree changed until each thread is removed.
- In both stack forms the right child is pushed before the left, because a stack hands back the last thing pushed.
- The two-stack form holds one level's worth of work per stack, which is why its largest container is small.
- The queue's largest size is the widest level, not the height, which is the number a level order question usually needs.
- A marker pushed after each level can end a level instead of a count, at the price of one entry per level.
- Turning a level costs one reversal, or one front insert per value if the level is built in place.
- A recursion pays the height in stack, and a queue pays the widest level in memory, so a chain and a wide tree prefer different forms.
- A queue can stop at the first leaf, while a recursion must finish both sides before it can compare them.
- A postorder walk can return one number upward and keep a different number as the answer, which is what makes the diameter one pass.
- A sentinel such as minus one lets a number-returning walk report a failure, which is how balance is checked in one pass.
- The size of the table is the number of states the parent needs to tell apart, and no more.
- A state that only grows with the path can travel down as a parameter, so nothing has to come back from below.
- A leaf is the only node where a root-to-leaf path is complete, so the carried state is read there and nowhere else.
- One buffer filled on the way down and emptied on the way back lists every path without copying a prefix per node.
- A recorded path has to be a copy of the buffer, because the next branch reuses the buffer.
- A subtree that holds one of two values reports it, and the node where both reports meet is the lowest shared ancestor.
- A parent map turns the climb into a walk over recorded parents, so one map answers every query on the same tree.
- An edge walk stops at a leaf and prefers its own side, so a corner node is added once, by the leaf walk.
- The right edge is read downwards and written in reverse, which is what makes the outline run anticlockwise.
- A node's column is decided by the turns on its path, so the walk carries it rather than recomputing it.
- A level walk gives both orders a column reading needs: rows top to bottom, and left to right inside a row.
- A level walk reaches shallower nodes first, so the first node at a distance is the one seen from above.
- The bottom view is the same walk with the opposite rule, keeping the last value at each distance.
- The rule is the only difference between the two views: first-wins for the top, last-wins for the bottom.
- A level walk holds a whole row at a time, so the first entry of the row is the left edge and the last entry is the right edge.
- A depth-first walk can carry the depth instead, and the order of its two calls decides which edge it finds first.

## Related patterns and comparisons

- [Tree Shape Vocabulary](../patterns/tree-shape-vocabulary.md) is the guide the first row writes, for the six words and the one walk that reads them.
- [Binary Tree Representation](../patterns/binary-tree-representation.md) is the guide the second row writes, for the two forms and the walk that converts between them.
- [Recursive DFS](../patterns/recursive-dfs.md) and [Iterative Depth-First Search](../patterns/iterative-depth-first-search.md) are the guides the third row reuses, for the two engines that produce one order.
- [Morris Traversal](../patterns/morris-traversal.md) is the guide the fourth row writes, for the walk that threads the tree and needs no stack.
- [Postorder With One or Two Stacks](../patterns/postorder-one-two-stacks.md) is the guide the fifth row writes, for the two stack shapes and the flag that makes the first one work.
- [Level Order With a Queue](../patterns/level-order-queue.md) is the guide the sixth row writes, for the queue, the size read and the marker.
- [Zigzag Level Order](../patterns/zigzag-level-order.md) is the guide the seventh row writes, for the alternating direction and the two ways to turn a level.
- The eighth row reuses [Recursive DFS](../patterns/recursive-dfs.md) and [BFS](../patterns/breadth-first-search.md), so it writes no guide of its own.
- The ninth row reuses the same two guides, so it also writes no guide.
- [Postorder DFS + Height Tracking](../patterns/postorder-height-tracking.md) is the guide the tenth row writes, for the number returned upward and the best kept on the way up.
- [Bottom-Up DFS](../patterns/bottom-up-dfs.md) is the guide the eleventh row writes, for the fact returned from every subtree and the sentinel that carries a failure.
- [Tree DP + Postorder Traversal](../patterns/tree-dp-postorder.md) is the guide the twelfth row writes, for the table of states and the way a parent combines it.
- [DFS With a Running Sum](../patterns/dfs-running-sum.md) is the guide the thirteenth row writes, for the state carried down the path and read at a leaf.
- [DFS With Backtracking](../patterns/dfs-backtracking.md) is the guide the fourteenth row writes, for the buffer filled on the way down and emptied on the way back.
- [BFS With Horizontal Distance](../patterns/bfs-horizontal-distance.md) is the guide the eighteenth row writes, for the distance carried through a level walk and the first-wins rule that gives a view.
- The nineteenth row reuses [BFS With Horizontal Distance](../patterns/bfs-horizontal-distance.md) for the last-wins rule and adds no guide of its own.
- [Level Order Rows](../patterns/level-order-rows.md) is the guide the twentieth row writes, for the level taken as a list whose two ends are the two views.
- [Depth-First Walk With Depth](../patterns/dfs-depth.md) is the twentieth row's second guide, for the depth carried down a recursion and the first visit that decides an edge.
- [Mirror Recursion](../patterns/mirror-recursion.md) is the guide the twenty-first row writes, for two subtrees compared with their children crossed.
- [Simultaneous DFS](../patterns/simultaneous-dfs.md) is the guide the twenty-second row writes, for one reference per tree stepped together and the early stop at the first difference.
- [HashMap + Recursion](../patterns/hashmap-recursion.md) is the guide the twenty-third row writes, for the position map built once and the split it makes one lookup.
- [Reverse Preorder DFS](../patterns/reverse-preorder-dfs.md) is the guide the twenty-fourth row writes, for the walk that visits right, left and the node so the chain is built from its end.
- [Iterative Rewiring](../patterns/iterative-rewiring.md) is the twenty-fourth row's second guide, for the loop that moves each left subtree under its own right end with constant extra space.
- [BFS/DFS Encoding](../patterns/bfs-dfs-encoding.md) is the guide the twenty-fifth row writes, for the walk that writes a tree out and the markers that make the text unambiguous.
- [Height Comparison + Recursion](../patterns/height-comparison-recursion.md) is the guide the twenty-sixth row writes, for the promise that makes one subtree perfect and the visit it saves.
- [Threaded Binary Tree Traversal](../patterns/threaded-binary-tree-traversal.md) is the guide the twenty-seventh row writes, for the borrowed reference that replaces the stack and the thread that must be given back.
- [Include/Exclude States](../patterns/include-exclude-states.md) is the guide the twenty-eighth row writes, for the few states a parent needs and the decision they force.
- [Subtree Aggregation](../patterns/subtree-aggregation.md) is the twenty-eighth row's second guide, for the one number that travels up and the answer read from it.
- [BFS With Column Mapping](../patterns/bfs-column-mapping.md) is the guide the seventeenth row writes, for the column carried through a level walk and the order it produces.
- [Left Boundary, Leaves and Right Boundary](../patterns/boundary-traversal.md) is the guide the sixteenth row writes, for the three walks and the rules that keep each node to one appearance.
- [Parent Mapping](../patterns/parent-mapping.md) is the guide the fifteenth row writes, for the map of parents and the two climbs up it.
- The fifteenth row also reuses [Recursive DFS](../patterns/recursive-dfs.md), so it writes one guide of its own and reuses the other.
- [Recursion](../patterns/recursion.md) is the guide every walk in this chapter leans on, because a tree's shape is a recursive shape.
- [Breadth-First Search](../patterns/breadth-first-search.md) is the guide the level order rows map, where a queue replaces the recursion.
- [Iterative Depth-First Search](../patterns/iterative-depth-first-search.md) is the guide the stack forms of the three orders map.

## Available Java implementations and tests

- [TreeNode](src/main/java/atlas/attreeterm/TreeNode.java) is the node type every later row of this chapter can share: one value and two references, either of which may be missing.
- [TreeShape](src/main/java/atlas/attreeterm/TreeShape.java) is the row's reading of a tree: one walk that counts the nodes, the leaves and the height, the depth and height of any value, the parent of a value, its children and the leaves in walk order, and the refusals its methods make. [TreeOracle](src/main/java/atlas/attreeterm/TreeOracle.java) is the same vocabulary read from parent indices alone, with no node objects, and [TreeTermDemo](src/main/java/atlas/attreeterm/TreeTermDemo.java) prints the lesson's counters, its depths and heights, the oracle beside it and the official examples of both problems.
- [Q2236](src/main/java/atlas/attreeterm/Q2236.java) compares the root with its two children, and [Q404](src/main/java/atlas/attreeterm/Q404.java) sums the leaves that came from the left.
- [TreeShapeTest](src/test/java/atlas/attreeterm/TreeShapeTest.java) checks the lesson's counters and depth sum, a single node, an empty tree, a chain of four, the height of each node, the refusals of a missing value, the parent and child links, the walk's step count, and the agreement with the parent-index oracle on three hundred random trees, and [TreeTermPracticeTest](src/test/java/atlas/attreeterm/TreeTermPracticeTest.java) checks the official examples of both problems, their edges, a right leaf that must not be counted, and the agreement of 2236 with the sum on two hundred random trees and of 404 with an iterative walk on two hundred more.

- [BinNode](src/main/java/atlas/attreerep/BinNode.java) is the pointer form's node, [ArrayTree](src/main/java/atlas/attreerep/ArrayTree.java) is the array form with its slot rules, its round trip and its refusals, [RepOracle](src/main/java/atlas/attreerep/RepOracle.java) reads a tree with neither form's helpers, [Q226](src/main/java/atlas/attreerep/Q226.java) inverts a tree and [Q617](src/main/java/atlas/attreerep/Q617.java) merges two, and [RepDemo](src/main/java/atlas/attreerep/RepDemo.java) prints the lesson's slot counts, its round trip, the sparse case and the official examples of both problems.
- [ArrayTreeTest](src/test/java/atlas/attreerep/ArrayTreeTest.java) checks the lesson's slots, the index rules, a gap, an empty array, the round trip, the pointer shape, the refusals, the height of both forms and the round trip on three hundred random trees, and [RepPracticeTest](src/test/java/atlas/attreerep/RepPracticeTest.java) checks the official examples and edges of both problems, the swap of every pair of children, the inversion as its own inverse on two hundred random trees and the merge against a queue of pairs on two hundred more.

- [PreNode](src/main/java/atlas/atpre/PreNode.java) is the third row's node, [Preorder](src/main/java/atlas/atpre/Preorder.java) is the walk in both forms with its visits, pushes, largest stack and depth, [PreOracle](src/main/java/atlas/atpre/PreOracle.java) reads the same order from the array form, [Q144](src/main/java/atlas/atpre/Q144.java) lists the values and [Q257](src/main/java/atlas/atpre/Q257.java) writes the path to every leaf, and [PreDemo](src/main/java/atlas/atpre/PreDemo.java) prints the lesson's two walks, their counters and the official examples of both problems.
- [PreorderTest](src/test/java/atlas/atpre/PreorderTest.java) checks the lesson's order and counters, an empty tree, a single node, a left chain and a right chain, the counters resetting between walks, the stack's bound and the agreement with the array-form oracle on three hundred random trees, and [PrePracticeTest](src/test/java/atlas/atpre/PrePracticeTest.java) checks the official examples and edges of both problems, one path per leaf, and the agreement of 144 with the oracle and of 257 with a stack of prefixes on two hundred random trees each.

- [InNode](src/main/java/atlas/atin/InNode.java) is the fourth row's node, [Inorder](src/main/java/atlas/atin/Inorder.java) is the walk in all three forms with its visits, pushes, largest stack, depth and threads, [InOracle](src/main/java/atlas/atin/InOracle.java) reads the same order from the array form, [Q94](src/main/java/atlas/atin/Q94.java) lists the values and [Q173](src/main/java/atlas/atin/Q173.java) hands them out one at a time, and [InDemo](src/main/java/atlas/atin/InDemo.java) prints the lesson's three walks, their counters and the official examples of both problems.
- [InorderTest](src/test/java/atlas/atin/InorderTest.java) checks the lesson's three orders and counters, the tree left intact after threading, an empty tree, a single node, a left chain, the counters resetting and the agreement with the array-form oracle on three hundred random trees, and [InPracticeTest](src/test/java/atlas/atin/InPracticeTest.java) checks the official examples and edges of both problems, the iterator refusing after the end, and the agreement of 94 with the oracle and of 173 with a plain walk on two hundred random trees each.

- [PostNode](src/main/java/atlas/atpost/PostNode.java) is the fifth row's node, [Postorder](src/main/java/atlas/atpost/Postorder.java) is the walk in all three forms with its visits, pushes, largest stack and depth, [PostOracle](src/main/java/atlas/atpost/PostOracle.java) reads the same order from the array form, [Q872](src/main/java/atlas/atpost/Q872.java) compares two leaf lists and [Q1325](src/main/java/atlas/atpost/Q1325.java) deletes matching leaves, and [PostDemo](src/main/java/atlas/atpost/PostDemo.java) prints the lesson's three walks, their counters and the official examples of both problems.
- [PostorderTest](src/test/java/atlas/atpost/PostorderTest.java) checks the lesson's three orders and counters, an empty tree, a single node, a left chain, the counters resetting, the two-stack reversal of a node-right-left walk and the agreement with the array-form oracle on three hundred random trees, and [PostPracticeTest](src/test/java/atlas/atpost/PostPracticeTest.java) checks the official examples and edges of both problems, the repeated deletion of a parent that becomes a matching leaf, and the agreement of 872 with the leaf lists and of 1325 with a repeated stripping walk on two hundred random trees each.

- [DpNode](src/main/java/atlas/atdp/DpNode.java) is the twelfth row's node, [TreeDp](src/main/java/atlas/atdp/TreeDp.java) solves the robber's two states and the coin surplus with its visits and tables, [DpOracle](src/main/java/atlas/atdp/DpOracle.java) reads both from the array form, [Q337](src/main/java/atlas/atdp/Q337.java) returns the largest haul and [Q979](src/main/java/atlas/atdp/Q979.java) the fewest moves, and [DpDemo](src/main/java/atlas/atdp/DpDemo.java) prints the lesson's two tables and the official examples of both problems.
- [DpTest](src/test/java/atlas/atdp/DpTest.java) checks the lesson's haul and coin count, an empty tree, a single node, a chain, the counters resetting, the table being one per node and the agreement of both walks with the array-form oracle on one hundred and fifty random trees each, and [DpPracticeTest](src/test/java/atlas/atdp/DpPracticeTest.java) checks the official examples and edges of both problems and the agreement of 337 and 979 with the array form on two hundred random trees each.
- [DpNode](src/main/java/atlas/attreedp/DpNode.java) is the twenty-eighth row's node, [TreeDp](src/main/java/atlas/attreedp/TreeDp.java) reads the camera states and the subtree sums with its counts, [Q968](src/main/java/atlas/attreedp/Q968.java) answers the cameras and [Q1339](src/main/java/atlas/attreedp/Q1339.java) the best split, and [DpDemo](src/main/java/atlas/attreedp/DpDemo.java) prints the lesson's two answers and the official examples of both problems.
- [DpTest](src/test/java/atlas/attreedp/DpTest.java) checks the lesson's two cameras and its sums, a five-node tree, a single node, an empty tree, the best split and its counters, and the agreement of both answers with a brute force over every camera set and every edge on random trees, and [DpPracticeTest](src/test/java/atlas/attreedp/DpPracticeTest.java) checks the official examples of both problems, a chain of three, two nodes, and the agreement of both with the same brute force on two hundred random trees.
- [MorNode](src/main/java/atlas/atmorris/MorNode.java) is the twenty-seventh row's node, [Morris](src/main/java/atlas/atmorris/Morris.java) reads the inorder with threads and counts them, with the shape reader and the tree builders, [Q501](src/main/java/atlas/atmorris/Q501.java) finds the modes and [Q230](src/main/java/atlas/atmorris/Q230.java) the k-th smallest, and [MorDemo](src/main/java/atlas/atmorris/MorDemo.java) prints the lesson's walks and the official examples of both problems.
- [MorTest](src/test/java/atlas/atmorris/MorTest.java) checks the lesson's order and its seven threads, the tree unchanged after the walk, a right chain, a left chain, a single node, an empty tree, the counters resetting, every thread given back and the agreement with a plain inorder on one hundred and fifty random search trees, and [MorPracticeTest](src/test/java/atlas/atmorris/MorPracticeTest.java) checks the official examples of both problems, two values that tie as modes, a single node and the agreement of both with a plain reading on two hundred random search trees.
- [CountNode](src/main/java/atlas/atcount/CountNode.java) is the twenty-sixth row's node, [CountTree](src/main/java/atlas/atcount/CountTree.java) counts by comparing heights, counts plainly, reads a height and judges completeness, and builds a complete tree of any size, [Q919](src/main/java/atlas/atcount/Q919.java) inserts into a complete tree and [Q1104](src/main/java/atlas/atcount/Q1104.java) climbs the zigzag rows, and [CountDemo](src/main/java/atlas/atcount/CountDemo.java) prints the lesson's counts and the official examples of both problems.
- [CountTest](src/test/java/atlas/atcount/CountTest.java) checks the lesson's six visits and perfect counts, a perfect seven-node tree, an empty tree, a single node, a twelve-node tree, the completeness verdict, the counters resetting, the height of a full tree and the agreement of the count with a plain walk on one hundred and fifty random complete trees, and [CountPracticeTest](src/test/java/atlas/atcount/CountPracticeTest.java) checks the official examples of both problems, the left-before-right order of 919, the row mirroring of 1104 and the agreement of both with a plain reading on two hundred random inputs.
- [CodeNode](src/main/java/atlas/atcode/CodeNode.java) is the twenty-fifth row's node, [Codec](src/main/java/atlas/atcode/Codec.java) writes and reads both codes with its token and visit counts and builds a search tree, [CodeOracle](src/main/java/atlas/atcode/CodeOracle.java) reads the same codes and shapes from the array form, [Q297](src/main/java/atlas/atcode/Q297.java) answers the general code and [Q449](src/main/java/atlas/atcode/Q449.java) the search-tree code, and [CodeDemo](src/main/java/atlas/atcode/CodeDemo.java) prints the lesson's two codes and the official examples of both problems.
- [CodeTest](src/test/java/atlas/atcode/CodeTest.java) checks the lesson's two codes and their counts, an empty tree, a single node, a level code with a trimmed tail, the counters resetting and the agreement of both codes and both readers with the array form on one hundred and fifty random trees, and [CodePracticeTest](src/test/java/atlas/atcode/CodePracticeTest.java) checks the round trip of both problems, negative values, a single node and a search-tree chain, and the agreement of both with the array form on two hundred random trees.
- [FlatNode](src/main/java/atlas/atflat/FlatNode.java) is the twenty-fourth row's node, [Flatten](src/main/java/atlas/atflat/Flatten.java) flattens by the reverse preorder walk and by rewiring in place, with its visits, steps and link writes, and reads a chain and a preorder back, [Q897](src/main/java/atlas/atflat/Q897.java) turns a search tree into an increasing chain and [Q1038](src/main/java/atlas/atflat/Q1038.java) sums the greater values, and [FlatDemo](src/main/java/atlas/atflat/FlatDemo.java) prints the lesson's two forms and the official examples of both problems.
- [FlatTest](src/test/java/atlas/atflat/FlatTest.java) checks the lesson's two chains and their counts, an empty tree, a single node, a left chain, a right chain that is already flat, the counters resetting and the agreement of both forms with the preorder on one hundred and fifty random trees, and [FlatPracticeTest](src/test/java/atlas/atflat/FlatPracticeTest.java) checks the official examples of both problems, the increasing order of 897 and the suffix sums of 1038 on a right chain, and the agreement of both with a plain reading on two hundred random search trees.
- [BldNode](src/main/java/atlas/atbld/BldNode.java) is the twenty-third row's node, [BldTree](src/main/java/atlas/atbld/BldTree.java) builds from both pairs of traversals with its node, lookup and map counts and reads a tree's three traversals back, [BldOracle](src/main/java/atlas/atbld/BldOracle.java) reads the same builds without a position map, [Q105](src/main/java/atlas/atbld/Q105.java) builds from preorder and inorder and [Q106](src/main/java/atlas/atbld/Q106.java) from inorder and postorder, and [BldDemo](src/main/java/atlas/atbld/BldDemo.java) prints the lesson's builds and the official examples of both problems.
- [BldTest](src/test/java/atlas/atbld/BldTest.java) checks the lesson's build and its counts, the second pair of traversals, the traversals coming back unchanged, an empty pair, a single node, a left chain, the map and the counters resetting, and the agreement of both builds with the map-free reading on one hundred and fifty random trees, and [BldPracticeTest](src/test/java/atlas/atbld/BldPracticeTest.java) checks the official examples and traversals of both problems and the agreement of 105 and 106 with the map-free reading on two hundred random trees.
- [SimNode](src/main/java/atlas/atsim/SimNode.java) is the twenty-second row's node, [SimSame](src/main/java/atlas/atsim/SimSame.java) runs the paired walk and the subtree search with its pair count, [SimOracle](src/main/java/atlas/atsim/SimOracle.java) reads the same verdict and the subtree search from the array forms, [Q100](src/main/java/atlas/atsim/Q100.java) answers the same-tree question and [Q572](src/main/java/atlas/atsim/Q572.java) the subtree question, and [SimDemo](src/main/java/atlas/atsim/SimDemo.java) prints the lesson's four checks and the official examples of both problems.
- [SimTest](src/test/java/atlas/atsim/SimTest.java) checks the lesson's copy and its pair count, the changed leaf, two empty trees, one empty side, a shape difference at the second pair, the same values in different places, the counters resetting and the agreement of the walk with the array-form oracle on one hundred and fifty random trees, and [SimPracticeTest](src/test/java/atlas/atsim/SimPracticeTest.java) checks the official examples and edges of both problems and the agreement of 572 with the array form on two hundred random trees.
- [SymNode](src/main/java/atlas/atsym/SymNode.java) is the twenty-first row's node, [SymMirror](src/main/java/atlas/atsym/SymMirror.java) runs the mirror check and builds the flipped tree with its pair count, [SymOracle](src/main/java/atlas/atsym/SymOracle.java) reads the mirror check, the flip equivalence and the zigzag length from the array forms, [Q951](src/main/java/atlas/atsym/Q951.java) answers the flip question and [Q1372](src/main/java/atlas/atsym/Q1372.java) the longest zigzag, and [SymDemo](src/main/java/atlas/atsym/SymDemo.java) prints the lesson's two checks and the official examples of both problems.
- [SymTest](src/test/java/atlas/atsym/SymTest.java) checks the lesson's two trees and its pair counts, an empty tree, a single node, equal and unequal children, a crossed pair, the counters resetting and the agreement of the check with the array-form oracle on one hundred and fifty random trees, and [SymPracticeTest](src/test/java/atlas/atsym/SymPracticeTest.java) checks the official examples and edges of both problems and the agreement of 951 with the canonical form and of 1372 with a brute-force reading on two hundred random trees each.
- [LrvNode](src/main/java/atlas/atlrv/LrvNode.java) is the twentieth row's node, [LrvViews](src/main/java/atlas/atlrv/LrvViews.java) reads both views by level and by depth with its visits and levels, [LrvOracle](src/main/java/atlas/atlrv/LrvOracle.java) reads both views, the even-odd verdict and the good-node count from the array forms, [Q1609](src/main/java/atlas/atlrv/Q1609.java) answers the even-odd question and [Q1448](src/main/java/atlas/atlrv/Q1448.java) counts the good nodes, and [LrvDemo](src/main/java/atlas/atlrv/LrvDemo.java) prints the lesson's four walks and the official examples of both problems.
- [LrvTest](src/test/java/atlas/atlrv/LrvTest.java) checks the lesson's four walks, counters and levels, an empty tree, a single node, a chain, a level with two nodes, the counters resetting and the agreement of all four walks with the array-form oracle on one hundred and fifty random trees, and [LrvPracticeTest](src/test/java/atlas/atlrv/LrvPracticeTest.java) checks the official examples and edges of both problems and the agreement of 1609 and 1448 with the array form on two hundred random trees each.
- [BtmNode](src/main/java/atlas/atbtm/BtmNode.java) is the nineteenth row's node, [BtmViews](src/main/java/atlas/atbtm/BtmViews.java) reads the bottom view and the top view with its visits, distances and range, [BtmOracle](src/main/java/atlas/atbtm/BtmOracle.java) reads both views, the deepest sum and the cousins verdict from the array forms, [Q993](src/main/java/atlas/atbtm/Q993.java) answers the cousins question and [Q1302](src/main/java/atlas/atbtm/Q1302.java) sums the deepest level, and [BtmDemo](src/main/java/atlas/atbtm/BtmDemo.java) prints the lesson's two views and the official examples of both problems.
- [BtmTest](src/test/java/atlas/atbtm/BtmTest.java) checks the lesson's two views, counters and distance range, an empty tree, a single node, a left chain, the counters resetting, the queue form of an official example and the agreement of both views and the deepest sum with the array-form oracle on one hundred and fifty random trees each, and [BtmPracticeTest](src/test/java/atlas/atbtm/BtmPracticeTest.java) checks the official examples and edges of both problems and the agreement of 993 and 1302 with the array form on two hundred random trees each.
- [TopNode](src/main/java/atlas/attop/TopNode.java) is the eighteenth row's node, [Views](src/main/java/atlas/attop/Views.java) reads the top and bottom views with its visits and distance range, [TopOracle](src/main/java/atlas/attop/TopOracle.java) reads both views and the best level from the array form, [Q863](src/main/java/atlas/attop/Q863.java) returns the nodes a distance from a target and [Q1161](src/main/java/atlas/attop/Q1161.java) the smallest level with the largest sum, and [TopDemo](src/main/java/atlas/attop/TopDemo.java) prints the lesson's two views and the official examples of both problems.
- [TopTest](src/test/java/atlas/attop/TopTest.java) checks the lesson's two views and counters, an empty tree, a single node, a left chain, the counters resetting and the agreement of both views and the best level with the array-form oracle on one hundred and fifty random trees each, and [TopPracticeTest](src/test/java/atlas/attop/TopPracticeTest.java) checks the official examples and edges of both problems and the agreement of 863 with a plain distance reading and of 1161 with the array form on two hundred random trees each.
- [VrtNode](src/main/java/atlas/atvrt/VrtNode.java) is the seventeenth row's node, [Columns](src/main/java/atlas/atvrt/Columns.java) reads the tree column by column with its visits, levels and column range, [VrtOracle](src/main/java/atlas/atvrt/VrtOracle.java) reads the columns, the width and the completeness verdict from the array form, [Q662](src/main/java/atlas/atvrt/Q662.java) returns the widest level and [Q958](src/main/java/atlas/atvrt/Q958.java) the completeness verdict, and [VrtDemo](src/main/java/atlas/atvrt/VrtDemo.java) prints the lesson's columns and the official examples of both problems.
- [VrtTest](src/test/java/atlas/atvrt/VrtTest.java) checks the lesson's five columns and counters, an empty tree, a single node, a left chain, a full level, the counters resetting and the agreement of the columns, the width and the verdict with the array-form oracle on one hundred and fifty random trees each, and [VrtPracticeTest](src/test/java/atlas/atvrt/VrtPracticeTest.java) checks the official examples and edges of both problems and the agreement of 662 and 958 with the array form on two hundred random trees each.
- [BndNode](src/main/java/atlas/atbnd/BndNode.java) is the sixteenth row's node, [Boundary](src/main/java/atlas/atbnd/Boundary.java) reads the outline in its three parts with its left steps, leaves and right steps, [BndOracle](src/main/java/atlas/atbnd/BndOracle.java) reads the boundary, the right view and the bottom left from the array form, [Q199](src/main/java/atlas/atbnd/Q199.java) returns the right side view and [Q513](src/main/java/atlas/atbnd/Q513.java) the bottom left value, and [BndDemo](src/main/java/atlas/atbnd/BndDemo.java) prints the lesson's outline and the official examples of both problems.
- [BoundaryTest](src/test/java/atlas/atbnd/BoundaryTest.java) checks the lesson's outline and counters, an empty tree, a single node, a two-node chain on each side, a full level, the counters resetting and the agreement of the boundary, the right view and the bottom left with the array-form oracle on one hundred and fifty random trees each, and [BoundaryPracticeTest](src/test/java/atlas/atbnd/BoundaryPracticeTest.java) checks the official examples and edges of both problems and the agreement of 199 and 513 with the array form on two hundred random trees each.
- [LcaNode](src/main/java/atlas/atlca/LcaNode.java) is the fifteenth row's node, [Lca](src/main/java/atlas/atlca/Lca.java) answers the shared ancestor by what each subtree reports and by a map of parents, reporting its visits, mapped nodes and steps, [LcaOracle](src/main/java/atlas/atlca/LcaOracle.java) reads the ancestor and the deepest-leaves answer from the array form, [Q235](src/main/java/atlas/atlca/Q235.java) descends a search tree and [Q1123](src/main/java/atlas/atlca/Q1123.java) returns the deepest leaves' ancestor, and [LcaDemo](src/main/java/atlas/atlca/LcaDemo.java) prints the lesson's two answers and the official examples of both problems.
- [LcaTest](src/test/java/atlas/atlca/LcaTest.java) checks the lesson's two answers and their counters, the parent map's counters, an empty tree, a node that is its own ancestor, a missing value, the counters resetting and the agreement of both forms with the array-form oracle on one hundred and fifty random trees each, and [LcaPracticeTest](src/test/java/atlas/atlca/LcaPracticeTest.java) checks the official examples and edges of both problems and the agreement of 235 with the array form on two hundred random search trees and of 1123 on two hundred random trees.
- [PathsNode](src/main/java/atlas/atpaths/PathsNode.java) is the fourteenth row's node, [PathWalk](src/main/java/atlas/atpaths/PathWalk.java) lists every root-to-leaf path from one buffer and records the directions to a value, reporting its visits, leaves, copies and deepest buffer, [PathsOracle](src/main/java/atlas/atpaths/PathsOracle.java) reads both from the array form, [Q988](src/main/java/atlas/atpaths/Q988.java) returns the smallest leaf-to-root word and [Q2096](src/main/java/atlas/atpaths/Q2096.java) the steps between two nodes, and [PathsDemo](src/main/java/atlas/atpaths/PathsDemo.java) prints the lesson's walk and the official examples of both problems.
- [PathsTest](src/test/java/atlas/atpaths/PathsTest.java) checks the lesson's three paths, their order, its directions, an empty tree, a single node, a chain, the buffer being given back and the counters resetting, and the agreement of the listing and the directions with the array-form oracle on one hundred and fifty random trees each, and [PathsPracticeTest](src/test/java/atlas/atpaths/PathsPracticeTest.java) checks the official examples and edges of both problems and the agreement of 988 and 2096 with a plain reading on two hundred random trees each.
- [RunNode](src/main/java/atlas/atrun/RunNode.java) is the thirteenth row's node, [Running](src/main/java/atlas/atrun/Running.java) carries the sum, the parity mask and the bounds down the path with its visits and leaves, [RunOracle](src/main/java/atlas/atrun/RunOracle.java) reads all three from the array form, [Q1457](src/main/java/atlas/atrun/Q1457.java) counts the palindromic paths and [Q1026](src/main/java/atlas/atrun/Q1026.java) the widest gap, and [RunDemo](src/main/java/atlas/atrun/RunDemo.java) prints the lesson's three walks and the official examples of both problems.
- [RunTest](src/test/java/atlas/atrun/RunTest.java) checks the lesson's sum, parity and gap, an empty tree, a single node, a chain, the counters resetting and the agreement of the sum and the gap with the array-form oracle on one hundred and fifty random trees each, and [RunPracticeTest](src/test/java/atlas/atrun/RunPracticeTest.java) checks the official examples and edges of both problems and the agreement of 1457 and 1026 with the array form on two hundred random trees each.
- [BalNode](src/main/java/atlas/atbal/BalNode.java) is the eleventh row's node, [BottomUp](src/main/java/atlas/atbal/BottomUp.java) checks balance with a sentinel and search order with ranges, reporting its visits and sentinel hits, [BalOracle](src/main/java/atlas/atbal/BalOracle.java) reads both checks and the shared ancestor from the array form, [Q236](src/main/java/atlas/atbal/Q236.java) returns the lowest common ancestor and [Q98](src/main/java/atlas/atbal/Q98.java) the search-order verdict, and [BalDemo](src/main/java/atlas/atbal/BalDemo.java) prints the lesson's two checks, the lopsided tree and the official examples of both problems.
- [BalTest](src/test/java/atlas/atbal/BalTest.java) checks the lesson's balance and search order, an empty tree, a single node, a lopsided tree, a left chain, the counters resetting and the agreement of both checks with the array-form oracle on one hundred and fifty random trees each, and [BalPracticeTest](src/test/java/atlas/atbal/BalPracticeTest.java) checks the official examples and edges of both problems and the agreement of 236 and 98 with the array form on two hundred random trees each.
- [PathNode](src/main/java/atlas/atpath/PathNode.java) is the tenth row's node, [Height](src/main/java/atlas/atpath/Height.java) is the postorder walk answering the diameter and the maximum sum with its visits and bests, [PathOracle](src/main/java/atlas/atpath/PathOracle.java) reads the diameter, the sum and the univalue run from the array form, [Q124](src/main/java/atlas/atpath/Q124.java) returns the maximum path sum and [Q687](src/main/java/atlas/atpath/Q687.java) the longest univalue path, and [PathDemo](src/main/java/atlas/atpath/PathDemo.java) prints the lesson's two walks and the official examples of both problems.
- [PathTest](src/test/java/atlas/atpath/PathTest.java) checks the lesson's diameter and sum, an empty tree, a single node, a chain, the clamp on negative values, the counters resetting and the agreement of both walks with the array-form oracle on one hundred and fifty random trees each, and [PathPracticeTest](src/test/java/atlas/atpath/PathPracticeTest.java) checks the official examples and edges of both problems and the agreement of 124 and 687 with the array form on two hundred random trees each.
- [MinNode](src/main/java/atlas/atmin/MinNode.java) is the ninth row's node, [Minimum](src/main/java/atlas/atmin/Minimum.java) measures the shortest root to leaf path by queue and by recursion with its visits, largest queue and levels, [MinOracle](src/main/java/atlas/atmin/MinOracle.java) reads the minimum depth and the balance from the array form, [Q111](src/main/java/atlas/atmin/Q111.java) returns the minimum depth and [Q110](src/main/java/atlas/atmin/Q110.java) the balance, and [MinDemo](src/main/java/atlas/atmin/MinDemo.java) prints the lesson's two measurements, the one-child tree and the official examples of both problems.
- [MinimumTest](src/test/java/atlas/atmin/MinimumTest.java) checks the lesson's depth and counters, an empty tree, a single node, a one-child tree, the queue stopping early, a chain, the counters resetting and the agreement with the array-form oracle on one hundred and fifty random trees, and [MinPracticeTest](src/test/java/atlas/atmin/MinPracticeTest.java) checks the official examples and edges of both problems and the agreement of 111 and 110 with the array form on two hundred random trees each.
- [DepthNode](src/main/java/atlas/atdepth/DepthNode.java) is the eighth row's node, [Depth](src/main/java/atlas/atdepth/Depth.java) measures the tree by recursion and by queue with its visits, largest queue, levels and deepest level, [DepthOracle](src/main/java/atlas/atdepth/DepthOracle.java) reads the depth and the diameter from the array form, [Q104](src/main/java/atlas/atdepth/Q104.java) returns the depth and [Q543](src/main/java/atlas/atdepth/Q543.java) the diameter, and [DepthDemo](src/main/java/atlas/atdepth/DepthDemo.java) prints the lesson's two measurements, their counters and the official examples of both problems.
- [DepthTest](src/test/java/atlas/atdepth/DepthTest.java) checks the lesson's depth and counters, an empty tree, a single node, a chain, a full level where the widest level is larger than the depth, the counters resetting and the agreement with the array-form oracle on one hundred and fifty random trees, and [DepthPracticeTest](src/test/java/atlas/atdepth/DepthPracticeTest.java) checks the official examples and edges of both problems and the agreement of 104 and 543 with the array form on two hundred random trees each.
- [ZigNode](src/main/java/atlas/atzig/ZigNode.java) is the seventh row's node, [Zigzag](src/main/java/atlas/atzig/Zigzag.java) is the walk in both forms with its visits, largest queue, flips, levels, depth and front inserts, [ZigOracle](src/main/java/atlas/atzig/ZigOracle.java) reads the same lists from the array form, [Q103](src/main/java/atlas/atzig/Q103.java) returns the zigzag levels and [Q107](src/main/java/atlas/atzig/Q107.java) the levels from the bottom up, and [ZigDemo](src/main/java/atlas/atzig/ZigDemo.java) prints the lesson's two walks, their counters and the official examples of both problems.
- [ZigzagTest](src/test/java/atlas/atzig/ZigzagTest.java) checks the lesson's lists and counters, an empty tree, a single node, a chain, a full level, the counters resetting, the odd levels being the only ones turned and the agreement with the array-form oracle on one hundred and fifty random trees, and [ZigPracticeTest](src/test/java/atlas/atzig/ZigPracticeTest.java) checks the official examples and edges of both problems and the agreement of 103 with the oracle and of 107 with the reversed levels on two hundred random trees each.
- [LevelNode](src/main/java/atlas/atlevel/LevelNode.java) is the sixth row's node, [LevelOrder](src/main/java/atlas/atlevel/LevelOrder.java) is the walk in both forms with its visits, largest queue, markers and levels, [LevelOracle](src/main/java/atlas/atlevel/LevelOracle.java) reads the same levels from the array form, [Q102](src/main/java/atlas/atlevel/Q102.java) returns the levels and [Q637](src/main/java/atlas/atlevel/Q637.java) their averages, and [LevelDemo](src/main/java/atlas/atlevel/LevelDemo.java) prints the lesson's two walks, their counters and the official examples of both problems.
- [LevelOrderTest](src/test/java/atlas/atlevel/LevelOrderTest.java) checks the lesson's levels and counters, an empty tree, a single node, a chain, a wide level, the counters resetting and the agreement with the array-form oracle on three hundred random trees, and [LevelPracticeTest](src/test/java/atlas/atlevel/LevelPracticeTest.java) checks the official examples and edges of both problems and the agreement of 102 with the oracle and of 637 with the level sums on two hundred random trees each.

Run the tests with `mvn -q -f 18-trees/pom.xml test` or, without Maven, `javac` the sources and run the JUnit console per module, and run the lesson's demo with `java -cp 18-trees/target/classes atlas.attreeterm.TreeTermDemo`. Use Java 17.

## Available diagrams

- [Tree DP](diagrams/28-tree-dp.mmd) is the main diagram of the twenty-eighth lesson, with [the states](diagrams/dp-states.mmd), [the aggregate](diagrams/dp-aggregate.mmd), [the comparison](diagrams/dp-forms.mmd) and [the ledger](diagrams/dp-ledger.mmd), and [968](diagrams/dp-solution-968.mmd), [1339](diagrams/dp-solution-1339.mmd) and [the practice route](diagrams/dp-practice.mmd) cover its problems.
- [Morris Traversal](diagrams/27-morris-traversal.mmd) is the main diagram of the twenty-seventh lesson, with [the thread](diagrams/mor-thread.mmd), [the cost](diagrams/mor-cost.mmd), [the comparison](diagrams/mor-forms.mmd) and [the ledger](diagrams/mor-ledger.mmd), and [501](diagrams/mor-solution-501.mmd), [230](diagrams/mor-solution-230.mmd) and [the practice route](diagrams/mor-practice.mmd) cover its problems.
- [Count Nodes in Complete Tree](diagrams/26-count-nodes-in-complete-tree.mmd) is the main diagram of the twenty-sixth lesson, with [the two heights](diagrams/count-heights.mmd), [the cost](diagrams/count-cost.mmd), [the comparison](diagrams/count-forms.mmd) and [the ledger](diagrams/count-ledger.mmd), and [919](diagrams/count-solution-919.mmd), [1104](diagrams/count-solution-1104.mmd) and [the practice route](diagrams/count-practice.mmd) cover its problems.
- [Serialize and Deserialize](diagrams/25-serialize-and-deserialize.mmd) is the main diagram of the twenty-fifth lesson, with [the depth-first code](diagrams/code-dfs.mmd), [the level code](diagrams/code-levels.mmd), [the comparison](diagrams/code-forms.mmd) and [the ledger](diagrams/code-ledger.mmd), and [297](diagrams/code-solution-297.mmd), [449](diagrams/code-solution-449.mmd) and [the practice route](diagrams/code-practice.mmd) cover its problems.
- [Flatten Binary Tree](diagrams/24-flatten-binary-tree.mmd) is the main diagram of the twenty-fourth lesson, with [the reverse walk](diagrams/flat-reverse.mmd), [the rewiring loop](diagrams/flat-rewire.mmd), [the comparison](diagrams/flat-forms.mmd) and [the ledger](diagrams/flat-ledger.mmd), and [897](diagrams/flat-solution-897.mmd), [1038](diagrams/flat-solution-1038.mmd) and [the practice route](diagrams/flat-practice.mmd) cover its problems.
- [Construct Tree From Traversals](diagrams/23-construct-tree-from-traversals.mmd) is the main diagram of the twenty-third lesson, with [the split](diagrams/bld-split.mmd), [the cost](diagrams/bld-cost.mmd), [the comparison](diagrams/bld-forms.mmd) and [the ledger](diagrams/bld-ledger.mmd), and [105](diagrams/bld-solution-105.mmd), [106](diagrams/bld-solution-106.mmd) and [the practice route](diagrams/bld-practice.mmd) cover its problems.
- [Identical Trees](diagrams/22-identical-trees.mmd) is the main diagram of the twenty-second lesson, with [the pairing](diagrams/sim-pairing.mmd), [the cost](diagrams/sim-cost.mmd), [the comparison](diagrams/sim-forms.mmd) and [the ledger](diagrams/sim-ledger.mmd), and [100](diagrams/sim-solution-100.mmd), [572](diagrams/sim-solution-572.mmd) and [the practice route](diagrams/sim-practice.mmd) cover its problems.
- [Symmetric Tree](diagrams/21-symmetric-tree.mmd) is the main diagram of the twenty-first lesson, with [the crossing](diagrams/sym-mirror.mmd), [the cost](diagrams/sym-cost.mmd), [the comparison](diagrams/sym-forms.mmd) and [the ledger](diagrams/sym-ledger.mmd), and [951](diagrams/sym-solution-951.mmd), [1372](diagrams/sym-solution-1372.mmd) and [the practice route](diagrams/sym-practice.mmd) cover its problems.
- [Left and Right View](diagrams/20-left-and-right-view.mmd) is the main diagram of the twentieth lesson, with [the level's ends](diagrams/lrv-left.mmd), [the depth walk](diagrams/lrv-depth.mmd), [the comparison](diagrams/lrv-forms.mmd) and [the ledger](diagrams/lrv-ledger.mmd), and [1609](diagrams/lrv-solution-1609.mmd), [1448](diagrams/lrv-solution-1448.mmd) and [the practice route](diagrams/lrv-practice.mmd) cover its problems.
- [Bottom View](diagrams/19-bottom-view.mmd) is the main diagram of the nineteenth lesson, with [the last value](diagrams/btm-last.mmd), [the level order](diagrams/btm-levels.mmd), [the comparison](diagrams/btm-forms.mmd) and [the ledger](diagrams/btm-ledger.mmd), and [993](diagrams/btm-solution-993.mmd), [1302](diagrams/btm-solution-1302.mmd) and [the practice route](diagrams/btm-practice.mmd) cover its problems.
- [Top View](diagrams/18-top-view.mmd) is the main diagram of the eighteenth lesson, with [the distance](diagrams/top-distance.mmd), [the first value](diagrams/top-first.mmd), [the comparison](diagrams/top-forms.mmd) and [the ledger](diagrams/top-ledger.mmd), and [863](diagrams/top-solution-863.mmd), [1161](diagrams/top-solution-1161.mmd) and [the practice route](diagrams/top-practice.mmd) cover its problems.
- [Vertical Order Traversal](diagrams/17-vertical-order-traversal.mmd) is the main diagram of the seventeenth lesson, with [the column rule](diagrams/vrt-columns.mmd), [the order](diagrams/vrt-order.mmd), [the comparison](diagrams/vrt-forms.mmd) and [the ledger](diagrams/vrt-ledger.mmd), and [662](diagrams/vrt-solution-662.mmd), [958](diagrams/vrt-solution-958.mmd) and [the practice route](diagrams/vrt-practice.mmd) cover its problems.
- [Boundary Traversal](diagrams/16-boundary-traversal.mmd) is the main diagram of the sixteenth lesson, with [the left edge](diagrams/bnd-left.mmd), [the leaves](diagrams/bnd-leaves.mmd), [the comparison](diagrams/bnd-forms.mmd) and [the ledger](diagrams/bnd-ledger.mmd), and [199](diagrams/bnd-solution-199.mmd), [513](diagrams/bnd-solution-513.mmd) and [the practice route](diagrams/bnd-practice.mmd) cover its problems.
- [Lowest Common Ancestor](diagrams/15-lowest-common-ancestor.mmd) is the main diagram of the fifteenth lesson, with [the recursion](diagrams/lca-recursion.mmd), [the parent map](diagrams/lca-parents.mmd), [the comparison](diagrams/lca-forms.mmd) and [the ledger](diagrams/lca-ledger.mmd), and [235](diagrams/lca-solution-235.mmd), [1123](diagrams/lca-solution-1123.mmd) and [the practice route](diagrams/lca-practice.mmd) cover its problems.
- [All Root-to-Leaf Paths](diagrams/14-all-root-to-leaf-paths.mmd) is the main diagram of the fourteenth lesson, with [the buffer](diagrams/walk-buffer.mmd), [the copy](diagrams/walk-copies.mmd), [the comparison](diagrams/walk-forms.mmd) and [the ledger](diagrams/walk-ledger.mmd), and [988](diagrams/walk-solution-988.mmd), [2096](diagrams/walk-solution-2096.mmd) and [the practice route](diagrams/walk-practice.mmd) cover its problems.
- [Root-to-Leaf Path Sum](diagrams/13-root-to-leaf-path-sum.mmd) is the main diagram of the thirteenth lesson, with [the sum](diagrams/run-sum.mmd), [the mask](diagrams/run-mask.mmd), [the comparison](diagrams/run-forms.mmd) and [the ledger](diagrams/run-ledger.mmd), and [1457](diagrams/run-solution-1457.mmd), [1026](diagrams/run-solution-1026.mmd) and [the practice route](diagrams/run-practice.mmd) cover its problems.
- [Maximum Path Sum](diagrams/12-maximum-path-sum.mmd) is the main diagram of the twelfth lesson, with [the robber's table](diagrams/tdp-rob.mmd), [the coin surplus](diagrams/tdp-coins.mmd), [the comparison](diagrams/tdp-forms.mmd) and [the ledger](diagrams/tdp-ledger.mmd), and [337](diagrams/tdp-solution-337.mmd), [979](diagrams/tdp-solution-979.mmd) and [the practice route](diagrams/tdp-practice.mmd) cover its problems.
- [Check Balanced Tree](diagrams/11-check-balanced-tree.mmd) is the main diagram of the eleventh lesson, with [the height check](diagrams/bal-height.mmd), [the bounds check](diagrams/bal-bounds.mmd), [the comparison](diagrams/bal-forms.mmd) and [the ledger](diagrams/bal-ledger.mmd), and [236](diagrams/bal-solution-236.mmd), [98](diagrams/bal-solution-98.mmd) and [the practice route](diagrams/bal-practice.mmd) cover its problems.
- [Diameter of Binary Tree](diagrams/10-diameter-of-binary-tree.mmd) is the main diagram of the tenth lesson, with [the height walk](diagrams/diam-height.mmd), [the sum walk](diagrams/diam-sum.mmd), [the comparison](diagrams/diam-forms.mmd) and [the ledger](diagrams/diam-ledger.mmd), and [124](diagrams/diam-solution-124.mmd), [687](diagrams/diam-solution-687.mmd) and [the practice route](diagrams/diam-practice.mmd) cover its problems.
- [Minimum Depth](diagrams/09-minimum-depth.mmd) is the main diagram of the ninth lesson, with [the queue](diagrams/mind-queue.mmd), [the recursion](diagrams/mind-recursion.mmd), [the comparison](diagrams/mind-forms.mmd) and [the ledger](diagrams/mind-ledger.mmd), and [111](diagrams/mind-solution-111.mmd), [110](diagrams/mind-solution-110.mmd) and [the practice route](diagrams/mind-practice.mmd) cover its problems.
- [Maximum Depth](diagrams/08-maximum-depth.mmd) is the main diagram of the eighth lesson, with [the recursion](diagrams/md-recursive.mmd), [the queue](diagrams/md-bfs.mmd), [the comparison](diagrams/md-forms.mmd) and [the ledger](diagrams/md-ledger.mmd), and [104](diagrams/md-solution-104.mmd), [543](diagrams/md-solution-543.mmd) and [the practice route](diagrams/md-practice.mmd) cover its problems.
- [Zigzag Traversal](diagrams/07-zigzag-traversal.mmd) is the main diagram of the seventh lesson, with [the alternation](diagrams/zz-alternate.mmd), [the flip form](diagrams/zz-flip.mmd), [the comparison](diagrams/zz-forms.mmd) and [the ledger](diagrams/zz-ledger.mmd), and [103](diagrams/zz-solution-103.mmd), [107](diagrams/zz-solution-107.mmd) and [the practice route](diagrams/zz-practice.mmd) cover its problems.
- [Level Order Traversal](diagrams/06-level-order-traversal.mmd) is the main diagram of the sixth lesson, with [the size form](diagrams/lo-queue.mmd), [the marker form](diagrams/lo-marker.mmd), [the comparison](diagrams/lo-forms.mmd) and [the ledger](diagrams/lo-ledger.mmd), and [102](diagrams/lo-solution-102.mmd), [637](diagrams/lo-solution-637.mmd) and [the practice route](diagrams/lo-practice.mmd) cover its problems.
- [Postorder Traversal](diagrams/05-postorder-traversal.mmd) is the main diagram of the fifth lesson, with [the recursion](diagrams/ps-recursive.mmd), [the one stack](diagrams/ps-one-stack.mmd), [the two stacks](diagrams/ps-two-stacks.mmd), [the comparison](diagrams/ps-forms.mmd) and [the ledger](diagrams/ps-ledger.mmd), and [872](diagrams/ps-solution-872.mmd), [1325](diagrams/ps-solution-1325.mmd) and [the practice route](diagrams/ps-practice.mmd) cover its problems.
- [Inorder Traversal](diagrams/04-inorder-traversal.mmd) is the main diagram of the fourth lesson, with [the stack](diagrams/in-iterative.mmd), [the threads](diagrams/in-morris.mmd), [the comparison](diagrams/in-forms.mmd) and [the ledger](diagrams/in-ledger.mmd), and [94](diagrams/in-solution-94.mmd), [173](diagrams/in-solution-173.mmd) and [the practice route](diagrams/in-practice.mmd) cover its problems.
- [Preorder Traversal](diagrams/03-preorder-traversal.mmd) is the main diagram of the third lesson, with [the recursion](diagrams/po-recursive.mmd), [the stack](diagrams/po-iterative.mmd), [the comparison](diagrams/po-forms.mmd) and [the ledger](diagrams/po-ledger.mmd), and [144](diagrams/po-solution-144.mmd), [257](diagrams/po-solution-257.mmd) and [the practice route](diagrams/po-practice.mmd) cover its problems.
- [Binary Tree Representation](diagrams/02-binary-tree-representation.mmd) is the main diagram of the second lesson, with [the pointer form](diagrams/rp-nodes.mmd), [the array form](diagrams/rp-array.mmd), [the comparison](diagrams/rp-forms.mmd) and [the round trip](diagrams/rp-ledger.mmd), and [226](diagrams/rp-solution-226.mmd), [617](diagrams/rp-solution-617.mmd) and [the practice route](diagrams/rp-practice.mmd) cover its problems.
- [Tree Terminology](diagrams/01-tree-terminology.mmd) is the main diagram of the first lesson, with [the relations](diagrams/tt-parents.mmd), [the two counts](diagrams/tt-height-depth.mmd), [the comparison](diagrams/tt-forms.mmd) and [the ledger](diagrams/tt-ledger.mmd), and [2236](diagrams/tt-solution-2236.mmd), [404](diagrams/tt-solution-404.mmd) and [the practice route](diagrams/tt-practice.mmd) cover its problems.

## Practice by difficulty

The [twenty-eighth practice route](problem-sets/dp-practice.md) has one Hard and one Medium problem: [968, Binary Tree Cameras](solutions/binary-tree-cameras-968.md) decides from three states, and [1339, Maximum Product of Splitted Binary Tree](solutions/maximum-product-of-splitted-binary-tree-1339.md) reads one sum per subtree.

The [twenty-seventh practice route](problem-sets/mor-practice.md) has one Easy and one Medium problem: [501, Find Mode in Binary Search Tree](solutions/find-mode-in-binary-search-tree-501.md) counts runs in order, and [230, Kth Smallest Element in a BST](solutions/kth-smallest-element-in-a-bst-230.md) stops at the k-th value.

The [twenty-sixth practice route](problem-sets/count-practice.md) has two Medium problems: [919, Complete Binary Tree Inserter](solutions/complete-binary-tree-inserter-919.md) fills the first free place in level order, and [1104, Path In Zigzag Labelled Binary Tree](solutions/path-in-zigzag-labelled-binary-tree-1104.md) climbs the mirrored rows of a complete tree.

The [twenty-fifth practice route](problem-sets/code-practice.md) has one Hard and one Medium problem: [297, Serialize and Deserialize Binary Tree](solutions/serialize-and-deserialize-binary-tree-297.md) writes a general tree with markers, and [449, Serialize and Deserialize BST](solutions/serialize-and-deserialize-bst-449.md) writes a search tree as its values alone.

The [twenty-fourth practice route](problem-sets/flat-practice.md) has one Easy and one Medium problem: [897, Increasing Order Search Tree](solutions/increasing-order-search-tree-897.md) appends the inorder into one right chain, and [1038, Binary Search Tree to Greater Sum Tree](solutions/binary-search-tree-to-greater-sum-tree-1038.md) turns every value into itself plus the values greater than it.

The [twenty-third practice route](problem-sets/bld-practice.md) has two Medium problems: [105, Construct Binary Tree from Preorder and Inorder Traversal](solutions/construct-binary-tree-from-preorder-and-inorder-traversal-105.md) reads the root from the front, and [106, Construct Binary Tree from Inorder and Postorder Traversal](solutions/construct-binary-tree-from-inorder-and-postorder-traversal-106.md) reads it from the back.

The [twenty-second practice route](problem-sets/sim-practice.md) has two Easy problems: [100, Same Tree](solutions/same-tree-100.md) compares two trees in one walk, and [572, Subtree of Another Tree](solutions/subtree-of-another-tree-572.md) runs the same walk at every node of the larger tree.

The [twenty-first practice route](problem-sets/sym-practice.md) has two Medium problems: [951, Flip Equivalent Binary Trees](solutions/flip-equivalent-binary-trees-951.md) tries both pairings at every node, and [1372, Longest ZigZag Path in a Binary Tree](solutions/longest-zigzag-path-in-a-binary-tree-1372.md) follows a path that turns at every step.

The [twentieth practice route](problem-sets/lrv-practice.md) has two Medium problems: [1609, Even Odd Tree](solutions/even-odd-tree-1609.md) checks every level's parity and order, and [1448, Count Good Nodes in Binary Tree](solutions/count-good-nodes-in-binary-tree-1448.md) counts the nodes that are the largest on their own root path.

The [nineteenth practice route](problem-sets/btm-practice.md) has two problems: [1302, Deepest Leaves Sum](solutions/deepest-leaves-sum-1302.md) returns the sum of the deepest level, and [993, Cousins in Binary Tree](solutions/cousins-in-binary-tree-993.md) answers whether two nodes sit at the same depth under different parents.

The [eighteenth practice route](problem-sets/top-practice.md) has two Medium problems: [863, All Nodes Distance K in Binary Tree](solutions/all-nodes-distance-k-in-binary-tree-863.md) returns every node a given number of steps from a target, and [1161, Maximum Level Sum of a Binary Tree](solutions/maximum-level-sum-of-a-binary-tree-1161.md) returns the smallest level with the largest sum.

The [seventeenth practice route](problem-sets/vrt-practice.md) has two Medium problems: [662, Maximum Width of Binary Tree](solutions/maximum-width-of-binary-tree-662.md) returns the widest level measured between its ends, and [958, Check Completeness of a Binary Tree](solutions/check-completeness-of-a-binary-tree-958.md) decides whether every level is full but the last.

The [sixteenth practice route](problem-sets/bnd-practice.md) has two Medium problems: [199, Binary Tree Right Side View](solutions/binary-tree-right-side-view-199.md) returns the values seen from the right, and [513, Find Bottom Left Tree Value](solutions/find-bottom-left-tree-value-513.md) returns the leftmost value of the last row.

The [fifteenth practice route](problem-sets/lca-practice.md) has two Medium problems: [235, Lowest Common Ancestor of a Binary Search Tree](solutions/lowest-common-ancestor-of-a-binary-search-tree-235.md) descends a search tree to the meeting node, and [1123, Lowest Common Ancestor of Deepest Leaves](solutions/lowest-common-ancestor-of-deepest-leaves-1123.md) returns the ancestor the deepest leaves share.

The [fourteenth practice route](problem-sets/walk-practice.md) has two Medium problems: [988, Smallest String Starting From Leaf](solutions/smallest-string-starting-from-leaf-988.md) returns the smallest word read from a leaf back to the root, and [2096, Step-By-Step Directions From a Binary Tree Node to Another](solutions/step-by-step-directions-from-a-binary-tree-node-to-another-2096.md) returns the shortest route between two nodes as steps.

The [thirteenth practice route](problem-sets/run-practice.md) has two Medium problems: [1457, Pseudo-Palindromic Paths in a Binary Tree](solutions/pseudo-palindromic-paths-in-a-binary-tree-1457.md) counts the paths whose digits can be rearranged into a palindrome, and [1026, Maximum Difference Between Node and Ancestor](solutions/maximum-difference-between-node-and-ancestor-1026.md) returns the widest gap between a value and one above it.

The [twelfth practice route](problem-sets/tdp-practice.md) has two Medium problems: [337, House Robber III](solutions/house-robber-iii-337.md) returns the largest haul with no two joined houses taken, and [979, Distribute Coins in Binary Tree](solutions/distribute-coins-in-binary-tree-979.md) returns the fewest moves that leave one coin per node.

The [eleventh practice route](problem-sets/bal-practice.md) has two Medium problems: [236, Lowest Common Ancestor of a Binary Tree](solutions/lowest-common-ancestor-of-a-binary-tree-236.md) returns the deepest shared ancestor, and [98, Validate Binary Search Tree](solutions/validate-binary-search-tree-98.md) decides whether the values are in search order.

The [tenth practice route](problem-sets/diam-practice.md) has one Hard and one Medium problem: [124, Binary Tree Maximum Path Sum](solutions/binary-tree-maximum-path-sum-124.md) returns the largest sum on any path, and [687, Longest Univalue Path](solutions/longest-univalue-path-687.md) returns the longest run of equal values.

The [ninth practice route](problem-sets/mind-practice.md) has two Easy problems: [111, Minimum Depth of Binary Tree](solutions/minimum-depth-of-binary-tree-111.md) returns the shortest path to a leaf, and [110, Balanced Binary Tree](solutions/balanced-binary-tree-110.md) decides whether every node is balanced.

The [eighth practice route](problem-sets/md-practice.md) has two Easy problems: [104, Maximum Depth of Binary Tree](solutions/maximum-depth-of-binary-tree-104.md) returns the depth, and [543, Diameter of Binary Tree](solutions/diameter-of-binary-tree-543.md) returns the longest path between any two nodes.

The [seventh practice route](problem-sets/zz-practice.md) has two Medium problems: [103, Binary Tree Zigzag Level Order Traversal](solutions/binary-tree-zigzag-level-order-traversal-103.md) turns every other level round, and [107, Binary Tree Level Order Traversal II](solutions/binary-tree-level-order-traversal-ii-107.md) turns the order of the levels round.

The [sixth practice route](problem-sets/lo-practice.md) has one Medium and one Easy problem: [102, Binary Tree Level Order Traversal](solutions/binary-tree-level-order-traversal-102.md) returns the levels, and [637, Average of Levels in Binary Tree](solutions/average-of-levels-in-binary-tree-637.md) returns one average per level.

The [fifth practice route](problem-sets/ps-practice.md) has one Easy and one Medium problem: [872, Leaf-Similar Trees](solutions/leaf-similar-trees-872.md) compares the leaves of two trees, and [1325, Delete Leaves With a Given Value](solutions/delete-leaves-with-a-given-value-1325.md) deletes matching leaves until a parent stops becoming one.

The [fourth practice route](problem-sets/in-practice.md) has one Easy and one Medium problem: [94, Binary Tree Inorder Traversal](solutions/binary-tree-inorder-traversal-94.md) lists the values, and [173, Binary Search Tree Iterator](solutions/binary-search-tree-iterator-173.md) hands them out one at a time from the paused stack.

The [third practice route](problem-sets/po-practice.md) has two Easy problems: [144, Binary Tree Preorder Traversal](solutions/binary-tree-preorder-traversal-144.md) lists the values in preorder, and [257, Binary Tree Paths](solutions/binary-tree-paths-257.md) writes the path to every leaf. Both read a node before its children.

The [second practice route](problem-sets/rp-practice.md) has two Easy problems: [226, Invert Binary Tree](solutions/invert-binary-tree-226.md) swaps the two references of every node, and [617, Merge Two Binary Trees](solutions/merge-two-binary-trees-617.md) adds the values where both trees have a node. Both rewrite references rather than values.

The [first practice route](problem-sets/tt-practice.md) has two Easy problems: [2236, Root Equals Sum of Children](solutions/root-equals-sum-of-children-2236.md) reads the root and its two children, and [404, Sum of Left Leaves](solutions/sum-of-left-leaves-404.md) keeps a leaf only when it came from the left. Neither problem needs a traversal order, so both practise the vocabulary rather than the walks the next rows teach.

## Recommended learning order

1. Read [Tree Terminology](notes/01-tree-terminology.md) and draw the six-node tree by hand, writing the depth and the height beside every node.
2. Read [root, parent, child and leaf](explanations/tt-parents.md) and [height and depth](explanations/tt-height-depth.md), then work through the [ledger](worked-examples/tt-ledger.md) without looking at the counters.
3. Solve [2236](solutions/root-equals-sum-of-children-2236.md) and then [404](solutions/sum-of-left-leaves-404.md), saying for each node why it is or is not counted.
4. Read [Binary Tree Representation](notes/02-binary-tree-representation.md), write the seven-value tree as slots by hand, then read [the pointer form](explanations/rp-nodes.md) and [the array form](explanations/rp-array.md) and work the [round trip](worked-examples/rp-ledger.md).
5. Solve [226](solutions/invert-binary-tree-226.md) and then [617](solutions/merge-two-binary-trees-617.md).
6. Read [Preorder Traversal](notes/03-preorder-traversal.md), walk the six-node tree by hand, then read [the recursion](explanations/po-recursive.md) and [the stack](explanations/po-iterative.md) and compare them on the [ledger](worked-examples/po-ledger.md).
7. Solve [144](solutions/binary-tree-preorder-traversal-144.md) and then [257](solutions/binary-tree-paths-257.md).
8. Read [Inorder Traversal](notes/04-inorder-traversal.md), walk the six-node tree by hand, then read [the stack form](explanations/in-iterative.md) and [the threaded form](explanations/in-morris.md) and check the [ledger](worked-examples/in-ledger.md).
9. Solve [94](solutions/binary-tree-inorder-traversal-94.md) and then [173](solutions/binary-search-tree-iterator-173.md).
10. Read [Postorder Traversal](notes/05-postorder-traversal.md), walk the six-node tree by hand, then read [the recursion](explanations/ps-recursive.md) and [the stack forms](explanations/ps-one-stack.md) and check the [ledger](worked-examples/ps-ledger.md).
11. Solve [872](solutions/leaf-similar-trees-872.md) and then [1325](solutions/delete-leaves-with-a-given-value-1325.md).
12. Read [Level Order Traversal](notes/06-level-order-traversal.md), draw the queue level by level, then read [the size form](explanations/lo-queue.md) and [the marker form](explanations/lo-marker.md) and check the [ledger](worked-examples/lo-ledger.md).
13. Solve [102](solutions/binary-tree-level-order-traversal-102.md) and then [637](solutions/average-of-levels-in-binary-tree-637.md).
14. Read [Zigzag Traversal](notes/07-zigzag-traversal.md), decide the direction of each level by hand, then read [where the direction comes from](explanations/zz-alternate.md) and [the two turning forms](explanations/zz-flip.md) and check the [ledger](worked-examples/zz-ledger.md).
15. Solve [103](solutions/binary-tree-zigzag-level-order-traversal-103.md) and then [107](solutions/binary-tree-level-order-traversal-ii-107.md).
16. Read [Maximum Depth](notes/08-maximum-depth.md), measure the six-node tree both ways, then read [the recursion](explanations/md-recursive.md) and [the queue](explanations/md-bfs.md) and check the [ledger](worked-examples/md-ledger.md).
17. Solve [104](solutions/maximum-depth-of-binary-tree-104.md) and then [543](solutions/diameter-of-binary-tree-543.md).
18. Read [Minimum Depth](notes/09-minimum-depth.md), find the nearest leaf by hand, then read [the queue](explanations/mind-queue.md) and [the recursion](explanations/mind-recursion.md) and check the [ledger](worked-examples/mind-ledger.md).
19. Solve [111](solutions/minimum-depth-of-binary-tree-111.md) and then [110](solutions/balanced-binary-tree-110.md).
20. Read [Diameter of Binary Tree](notes/10-diameter-of-binary-tree.md), find the longest path by hand, then read [the height walk](explanations/diam-height.md) and [the sum walk](explanations/diam-sum.md) and check the [ledger](worked-examples/diam-ledger.md).
21. Solve [124](solutions/binary-tree-maximum-path-sum-124.md) and then [687](solutions/longest-univalue-path-687.md).
22. Read [Check Balanced Tree](notes/11-check-balanced-tree.md), decide by hand whether the six-node tree is balanced, then read [the height check](explanations/bal-height.md) and [the bounds check](explanations/bal-bounds.md) and check the [ledger](worked-examples/bal-ledger.md).
23. Solve [236](solutions/lowest-common-ancestor-of-a-binary-tree-236.md) and then [98](solutions/validate-binary-search-tree-98.md).
24. Read [Maximum Path Sum](notes/12-maximum-path-sum.md), work out the robber's two states by hand, then read [the robber page](explanations/tdp-rob.md) and [the coin page](explanations/tdp-coins.md) and check the [ledger](worked-examples/tdp-ledger.md).
25. Solve [337](solutions/house-robber-iii-337.md) and then [979](solutions/distribute-coins-in-binary-tree-979.md).
26. Read [Root-to-Leaf Path Sum](notes/13-root-to-leaf-path-sum.md), add the three root-to-leaf sums of the six-node tree by hand, then read [the sum page](explanations/run-sum.md) and [the mask page](explanations/run-mask.md) and check the [ledger](worked-examples/run-ledger.md).
27. Solve [1457](solutions/pseudo-palindromic-paths-in-a-binary-tree-1457.md) and then [1026](solutions/maximum-difference-between-node-and-ancestor-1026.md).
28. Read [All Root-to-Leaf Paths](notes/14-all-root-to-leaf-paths.md), list the three paths of the six-node tree by hand, then read [the buffer page](explanations/walk-buffer.md) and [the copy page](explanations/walk-copies.md) and check the [ledger](worked-examples/walk-ledger.md).
29. Solve [988](solutions/smallest-string-starting-from-leaf-988.md) and then [2096](solutions/step-by-step-directions-from-a-binary-tree-node-to-another-2096.md).
30. Read [Lowest Common Ancestor](notes/15-lowest-common-ancestor.md), find the shared ancestor of two pairs by hand, then read [the recursion page](explanations/lca-recursion.md) and [the parent page](explanations/lca-parents.md) and check the [ledger](worked-examples/lca-ledger.md).
31. Solve [235](solutions/lowest-common-ancestor-of-a-binary-search-tree-235.md) and then [1123](solutions/lowest-common-ancestor-of-deepest-leaves-1123.md).
32. Read [Boundary Traversal](notes/16-boundary-traversal.md), write the outline of the six-node tree by hand, then read [the left edge page](explanations/bnd-left.md) and [the leaf page](explanations/bnd-leaves.md) and check the [ledger](worked-examples/bnd-ledger.md).
33. Solve [199](solutions/binary-tree-right-side-view-199.md) and then [513](solutions/find-bottom-left-tree-value-513.md).
34. Read [Vertical Order Traversal](notes/17-vertical-order-traversal.md), write each node's column on the six-node tree by hand, then read [the column page](explanations/vrt-columns.md) and [the order page](explanations/vrt-order.md) and check the [ledger](worked-examples/vrt-ledger.md).
35. Solve [958](solutions/check-completeness-of-a-binary-tree-958.md) and then [662](solutions/maximum-width-of-binary-tree-662.md).
36. Read [Top View](notes/18-top-view.md), write each node's distance on the six-node tree by hand, then read [the distance page](explanations/top-distance.md) and [the first value page](explanations/top-first.md) and check the [ledger](worked-examples/top-ledger.md).
37. Solve [1161](solutions/maximum-level-sum-of-a-binary-tree-1161.md) and then [863](solutions/all-nodes-distance-k-in-binary-tree-863.md).
38. Read [Bottom View](notes/19-bottom-view.md), write each distance's last value on the six-node tree by hand, then read [the last value page](explanations/btm-last.md) and [the level order page](explanations/btm-levels.md) and check the [ledger](worked-examples/btm-ledger.md).
39. Solve [1302](solutions/deepest-leaves-sum-1302.md) and then [993](solutions/cousins-in-binary-tree-993.md).
40. Read [Left and Right View](notes/20-left-and-right-view.md), write each level's two ends on the six-node tree by hand, then read [the left page](explanations/lrv-left.md) and [the depth page](explanations/lrv-depth.md) and check the [ledger](worked-examples/lrv-ledger.md).
41. Solve [1609](solutions/even-odd-tree-1609.md) and then [1448](solutions/count-good-nodes-in-binary-tree-1448.md).
42. Read [Symmetric Tree](notes/21-symmetric-tree.md), write the first pair of the six-node tree by hand, then read [the crossing page](explanations/sym-mirror.md) and [the cost page](explanations/sym-cost.md) and check the [ledger](worked-examples/sym-ledger.md).
43. Solve [951](solutions/flip-equivalent-binary-trees-951.md) and then [1372](solutions/longest-zigzag-path-in-a-binary-tree-1372.md).
44. Read [Identical Trees](notes/22-identical-trees.md), write the thirteen pairs of the lesson on paper, then read [the pairing page](explanations/sim-pairing.md) and [the cost page](explanations/sim-cost.md) and check the [ledger](worked-examples/sim-ledger.md).
45. Solve [100](solutions/same-tree-100.md) and then [572](solutions/subtree-of-another-tree-572.md).
46. Read [Construct Tree From Traversals](notes/23-construct-tree-from-traversals.md), write the five calls of the lesson on paper, then read [the split page](explanations/bld-split.md) and [the cost page](explanations/bld-cost.md) and check the [ledger](worked-examples/bld-ledger.md).
47. Solve [105](solutions/construct-binary-tree-from-preorder-and-inorder-traversal-105.md) and then [106](solutions/construct-binary-tree-from-inorder-and-postorder-traversal-106.md).
48. Read [Flatten Binary Tree](notes/24-flatten-binary-tree.md), write the six visits of the reverse walk on paper, then read [the reverse walk page](explanations/flat-reverse.md) and [the rewiring page](explanations/flat-rewire.md) and check the [ledger](worked-examples/flat-ledger.md).
49. Solve [897](solutions/increasing-order-search-tree-897.md) and then [1038](solutions/binary-search-tree-to-greater-sum-tree-1038.md).
50. Read [Serialize and Deserialize](notes/25-serialize-and-deserialize.md), write the eleven tokens of the lesson by hand, then read [the depth-first page](explanations/code-dfs.md) and [the level page](explanations/code-levels.md) and check the [ledger](worked-examples/code-ledger.md).
51. Solve [297](solutions/serialize-and-deserialize-binary-tree-297.md) and then [449](solutions/serialize-and-deserialize-bst-449.md).
52. Read [Count Nodes in Complete Tree](notes/26-count-nodes-in-complete-tree.md), write the three visits of the lesson by hand, then read [the height page](explanations/count-heights.md) and [the cost page](explanations/count-cost.md) and check the [ledger](worked-examples/count-ledger.md).
53. Solve [919](solutions/complete-binary-tree-inserter-919.md) and then [1104](solutions/path-in-zigzag-labelled-binary-tree-1104.md).
54. Read [Morris Traversal](notes/27-morris-traversal.md), write the seven threads of the lesson by hand, then read [the thread page](explanations/mor-thread.md) and [the cost page](explanations/mor-cost.md) and check the [ledger](worked-examples/mor-ledger.md).
55. Solve [501](solutions/find-mode-in-binary-search-tree-501.md) and then [230](solutions/kth-smallest-element-in-a-bst-230.md).
56. Read [Tree DP](notes/28-tree-dp.md), write the three states of the lesson on paper, then read [the state page](explanations/dp-states.md) and [the aggregate page](explanations/dp-aggregate.md) and check the [ledger](worked-examples/dp-ledger.md).
57. Solve [968](solutions/binary-tree-cameras-968.md) and then [1339](solutions/maximum-product-of-splitted-binary-tree-1339.md).
58. Afterward, the chapter's twenty-eight source rows are all covered, and the next chapter of the source page follows.

## Common mistakes

- Counting the root's depth as one, which shifts every depth and the height.
- Reporting the height of a leaf as one, when there are no edges below a leaf.
- Calling a node with one child a leaf.
- Treating the root as its own parent, which turns any upward walk into a loop.
- Counting a missing child as a node, which inflates the count and hides a gap in the tree.
- Adding the root to a sum of left leaves, or adding a leaf that came from the right.
- Reporting an empty tree's height as zero rather than minus one.
- Skipping a gap in the array form, which shifts every value after it and changes the tree.
- Writing both children at `2i + 1`, which puts them in one slot.
- Trimming the array by the number of values instead of the widest index used.
- Pushing the left child first in the stack form, which reverses the preorder.
- Recording a node when it is pushed rather than when it is popped.
- Recording a path at every node instead of only at a leaf.
- Recording a node before its left subtree, which is preorder rather than inorder.
- Leaving a thread in place, which changes the tree and can turn a later walk into a loop.
- Popping the stack before the left spine is exhausted, which skips the smallest values.
- Recording a node on its first visit in the one-stack form, which puts the parent before its children.
- Pushing the left child before the right in the two-stack form, which reverses the wrong way.
- Forgetting the expanded flag, which makes the one-stack walk never end.
- Reading the queue's size inside the level loop, which mixes two levels in one list.
- Treating the marker as a node, or forgetting the marker after the last level.
- Assuming the queue's largest size is the height, when it is the widest level.
- Reversing a level after adding it, which leaves the answer unchanged.
- Deciding a zigzag level's direction from the queue's size or a running node count instead of the level number.
- Answering zero for a single node, which turns the base case into the answer.
- Counting edges where the problem counts nodes, or the other way round.
- Taking the smaller of two subtree answers without checking for a missing child, which makes a one-child node look like a leaf.
- Reading past the first leaf in a queue, which throws away the form's only advantage.
- Returning the best path instead of the height, so the node above adds two numbers that are not heights.
- Letting the best path be updated only at the root, when it may turn lower down.
- Asking for a subtree's height at every node, which measures the same subtree once per ancestor.
- Comparing a node only with its own children when checking search order, which misses a deep value out of place.
- Returning one number from a subtree when the parent needs two states, which loses the choice the answer depends on.
- Adding a surplus and a shortfall without their absolute values, so they cancel.
- Reading a carried state at an internal node, which counts a prefix as a path.
- Applying the node after the comparison, so every root-to-leaf sum is one value short.
- Keeping a carried state in a field, so one branch's work leaks into its sibling.
- Adding a digit instead of flipping its parity bit, so an even count looks odd.
- Comparing left with right in a same-tree check, which answers the mirror question instead of the shape question.
- Accepting one empty side as a match, so every tree looks equal to a prefix of itself.
- Comparing values without comparing shape, so the same values in different places pass.
- Forgetting that the subtree search restarts the walk at every node, and that a tree counts as a subtree of itself.
- Reading the root from the inorder in a build, which never names it by position.
- Building the map inside the recursion, which costs a pass per call instead of one in total.
- Taking the right subtree first when the root comes from the front, which shifts every offset.
- Reading a postorder from the front, where the root is at the back.
- Copying array pieces at every call, which turns a linear build into a quadratic one.
- Writing links in preorder, which loses the right subtree before it is used.
- Leaving a left child in place after a flatten, so the result is not a chain.
- Hanging the right subtree on the left subtree's root instead of its rightmost node.
- Returning the first node of the reverse walk, which is the last node of the chain.
- Expecting the iterative form to stay linear on a left spine, where its inner walk costs a step per edge.
- Writing a tree out without markers, so two different trees produce the same text.
- Dropping markers in the middle of a level code as well as at its end.
- Reading a marker as a value, which fails on the first empty child.
- Taking level tokens one at a time instead of two per waiting node.
- Adding markers to a search-tree code, which makes the text longer for nothing.
- Descending into the perfect side of a complete tree, which counts the wrong piece.
- Measuring a height by walking both children, which turns the cheap count back into a linear one.
- Forgetting the node itself in the count, so every answer is one short.
- Running the height comparison on a tree that is not complete, where neither side need be perfect.
- Leaving a thread in place, which turns the tree into a loop for the next reader.
- Reading a node when its thread is made instead of when it is cleared, which breaks the order.
- Searching for the rightmost node without stopping at the current node, so the search follows its own thread.
- Expecting a right chain to need threads, when no node in it has a left child.
- Sending one number up when the parent needs to tell several situations apart.
- Deciding a node's state before its children's states are known.
- Forgetting the root's own camera, since nothing above it can cover it.
- Reducing the product before the best split is chosen.
- Asking a subtree for its sum more than once, which turns a linear pass into a quadratic one.
- Comparing a node only with the largest value above it, which misses a gap downwards.
- Forgetting to pop a node on the way back, so the next branch starts with the previous path still in the buffer.
- Storing the buffer itself rather than a copy, so every recorded path turns out the same.
- Recording a path at an internal node, which lists prefixes as answers.
- Writing a leaf-to-root word with each letter at the end instead of in front.
- Returning a found value instead of the meeting node, which reports a value rather than the answer.
- Assuming both values are in the tree, when the recursion then reports the one it did find.
- Leaving the root without a parent marker in a parent map, so the climb up never ends.
- Rebuilding a parent map for every query, which throws away the only reason to build it.
- Adding a corner leaf in an edge walk and again in the leaf walk, so it appears twice.
- Starting an edge walk at the root, which prints the root twice.
- Writing the right edge top-down, which reverses the anticlockwise order.
- Counting a one-node tree's root as a leaf, so the boundary is longer than the tree.
- Recomputing a node's column from its value instead of carrying it down the path.
- Reading the columns in the order the walk first met them, which is not left to right.
- Sorting a column by value, which moves a deeper node above a shallower one.
- Numbering children without rebasing each level, so the positions double every level and overflow.
- Letting a later value replace the first at a distance, which turns the top view into the bottom view.
- Recording only at leaves, which loses every node on the way down.
- Reading the distances in the order the walk met them, which is not left to right.

## Related topics and limits

- [Recursion](../12-recursion/README.md) is where a function that calls itself on a smaller input is taught, and this chapter is where that shape meets a structure that is already recursive.
- The binary search trees chapter adds an ordering rule to this chapter's shape, which is why the shape comes first.
- This chapter does not cover balanced trees, rotations or the self-adjusting structures, because the source rows do not reach them; the advanced tree structures chapter holds them.

## Final revision checklist

- A tree is nodes joined by edges, with one root and one parent per node.
- A leaf is decided by its own two links, and a leaf has height zero.
- Depth counts edges from the root down, and height counts edges from a node down to a leaf.
- The root's height is the tree's height, and the largest depth is the same number.
- On the first lesson the tree has six nodes, three leaves, a height of two and a depth sum of eight.
- The same answers come from parent indices alone, which is what makes the counters checkable.
- 2236 compares the root with the sum of its two children, and 404 adds a leaf only when it came from the left.
- The pointer form holds two references per node, and the array form puts the children of slot `i` at `2i + 1` and `2i + 2`.
- On the second lesson the seven-value tree fills seven slots, the round trip keeps every slot, and the sparse tree keeps its gap.
- 226 swaps every pair of references, and 617 adds the values where both trees have a node and keeps the other node where only one does.
- Preorder records a node before its subtrees, and the recursion and the stack produce the same order.
- On the third lesson the six-node tree answers `1 2 4 5 3 6` from a depth of three and a stack that never holds more than three nodes.
- 144 lists the values in preorder, and 257 records one path at each leaf.
- Inorder reads the left subtree, then the node, then the right subtree.
- On the fourth lesson the six-node tree answers `4 2 5 1 3 6` from the recursion, from a stack of at most three and from two threads that are both removed.
- 94 lists the values in inorder, and 173 hands them out one at a time with the stack as its state.
- Postorder reads both subtrees before the node, so the root is the last value.
- On the fifth lesson the six-node tree answers `4 5 2 6 3 1` from the recursion, from one stack of twelve pushes and from two stacks of six each.
- 872 compares two leaf lists, and 1325 deletes a matching leaf after its children have been cleaned.
- Level order reads a tree one level at a time, and a queue holds the children of the level just read.
- On the sixth lesson the six-node tree answers `[[1], [2, 3], [4, 5, 6]]` with a queue of at most three, or four with a marker per level.
- 102 returns the levels, and 637 returns one average per level.
- A zigzag walk reads every level in the same order and writes the odd ones backwards.
- On the seventh lesson the six-node tree answers `[[1], [3, 2], [4, 5, 6]]` with one level turned.
- 103 turns every other level, and 107 turns the order of the levels.
- The depth is one plus the deeper subtree, or the number of levels a queue drains.
- On the eighth lesson the six-node tree is three deep both ways, and its diameter is four edges.
- 104 counts nodes and 543 counts edges, so a single node is one for 104 and zero for 543.
- The minimum depth is the level of the first leaf, and a node with one child is not a leaf.
- On the ninth lesson the five-node tree is two deep at its shortest leaf and three at its longest path.
- 111 stops at the first leaf, and 110 reads every node once to compare heights.
- A path turns at one node, so its length there is the two subtree heights added.
- On the tenth lesson the six-node tree answers four edges and a maximum sum of seventeen in one pass.
- 124 counts values and clamps negatives, while 687 counts edges and needs matching values.
- A bottom-up check returns a fact from every subtree, so nothing is measured twice.
- On the eleventh lesson the six-node tree is balanced in six visits, and a one-sided tree reports the sentinel.
- 236 returns a node and 98 returns a verdict, both from one pass.
- A tree DP returns a table of states, and the parent combines the entries it needs.
- On the twelfth lesson the robber tree answers seven from five tables, and the coin tree needs two moves.
- 337 keeps two states per node, while 979 needs one signed number.
- A running state is carried down the root-to-leaf walk, and only a leaf reads it.
- On the thirteenth lesson the three paths sum to seven, eight and ten, none is palindromic and the widest gap is five.
- 1457 carries a parity mask, while 1026 carries the smallest and largest value above.
- A path is built in one buffer that is pushed on the way down and popped on the way back.
- On the fourteenth lesson the three paths are listed from six visits and three copies, and the deepest buffer holds three values.
- 988 puts each letter in front of the reading, while 2096 keeps only the steps and drops the shared prefix.
- The lowest shared ancestor is the first node whose two subtrees each report one of the values.
- On the fifteenth lesson four and five answer two and four and six answer one, both in six visits, and a parent map answers one after mapping six nodes.
- 235 descends a search tree by value, while 1123 returns a depth and a node from every subtree.
- The outline of a tree is its left edge down, its leaves in order and its right edge up.
- On the sixteenth lesson the six-node tree answers one, two, four, five, six, three from one left step, three leaves and one right step.
- 199 keeps the last node of each depth, while 513 keeps the first node of the last row.
- A column travels down with each node, so the values can be grouped by where they sit.
- On the seventeenth lesson the six-node tree fills five columns from minus two to plus two in six visits.
- 662 measures between the ends of a level, while 958 looks for the first gap in level order.
- A view keeps one value per horizontal distance, and the first value there is the one seen from above.
- On the eighteenth lesson the six-node tree's top view is four, two, one, three, six and its bottom view replaces one with five.
- 863 walks out from a target in every direction, while 1161 sums one level at a time.
- The view from below keeps the last value at each distance, and the view from above keeps the first.
- On the nineteenth lesson the six-node tree's bottom view is four, two, five, three, six, where five takes distance zero from one.
- 993 compares a depth and a parent, while 1302 keeps the last level's sum.
- A side view is the first or the last node of each level, never the deepest node at a distance.
- On the twentieth lesson the six-node tree's left view is one, two, four and its right view is one, three, six.
- The level walk reads the ends of a row, while the depth walk records the first node it meets at each depth.
- A mirror walk compares two nodes at a time, and the pairing decides the answer: left with right rather than left with left.
- A mismatch stops the walk at once, so a failing tree can cost a single comparison.
- 1609 checks a whole level at a time, while 1448 carries the largest value down one path.
- A mirror check pairs left with right, while a same-tree check pairs left with left.
- On the twenty-first lesson the six-node tree fails after one pair and the seven-node mirror tree passes after seven.
- 951 tries both pairings at each node, while 1372 carries one direction and turns it at every step.
- A paired walk carries one reference per tree and moves both the same way, so the pair of positions is the state.
- A same-tree check pairs left with left, while a mirror check pairs left with right.
- On the twenty-second lesson a copy of the six-node tree costs thirteen pairs, and one changed leaf answers false after eleven.
- 100 runs the walk once at the two roots, while 572 runs the same walk at every node of the larger tree.
- A build takes the root from the traversal that names it and the two subtree sizes from the inorder.
- A map from value to position makes each split one lookup, so a build costs one lookup per node.
- On the twenty-third lesson the five-value tree costs five nodes and five lookups, and the same tree comes from both pairs of traversals.
- 105 reads the root from the front of the preorder, while 106 reads it from the back of the postorder and builds the right side first.
- A flatten keeps the preorder, clears every left child and returns one right chain.
- A reverse preorder walk visits right, left and then the node, so the last node it meets is the head of the chain.
- On the twenty-fourth lesson both forms give one, two, three, four, five, six from six visits or six steps and six writes.
- 897 appends in inorder to make an increasing chain, while 1038 sums in reverse inorder and keeps the shape.
- A code writes a tree out in one walk and reads it back with the same walk, one token per step.
- A marker for every empty child is what carries the shape, so the values alone are not enough.
- On the twenty-fifth lesson the five values cost eleven tokens in both codes, and a search tree costs one token per value.
- 297 writes markers, while 449 writes the values alone and rebuilds with bounds.
- A complete tree's count compares the two heights at each node and adds the perfect side without visiting it.
- On the twenty-sixth lesson the six-node tree costs three visits, and a twelve-node tree four, against six and twelve for a plain walk.
- 919 fills the first free place in level order, while 1104 climbs by row and mirrors the even ones.
- A threaded walk borrows each left subtree's empty right reference as the way back, so no stack is needed.
- On the twenty-seventh lesson the fifteen-node tree makes seven threads and reads the order in twenty-two steps with two references.
- 501 counts runs of equal values in order, while 230 counts values and stops at the k-th.
- A tree DP sends a few states or one aggregate up from every subtree, so every node is solved once.
- On the twenty-eighth lesson the six-node tree needs two cameras, and its best split is eleven against ten for one hundred and ten.
- 968 decides from three states and adds a camera at the root if it still needs one, while 1339 reads one sum per subtree and reduces only the answer.
