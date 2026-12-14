[Stack](../README.md) | [Repository root](../../README.md)

# Stack Implementation

## The row and what it asks

This row is the first of the chapter and the only one about building the stack itself. The source maps it to two technique labels, Array and Linked List, and the pair is the point: the same four operations, push, pop, peek and size, can be kept in a block of slots or in a chain of nodes, and the two are not equally good at the same things.

A stack's rule is last in, first out. A push puts a value on the top, a pop takes the top value off, a peek reads it without changing anything, and an empty stack has no top to read. Everything the chapter does later assumes those four calls, so the row is about what they cost rather than what they mean.

The two implementations differ in exactly one place: what the top is. In the array the top is the slot just past the size, so a push writes at the size and a pop lowers the size, and both are one write until the block fills. In the chain the top is the head, so a push is a new node in front of the head and a pop moves the head along, and both are a fixed number of link writes with nothing copied.

The row's own problem is the implementation itself, so the practice slots go to two problems that use a stack as a tool rather than build one.

![Diagram: Two ways to keep a stack](../diagrams/01-stack-implementation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two ways to keep a stack"]
 A --> B["An array with a size"]
 B --> C["A chain with a head"]
 C --> D["Both push and pop at one end"]
 D --> E["Only the growth differs"]
```

</details>

## The array version

An array with a size keeps the values in the order they arrived, with the oldest at index zero and the newest at index size minus one. A push writes the value at the size and adds one to the size. A pop takes one off the size and reads the slot it left. A peek reads the slot at size minus one and changes nothing.

None of that copies anything, so a push and a pop are one write each, which is as cheap as a structure gets. The cost is hidden in the one case the block cannot serve: when the size equals the capacity, there is no slot to write into, and the array has to ask for a larger block and copy every value into it.

This lesson doubles the block each time it fills. Starting from a capacity of two, the third push grows to four, the fifth grows to eight, and so on. Doubling is what keeps the total copying linear: a sequence of pushes copies two, then four, then eight, and the sum is less than twice the final size. Growing by a fixed amount instead would copy everything on every growth and turn the whole sequence quadratic.

## The chain version

A chain keeps each value in its own node, and the stack holds one reference, the head, which is the top. A push makes a new node whose next reference is the old head, then makes the new node the head. A pop reads the head's value and moves the head to its next node. A peek reads the head's value.

Nothing is copied and nothing is ever full, so the chain never pays the array's one expensive operation. What it pays instead is a node per value and two writes per push: one for the new node's link and one for the head. A pop is one write, the head moving along.

The trade is visible in the counts. On the same six operations the chain writes more than the array does, and it holds a node for every value it has ever pushed, whether or not that value is still on the stack.

## The lesson operations

Six operations against a stack that starts with a capacity of two: push three, push four, push five, pop, peek, push six.

- Push three. The array writes at index zero and the size becomes one. The chain makes a node and points the head at it.
- Push four. The array writes at index one and the size becomes two, which fills the block exactly. The chain makes a second node in front of the first.
- Push five. The array has no slot, so it grows to four, copies two values and writes the new one. The chain makes a third node.
- Pop. Both answer five. The array lowers the size to two, the chain moves the head to the node holding four.
- Peek. Both answer four and change nothing.
- Push six. The array writes at index two, since the block has room after the growth. The chain makes a fourth node.

The contents end as three, four, six from the bottom to the top, and both implementations agree on every answer.

## What each one costs

A write is one assignment into the array or to a link or the head, a copy is one element moved during a growth, and remembered is one slot of capacity or one node held.

- The array makes four writes, copies two values in one growth, and ends holding a capacity of four for three values.
- The chain makes nine writes, which is two for each of the four pushes and one for the pop, and holds four nodes for three values.
- On the same script the array's four writes are fewer than the chain's nine, and that is the honest reading: on a small stack the array is cheaper, because it copies once and the copy is two values.
- On a hundred pushes followed by a hundred pops the picture is different in kind rather than in size. The array makes a hundred writes and copies a hundred and twenty six values across six growths, and it ends holding a capacity of a hundred and twenty eight. The chain makes three hundred writes, two per push and one per pop, and holds a hundred nodes.

The array's writes do not grow with the operations, because a push is always one write. What grows is the copying, which happens at a growth and copies everything held at that moment. The chain has no copying at all, and its writes are exactly proportional to the operations. That is the whole comparison, and it is why the array is the default and the chain is the answer when a copy is unacceptable.

## What the answer has to keep true

- Both implementations give the same answers on the lesson and on two hundred random scripts, checked against a library deque.
- Both end with the same contents, from the bottom to the top, after every script.
- The array's capacity doubles at each growth, and its writes, copies and grows are counted rather than estimated.
- A push and a pop are last in, first out: six pushes pop as six, five, four, three, two, one.
- Popping or peeking an empty stack is refused by both, because neither has a top to read.
- The array's size and capacity are separate, so a stack of three values in a block of four reports three.

## The shape of the work

- An empty stack: no top, so a pop or a peek is an error rather than a value.
- One value: the top is the only value, and a pop empties the stack.
- A push when the array is full: the only case where the array does more than one write.
- A push after a growth: the block has room, so the push is one write again.
- A hundred pushes: six growths, because the block doubles and a hundred needs a capacity of a hundred and twenty eight.
- A hundred pops after them: no writes in the array, one write each in the chain.

## Where this goes next

The next row uses this stack to match parentheses, and the rows after it use it to hold the values that are still waiting for a larger one. In all of them the stack's cost is not the subject, which is why this row measures it once and then stops counting.
